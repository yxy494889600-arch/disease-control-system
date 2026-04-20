# DeepSeek AI 服务诊断指南

## 🔍 问题现象
AI问答请求超时（90秒），错误信息：
```
请求超时（90秒）。可能原因：1. DeepSeek API响应缓慢 2. 网络连接问题 3. API密钥无效或额度用尽。
```

## 📋 快速诊断步骤

### 1. 测试API密钥有效性
```bash
# 替换 YOUR_API_KEY 为实际的API密钥
curl -X GET "https://api.deepseek.com/v1/models" \
  -H "Authorization: Bearer sk-32eaa06db8c449b6b5007cab6a086bbf" \
  -H "Content-Type: application/json"
```

**预期响应**：返回JSON格式的模型列表（状态码200）
**异常响应**：
- `401 Unauthorized`：API密钥无效
- `403 Forbidden`：权限不足
- `429 Too Many Requests`：请求超限
- 连接超时：网络问题

### 2. 测试网络连接
```bash
# 测试网络可达性
ping api.deepseek.com

# 测试HTTP连接
curl -v https://api.deepseek.com

# 测试API端点
curl -I https://api.deepseek.com/v1/models
```

### 3. 检查API配置
查看 `disease_control/springboot/src/main/resources/application.yml`：
```yaml
spring:
  ai:
    openai:
      api-key: sk-32eaa06db8c449b6b5007cab6a086bbf # ← 检查这里
      base-url: https://api.deepseek.com
      chat:
        options:
          model: deepseek-chat
      client:
        connection-timeout: 10s
        read-timeout: 60s
```

### 4. 获取新的API密钥
如果当前密钥无效：
1. 访问 https://platform.deepseek.com/api_keys
2. 登录DeepSeek账户
3. 创建新的API密钥
4. 复制并替换 `application.yml` 中的 `api-key`

## 🛠️ 解决方案

### 方案A：API密钥问题
**症状**：401/403错误，或完全没有响应

**解决步骤**：
1. 验证密钥有效性（使用步骤1的curl命令）
2. 检查密钥是否有额度：访问 https://platform.deepseek.com/usage
3. 生成新密钥并更新配置文件
4. 重启Spring Boot应用

### 方案B：网络连接问题
**症状**：连接超时、网络不可达

**解决步骤**：
1. 检查本地防火墙设置
2. 如果使用代理，需要在Spring Boot中配置：
```yaml
spring:
  ai:
    openai:
      base-url: https://your-proxy.com/deepseek  # 代理地址
```
3. 尝试更换网络环境
4. 检查DNS设置

### 方案C：DeepSeek服务问题
**症状**：所有请求都失败，但网络正常

**解决步骤**：
1. 访问 https://status.deepseek.com 查看服务状态
2. 尝试不同的模型：
```yaml
model: deepseek-v3      # 或 deepseek-v2.5, deepseek-chat
```
3. 联系DeepSeek支持

### 方案D：本地配置问题
**症状**：应用启动正常，但AI服务不可用

**解决步骤**：
1. 检查Spring Boot日志，查看AI相关错误
2. 验证依赖是否完整（Spring AI 1.0.0）
3. 清除并重新编译：
```bash
cd disease_control/springboot
rm -rf target/
mvn clean compile -DskipTests  # 或使用IDE的清理功能
```

## 🚀 高级诊断工具

### 1. 使用内置诊断接口
启动应用后访问：
- `GET http://localhost:9091/api/chat/health` - 基本健康检查
- `GET http://localhost:9091/api/chat/diagnose` - 详细诊断信息

### 2. 运行Java诊断工具
```bash
cd disease_control/springboot/src/main/java/com/example/utils
javac ApiTester.java
java com.example.utils.ApiTester
```

### 3. 监控日志
启用详细日志（修改 application.yml）：
```yaml
logging:
  level:
    org.springframework.ai: DEBUG
    com.example.controller: DEBUG
    org.springframework.web: DEBUG
```

## ⚡ 临时解决方案

### 降级方案：禁用AI功能
如果AI服务持续不可用，可以临时禁用：

1. **方案1：返回静态回答**
   修改 `ChatController.java`，在错误处理中添加：
```java
// 在stream方法的错误回调中
String fallbackResponse = "AI服务暂时不可用，请直接联系管理员或查看帮助文档。";
emitter.send(fallbackResponse);
```

2. **方案2：前端降级**
   在前端Vue组件中，当AI请求失败时显示：
```javascript
// 替代方案：显示帮助链接
showHelpLinks() {
  return [
    "如何健康打卡：进入'健康打卡'页面填写信息",
    "如何申请物资：进入'物资申请'页面选择物资",
    "如何预约疫苗：进入'疫苗预约'页面选择疫苗",
    "问题反馈：进入'用户反馈'页面提交问题"
  ];
}
```

3. **方案3：启用本地FAQ**
   创建本地问答库：
```java
private Map<String, String> localFAQ = Map.of(
  "如何打卡", "点击左侧菜单'健康打卡'，填写体温、症状等信息后提交",
  "如何申请物资", "进入'物资申请'页面，选择物资类型和数量，填写申请原因",
  "如何预约疫苗", "进入'疫苗预约'页面，选择疫苗类型、接种地点和时间",
  "忘记密码", "联系管理员重置密码，或使用注册邮箱找回"
);
```

## 📞 获取帮助

### 1. DeepSeek官方支持
- 文档：https://platform.deepseek.com/api-docs
- 状态：https://status.deepseek.com
- 支持：support@deepseek.com

### 2. 项目相关
- 检查项目依赖：`pom.xml` 中的 Spring AI 版本
- 验证Java版本：需要 Java 17+
- 检查MySQL连接：确保数据库服务运行

### 3. 紧急联系方式
如果以上方法都无法解决，请：
1. 提供完整的错误日志
2. 说明网络环境（是否使用代理/VPN）
3. 提供API测试结果截图
4. 描述复现步骤

## ✅ 验证修复

修复后测试：
1. 启动Spring Boot应用
2. 访问健康检查接口：`http://localhost:9091/api/chat/health`
3. 在前端测试AI对话功能
4. 观察响应时间（应 < 10秒）

## 🔧 配置参考

### 优化后的配置（application.yml）
```yaml
spring:
  ai:
    openai:
      api-key: sk-your-new-api-key-here  # ← 必须更新
      base-url: https://api.deepseek.com
      chat:
        options:
          model: deepseek-chat
          temperature: 0.7
          max_tokens: 500
      client:
        connection-timeout: 10s    # 连接超时
        read-timeout: 60s          # 读取超时（避免用户等待过久）
        max-attempts: 2            # 最大重试次数
```

### 生产环境建议
1. 使用环境变量存储API密钥
2. 配置连接池
3. 启用监控和告警
4. 设置合理的超时和重试策略

---

**最后更新**：2024-10-30  
**适用版本**：Spring Boot 3.3.1 + Spring AI 1.0.0  
**作者**：疾病防控系统开发团队