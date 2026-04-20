<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-if="data.user.role === 'ADMIN'" v-model="data.userName" placeholder="请输入用户姓名" style="width: 200px; margin-right: 10px"></el-input>
      <el-select v-model="data.status" placeholder="请选择审批状态" style="width: 200px; margin: 0 10px">
        <el-option label="待处理" value="待处理"></el-option>
        <el-option label="已处理" value="已处理"></el-option>
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" v-if="data.user.role === 'USER'" plain @click="handleAdd">反馈</el-button>
      <el-button type="danger" v-if="data.user.role === 'ADMIN'" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" v-if="data.user.role === 'ADMIN'"/>
        <el-table-column prop="userName" label="用户名称" />
        <el-table-column prop="content" label="上报内容" />
        <el-table-column prop="address" label="风险地址" />
        <el-table-column prop="time" label="上报时间" />
        <el-table-column prop="status" label="审批状态">
          <template v-slot="scope">
            <el-tag v-if="scope.row.status === '已处理'" type="success">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '待处理'" type="warning">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="checkName" label="审批人" />
        <el-table-column prop="checkTime" label="审批时间" />
        <el-table-column prop="note" label="审批说明" />
        <el-table-column label="操作" width="100" fixed="right" v-if="data.user.role === 'USER'">
          <template v-slot="scope">
            <el-button :disabled="scope.row.status !== '待处理'" type="primary" circle :icon="Edit" @click="handleEdit(scope.row)"></el-button>
            <el-button :disabled="scope.row.status !== '待处理'" type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100" fixed="right" v-else>
          <template v-slot="scope">
            <el-button :disabled="scope.row.status !== '待处理'" type="primary" @click="checkInit(scope.row)">解决反馈</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="疾病风险上报" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px" style="padding: 20px">
        <el-form-item prop="content" label="报备内容">
          <el-input type="textarea" :rows="5" :maxlength="500" show-word-limit v-model="data.form.content" placeholder="请输入报备内容"></el-input>
        </el-form-item>
        <el-form-item prop="address" label="报备地址">
          <el-input type="textarea" :rows="5" :maxlength="200" show-word-limit v-model="data.form.address" placeholder="请输入报备地址"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 定</el-button>
        </span>
      </template>
    </el-dialog>

    <el-dialog title="反馈处理" v-model="data.checkVisible" width="40%" destroy-on-close>
      <el-form ref="form" :model="data.form" label-width="70px" style="padding: 20px">
        <el-form-item prop="status" label="处理状态">
          <el-select v-model="data.form.status" placeholder="请选择">
            <el-option label="待处理" value="待处理"></el-option>
            <el-option label="已处理" value="已处理"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="note" label="处理备注">
          <el-input type="textarea" :rows="4" v-model="data.form.note" placeholder="请输入处理备注"></el-input>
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

import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete, Edit} from "@element-plus/icons-vue";

const formRef = ref()

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  formVisible: false,
  checkVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  start: null,
  status: null,
  userName: null,
  ids: [],
  rules: {
    content: [
      {required: true, message: '请输入报备内容', trigger: 'blur'},
    ],
    address: [
      {required: true, message: '请输入报备地址', trigger: 'blur'},
    ],
  }
})

const load = () => {
  request.get('/diseaseRisk/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      start: data.start,
      status: data.status,
      userName: data.userName,
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    }
  })
}
const handleAdd = () => {
  data.form = {}
  data.formVisible = true
}
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}
const checkInit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.checkVisible = true
}
const add = () => {
  request.post('/diseaseRisk/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('上报成功，等待处理')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const update = () => {
  request.put('/diseaseRisk/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      data.checkVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const save = () => {
  formRef.value.validate(valid => {
    if (valid) {
      data.form.id ? update() : add()
    }
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/diseaseRisk/delete/' + id).then(res => {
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
    request.delete("/diseaseRisk/delete/batch", {data: data.ids}).then(res => {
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
  data.start = null
  data.status = null
  data.userName = null
  load()
}

load()
</script>