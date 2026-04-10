<template>
  <div class="app-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-left">
        <h1 class="page-title">生成视频</h1>
        <p class="page-subtitle">管理AI生成的销售视频和导入的视频文件</p>
      </div>
      <el-button type="primary" icon="Upload" @click="handleImportVideo" v-hasPermi="['video:generated:import']">导入视频</el-button>
    </div>

    <!-- 筛选条件 -->
    <el-card class="filter-card">
      <template #header>
        <div class="card-header">
          <el-icon><Filter /></el-icon>
          <span>筛选条件</span>
        </div>
      </template>
      <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="100px">
        <el-form-item label="视频名称" prop="videoName">
          <el-input
            v-model="queryParams.videoName"
            placeholder="请输入视频名称"
            clearable
            style="width: 200px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="queryParams.status" placeholder="全部状态" clearable style="width: 160px">
            <el-option label="已完成" value="completed" />
            <el-option label="生成中" value="generating" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          <el-button type="primary" icon="Search" @click="handleQuery">筛选</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 视频列表 -->
    <el-card class="list-card">
      <template #header>
        <div class="card-header">
          <span>视频列表</span>
          <el-button
            type="danger"
            plain
            icon="Delete"
            :disabled="ids.length === 0"
            @click="handleBatchDelete"
            v-hasPermi="['video:generated:remove']"
          >批量删除</el-button>
        </div>
      </template>
      <el-table v-loading="loading" :data="videoList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column label="视频名称" min-width="280">
          <template #default="scope">
            <div class="video-name">
              <el-icon class="video-icon"><VideoCamera /></el-icon>
              <span>{{ scope.row.videoName }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" width="120">
          <template #default="scope">
            <el-tag :type="scope.row.status === 'completed' ? 'success' : 'warning'" effect="dark">
              {{ scope.row.status === 'completed' ? '已完成' : '生成中' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" align="center" prop="createTime" width="180">
          <template #default="scope">
            <span>{{ scope.row.createTime }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-button link type="primary" @click="handleDownload(scope.row)">
              <el-icon><Download /></el-icon>
            </el-button>
            <el-button link type="danger" @click="handleDelete(scope.row)" v-hasPermi="['video:generated:remove']">
              <el-icon><Delete /></el-icon>
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination
        v-show="total > 0"
        :total="total"
        v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>

    <!-- 导入视频对话框 -->
    <el-dialog title="导入视频" v-model="importDialogVisible" width="500px">
      <el-form :model="importForm" label-width="100px">
        <el-form-item label="视频名称">
          <el-input v-model="importForm.videoName" placeholder="请输入视频名称" />
        </el-form-item>
        <el-form-item label="视频文件">
          <el-upload
            action="#"
            :auto-upload="false"
            :on-change="handleFileChange"
            accept="video/*"
            :limit="1"
          >
            <el-button type="primary">选择文件</el-button>
          </el-upload>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="importDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmImport">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="VideoGenerated">
import { Filter, VideoCamera, Download, Delete } from '@element-plus/icons-vue'

const { proxy } = getCurrentInstance()

const videoList = ref([])
const loading = ref(true)
const ids = ref([])
const total = ref(0)


const data = reactive({
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    videoName: undefined,
    status: undefined
  }
})

const { queryParams } = toRefs(data)

// 导入对话框
const importDialogVisible = ref(false)
const importForm = reactive({
  videoName: '',
  file: null
})

/** 查询视频列表 */
function getList() {
  loading.value = true
  // 模拟数据
  videoList.value = [
    {
      videoId: 1,
      videoName: '耳机销售视频_001',
      status: 'completed',
      createTime: '2026/4/6 11:21:47'
    },
    {
      videoId: 2,
      videoName: '耳机销售视频_002',
      status: 'completed',
      createTime: '2026/4/6 11:21:47'
    }
  ]
  total.value = videoList.value.length
  loading.value = false
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

/** 多选框选中数据 */
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.videoId)
}

/** 导入视频 */
function handleImportVideo() {
  importDialogVisible.value = true
  importForm.videoName = ''
  importForm.file = null
}

/** 文件选择 */
function handleFileChange(file) {
  importForm.file = file.raw
}

/** 确认导入 */
function confirmImport() {
  if (!importForm.videoName) {
    proxy.$modal.msgError('请输入视频名称')
    return
  }
  videoList.value.unshift({
    videoId: Date.now(),
    videoName: importForm.videoName,
    status: 'completed',
    createTime: new Date().toLocaleString()
  })
  total.value = videoList.value.length
  importDialogVisible.value = false
  proxy.$modal.msgSuccess('导入成功')
}

/** 下载视频 */
function handleDownload(row) {
  proxy.$modal.msgSuccess('开始下载：' + row.videoName)
}

/** 删除按钮操作 */
function handleDelete(row) {
  const videoIds = row.videoId || ids.value
  proxy.$modal.confirm('是否确认删除视频编号为"' + videoIds + '"的数据项？').then(function() {
    if (Array.isArray(videoIds)) {
      videoList.value = videoList.value.filter(item => !videoIds.includes(item.videoId))
    } else {
      const index = videoList.value.findIndex(item => item.videoId === row.videoId)
      if (index > -1) {
        videoList.value.splice(index, 1)
      }
    }
    total.value = videoList.value.length
    return Promise.resolve()
  }).then(() => {
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 批量删除按钮操作 */
function handleBatchDelete() {
  const videoIds = ids.value
  proxy.$modal.confirm('是否确认删除选中的' + videoIds.length + '个视频？').then(function() {
    videoList.value = videoList.value.filter(item => !videoIds.includes(item.videoId))
    total.value = videoList.value.length
    return Promise.resolve()
  }).then(() => {
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

getList()
</script>

<style scoped lang="scss">
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 20px;

  .header-left {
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
}

.filter-card {
  margin-bottom: 20px;

  .card-header {
    display: flex;
    align-items: center;
    gap: 8px;
    font-weight: 600;
  }
}

.list-card {
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-weight: 600;
    font-size: 16px;
  }
}

.video-name {
  display: flex;
  align-items: center;
  gap: 8px;

  .video-icon {
    color: #E6A23C;
  }
}
</style>
