<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-if="data.user.role === 'ADMIN'" v-model="data.userNamee" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入用户姓名查询"></el-input>
      <el-select v-model="data.status" placeholder="请选择审批状态" style="width: 200px; margin-right: 10px">
        <el-option label="待审批" value="待审批"></el-option>
        <el-option label="审批通过" value="已通过"></el-option>
        <el-option label="审批不通过" value="已拒绝"></el-option>
      </el-select>
      <el-date-picker v-model="data.applyTime" type="date" placeholder="请选择日期" value-format="YYYY-MM-DD" style="margin-right: 10px"></el-date-picker>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
<!--    <div class="card" style="margin-bottom: 5px">-->
<!--      <el-button type="primary" plain @click="handleAdd">新增</el-button>-->
<!--      <el-button type="danger" plain @click="delBatch">批量删除</el-button>-->
<!--    </div>-->

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
<!--        <el-table-column type="selection" width="55" />-->
        <el-table-column prop="userNamee" label="申请用户" />
        <el-table-column prop="suppliesName" label="物资名称" />
        <el-table-column prop="num" label="申请数量" />
        <el-table-column prop="reason" label="申请理由" />
        <el-table-column prop="address" label="送达地址" />
        <el-table-column prop="applyTime" label="申请时间" />
        <el-table-column prop="status" label="审批状态">
          <template v-slot="scope">
            <el-tag v-if="scope.row.status === '待审批'" type="warning">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '已通过'" type="success">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '已拒绝'" type="danger">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '已派送'" type="info">{{ scope.row.status }}</el-tag>
            <el-tag v-if="scope.row.status === '已签收'" type="primary">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="username" label="审批人" />
        <el-table-column prop="checkTime" label="审批时间" />
        <el-table-column prop="note" label="审批备注" />
        <el-table-column label="操作" width="230" fixed="right">
          <template v-slot="scope" v-if="data.user.role === 'USER'">
            <el-button :disabled="scope.row.status !== '已派送'" type="success" @click="changeStatus(scope.row, '已签收')">签收</el-button>
            <el-button :disabled="scope.row.status !== '待审批' && scope.row.status !== '已拒绝'" type="danger" @click="del(scope.row.id)">删除</el-button>
          </template>
          <template v-slot="scope" v-else>
            <el-button :disabled="scope.row.status !== '已通过'" type="success" @click="changeStatus(scope.row, '已派送')">派送</el-button>
            <el-button :disabled="scope.row.status !== '待审批'" type="primary" @click="handleEdit(scope.row)">审批</el-button>
            <el-button :disabled="scope.row.status !== '待审批' && scope.row.status !== '已拒绝'" type="danger" @click="del(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="申请审批" v-model="data.formVisible" width="40%" destroy-on-close>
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
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 定</el-button>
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
  userNamee: null,
  status: null,
  applyTime: null,
  ids: []
})

const load = () => {
  request.get('/suppliesApply/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      userNamee: data.userNamee,
      status: data.status,
      applyTime: data.applyTime,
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
const add = () => {
  request.post('/suppliesApply/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const update = () => {
  request.put('/suppliesApply/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()
    }
  })
}

const save = () => {
  data.form.id ? update() : add()
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/suppliesApply/delete/' + id).then(res => {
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
    request.delete("/suppliesApply/delete/batch", {data: data.ids}).then(res => {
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
  data.userNamee = null
  data.status = null
  data.applyTime = null
  load()
}

const changeStatus = (row, status) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.form.status = status
  update()
}

load()
</script>