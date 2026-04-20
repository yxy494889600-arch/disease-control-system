<template>
  <div>
    <div class="card" style="margin-bottom: 20px">
      <div style="font-size: 18px; font-weight: bold; margin-bottom: 15px;">
        <el-icon><ChatDotSquare /></el-icon> AI助手 - 疾病防控智能问答
      </div>

      <!-- 聊天区域 -->
      <div class="chat-box" ref="chatBoxRef">
        <!-- 初始欢迎消息 -->
        <div v-if="data.messages.length === 0" class="welcome-message">
          <div class="welcome-content">
            <img src="@/assets/imgs/logo.png" alt="AI助手" style="width: 60px; height: 60px; margin-bottom: 10px;">
            <div style="font-size: 16px; font-weight: bold; margin-bottom: 5px;">疾病防控系统AI助手</div>
            <div style="color: #666; font-size: 14px;">我可以帮您解答系统使用问题、疾病预防知识等</div>
            <div style="margin-top: 15px; text-align: left; font-size: 13px; color: #999;">
              <div>✨ 您可以问我：</div>
              <div>• 如何健康打卡？</div>
              <div>• 如何申请物资？</div>
              <div>• 如何预约疫苗？</div>
              <div>• 疾病预防知识</div>
            </div>
          </div>
        </div>

        <!-- 聊天消息列表 -->
        <div v-for="(msg, index) in data.messages" :key="index"
             :class="['message-item', msg.role === 'user' ? 'user-message' : 'ai-message']">
          <div class="message-avatar">
            <img v-if="msg.role === 'user'"
                 :src="data.user.avatar || require('@/assets/imgs/avatar.png')"
                 alt="用户">
            <img v-else src="@/assets/imgs/logo.png" alt="AI助手">
          </div>
          <div class="message-content">
            <div class="message-role">{{ msg.role === 'user' ? '我' : 'AI助手' }}</div>
            <div class="message-text" v-html="formatMessage(msg.content)"></div>
          </div>
        </div>

        <!-- 正在输入指示器 -->
        <div v-if="data.loading" class="message-item ai-message">
          <div class="message-avatar">
            <img src="@/assets/imgs/logo.png" alt="AI助手">
          </div>
          <div class="message-content">
            <div class="message-role">AI助手</div>
            <div class="message-text">
              <span class="typing-indicator">
                <span class="dot"></span>
                <span class="dot"></span>
                <span class="dot"></span>
              </span>
            </div>
          </div>
        </div>
      </div>

      <!-- 错误提示 -->
      <div v-if="data.errorMessage" style="margin-bottom: 15px;">
        <el-alert
          type="error"
          :title="data.errorMessage"
          :closable="true"
          @close="data.errorMessage = ''"
          show-icon
        />
      </div>

      <!-- 输入区域 -->
      <div class="input-area">
        <el-input
          v-model="data.inputMessage"
          type="textarea"
          :rows="3"
          :maxlength="500"
          placeholder="请输入您的问题，例如：如何健康打卡？如何申请物资？"
          :disabled="data.loading"
          @keydown.enter.exact.prevent="handleSend"
        />
        <div style="margin-top: 10px; display: flex; justify-content: space-between; align-items: center">
          <div style="font-size: 12px; color: #999;">
            提示：AI助手基于DeepSeek大模型，专门解答疾病防控系统相关问题
          </div>
          <div>
            <el-button @click="clearChat" :disabled="data.loading">
              清空对话
            </el-button>
            <el-button type="primary" @click="handleSend" :loading="data.loading">
              发送
            </el-button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref, nextTick, onMounted, onUnmounted } from "vue";
import { ElMessage } from "element-plus";
import { ChatDotSquare } from "@element-plus/icons-vue";

const chatBoxRef = ref(null);

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  messages: [],
  inputMessage: '',
  loading: false,
  eventSource: null,
  sessionId: localStorage.getItem('chat-session-id') || generateSessionId(),
  errorMessage: ''
});

// 生成会话ID
function generateSessionId() {
  const id = 'session-' + Date.now() + '-' + Math.random().toString(36).substr(2, 9);
  localStorage.setItem('chat-session-id', id);
  return id;
}

// 格式化消息内容（处理换行）
function formatMessage(content) {
  return content.replace(/\n/g, '<br>');
}

// 滚动到底部
function scrollToBottom() {
  nextTick(() => {
    if (chatBoxRef.value) {
      chatBoxRef.value.scrollTop = chatBoxRef.value.scrollHeight;
    }
  });
}

// 发送消息
function handleSend() {
  const message = data.inputMessage.trim();
  if (!message) {
    ElMessage.warning('请输入消息内容');
    return;
  }
  if (data.loading) {
    ElMessage.warning('请等待AI回复完成');
    return;
  }

  // 清除之前的错误信息
  data.errorMessage = '';

  // 添加用户消息
  data.messages.push({
    role: 'user',
    content: message,
    timestamp: new Date().toLocaleTimeString()
  });
  data.inputMessage = '';
  data.loading = true;
  scrollToBottom();

  // 如果已有EventSource，先关闭
  if (data.eventSource) {
    data.eventSource.close();
  }

  // 构建SSE URL
  const baseUrl = import.meta.env.VITE_BASE_URL || 'http://localhost:9091';
  const url = `${baseUrl}/api/chat/stream?message=${encodeURIComponent(message)}&sessionId=${encodeURIComponent(data.sessionId)}`;

  // 创建EventSource连接
  const eventSource = new EventSource(url);
  data.eventSource = eventSource;

  let aiResponse = '';
  const aiMessageIndex = data.messages.length;
  data.messages.push({
    role: 'assistant',
    content: '',
    timestamp: new Date().toLocaleTimeString()
  });

  // 接收流式响应
  eventSource.onmessage = (event) => {
    if (event.data) {
      aiResponse += event.data;
      data.messages[aiMessageIndex].content = aiResponse;
      scrollToBottom();
    }
  };

  // 错误处理
  eventSource.onerror = (error) => {
    console.error('EventSource error:', error);
    eventSource.close();
    data.loading = false;
    data.eventSource = null;

    // 只有当没有收到任何响应时才显示错误信息
    if (!aiResponse.trim()) {
      // 诊断错误类型
      let errorMsg = '抱歉，AI助手暂时无法响应。';
      if (eventSource.readyState === EventSource.CLOSED) {
        errorMsg = '连接已关闭。请检查：1. 后端服务是否启动（端口9091） 2. DeepSeek API密钥是否有效且额度充足 3. 网络能否访问api.deepseek.com 4. 查看后端控制台日志';
      } else if (eventSource.readyState === EventSource.CONNECTING) {
        errorMsg = '连接失败。请检查后端服务地址：' + baseUrl;
      }

      data.errorMessage = errorMsg;
      data.messages[aiMessageIndex].content = errorMsg;
      scrollToBottom();
    } else {
      // 已经收到了响应内容，连接关闭是正常的完成过程
      // 清除可能的错误信息
      data.errorMessage = '';
    }
  };

  // 监听完成事件（如果后端发送了complete事件）
  eventSource.addEventListener('complete', () => {
    eventSource.close();
    data.loading = false;
    data.eventSource = null;
    // 清除可能的错误信息
    data.errorMessage = '';
  });

  // 设置超时处理（延长到90秒，因为DeepSeek API响应可能较慢）
  setTimeout(() => {
    if (data.loading && data.eventSource === eventSource) {
      eventSource.close();
      data.loading = false;
      data.eventSource = null;
      if (!aiResponse.trim()) {
        const timeoutMsg = '请求超时（90秒）。可能原因：1. DeepSeek API响应缓慢 2. 网络连接问题 3. API密钥无效或额度用尽。请稍后再试或检查API配置。';
        data.errorMessage = timeoutMsg;
        data.messages[aiMessageIndex].content = timeoutMsg;
        scrollToBottom();
      } else {
        // 已经收到了部分响应，只是连接超时
        data.errorMessage = '';
      }
    }
  }, 90000); // 90秒超时
}

// 清空对话
function clearChat() {
  if (data.loading) {
    ElMessage.warning('请等待AI回复完成');
    return;
  }
  data.messages = [];
  data.sessionId = generateSessionId();
  data.errorMessage = '';
  if (data.eventSource) {
    data.eventSource.close();
    data.eventSource = null;
  }
  ElMessage.success('对话已清空');
}

// 组件卸载时清理资源
onUnmounted(() => {
  if (data.eventSource) {
    data.eventSource.close();
  }
});

// 初始化滚动
onMounted(() => {
  scrollToBottom();
});
</script>

<style scoped>
.chat-box {
  height: 500px;
  overflow-y: auto;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
  background-color: #fafafa;
}

.welcome-message {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  text-align: center;
  color: #666;
}

.welcome-content {
  max-width: 400px;
  padding: 30px;
}

.message-item {
  display: flex;
  margin-bottom: 20px;
  animation: fadeIn 0.3s ease;
}

.user-message {
  flex-direction: row-reverse;
}

.user-message .message-content {
  align-items: flex-end;
  margin-right: 10px;
  margin-left: 0;
}

.ai-message .message-content {
  align-items: flex-start;
  margin-left: 10px;
  margin-right: 0;
}

.message-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  overflow: hidden;
  flex-shrink: 0;
}

.message-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.message-content {
  max-width: 70%;
  display: flex;
  flex-direction: column;
}

.message-role {
  font-size: 12px;
  color: #999;
  margin-bottom: 5px;
}

.message-text {
  padding: 12px 16px;
  border-radius: 8px;
  line-height: 1.5;
  word-break: break-word;
  animation: fadeIn 0.3s ease;
}

.user-message .message-text {
  background-color: #409eff;
  color: white;
}

.ai-message .message-text {
  background-color: white;
  color: #333;
  border: 1px solid #e4e7ed;
}

.typing-indicator {
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

.typing-indicator .dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background-color: #999;
  animation: typing 1.4s infinite ease-in-out both;
}

.typing-indicator .dot:nth-child(1) {
  animation-delay: -0.32s;
}

.typing-indicator .dot:nth-child(2) {
  animation-delay: -0.16s;
}

.input-area {
  margin-top: 20px;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes typing {
  0%, 80%, 100% {
    transform: scale(0.8);
    opacity: 0.5;
  }
  40% {
    transform: scale(1);
    opacity: 1;
  }
}
</style>