<template>
  <div class="app-container dashboard">
    <!-- 页面标题 -->
    <div class="page-header">
      <h1 class="page-title">控制台首页</h1>
      <p class="page-subtitle">欢迎回来，查看您的电商运营数据概览</p>
    </div>

    <!-- 数据概览卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="24" :sm="12" :md="6">
        <div class="stat-card">
          <div class="stat-header">
            <span class="stat-label">总销售额</span>
            <el-icon class="stat-icon"><ShoppingCart /></el-icon>
          </div>
          <div class="stat-value">¥0</div>
          <div class="stat-trend up">
            <span>较上月 +12.5%</span>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <div class="stat-card">
          <div class="stat-header">
            <span class="stat-label">佣金收入</span>
            <el-icon class="stat-icon"><Money /></el-icon>
          </div>
          <div class="stat-value">¥0</div>
          <div class="stat-trend up">
            <span>较上月 +8.3%</span>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <div class="stat-card">
          <div class="stat-header">
            <span class="stat-label">平均ROI</span>
            <el-icon class="stat-icon"><TrendCharts /></el-icon>
          </div>
          <div class="stat-value">0%</div>
          <div class="stat-compare">
            <span>行业平均 120%</span>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <div class="stat-card">
          <div class="stat-header">
            <span class="stat-label">活跃达人</span>
            <el-icon class="stat-icon"><Shop /></el-icon>
          </div>
          <div class="stat-value">0</div>
        </div>
      </el-col>
    </el-row>

    <!-- 快捷操作 -->
    <el-card class="section-card quick-actions">
      <template #header>
        <div class="section-header">
          <span class="section-title">快捷操作</span>
        </div>
      </template>
      <div class="actions-grid">
        <div class="action-item" @click="handleAction('product')">
          <div class="action-icon">
            <el-icon><Box /></el-icon>
          </div>
          <span class="action-name">选品管理</span>
        </div>
        <div class="action-item" @click="handleAction('material')">
          <div class="action-icon">
            <el-icon><Film /></el-icon>
          </div>
          <span class="action-name">视频素材</span>
        </div>
        <div class="action-item primary" @click="handleAction('generate')">
          <div class="action-icon">
            <el-icon><VideoPlay /></el-icon>
          </div>
          <span class="action-name">生成视频</span>
        </div>
        <div class="action-item" @click="handleAction('talent')">
          <div class="action-icon">
            <el-icon><User /></el-icon>
          </div>
          <span class="action-name">达人管理</span>
        </div>
        <div class="action-item" @click="handleAction('analysis')">
          <div class="action-icon">
            <el-icon><TrendCharts /></el-icon>
          </div>
          <span class="action-name">数据分析</span>
        </div>
      </div>
    </el-card>

    <!-- 最近动态 -->
    <el-card class="section-card recent-activity">
      <template #header>
        <div class="section-header">
          <span class="section-title">最近动态</span>
        </div>
      </template>
      <div class="activity-list">
        <div class="activity-item" v-for="(item, index) in activities" :key="index">
          <el-icon class="activity-icon"><Document /></el-icon>
          <div class="activity-content">
            <div class="activity-title">{{ item.title }}</div>
            <div class="activity-meta">
              <el-tag size="small" :type="item.status === 'completed' ? 'success' : 'warning'">
                {{ item.tag }}
              </el-tag>
              <span class="activity-time">{{ item.time }}</span>
            </div>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup name="Index">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  ShoppingCart,
  Money,
  TrendCharts,
  Shop,
  Box,
  Film,
  VideoPlay,
  VideoCamera,
  User,
  Document
} from '@element-plus/icons-vue'
import { list as listOperlog } from '@/api/monitor/operlog'

const router = useRouter()

// 最近动态数据（操作日志）
const activities = ref([])

// 获取最近操作日志
const getRecentLogs = () => {
  listOperlog({ pageNum: 1, pageSize: 10 }).then(response => {
    activities.value = (response.data || []).map(item => ({
      title: item.operMsg || item.title || '系统操作',
      tag: getTagText(item.businessType),
      status: item.status === '0' ? 'success' : 'danger',
      time: item.operTime
    }))
  })
}

// 业务类型转换
const getTagText = (type) => {
  const typeMap = {
    '1': '新增',
    '2': '修改',
    '3': '删除',
    '4': '授权',
    '5': '导出',
    '6': '导入',
    '7': '强退',
    '8': '生成代码',
    '9': '清空数据'
  }
  return typeMap[type] || '操作'
}

onMounted(() => {
  getRecentLogs()
})

// 快捷操作处理
const handleAction = (type) => {
  const actionMap = {
    product: '/shop/product',
    material: '/video/material',
    generate: '/video/generated',
    talent: '/talent',
    analysis: '/data/analysis'
  }
  
  const path = actionMap[type]
  if (path) {
    router.push(path)
  } else {
    ElMessage.info('功能开发中...')
  }
}
</script>

<style scoped lang="scss">
.dashboard {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: calc(100vh - 84px);
}

.page-header {
  margin-bottom: 24px;

  .page-title {
    font-size: 24px;
    font-weight: 600;
    color: #303133;
    margin: 0 0 8px 0;
  }

  .page-subtitle {
    font-size: 14px;
    color: #909399;
    margin: 0;
  }
}

.stats-row {
  margin-bottom: 24px;
}

.stat-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;

  .stat-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 12px;

    .stat-label {
      font-size: 14px;
      color: #606266;
    }

    .stat-icon {
      font-size: 20px;
      color: #909399;
    }
  }

  .stat-value {
    font-size: 28px;
    font-weight: 600;
    color: #303133;
    margin-bottom: 8px;
  }

  .stat-trend {
    font-size: 12px;
    display: flex;
    align-items: center;
    gap: 4px;

    &.up {
      color: #67c23a;
    }

    &.down {
      color: #f56c6c;
    }
  }

  .stat-compare {
    font-size: 12px;
    color: #909399;
  }
}

.section-card {
  margin-bottom: 24px;
  border-radius: 8px;

  .section-header {
    .section-title {
      font-size: 16px;
      font-weight: 600;
      color: #303133;
    }
  }
}

.quick-actions {
  :deep(.el-card__header) {
    border-bottom: none;
    padding-bottom: 0;
  }

  .actions-grid {
    display: flex;
    flex-wrap: wrap;
    gap: 16px;
    padding: 10px 0;
  }

  .action-item {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    width: 100px;
    height: 90px;
    border: 1px solid #e4e7ed;
    border-radius: 8px;
    cursor: pointer;
    transition: all 0.3s;

    &:hover {
      border-color: #409eff;
      box-shadow: 0 2px 12px 0 rgba(64, 158, 255, 0.2);
    }

    &.primary {
      background-color: #409eff;
      border-color: #409eff;

      .action-icon {
        color: #fff;
      }

      .action-name {
        color: #fff;
      }

      &:hover {
        background-color: #66b1ff;
      }
    }

    .action-icon {
      font-size: 24px;
      color: #606266;
      margin-bottom: 8px;
    }

    .action-name {
      font-size: 14px;
      color: #606266;
    }
  }
}

.recent-activity {
  :deep(.el-card__header) {
    border-bottom: 1px solid #ebeef5;
  }

  .activity-list {
    .activity-item {
      display: flex;
      align-items: flex-start;
      padding: 16px 0;
      border-bottom: 1px solid #ebeef5;

      &:last-child {
        border-bottom: none;
      }

      .activity-icon {
        font-size: 18px;
        color: #909399;
        margin-right: 12px;
        margin-top: 2px;
      }

      .activity-content {
        flex: 1;

        .activity-title {
          font-size: 14px;
          color: #303133;
          margin-bottom: 8px;
        }

        .activity-meta {
          display: flex;
          align-items: center;
          gap: 12px;

          .activity-time {
            font-size: 12px;
            color: #909399;
          }
        }
      }
    }
  }
}

// 响应式适配
@media (max-width: 768px) {
  .quick-actions {
    .actions-grid {
      justify-content: center;
    }
  }
}
</style>
