<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-if="data.user.role === 'ADMIN'" v-model="data.userName" placeholder="请输入用户姓名" style="width: 200px; margin-right: 10px"></el-input>
      <el-date-picker v-model="data.start" type="date" value-format="YYYY-MM-DD" placeholder="请选择日期"></el-date-picker>
      <el-select v-model="data.status" placeholder="请选择审批状态" style="width: 200px; margin: 0 10px">
        <el-option label="待审批" value="待审批"></el-option>
        <el-option label="已通过" value="已通过"></el-option>
        <el-option label="已拒绝" value="已拒绝"></el-option>
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px" v-if="data.user.role === 'ADMIN'">
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" v-if="data.user.role === 'ADMIN'"/>
        <el-table-column prop="userName" label="用户名称" />
        <el-table-column prop="reason" label="申请理由" />
        <el-table-column prop="time" label="申请时间" />
        <el-table-column prop="start" label="外出时间" />
        <el-table-column prop="end" label="回归时间" />
        <el-table-column prop="status" label="审批状态">
          <template v-slot="scope">
            <el-tag v-if="scope.row.status === '已通过'" type="success">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '待审批'" type="warning">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '已拒绝'" type="danger">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="checkName" label="审批人" />
        <el-table-column prop="checkTime" label="审批时间" />
        <el-table-column prop="note" label="审批说明" />
        <el-table-column label="操作" width="100" fixed="right" v-if="data.user.role === 'USER'">
          <template v-slot="scope">
            <el-button :disabled="scope.row.status !== '待审批'" type="primary" circle :icon="Edit" @click="handleEdit(scope.row)"></el-button>
            <el-button :disabled="scope.row.status !== '待审批'" type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100" fixed="right" v-else>
          <template v-slot="scope">
            <el-button :disabled="scope.row.status !== '待审批'" type="primary" @click="checkInit(scope.row)">审批</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="外出申请" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form ref="form" :model="data.form" label-width="70px" style="padding: 20px">
        <el-form-item prop="start" label="外出时间">
          <el-date-picker style="width: 100%" v-model="data.form.start" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择日期时间"></el-date-picker>
        </el-form-item>
        <el-form-item prop="end" label="回归时间">
          <el-date-picker style="width: 100%" v-model="data.form.end" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择日期时间"></el-date-picker>
        </el-form-item>
        <el-form-item prop="reason" label="申请理由">
          <el-input type="textarea" :rows="5" :maxlength="500" show-word-limit v-model="data.form.reason" placeholder="请输入申请理由"></el-input>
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
  checkVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  start: null,
  status: null,
  userName: null,
  ids: []
})

const load = () => {
  request.get('/outward/selectPage', {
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
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}
const checkInit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.checkVisible = true
}
const update = () => {
  request.put('/outward/update', data.form).then(res => {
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

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/outward/delete/' + id).then(res => {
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
    request.delete("/outward/delete/batch", {data: data.ids}).then(res => {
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