<template>
  <div>
    <div class="card" style="padding: 30px">
      <div style="text-align: center; font-weight: bold; font-size: 18px">{{ data.promotionData.title }}</div>
      <div style="display: flex; align-items: center; justify-content: center; color: #666666; margin-top: 20px; font-size: 15px">
        <div>发布人：{{ data.promotionData.username }}</div>
        <div style="margin-left: 20px">发布时间：{{ data.promotionData.time }}</div>
        <el-icon size="large" style="margin-left: 20px; color: #666666"><View /></el-icon>
        <div style="margin-left: 5px">{{ data.promotionData.num }}</div>
      </div>
      <div v-html="data.promotionData.content" style="margin-top: 50px"></div>
    </div>
  </div>
</template>

<script setup>

import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete, Edit} from "@element-plus/icons-vue";
import router from "@/router/index.js";


const data = reactive({
  promotionId: router.currentRoute.value.query.id,
  promotionData: {}
})

const loadPromotion = () => {
  data.promotionId = router.currentRoute.value.query.id
  request.get('/healthPromotion/selectById/' + data.promotionId).then(res => {
    if (res.code === '200') {
      data.promotionData = res.data
      data.promotionData.num = data.promotionData.num + 1
      request.put('/healthPromotion/update', data.promotionData)
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadPromotion()
</script>
