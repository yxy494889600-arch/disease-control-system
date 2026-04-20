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
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd">新增</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="img" label="实物图片">
          <template v-slot="scope">
            <el-image style="width: 70px; height: 70px; border-radius: 5px; display: block" v-if="scope.row.img"
                      :src="scope.row.img" :preview-src-list="[scope.row.img]" preview-teleported></el-image>
          </template>
        </el-table-column>
        <el-table-column prop="name" label="物资名称" />
        <el-table-column prop="typeName" label="物资类型" />
        <el-table-column prop="num" label="物资数量" />
        <el-table-column prop="content" label="物资简介" show-overflow-tooltip/>
        <el-table-column prop="unit" label="计量单位" />
        <el-table-column prop="note" label="备注" />
        <el-table-column label="操作" width="100" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" circle :icon="Edit" @click="handleEdit(scope.row)"></el-button>
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="物资信息" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form ref="formRef" :rules="data.rules" :model="data.form" label-width="80px" style="padding: 20px">
        <el-form-item prop="name" label="物资名称">
          <el-input v-model="data.form.name" placeholder="请输入物资名称"></el-input>
        </el-form-item>
        <el-form-item prop="typeId" label="物资类型">
          <el-select v-model="data.form.typeId" placeholder="请选择物资类型">
            <el-option
                v-for="item in data.typeData"
                :key="item.id"
                :label="item.name"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="num" label="物资数量">
          <el-input-number v-model="data.form.num" :min="1" placeholder="物资数量"></el-input-number>
        </el-form-item>
        <el-form-item prop="img" label="实物图片">
          <el-upload
              :action="baseUrl + '/files/upload'"
              :on-success="handleFileUpload"
              list-type="picture"
          >
            <el-button type="primary">点击上传</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item prop="content" label="物资简介">
          <el-input type="textarea" :rows="4" v-model="data.form.content" placeholder="请输入物资简介"></el-input>
        </el-form-item>
        <el-form-item prop="unit" label="计量单位">
          <el-input v-model="data.form.unit" placeholder="请输入计量单位"></el-input>
        </el-form-item>
        <el-form-item prop="note" label="备注">
          <el-input v-model="data.form.note" placeholder="请输入备注"></el-input>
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
const baseUrl = import.meta.env.VITE_BASE_URL

const formRef = ref()
const data = reactive({
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 5,
  total: 0,
  name: null,
  typeName: null,
  ids: [],
  typeData: [],
  rules: {
    name: [
      {required: true, message: '请输入物资名称', trigger: 'blur'},
    ],
    typeId: [
      {required: true, message: '请选择物资类型', trigger: 'blur'},
    ],
    num: [
      {required: true, message: '请输入物资数量', trigger: 'blur'},
    ],
    img: [
      {required: true, message: '请上传实物图片', trigger: 'blur'},
    ],
    content: [
      {required: true, message: '请输入物资简介', trigger: 'blur'},
    ],
    unit: [
      {required: true, message: '请输入计量单位', trigger: 'blur'},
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
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    } else {
      ElMessage.error(res.msg)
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
  request.post('/supplies/add', data.form).then(res => {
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
  request.put('/supplies/update', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()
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
    request.delete('/supplies/delete/' + id).then(res => {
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
    request.delete("/supplies/delete/batch", {data: data.ids}).then(res => {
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
  data.typeName = null
  load()
}
const handleFileUpload = (res) => {
  data.form.img = res.data
}

load()
loadType()
</script>