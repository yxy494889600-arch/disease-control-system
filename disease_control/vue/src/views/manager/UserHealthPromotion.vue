<template>
  <div>
    <div class="card" style="font-size: 20px">健康科普</div>
    <div class="card" style="margin-top: 10px; display: flex; cursor: pointer" v-for="item in data.healthData" @click="navTo('/manager/promotionDetail?id=' + item.id)">
      <img :src="item.img" alt="" style="width: 200px; height: 150px; border-radius: 5px; border: 1px solid #cccccc">
      <div style="flex: 1; margin-left: 5px; padding: 0 20px">
        <div style="font-size: 18px">{{ item.title }}</div>
        <div style="margin-top: 10px; color: #666666; text-align: justify; line-height: 20px" class="line4">{{ item.content }}</div>
        <div style="margin-top: 15px; display: flex; align-items: center">
          <img :src="item.avatar" alt="" style="width: 20px; height: 20px; border-radius: 50%">
          <div style="margin-left: 5px">{{ item.username }}</div>
          <el-icon size="large" style="margin-left: 20px; color: #666666"><View /></el-icon>
          <div style="margin-left: 5px; color: #666666">{{ item.num }}</div>
        </div>
      </div>
    </div>
    <div class="card" v-if="data.total" style="margin-top: 10px">
      <el-pagination @current-change="loadHealthPromotion" background layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>
  </div>
</template>

<script setup>

import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete, Edit} from "@element-plus/icons-vue";


const data = reactive({
  pageNum: 1,
  pageSize: 4,
  total: 0,
  healthData: [],
})

const loadHealthPromotion = () => {
  request.get('/healthPromotion/selectUserPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize
    }
  }).then(res => {
    if (res.code === '200') {
      data.healthData = res.data.list
      data.total = res.data.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const navTo = (url) => {
  location.href = url
}
loadHealthPromotion()
</script>
<style scoped>
.line4 {
  word-break: break-all;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 4; /* 超出几行省略 */
  overflow: hidden;
}
</style>