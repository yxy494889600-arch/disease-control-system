import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/manager/home' },
    {
      path: '/manager',
      component: () => import('@/views/Manager.vue'),
      children: [
        { path: 'home', meta: { name: '系统首页' }, component: () => import('@/views/manager/Home.vue'),  },
        { path: 'userHome', meta: { name: '系统首页' }, component: () => import('@/views/manager/UserHome.vue'),  },
        { path: 'admin', meta: { name: '管理员信息' }, component: () => import('@/views/manager/Admin.vue'), },
        { path: 'notice', meta: { name: '系统公告' }, component: () => import('@/views/manager/Notice.vue'), },
        { path: 'person', meta: { name: '个人资料' }, component: () => import('@/views/manager/Person.vue'), },
        { path: 'password', meta: { name: '修改密码' }, component: () => import('@/views/manager/Password.vue'), },
        { path: 'user', meta: { name: '用户信息' }, component: () => import('@/views/manager/User.vue'), },
        { path: 'community', meta: { name: '社区信息' }, component: () => import('@/views/manager/Community.vue'), },
        { path: 'supplierType', meta: { name: '物资类型' }, component: () => import('@/views/manager/SupplierType.vue'), },
        { path: 'vaccineType', meta: { name: '疫苗类型' }, component: () => import('@/views/manager/VaccineType.vue'), },
        { path: 'supplies', meta: { name: '物资信息' }, component: () => import('@/views/manager/Supplies.vue'), },
        { path: 'userSupplies', meta: { name: '物资信息' }, component: () => import('@/views/manager/UserSupplies.vue'), },
        { path: 'suppliesApply', meta: { name: '物资信息' }, component: () => import('@/views/manager/SuppliesApply.vue'), },
        { path: 'vaccineAddress', meta: { name: '疫苗接种点' }, component: () => import('@/views/manager/VaccineAddress.vue'), },
        { path: 'vaccine', meta: { name: '疫苗信息' }, component: () => import('@/views/manager/Vaccine.vue'), },
        { path: 'userVaccine', meta: { name: '疫苗信息' }, component: () => import('@/views/manager/UserVaccine.vue'), },
        { path: 'vaccineApply', meta: { name: '接种申请' }, component: () => import('@/views/manager/VaccineApply.vue'), },
        { path: 'healthStatus', meta: { name: '健康状态' }, component: () => import('@/views/manager/HealthStatus.vue'), },
        { path: 'healthClock', meta: { name: '健康状态' }, component: () => import('@/views/manager/HealthClock.vue'), },
        { path: 'outward', meta: { name: '外出申请记录' }, component: () => import('@/views/manager/Outward.vue'), },
        { path: 'diseaseRisk', meta: { name: '疾病风险上报' }, component: () => import('@/views/manager/DiseaseRisk.vue'), },
        { path: 'healthPromotion', meta: { name: '健康宣传' }, component: () => import('@/views/manager/HealthPromotion.vue'), },
        { path: 'userHealthPromotion', meta: { name: '健康宣传' }, component: () => import('@/views/manager/UserHealthPromotion.vue'), },
        { path: 'promotionDetail', meta: { name: '健康宣传详情' }, component: () => import('@/views/manager/PromotionDetail.vue'), },
        { path: 'userFeedback', meta: { name: '用户反馈' }, component: () => import('@/views/manager/UserFeedback.vue'), },
        { path: 'feedback', meta: { name: '用户反馈' }, component: () => import('@/views/manager/Feedback.vue'), },
        { path: 'chat', meta: { name: 'AI助手' }, component: () => import('@/views/manager/Chat.vue'), },
      ]
    },
    {
      path: '/front',
      component: () => import('@/views/Front.vue'),
      children: [
        { path: 'home', component: () => import('@/views/front/Home.vue'),  },
        { path: 'person', component: () => import('@/views/front/Person.vue'),  }
      ]
    },
    { path: '/login', component: () => import('@/views/Login.vue') },
    { path: '/register', component: () => import('@/views/Register.vue') },
    { path: '/404', component: () => import('@/views/404.vue') },
    { path: '/:pathMatch(.*)', redirect: '/404' }
  ]
})

export default router
