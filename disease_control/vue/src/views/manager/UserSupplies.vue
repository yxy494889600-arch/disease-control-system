<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.name" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入物资名称查询"></el-input>
      <el-select v-model="data.typeName" style="width: 200px; margin-right: 10px" placeholder="请选择物资类型">
        <el-option
            v-for="item in data.typeData"
            :key="item.id"
            :label="item.name"
            :value="item.name">
        </el-option>
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card">
      <el-row :gutter="10">
       <el-col :span="4" v-for="item in data.tableData" style="margin-bottom: 10px">
         <div class="card">
           <img :src="item.img" alt="" style="width: 100%; height: 200px; border: 1px solid #cccccc; border-top-left-radius: 5px; border-top-right-radius: 5px">
           <div style="font-weight: bold; font-size: 16px; margin-top: 10px" class="overflowShow">{{ item.name }}</div>
           <div style="color: #666666; margin-top: 5px" class="line2">{{ item.content }}</div>
           <div style="font-size: 16px; color: red; margin-top: 10px">剩余 {{ item.num }} {{ item.unit }}</div>
           <div style="margin-top: 10px; text-align: center">
             <el-button :disabled="item.num === 0" plain type="primary" @click="applyInit(item.id)">立即申请</el-button>
           </div>
         </div>
       </el-col>
      </el-row>
    </div>
    <div class="card" v-if="data.total" style="margin-top: 10px">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="物资申请" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px" style="padding: 20px">
        <el-form-item prop="num" label="申请数量">
          <el-input-number v-model="data.form.num" :min="1" placeholder="物资数量"></el-input-number>
        </el-form-item>
        <el-form-item prop="reason" label="申请理由">
          <el-input type="textarea" :rows="4" :maxlength="200" show-word-limit v-model="data.form.reason" placeholder="请输入申请理由"></el-input>
        </el-form-item>
        <el-form-item prop="address" label="送达地址">
          <el-input v-model="data.form.address" placeholder="请输入送达地址"></el-input>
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
import {Delete, Edit} from "@element-plus/icons-vue";

const formRef = ref()
const data = reactive({
  typeData: [],
  tableData: [],
  pageNum: 1,
  pageSize: 12,
  total: 0,
  name: null,
  typeName: null,
  form: {},
  formVisible: false,
  rules: {
    num: [
      {required: true, message: '请输入申请数量', trigger: 'blur'},
    ],
    reason: [
      {required: true, message: '请输入申请理由', trigger: 'blur'},
    ],
    address: [
      {required: true, message: '请输入送达地址', trigger: 'blur'},
    ],
  }
})

const loadType = () => {
  request.get('/supplierType/selectAll').then(res => {
    if (res.code === '200') {
      data.typeData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const load = () => {
  request.get('/supplies/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name,
      typeName: data.typeName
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
const applyInit = (suppliesId) => {
  data.form = {}
  data.form.suppliesId= suppliesId
  data.formVisible = true
}
const save = () => {
  formRef.value.validate(valid => {
    if (valid) {
      request.post('/suppliesApply/add', data.form).then(res => {
        if (res.code === '200') {
          ElMessage.success('操作成功，等待管理员审批')
          data.formVisible = false
          load()
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
const reset = () => {
  data.name = null
  data.typeName = null
  load()
}
loadType()
load()
</script>
<style scoped>
.overflowShow {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis
}
.line2 {
  word-break: break-all;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2; /* 超出几行省略 */
  overflow: hidden;
}
</style>