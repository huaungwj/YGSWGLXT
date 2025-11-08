<template>
  <div class="overtime-container">
    <el-card class="page-card" shadow="hover">
      <template #header>
        <div class="card-header">
          <div class="header-left">
            <el-icon class="header-icon"><Timer /></el-icon>
            <span class="header-title">加班申请</span>
          </div>
        </div>
      </template>
      
      <div class="form-section">
        <el-form 
          :model="overtimeForm" 
          label-width="120px" 
          label-position="left"
          :rules="rules"
          ref="formRef"
        >
          <el-form-item label="加班时长" prop="hours">
            <el-input-number 
              v-model="overtimeForm.hours" 
              :min="0.5" 
              :max="24"
              :step="0.5"
              size="large"
              style="width: 300px"
            />
            <span style="margin-left: 10px; color: #8c8c8c">小时</span>
          </el-form-item>
          <el-form-item label="加班日期" prop="date">
            <el-date-picker
              v-model="overtimeForm.date"
              type="date"
              placeholder="选择加班日期"
              size="large"
              style="width: 300px"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
            />
          </el-form-item>
          <el-form-item label="加班原因" prop="reason">
            <el-input
              v-model="overtimeForm.reason"
              type="textarea"
              :rows="4"
              placeholder="请输入加班原因"
              maxlength="200"
              show-word-limit
              style="width: 500px"
            />
          </el-form-item>
        </el-form>
      </div>
      
      <div class="action-section">
        <el-button 
          type="primary" 
          size="large" 
          @click="handleSubmit"
          :loading="submitting"
          class="submit-btn"
        >
          <el-icon><Check /></el-icon>
          <span>提交申请</span>
        </el-button>
      </div>
      
      <el-divider />
      
      <div class="table-section">
        <div class="section-title">我的加班记录</div>
        <el-table 
          :data="overtimeList" 
          style="width: 100%"
          :empty-text="'暂无加班记录'"
          stripe
        >
          <el-table-column label="加班日期" width="150" align="center">
            <template #default="scope">
              <span>{{ formatDateOnly(scope.row.overtimeDate || scope.row.checkInTime || scope.row.createTime) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="加班时长" width="120" align="center">
            <template #default="scope">
              <span>{{ scope.row.hours ? (typeof scope.row.hours === 'number' ? scope.row.hours : parseFloat(scope.row.hours)) + ' 小时' : '-' }}</span>
            </template>
          </el-table-column>
          <el-table-column label="加班原因" min-width="200" show-overflow-tooltip>
            <template #default="scope">
              <span>{{ scope.row.reason || '-' }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态" width="100" align="center">
            <template #default="scope">
              <el-tag v-if="scope.row.status === 'APPROVED'" type="success">已通过</el-tag>
              <el-tag v-else-if="scope.row.status === 'PENDING'" type="warning">待审核</el-tag>
              <el-tag v-else type="danger">已拒绝</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="申请时间" width="180" align="center">
            <template #default="scope">
              <span class="time-text">{{ formatDate(scope.row.createTime) }}</span>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import request from '../utils/request'
import { ElMessage } from 'element-plus'
import { Timer, Check } from '@element-plus/icons-vue'

export default {
  name: 'Overtime',
  components: {
    Timer,
    Check
  },
  setup() {
    const formRef = ref(null)
    const submitting = ref(false)
    const overtimeList = ref([])
    const overtimeForm = ref({
      hours: 1,
      date: new Date().toISOString().split('T')[0],
      reason: ''
    })
    
    const rules = {
      hours: [
        { required: true, message: '请输入加班时长', trigger: 'blur' },
        { type: 'number', min: 0.5, message: '加班时长至少0.5小时', trigger: 'blur' }
      ],
      date: [
        { required: true, message: '请选择加班日期', trigger: 'change' }
      ],
      reason: [
        { required: true, message: '请输入加班原因', trigger: 'blur' },
        { min: 5, message: '加班原因至少5个字符', trigger: 'blur' }
      ]
    }
    
    const formatDate = (dateStr) => {
      if (!dateStr) return ''
      return new Date(dateStr).toLocaleString('zh-CN')
    }
    
    const formatDateOnly = (dateStr) => {
      if (!dateStr) return '-'
      const date = new Date(dateStr)
      const year = date.getFullYear()
      const month = String(date.getMonth() + 1).padStart(2, '0')
      const day = String(date.getDate()).padStart(2, '0')
      return `${year}-${month}-${day}`
    }
    
    const loadOvertimeList = async () => {
      try {
        const res = await request.get('/attendance/overtime/my')
        overtimeList.value = res.data || []
      } catch (error) {
        // 如果接口不存在，尝试从考勤记录中筛选加班记录
        try {
          const res = await request.get('/attendance/my')
          overtimeList.value = (res.data || []).filter(item => item.type === 'OVERTIME')
        } catch (err) {
          console.error('加载加班记录失败', err)
        }
      }
    }
    
    const handleSubmit = async () => {
      if (!formRef.value) return
      
      await formRef.value.validate(async (valid) => {
        if (!valid) return
        
        submitting.value = true
        try {
          await request.post('/attendance/overtime', {
            hours: overtimeForm.value.hours,
            date: overtimeForm.value.date,
            reason: overtimeForm.value.reason
          })
          ElMessage.success('加班申请已提交')
          // 重置表单
          overtimeForm.value = {
            hours: 1,
            date: new Date().toISOString().split('T')[0],
            reason: ''
          }
          formRef.value.resetFields()
          loadOvertimeList()
        } catch (error) {
          ElMessage.error(error.message || '申请失败')
        } finally {
          submitting.value = false
        }
      })
    }
    
    onMounted(() => {
      loadOvertimeList()
    })
    
    return {
      formRef,
      submitting,
      overtimeList,
      overtimeForm,
      rules,
      formatDate,
      formatDateOnly,
      handleSubmit
    }
  }
}
</script>

<style scoped>
.overtime-container {
  width: 100%;
  height: 100%;
}

.page-card {
  border-radius: 12px;
  border: none;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 12px;
}

.header-icon {
  font-size: 24px;
  color: #e6a23c;
}

.header-title {
  font-size: 20px;
  font-weight: 600;
  color: #1a1a1a;
}

.form-section {
  margin-bottom: 32px;
}

.action-section {
  display: flex;
  justify-content: center;
  margin-bottom: 24px;
}

.submit-btn {
  min-width: 200px;
  height: 48px;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 500;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
}

.table-section {
  margin-top: 24px;
}

.section-title {
  font-size: 16px;
  font-weight: 600;
  color: #1a1a1a;
  margin-bottom: 16px;
}

.time-text {
  color: #666;
  font-size: 14px;
}

:deep(.el-table) {
  border-radius: 8px;
  overflow: hidden;
}

:deep(.el-table th) {
  background-color: #fafafa;
  color: #333;
  font-weight: 600;
}

:deep(.el-table td) {
  padding: 16px 0;
}
</style>

