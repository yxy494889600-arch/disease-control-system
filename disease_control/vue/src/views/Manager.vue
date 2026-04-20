<template>
  <div class="manager-container">
    <div class="manager-header">
      <div class="manager-header-left">
        <img src="@/assets/imgs/logo.png" alt="">
        <div class="title">疾病预防综合系统</div>
      </div>
      <div class="manager-header-center">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item :to="{ path: '/manager/home' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item>{{ router.currentRoute.value.meta.name }}</el-breadcrumb-item>
        </el-breadcrumb>
      </div>
      <div class="manager-header-right">
        <el-dropdown style="cursor: pointer">
          <div style="padding-right: 20px; display: flex; align-items: center">
            <img style="width: 40px; height: 40px; border-radius: 50%;" :src="data.user.avatar" alt="">
            <span style="margin-left: 5px; color: white">{{ data.user.name }}</span><el-icon color="#fff"><arrow-down /></el-icon>
          </div>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="router.push('/manager/person')">个人资料</el-dropdown-item>
              <el-dropdown-item @click="router.push('/manager/password')">修改密码</el-dropdown-item>
              <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>
    <!-- 下面部分开始 -->
    <div style="display: flex">
      <div class="manager-main-left">
        <el-menu :default-active="router.currentRoute.value.path"
                 :default-openeds="['1', '2', '3']"
                 router
        >
          <el-menu-item index="/manager/home" v-if="data.user.role === 'ADMIN'">
            <el-icon><HomeFilled /></el-icon>
            <span>系统首页</span>
          </el-menu-item>
          <el-menu-item index="/manager/userHome" v-if="data.user.role === 'USER'">
            <el-icon><Calendar /></el-icon>
            <span>每日打卡上报</span>
          </el-menu-item>
          <el-sub-menu index="1">
            <template #title>
              <el-icon><Goods /></el-icon>
              <span>{{ data.user.role === 'ADMIN' ? '物资信息管理' : '物资信息' }}</span>
            </template>
            <el-menu-item index="/manager/supplierType" v-if="data.user.role === 'ADMIN'">物资类型</el-menu-item>
            <el-menu-item index="/manager/supplies" v-if="data.user.role === 'ADMIN'">物资信息</el-menu-item>
            <el-menu-item index="/manager/userSupplies" v-if="data.user.role === 'USER'">物资信息</el-menu-item>
            <el-menu-item index="/manager/suppliesApply">{{ data.user.role === 'ADMIN' ? '物资申请审批' : '物资申请' }}</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="2">
            <template #title>
              <el-icon><Postcard /></el-icon>
              <span>{{ data.user.role === 'ADMIN' ? '疫苗信息管理' : '疫苗信息' }}</span>
            </template>
            <el-menu-item index="/manager/vaccineAddress" v-if="data.user.role === 'ADMIN'">疫苗接种点</el-menu-item>
            <el-menu-item index="/manager/vaccineType" v-if="data.user.role === 'ADMIN'">疫苗类型</el-menu-item>
            <el-menu-item index="/manager/vaccine" v-if="data.user.role === 'ADMIN'">疫苗信息</el-menu-item>
            <el-menu-item index="/manager/userVaccine" v-if="data.user.role === 'USER'">疫苗信息</el-menu-item>
            <el-menu-item index="/manager/vaccineApply">{{ data.user.role === 'ADMIN' ? '接种申请审批' : '接种申请' }}</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="3">
            <template #title>
              <el-icon><OfficeBuilding /></el-icon>
              <span>行政信息管理</span>
            </template>
            <el-menu-item index="/manager/community" v-if="data.user.role === 'ADMIN'">社区信息</el-menu-item>
            <el-menu-item index="/manager/healthPromotion" v-if="data.user.role === 'ADMIN'">健康宣传</el-menu-item>
            <el-menu-item index="/manager/feedback" v-if="data.user.role === 'ADMIN'">用户反馈</el-menu-item>
            <el-menu-item index="/manager/userHealthPromotion" v-if="data.user.role === 'USER'">健康宣传</el-menu-item>
            <el-menu-item index="/manager/userFeedback" v-if="data.user.role === 'USER'">用户反馈</el-menu-item>
            <el-menu-item index="/manager/healthStatus" v-if="data.user.role === 'ADMIN'">健康状态分类</el-menu-item>
            <el-menu-item index="/manager/healthClock">每日打卡记录</el-menu-item>
            <el-menu-item index="/manager/outward">外出申请记录</el-menu-item>
            <el-menu-item index="/manager/diseaseRisk">疾病风险上报</el-menu-item>
            <el-menu-item index="/manager/notice" v-if="data.user.role === 'ADMIN'">系统公告</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="4" v-if="data.user.role === 'ADMIN'">
            <template #title>
              <el-icon><Menu /></el-icon>
              <span>用户管理</span>
            </template>
            <el-menu-item index="/manager/admin">管理员信息</el-menu-item>
            <el-menu-item index="/manager/user">用户信息</el-menu-item>
          </el-sub-menu>
          <el-menu-item index="/manager/chat">
            <el-icon><ChatDotSquare /></el-icon>
            <span>AI助手</span>
          </el-menu-item>
        </el-menu>
      </div>
      <div class="manager-main-right">
        <RouterView @updateUser="updateUser" />
      </div>
    </div>
    <!-- 下面部分结束 -->


  </div>
</template>

<script setup>
import { reactive } from "vue";
import router from "@/router/index.js";
import {ElMessage} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}')
})

const logout = () => {
  localStorage.removeItem('xm-user')
  router.push('/login')
}

const updateUser = () => {
  data.user =  JSON.parse(localStorage.getItem('xm-user') || '{}')
}

if (!data.user.id) {
  logout()
  ElMessage.error('请登录！')
}
</script>

<style scoped>
@import "@/assets/css/manager.css";
</style>