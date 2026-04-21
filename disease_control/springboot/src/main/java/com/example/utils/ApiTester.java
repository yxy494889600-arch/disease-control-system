package com.example.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;

/**
 * DeepSeek API测试工具
 * 用于诊断API连接问题
 */
public class ApiTester {

    private static final Logger log = LoggerFactory.getLogger(ApiTester.class);
    private static final String API_KEY = System.getenv("DEEPSEEK_API_KEY");
    private static final String BASE_URL = "https://api.deepseek.com";

    /**
     * 测试API密钥有效性
     */
    public static void testApiKey() {
        log.info("开始测试DeepSeek API密钥...");

        // 检查API密钥
        if (API_KEY == null || API_KEY.trim().isEmpty()) {
            log.error("API密钥未设置，无法测试");
            return;
        }

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(API_KEY);
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                BASE_URL + "/v1/models",
                HttpMethod.GET,
                entity,
                String.class
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                log.info("✅ API密钥有效！响应状态: {}", response.getStatusCode());
                log.info("可用模型列表（前500字符）: {}",
                    response.getBody() != null ? response.getBody().substring(0, Math.min(500, response.getBody().length())) : "空响应");
            } else {
                log.warn("⚠️ API请求异常，状态码: {}", response.getStatusCode());
                log.warn("响应体: {}", response.getBody());
            }

        } catch (Exception e) {
            log.error("❌ API测试失败！", e);
            log.error("可能原因：");
            log.error("1. API密钥无效或过期");
            log.error("2. 网络连接问题（请运行: curl -v {})", BASE_URL);
            log.error("3. DeepSeek服务暂时不可用");
            log.error("4. 防火墙或代理阻止了连接");
        }
    }

    /**
     * 测试简单的聊天请求
     */
    public static void testChat() {
        log.info("开始测试DeepSeek聊天接口...");

        // 检查API密钥
        if (API_KEY == null || API_KEY.trim().isEmpty()) {
            log.error("API密钥未设置，无法测试");
            return;
        }

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(API_KEY);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String requestBody = """
            {
                "model": "deepseek-chat",
                "messages": [
                    {"role": "user", "content": "你好"}
                ],
                "max_tokens": 50
            }
            """;

        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                BASE_URL + "/v1/chat/completions",
                HttpMethod.POST,
                entity,
                String.class
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                log.info("✅ 聊天接口测试成功！");
                log.info("响应（前300字符）: {}",
                    response.getBody() != null ? response.getBody().substring(0, Math.min(300, response.getBody().length())) : "空响应");
            } else {
                log.warn("⚠️ 聊天接口异常，状态码: {}", response.getStatusCode());
                log.warn("响应体: {}", response.getBody());
            }

        } catch (Exception e) {
            log.error("❌ 聊天接口测试失败！", e);
            diagnoseError(e);
        }
    }

    /**
     * 诊断错误原因
     */
    private static void diagnoseError(Exception e) {
        String message = e.getMessage() != null ? e.getMessage().toLowerCase() : "";

        log.error("=== 错误诊断 ===");

        if (message.contains("connect") || message.contains("connection")) {
            log.error("🔴 网络连接问题");
            log.error("解决方案:");
            log.error("1. 检查网络连接: ping api.deepseek.com");
            log.error("2. 测试HTTP连接: curl -v https://api.deepseek.com");
            log.error("3. 检查防火墙/代理设置");
        }
        else if (message.contains("timeout") || message.contains("timed out")) {
            log.error("🔴 连接超时");
            log.error("解决方案:");
            log.error("1. 增加超时时间（已从300s调整为60s）");
            log.error("2. 检查本地网络延迟");
            log.error("3. 尝试使用代理（如果需要）");
        }
        else if (message.contains("401") || message.contains("403") || message.contains("auth") || message.contains("api key")) {
            log.error("🔴 API密钥认证失败");
            log.error("解决方案:");
            log.error("1. 检查API密钥: {}", API_KEY);
            log.error("2. 访问 https://platform.deepseek.com/api_keys 验证密钥");
            log.error("3. 确保密钥有足够的额度");
        }
        else if (message.contains("429") || message.contains("rate limit")) {
            log.error("🔴 请求频率超限");
            log.error("解决方案:");
            log.error("1. 等待一段时间后重试");
            log.error("2. 检查DeepSeek账户额度");
        }
        else {
            log.error("🔴 未知错误，请查看完整异常堆栈");
        }
    }

    /**
     * 运行所有测试
     */
    public static void main(String[] args) {
        log.info("=== DeepSeek API 诊断工具 ===");
        log.info("API端点: {}", BASE_URL);

        // 检查API密钥是否设置
        if (API_KEY == null || API_KEY.trim().isEmpty()) {
            log.error("❌ DEEPSEEK_API_KEY环境变量未设置！");
            log.error("请设置环境变量：");
            log.error("Windows: set DEEPSEEK_API_KEY=your-api-key");
            log.error("Linux/macOS: export DEEPSEEK_API_KEY=your-api-key");
            log.error("或者在运行前设置：DEEPSEEK_API_KEY=your-api-key java ApiTester");
            return;
        }

        log.info("API密钥（前8位）: {}...", API_KEY.substring(0, Math.min(8, API_KEY.length())));

        testApiKey();
        log.info("---");
        testChat();

        log.info("=== 诊断完成 ===");
        log.info("建议:");
        log.info("1. 如果API测试失败，请更新application.yml中的api-key");
        log.info("2. 获取新密钥: https://platform.deepseek.com/api_keys");
        log.info("3. 如果网络问题，尝试修改base-url为代理地址（如果需要）");
    }
}