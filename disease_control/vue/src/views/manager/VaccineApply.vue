<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.name" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入真实姓名查询"></el-input>
      <el-date-picker v-model="data.time" type="date" placeholder="请选择日期" value-format="YYYY-MM-DD" style="margin-right: 10px"></el-date-picker>
      <el-select v-model="data.status" placeholder="请选择审批状态" style="width: 200px; margin-right: 10px">
        <el-option label="待审批" value="待审批"></el-option>
        <el-option label="已通过" value="已通过"></el-option>
        <el-option label="已拒绝" value="已拒绝"></el-option>
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="userName" label="申请用户" />
        <el-table-column prop="vaccineName" label="疫苗名称" />
        <el-table-column prop="name" label="真实姓名" />
        <el-table-column prop="code" label="身份证号" show-overflow-tooltip/>
        <el-table-column prop="phone" label="手机号" show-overflow-tooltip/>
        <el-table-column prop="time" label="预约时间" show-overflow-tooltip/>
        <el-table-column prop="reason" label="申请理由" show-overflow-tooltip/>
        <el-table-column prop="addressName" label="预约接种点" width="100"/>
        <el-table-column prop="status" label="审批状态">
          <template v-slot="scope">
            <el-tag v-if="scope.row.status === '已通过'" type="success">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '待审批'" type="warning">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '已拒绝'" type="danger">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="applyName" label="审批人" />
        <el-table-column prop="note" label="审批说明" />
        <el-table-column prop="checkTime" label="审批时间" show-overflow-tooltip/>
        <el-table-column label="操作" width="180" fixed="right" v-if="data.user.role === 'USER'">
          <template v-slot="scope">
            <el-button type="primary" :disabled="scope.row.status !== '待审批'" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="danger" :disabled="scope.row.status !== '待审批'" @click="del(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100" fixed="right" v-else>
          <template v-slot="scope">
            <el-button type="primary" :disabled="scope.row.status !== '待审批'" @click="checkInit(scope.row)">审批</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="疫苗接种申请" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form ref="formRef" :model="data.form" label-width="80px" style="padding: 20px">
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
          <el-button type="primary" @click="update">确 定</el-button>
        </span>
      </template>
    </el-dialog>
    <el-dialog title="申请审批" v-model="data.checkVisible" width="40%" destroy-on-close>
      <el-form ref="form" :model="data.form" label-width="70px" style="padding: 20px">
        <el-form-item prop="status" label="审批状态">
          <el-select v-model="data.form.status" placeholder="请审批">
            <el-option label="待审批" value="待审批"></el-option>
            <el-option label="审批通过" value="已通过"></el-option>
            <el-option label="审批不通过" value="已拒绝"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="note" label="审批备注">
          <el-input type="textarea" :rows="4" v-model="data.form.note" placeholder="请输入审批备注"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.checkVisible = false">取 消</el-button>
          <el-button type="primary" @click="update">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>

import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete, Edit} from "@element-plus/icons-vue";


const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  name: null,
  time: null,
  status: null,
  ids: [],
  addressData: [],
  checkVisible: false,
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
  request.get('/vaccineApply/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name,
      time: data.time,
      status: data.status,
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}
const checkInit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.checkVisible = true
}
const update = () => {
  request.put('/vaccineApply/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      data.checkVisible = false
      load()
    }
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/vaccineApply/delete/' + id).then(res => {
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
const delBatch = () => {
  if (!data.ids.length) {
    ElMessage.warning("请选择数据")
    return
  }
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete("/vaccineApply/delete/batch", {data: data.ids}).then(res => {
      if (res.code === '200') {
        ElMessage.success('操作成功')
        load()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}
const handleSelectionChange = (rows) => {
  data.ids = rows.map(v => v.id)
}

const reset = () => {
  data.name = null
  data.time = null
  data.status = null
  load()
}

load()
loadAddress()
</script>