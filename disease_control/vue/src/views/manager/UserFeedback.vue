<template>
  <div>
    <div class="card" style="width: 80%; margin: 10px auto; padding: 20px">
      <div style="font-size: 20px; font-weight: bold">请提出你的反馈：</div>
      <div style="margin-top: 10px">
        <el-input type="textarea" :rows="5" maxlength="500" show-word-limit v-model="data.content" placeholder="请输入您的反馈信息"></el-input>
      </div>
      <div style="margin-top: 20px; text-align: right">
        <el-button type="primary" @click="submit">提 交</el-button>
      </div>
    </div>
    <div class="card" style="width: 80%; margin: 10px auto; padding: 20px">
      <div v-for="item in data.feedbackData" style="margin-bottom: 35px; display: flex">
        <img :src="item.userAvatar" alt="" style="width: 40px; height: 40px; border-radius: 50%">
        <div style="margin-left: 10px; font-weight: bold; font-size: 15px; width: 80px">{{ item.userName }}</div>
        <div style="flex: 1">
          <div style="text-align: justify; line-height: 25px">{{ item.content }}</div>
          <div style="display: flex; align-items: center; margin-top: 10px">
            <div style="color: #989696; margin-right: 20px">{{ item.time }}</div>
            <el-icon style="color: red"><Delete /></el-icon>
            <div style="margin-left: 5px; color: red; cursor: pointer" @click="del(item.id)">删除</div>
          </div>
          <div style="margin-top: 10px; margin-left: 40px; color: #d48957" v-if="item.applyContent">
            <div>{{ item.applyName }} 回复：{{ item.applyContent }}</div>
            <div style="margin-top: 10px">回复时间：{{ item.applyTime }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>

import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete, Edit} from "@element-plus/icons-vue";


const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  content: null,
  feedbackData: []
})

const load = () => {
  request.get('/feedback/selectAll', {
    params: {
      userId: data.user.id
    }
  }).then(res => {
    if (res.code === '200') {
      data.feedbackData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const submit = () => {
  if (!data.content) {
    ElMessage.warning('请输入反馈内容')
    return
  }
  let submitData = {
    content: data.content
  }
  request.post('/feedback/add', submitData).then(res => {
    if (res.code === '200') {
      ElMessage.success('反馈成功，等待管理员回复处理')
      data.content = null
      load()
    }
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/feedback/delete/' + id).then(res => {
      if (res.code === '200') {
        ElMessage.success("删除成功")
        load()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}
load()
</script>