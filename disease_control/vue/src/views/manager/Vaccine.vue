<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.name" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入疫苗名称查询"></el-input>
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
        <el-table-column prop="img" label="疫苗图片">
          <template v-slot="scope">
            <el-image style="width: 70px; height: 70px; border-radius: 5px; display: block" v-if="scope.row.img"
                      :src="scope.row.img" :preview-src-list="[scope.row.img]" preview-teleported></el-image>
          </template>
        </el-table-column>
        <el-table-column prop="name" label="疫苗名称" />
        <el-table-column prop="typeName" label="疫苗类型" />
        <el-table-column prop="code" label="疫苗批号" />
        <el-table-column prop="produce" label="生产厂家" />
        <el-table-column prop="purpose" label="疫苗作用" show-overflow-tooltip/>
        <el-table-column prop="dose" label="疫苗剂量" />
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
        <el-form-item prop="img" label="疫苗图片">
          <el-upload
              :action="baseUrl + '/files/upload'"
              :on-success="handleFileUpload"
              list-type="picture"
          >
            <el-button type="primary">点击上传</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item prop="name" label="疫苗名称">
          <el-input v-model="data.form.name" placeholder="请输入疫苗名称"></el-input>
        </el-form-item>
        <el-form-item prop="code" label="疫苗批号">
          <el-input v-model="data.form.code" placeholder="请输入疫苗批号"></el-input>
        </el-form-item>
        <el-form-item prop="produce" label="生产厂家">
          <el-input v-model="data.form.produce" placeholder="请输入生产厂家"></el-input>
        </el-form-item>
        <el-form-item prop="typeId" label="疫苗类型">
          <el-select v-model="data.form.typeId" placeholder="请选择疫苗类型">
            <el-option
                v-for="item in data.typeData"
                :key="item.id"
                :label="item.name"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="dose" label="疫苗剂量">
          <el-select v-model="data.form.dose" placeholder="请选择剂量">
            <el-option label="单剂" value="单剂"></el-option>
            <el-option label="多剂" value="多剂"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="purpose" label="疫苗作用">
          <el-input type="textarea" :rows="5" maxlength="500" show-word-limit v-model="data.form.purpose" placeholder="请输入疫苗作用"></el-input>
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
  ids: [],
  typeData: [],
  rules: {
    name: [
      {required: true, message: '请输入疫苗名称', trigger: 'blur'},
    ],
    typeId: [
      {required: true, message: '请选择疫苗类型', trigger: 'blur'},
    ],
    code: [
      {required: true, message: '请输入疫苗批号', trigger: 'blur'},
    ],
    img: [
      {required: true, message: '请上传疫苗图片', trigger: 'blur'},
    ],
    purpose: [
      {required: true, message: '请输入疫苗作用', trigger: 'blur'},
    ],
    produce: [
      {required: true, message: '请输入疫苗厂家', trigger: 'blur'},
    ],
    dose: [
      {required: true, message: '请选择疫苗剂量', trigger: 'blur'},
    ],
  }
})

const loadType = () => {
  request.get('/vaccineType/selectAll').then(res => {
    if (res.code === '200') {
      data.typeData = res.data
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
      name: data.name,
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
  request.post('/vaccine/add', data.form).then(res => {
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
  request.put('/vaccine/update', data.form).then(res => {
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
    request.delete('/vaccine/delete/' + id).then(res => {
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
    request.delete("/vaccine/delete/batch", {data: data.ids}).then(res => {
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
  load()
}
const handleFileUpload = (res) => {
  data.form.img = res.data
}

load()
loadType()
</script>