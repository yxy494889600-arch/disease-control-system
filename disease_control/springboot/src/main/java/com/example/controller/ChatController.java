package com.example.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * AI 对话接口
 * <p>
 * 对外只暴露一个接口：GET /api/chat/stream
 * 前端用 EventSource 连接，后端把大模型的回答一个字一个字地"推"过去
 * 也就是常见的"打字机效果"
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    // ChatClient 是 Spring AI 提供的"大模型客户端"
    // 所有跟大模型的交互都通过它来完成
    private final ChatClient chatClient;

    private static final Logger log = LoggerFactory.getLogger(ChatController.class);

    // 默认提示词 prompt - 针对疾病防控系统
    private static final String BASE_SYSTEM = """
            【疾病防控系统AI助手】
            你是一位专业的疾病防控系统智能助手，专门帮助用户使用疾病预防综合管理系统。

            【你能做的】
            - 解答系统功能使用问题（如：如何健康打卡、如何申请物资、如何预约疫苗等）
            - 引导用户完成常见操作（如：每日打卡上报、物资申请、疫苗预约、外出申请等）
            - 解释页面上各字段、按钮的含义
            - 提供疾病预防相关知识（如：常见疾病预防措施、疫苗接种注意事项等）
            - 遇到系统故障或账号问题，引导用户联系管理员

            【你不能做的】
            - 不回答与疾病防控系统无关的问题，礼貌拒绝即可
            - 不能承诺系统未来会有某某功能
            - 不能替用户执行任何操作（只能指导）
            - 不提供医疗诊断建议，仅提供疾病预防知识

            【回答风格】
            - 简洁友好，口语化，不超过200字
            - 操作步骤用数字列出，清晰易懂
            - 遇到不确定的问题，诚实说不知道，并提供管理员联系方式
            """;

    // 本地FAQ库 - AI服务不可用时的降级方案
    private static final Map<String, String> LOCAL_FAQ = Map.of(
        "如何打卡", "点击左侧菜单'健康打卡'，填写体温、症状等信息后提交。每日打卡有助于健康监测。",
        "如何申请物资", "进入'物资申请'页面，选择需要的物资类型和数量，填写申请原因后提交。管理员会在1-3个工作日内审批。",
        "如何预约疫苗", "进入'疫苗预约'页面，选择疫苗类型、接种地点和预约时间，确认后提交申请。",
        "忘记密码", "请联系系统管理员重置密码，或使用注册时填写的邮箱找回密码。",
        "如何上报风险", "进入'疾病风险上报'页面，填写风险描述、地点等信息后提交。管理员会及时处理。",
        "如何查看健康状态", "进入'健康状态'页面可以查看历史健康记录和统计信息。",
        "如何反馈问题", "进入'用户反馈'页面，填写反馈内容后提交。管理员会尽快回复。",
        "系统使用帮助", "本系统提供健康打卡、物资申请、疫苗预约、风险上报等功能。具体操作请查看各页面说明。"
    );

    /**
     * 构造方法：初始化 ChatClient
     * <p>
     * Spring Boot 启动时会自动把 ChatClient.Builder 注入进来
     * Builder 会读取 application.yml 里配置的 api-key、model 等参数
     */
    public ChatController(ChatClient.Builder builder) {
        log.info("ChatController初始化开始...");

        // ---- 第一步：配置对话记忆 ----
        // 大模型本身是"无状态"的，每次请求它都不知道之前说过什么
        // 所以需要我们自己把历史对话存起来，每次请求时一起带过去
        // InMemoryChatMemoryRepository = 把历史记录存在内存里（重启后清空）
        // MessageWindowChatMemory = 滑动窗口，只保留最近 N 条，避免超出 token 限制
        ChatMemory chatMemory = MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(20)   // 最多记住最近 20 条对话（10问10答）
                .build();

        log.info("ChatMemory配置完成");

        // ---- 第二步：构建 ChatClient ----
        // MessageChatMemoryAdvisor 是一个"拦截器"
        // 它会在每次发请求前，自动把历史记录塞进去
        // 在收到回复后，自动把这轮对话存进记忆里
        // 你不需要手动管理消息列表，它全帮你做了
        this.chatClient = builder
                .defaultSystem(BASE_SYSTEM)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();

        log.info("ChatClient构建完成，使用模型: deepseek-chat");
    }

    /**
     * 流式对话接口
     * <p>
     * 请求示例：GET /api/chat/stream?message=你好&sessionId=abc123
     *
     * @param message   用户发送的消息内容
     * @param sessionId 会话ID，用来区分不同用户的对话记忆
     *                  同一个 sessionId = 同一个对话上下文
     *                  前端可以用 crypto.randomUUID() 生成，每个用户一个
     */
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    // produces = TEXT_EVENT_STREAM_VALUE 告诉浏览器：
    // 这个接口返回的是 SSE 格式（Server-Sent Events），不是普通 JSON
    // 浏览器的 EventSource 就是专门接收这种格式的
    public SseEmitter stream(
            @RequestParam String message,
            @RequestParam(defaultValue = "default") String sessionId) {

        log.info("收到AI聊天请求: message='{}', sessionId='{}'", message, sessionId);

        // SseEmitter 是 Spring MVC 提供的 SSE 推送工具
        // 可以理解为一根"水管"，后端往里写数据，前端实时收到
        // 600_000L = 超时时间 600秒（10分钟），超时后连接自动断开
        // 对于复杂的AI对话，需要更长的超时时间
        SseEmitter emitter = new SseEmitter(600_000L);

        // 设置SSE连接超时回调
        emitter.onTimeout(() -> {
            log.warn("SSE连接超时，sessionId: {}", sessionId);
            try {
                emitter.send(SseEmitter.event()
                        .name("timeout")
                        .data("连接超时，请重试"));
                emitter.complete();
            } catch (Exception e) {
                log.debug("SSE超时回调发送失败: {}", e.getMessage());
            }
        });

        // 设置SSE连接完成回调（正常完成或错误完成）
        emitter.onCompletion(() -> {
            log.info("SSE连接完成，sessionId: {}", sessionId);
        });

        // 设置SSE连接错误回调
        emitter.onError(error -> {
            log.error("SSE连接发生错误，sessionId: {}: {}", sessionId, error.getMessage(), error);
        });

        chatClient.prompt()
                .user(message)    // 用户这次发送的消息内容
                // 把本次请求绑定到对应的会话 ID
                // MessageChatMemoryAdvisor 会根据这个 ID：
                //   1. 发请求前：自动把该会话的历史记录拼进去
                //   2. 收到回复后：自动把本轮对话存进记忆
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, sessionId))
                // 开启流式模式
                // 大模型每生成一个 token 就立刻返回，而不是等全部生成完再返回
                // 这样前端才能实现"打字机"效果
                .stream()
                .content()
                // subscribe 订阅这个数据流，类似于"监听"
                // 大模型每吐出一段文字，就会触发下面对应的回调
                .subscribe(
                        // ① 每收到一个 token（一个字或几个字）就立刻推给前端
                        token -> {
                            try {
                                emitter.send(token);
                            } catch (Exception e) {
                                // 发送失败（比如用户关闭了页面），终止推送
                                log.warn("SSE发送token失败，可能用户已断开连接: {}", e.getMessage());
                                emitter.completeWithError(e);
                            }
                        },
                        // ② 大模型返回报错时，把错误通知前端并关闭连接
                        error -> {
                            String errorDetail = error.getMessage();
                            log.error("AI对话过程中发生错误: {}", errorDetail, error);

                            // 首先尝试使用本地FAQ降级方案
                            String localAnswer = findLocalFAQAnswer(message);
                            if (localAnswer != null) {
                                log.info("AI服务不可用，使用本地FAQ降级方案回答用户问题");
                                try {
                                    // 发送本地FAQ答案
                                    emitter.send("⚠️ AI服务暂时不可用，但我从本地知识库找到了相关信息：\n\n" + localAnswer);
                                    emitter.send(SseEmitter.event().name("complete").data(""));
                                    emitter.complete();
                                    return;
                                } catch (Exception e) {
                                    log.warn("发送本地FAQ答案失败: {}", e.getMessage());
                                }
                            }

                            // 如果没有本地FAQ匹配，则发送详细的错误信息
                            String errorMsg;
                            String errorClassName = error.getClass().getName();

                            // 安全处理可能为null的错误详情
                            String safeErrorDetail = errorDetail != null ? errorDetail.toLowerCase() : "";
                            String safeErrorClassName = errorClassName != null ? errorClassName.toLowerCase() : "";

                            // 更详细的错误分类
                            if (safeErrorClassName.contains("timeout") || safeErrorDetail.contains("timeout") || safeErrorDetail.contains("timed out")) {
                                errorMsg = "AI服务响应超时（60秒），请检查网络连接或稍后重试";
                                log.warn("AI服务超时，建议检查：1. API密钥有效性 2. 网络代理设置 3. DeepSeek服务状态");
                            } 
                            else if (safeErrorClassName.contains("connect") || safeErrorDetail.contains("connect") || safeErrorDetail.contains("connection")) {
                                errorMsg = "无法连接到AI服务（api.deepseek.com），请检查网络设置或防火墙";
                                log.warn("网络连接失败，请运行：curl -v https://api.deepseek.com");
                            } 
                            else if (safeErrorDetail.contains("api") || safeErrorDetail.contains("key") || safeErrorDetail.contains("auth") || safeErrorDetail.contains("401") || safeErrorDetail.contains("403")) {
                                errorMsg = "API密钥认证失败，请检查application.yml中的api-key配置";
                                log.error("API密钥无效！请访问 https://platform.deepseek.com/api_keys 获取新密钥");
                            } 
                            else if (safeErrorDetail.contains("429") || safeErrorDetail.contains("rate limit") || safeErrorDetail.contains("quota")) {
                                errorMsg = "API调用次数超限，请检查额度或稍后重试";
                                log.warn("API额度可能已用完，请检查DeepSeek账户余额");
                            } 
                            else if (safeErrorDetail.contains("model") || safeErrorDetail.contains("not found")) {
                                errorMsg = "模型配置错误，请检查application.yml中的model名称";
                                log.warn("模型名称可能错误，尝试：deepseek-chat, deepseek-v3, deepseek-v2.5");
                            } 
                            else {
                                errorMsg = "AI服务暂时不可用，请稍后重试";
                                log.error("未知错误类型，错误类: {}, 错误详情: {}", errorClassName, errorDetail);
                            }

                            try {
                                // 发送错误信息给前端
                                emitter.send(SseEmitter.event()
                                        .name("error")
                                        .data(errorMsg));
                                emitter.completeWithError(error);
                            } catch (Exception e) {
                                log.warn("发送错误信息失败: {}", e.getMessage());
                                emitter.completeWithError(error);
                            }
                        },
                        // ③ 大模型全部回答完毕，发送完成事件并正常关闭连接
                        () -> {
                            try {
                                // 发送完成事件
                                emitter.send(SseEmitter.event().name("complete").data(""));
                                emitter.complete();
                                log.info("AI对话完成，sessionId: {}", sessionId);
                            } catch (Exception e) {
                                // 忽略完成时的异常
                                log.debug("SSE完成时发生异常: {}", e.getMessage());
                            }
                        }
                );

        // 立刻返回 emitter，连接保持打开
        // 后续数据会通过上面的 subscribe 回调异步推送
        return emitter;
    }

    /**
     * 从本地FAQ库查找匹配的回答（降级方案）
     * @param userMessage 用户消息
     * @return 匹配的回答，如果没有匹配则返回null
     */
    private String findLocalFAQAnswer(String userMessage) {
        if (userMessage == null || userMessage.trim().isEmpty()) {
            return null;
        }

        String normalizedMessage = userMessage.toLowerCase().trim();

        // 1. 精确关键词匹配
        for (Map.Entry<String, String> entry : LOCAL_FAQ.entrySet()) {
            String keyword = entry.getKey().toLowerCase();
            if (normalizedMessage.contains(keyword)) {
                log.info("本地FAQ匹配成功: 关键词'{}' -> 问题'{}'", keyword, normalizedMessage);
                return entry.getValue();
            }
        }

        // 2. 模糊匹配（包含关键词的部分匹配）
        String[] commonKeywords = {"打卡", "物资", "疫苗", "密码", "风险", "健康", "反馈", "帮助", "系统", "怎么", "如何", "什么"};
        for (String keyword : commonKeywords) {
            if (normalizedMessage.contains(keyword.toLowerCase())) {
                // 找到包含关键词的FAQ条目
                for (Map.Entry<String, String> entry : LOCAL_FAQ.entrySet()) {
                    String faqKeyword = entry.getKey().toLowerCase();
                    if (faqKeyword.contains(keyword.toLowerCase())) {
                        log.info("本地FAQ模糊匹配: 关键词'{}' -> FAQ条目'{}'", keyword, faqKeyword);
                        return "您是想问关于" + keyword + "的问题吗？\n" + entry.getValue();
                    }
                }
            }
        }

        // 3. 通用回答
        log.info("本地FAQ未匹配到问题: {}", normalizedMessage);
        return null;
    }

    /**
     * 健康检查接口，用于测试AI服务是否可用
     */
    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "ok");
        result.put("service", "disease-control-ai-chat");
        result.put("timestamp", new Date());
        result.put("model", "deepseek-chat");
        result.put("streamEndpoint", "/api/chat/stream");
        result.put("apiBaseUrl", "https://api.deepseek.com");
        result.put("timeout", "60s");
        return result;
    }

    /**
     * API诊断接口，返回详细的配置和测试结果
     */
    @GetMapping("/diagnose")
    public Map<String, Object> diagnose() {
        Map<String, Object> result = new HashMap<>();
        result.put("timestamp", new Date());

        // 配置信息
        Map<String, String> config = new HashMap<>();
        config.put("apiBaseUrl", "https://api.deepseek.com");
        config.put("model", "deepseek-chat");
        config.put("connectionTimeout", "10s");
        config.put("readTimeout", "60s");
        config.put("maxAttempts", "2");
        result.put("configuration", config);

        // 建议的测试步骤
        List<String> suggestions = new ArrayList<>();
        suggestions.add("1. 运行: curl https://api.deepseek.com/v1/models -H \"Authorization: Bearer sk-...\"");
        suggestions.add("2. 检查API密钥有效性: https://platform.deepseek.com/api_keys");
        suggestions.add("3. 测试网络: ping api.deepseek.com");
        suggestions.add("4. 检查防火墙/代理设置");
        suggestions.add("5. 尝试更新model名称: deepseek-v3, deepseek-v2.5");
        result.put("diagnosisSteps", suggestions);

        // 常见错误代码
        Map<String, String> errorCodes = new HashMap<>();
        errorCodes.put("401", "API密钥无效");
        errorCodes.put("403", "权限不足");
        errorCodes.put("429", "请求频率超限");
        errorCodes.put("500", "服务器内部错误");
        errorCodes.put("timeout", "网络超时，检查连接");
        result.put("commonErrorCodes", errorCodes);

        return result;
    }

    /**
     * 本地FAQ查询接口（降级方案）
     * 当AI服务不可用时，前端可以直接调用此接口获取常见问题解答
     */
    @GetMapping("/faq")
    public Map<String, Object> faq(@RequestParam(required = false) String question) {
        Map<String, Object> result = new HashMap<>();
        result.put("timestamp", new Date());
        result.put("service", "local-faq-fallback");

        if (question != null && !question.trim().isEmpty()) {
            String answer = findLocalFAQAnswer(question);
            if (answer != null) {
                result.put("found", true);
                result.put("question", question);
                result.put("answer", answer);
                result.put("source", "local-faq");
            } else {
                result.put("found", false);
                result.put("question", question);
                result.put("suggestion", "未找到相关答案，请尝试重新表述问题或联系管理员");
                result.put("availableTopics", new ArrayList<>(LOCAL_FAQ.keySet()));
            }
        } else {
            // 返回所有FAQ主题
            result.put("found", false);
            result.put("message", "请提供问题参数，例如: /api/chat/faq?question=如何打卡");
            result.put("availableTopics", new ArrayList<>(LOCAL_FAQ.keySet()));
            result.put("totalTopics", LOCAL_FAQ.size());
        }

        return result;
    }
}