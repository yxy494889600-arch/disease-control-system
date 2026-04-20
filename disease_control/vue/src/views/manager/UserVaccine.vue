<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.name" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入疫苗名称查询"></el-input>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card">
      <el-row :gutter="10">
       <el-col :span="6" v-for="item in data.tableData">
         <div style="height: 240px; margin-bottom: 10px; display: flex" class="card">
           <img :src="item.img" alt="" style="width: 90px; height: 100%; margin-right: 5px; object-fit: cover; border: 1px solid #cccccc; border-radius: 5px">
           <div style="flex: 1; margin-left: 5px; width: 0">
             <div style="font-size: 18px; font-weight: bold" class="overflowShow">{{ item.name }}</div>
             <div style="margin-top: 5px; color: #666666; font-size: 16px">{{ item.typeName }}</div>
             <div style="margin-top: 5px; color: red; font-size: 15px" class="overflowShow">编号：{{ item.code }}</div>
             <div style="margin-top: 5px; color: red; font-size: 15px" class="overflowShow">剂量：{{ item.dose }}</div>
             <div style="margin-top: 15px; color: #666666" class="line3">{{ item.purpose }}</div>
             <div style="margin-top: 15px; text-align: right">
               <el-button plain type="primary" @click="applyInit(item.id)">立即预约</el-button>
             </div>
           </div>
         </div>
       </el-col>
      </el-row>
    </div>
    <div class="card" v-if="data.total" style="margin-top: 10px">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="疫苗接种申请" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px" style="padding: 20px">
        <el-form-item prop="time" label="预约时间">
          <el-date-picker v-model="data.form.time" type="datetime" placeholder="请选择日期时间" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
        </el-form-item>
        <el-form-item prop="name" label="真实姓名">
          <el-input v-model="data.form.name" placeholder="请输入真实姓名"></el-input>
        </el-form-item>
        <el-form-item prop="code" label="身份证号">
          <el-input v-model="data.form.code" placeholder="请输入身份证号"></el-input>
        </el-form-item>
        <el-form-item prop="phone" label="手机号">
          <el-input v-model="data.form.phone" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item prop="reason" label="预约理由">
          <el-input type="textarea" :rows="5" :maxlength="200" show-word-limit v-model="data.form.reason" placeholder="请输入预约理由"></el-input>
        </el-form-item>
        <el-form-item prop="addressId" label="疫苗站点">
          <el-select v-model="data.form.addressId" placeholder="请选择站点">
            <el-option
                v-for="item in data.addressData"
                :key="item.id"
                :label="item.name"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>

import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
const formRef = ref()
const data = reactive({
  name: null,
  pageNum: 1,
  pageSize: 8,
  total: 0,
  tableData: [],
  form: {},
  formVisible: false,
  addressData: [],
  rules: {
    time: [
      {required: true, message: '请选择日期时间', trigger: 'blur'},
    ],
    name: [
      {required: true, message: '请选输入真实姓名', trigger: 'blur'},
    ],
    code: [
      {required: true, message: '请选输入身份证号', trigger: 'blur'},
    ],
    phone: [
      {required: true, message: '请选输入手机', trigger: 'blur'},
    ],
    reason: [
      {required: true, message: '请输入申请理由', trigger: 'blur'},
    ],
    addressId: [
      {required: true, message: '请选择疫苗站点', trigger: 'blur'},
    ],
  }
})

const loadAddress = () => {
  request.get('/vaccineAddress/selectAll').then(res => {
    if (res.code === '200') {
      data.addressData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const load = () => {
  request.get('/vaccine/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data.list
      data.total = res.data.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const reset = () => {
  data.name = null
  load()
}
const applyInit = (vaccineId) => {
  data.form = {}
  data.form.vaccineId = vaccineId
  data.formVisible = true
}
const save = () => {
  formRef.value.validate(valid => {
    if (valid) {
      request.post('/vaccineApply/add', data.form).then(res => {
        if (res.code === '200') {
          ElMessage.success('疫苗接种申请提交成功，等待管理员审核')
          data.formVisible = false
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
load()
loadAddress()
</script>
<style scoped>
.overflowShow {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis
}
.line3 {
  word-break: break-all;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 3; /* 超出几行省略 */
  overflow: hidden;
}
</style>