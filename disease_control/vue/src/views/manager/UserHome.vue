<template>
  <div>
    <div class="card" style="display: flex; align-items: center; margin-bottom: 10px">
      <div style="width: 150px; font-size: 24px; font-weight: bold">每日打卡</div>
      <div style="flex: 1; margin-left: 100px">
        <el-popover
            placement="top-start"
            title="公告信息"
            :width="500"
            trigger="hover"
            :content="data.top"
        >
          <template #reference>
            <div class="overflowShow" style="width: 600px; text-align: left; font-size: 18px; color: #666666; line-height: 40px">公告信息：{{ data.top }}</div>
          </template>
        </el-popover>
      </div>
      <el-button style="width: 70px; height: 70px; border-radius: 50%" type="success" @click="clockInit">每日打卡</el-button>
      <el-button style="width: 80px; height: 40px" type="primary" @click="outwardInit">外出申请</el-button>
      <el-button style="width: 100px; height: 40px" type="danger" @click="diseaseRiskInit">疾病风险上报</el-button>
    </div>
    <el-calendar>
      <template #date-cell="{ data }">
        <p :class="data.isSelected ? 'is-selected' : ''">
          {{ data.day.split('-').slice(1).join('-') }}
        </p>
        <span v-if="data1.clockData.filter(v => v.day === data.day).length">
          已打卡✔️
        </span>
      </template>
    </el-calendar>

    <el-dialog title="健康打卡" v-model="data.clockVisible" width="40%" destroy-on-close>
      <el-form ref="clockFormRef" :rules="data.clockRules" :model="data.clockForm" label-width="80px" style="padding: 20px">
        <el-form-item prop="temperature" label="今日体温">
          <el-input-number v-model="data.clockForm.temperature" :min="36.0" :max="45.0" :step="0.1" />
        </el-form-item>
        <el-form-item prop="statusId" label="健康状况">
          <el-select v-model="data.clockForm.statusId" placeholder="请选择健康状况">
            <el-option
                v-for="item in data.statusData"
                :key="item.id"
                :label="item.name"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="note" label="外出情况">
          <el-input type="textarea" :rows="5" v-model="data.clockForm.note" placeholder="请输入外出情况"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.clockVisible = false">取 消</el-button>
          <el-button type="primary" @click="saveClock">确 定</el-button>
        </span>
      </template>
    </el-dialog>
    <el-dialog title="外出申请" v-model="data.outwardVisible" width="40%" destroy-on-close>
      <el-form ref="outwardFormRef" :rules="data.outwardRules" :model="data.outwardForm" label-width="80px" style="padding: 20px">
        <el-form-item prop="start" label="外出时间">
          <el-date-picker style="width: 100%" v-model="data.outwardForm.start" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择日期时间"></el-date-picker>
        </el-form-item>
        <el-form-item prop="end" label="回归时间">
          <el-date-picker style="width: 100%" v-model="data.outwardForm.end" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="请选择日期时间"></el-date-picker>
        </el-form-item>
        <el-form-item prop="reason" label="申请理由">
          <el-input type="textarea" :rows="5" :maxlength="500" show-word-limit v-model="data.outwardForm.reason" placeholder="请输入申请理由"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.outwardVisible = false">取 消</el-button>
          <el-button type="primary" @click="saveOutward">确 定</el-button>
        </span>
      </template>
    </el-dialog>
    <el-dialog title="疾病风险上报" v-model="data.diseaseVisible" width="40%" destroy-on-close>
      <el-form ref="diseaseFormRef" :rules="data.diseaseRules" :model="data.diseaseForm" label-width="80px" style="padding: 20px">
        <el-form-item prop="content" label="报备内容">
          <el-input type="textarea" :rows="5" :maxlength="500" show-word-limit v-model="data.diseaseForm.content" placeholder="请输入报备内容"></el-input>
        </el-form-item>
        <el-form-item prop="address" label="报备地址">
          <el-input type="textarea" :rows="5" :maxlength="200" show-word-limit v-model="data.diseaseForm.address" placeholder="请输入报备地址"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.diseaseVisible = false">取 消</el-button>
          <el-button type="primary" @click="saveDisease">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>

import {reactive, ref} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
const clockFormRef = ref()
const outwardFormRef = ref()
const diseaseFormRef = ref()

const data1 = reactive({
  clockData: [],
})
const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  noticeData: [],
  top: null,
  clockVisible: false,
  clockForm: {},
  statusData: [],
  clockRules: {
    temperature: [
      {required: true, message: '请输入今日体温', trigger: 'blur'},
    ],
    statusId: [
      {required: true, message: '请选择健康状态', trigger: 'blur'},
    ],
    note: [
      {required: true, message: '请输入外出情况', trigger: 'blur'},
    ],
  },

  outwardForm: {},
  outwardVisible: false,
  outwardRules: {
    start: [
      {required: true, message: '请选择外出时间', trigger: 'blur'},
    ],
    end: [
      {required: true, message: '请选择回归时间', trigger: 'blur'},
    ],
    reason: [
      {required: true, message: '请填写外出理由', trigger: 'blur'},
    ],
  },

  diseaseForm: {},
  diseaseVisible: false,
  diseaseRules: {
    content: [
      {required: true, message: '请输入报备内容', trigger: 'blur'},
    ],
    address: [
      {required: true, message: '请输入报备地址', trigger: 'blur'},
    ],
  }
})

const loadStatus = () => {
  request.get('/healthStatus/selectAll').then(res => {
    if (res.code === '200') {
      data.statusData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const loadNotice = () => {
  request.get('/notice/selectAll').then(res => {
    if (res.code === '200') {
      data.noticeData = res.data
      data.top = data.noticeData[0].content
      let i = 0
      setInterval(() => {
        data.top = data.noticeData[i].content
        i++
        if (i === data.noticeData.length) {
          i = 0
        }
      }, 2500)
    } else {
      ElMessage.error(res.msg)
    }
  })
}
const clockInit = () => {
  data.clockForm = {}
  data.clockVisible = true
}
const outwardInit = () => {
  data.outwardForm = {}
  data.outwardVisible = true
}
const diseaseRiskInit = () => {
  data.diseaseForm = {}
  data.diseaseVisible = true
}
const saveClock = () => {
  clockFormRef.value.validate(valid => {
    if (valid) {
      request.post('/healthClock/add', data.clockForm).then(res => {
        if (res.code === '200') {
          ElMessage.success('打卡成功')
          loadClock()
          data.clockVisible = false
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
const saveOutward = () => {
  outwardFormRef.value.validate(valid => {
    if (valid) {
      request.post('/outward/add', data.outwardForm).then(res => {
        if (res.code === '200') {
          ElMessage.success('申请成功，等待审批')
          data.outwardVisible = false
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
const saveDisease = () => {
  diseaseFormRef.value.validate(valid => {
    if (valid) {
      request.post('/diseaseRisk/add', data.diseaseForm).then(res => {
        if (res.code === '200') {
          ElMessage.success('上报成功，等待处理')
          data.diseaseVisible = false
        } else {
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
const loadClock = () => {
  request.get('/healthClock/selectAll', {
    params: {
      userId: data.user.id
    }
  }).then(res => {
    if (res.code === '200') {
      data1.clockData = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadNotice()
loadStatus()
loadClock()
</script>
<style scoped>
.overflowShow {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis
}
</style>