<template>
  <div class="app-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-left">
        <h1 class="page-title">素材库</h1>
        <p class="page-subtitle">管理视频素材，包括人像、背景、产品展示和使用场景</p>
      </div>
      <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['video:material:add']">添加素材</el-button>
    </div>

    <!-- AI功能区 -->
    <div class="ai-cards">
      <!-- AI分镜素材生成 -->
      <el-card class="ai-card" shadow="hover">
        <div class="ai-card-header">
          <el-icon class="ai-icon sparkle"><MagicStick /></el-icon>
          <span class="ai-title">AI 分镜素材生成</span>
        </div>
        <div class="ai-content">
          <div class="input-label">提示词</div>
          <el-input
            v-model="shotPrompt"
            type="textarea"
            :rows="3"
            placeholder="描述您想要的分镜画面，例如：现代科技风格的蓝牙耳机展示，蓝紫色渐变背景"
            resize="none"
          />
          <el-button type="primary" class="generate-btn" @click="handleGenerateShot" :loading="generatingShot">
            <el-icon><MagicStick /></el-icon>
            生成分镜素材
          </el-button>
        </div>
      </el-card>

      <!-- AI爆款文案生成 -->
      <el-card class="ai-card" shadow="hover">
        <div class="ai-card-header">
          <el-icon class="ai-icon document"><Document /></el-icon>
          <span class="ai-title">AI 爆款文案生成</span>
        </div>
        <div class="ai-content">
          <div class="input-label">选择商品</div>
          <el-select v-model="scriptProduct" placeholder="请选择商品" style="width: 100%; margin-bottom: 12px;">
            <el-option label="智能降噪蓝牙耳机" value="1" />
            <el-option label="便携折叠按摩椅" value="2" />
          </el-select>
          <el-button type="primary" class="generate-btn" @click="handleGenerateScript" :loading="generatingScript">
            <el-icon><MagicStick /></el-icon>
            生成爆款文案
          </el-button>
        </div>
      </el-card>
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
        <el-form-item label="素材类型" prop="materialType">
          <el-select v-model="queryParams.materialType" placeholder="全部类型" clearable style="width: 160px">
            <el-option label="人像" value="portrait" />
            <el-option label="背景" value="background" />
            <el-option label="产品展示" value="product" />
            <el-option label="使用场景" value="scene" />
            <el-option label="文案" value="copy" />
          </el-select>
        </el-form-item>
        <el-form-item label="素材名称" prop="materialName">
          <el-input
            v-model="queryParams.materialName"
            placeholder="请输入素材名称"
            clearable
            style="width: 200px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          <el-button type="primary" icon="Search" @click="handleQuery">筛选</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 素材列表 -->
    <el-card class="list-card">
      <template #header>
        <div class="card-header">
          <span>素材列表</span>
          <el-button
            type="danger"
            plain
            icon="Delete"
            :disabled="ids.length === 0"
            @click="handleBatchDelete"
            v-hasPermi="['video:material:remove']"
          >批量删除</el-button>
        </div>
      </template>
      <el-table v-loading="loading" :data="materialList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column label="类型" width="120" align="center">
          <template #default="scope">
            <div class="material-type">
              <el-icon><component :is="getMaterialTypeIcon(scope.row.materialType)" /></el-icon>
              <span>{{ getMaterialTypeLabel(scope.row.materialType) }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="预览" min-width="200">
          <template #default="scope">
            <div class="preview-cell">
              <img v-if="scope.row.thumbnail" :src="scope.row.thumbnail" class="preview-img" alt="preview" />
              <div v-else class="preview-placeholder">
                <el-icon><Picture /></el-icon>
                <span>暂无预览</span>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="素材名称" min-width="180" prop="materialName" show-overflow-tooltip />
        <el-table-column label="元数据" min-width="200">
          <template #default="scope">
            <span class="metadata">{{ scope.row.metadata || '时长: 5.2s 分辨率: 1920x1080' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" align="center" prop="createTime" width="160">
          <template #default="scope">
            <span>{{ parseTime(scope.row.createTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-button link type="primary" @click="handleDownload(scope.row)">
              <el-icon><Download /></el-icon>
            </el-button>
            <el-button link type="danger" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['video:material:remove']">删除</el-button>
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

    <!-- 添加/修改素材对话框 -->
    <el-dialog :title="title" v-model="open" width="550px" append-to-body>
      <el-form :model="form" :rules="rules" ref="materialRef" label-width="100px">
        <el-form-item label="素材名称" prop="materialName">
          <el-input v-model="form.materialName" placeholder="请输入素材名称" maxlength="100" />
        </el-form-item>
        <el-form-item label="素材类型" prop="materialType">
          <el-select v-model="form.materialType" placeholder="请选择素材类型" style="width: 100%">
            <el-option label="人像" value="portrait" />
            <el-option label="背景" value="background" />
            <el-option label="产品展示" value="product" />
            <el-option label="使用场景" value="scene" />
            <el-option label="文案" value="copy" />
          </el-select>
        </el-form-item>
        <el-form-item label="素材文件" prop="fileUrl">
          <el-upload
            action="#"
            :auto-upload="false"
            :on-change="handleFileChange"
            accept="image/*,video/*"
            :limit="1"
          >
            <el-button type="primary">选择文件</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" :rows="3" placeholder="请输入备注" maxlength="500" show-word-limit />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="VideoMaterial">
import { MagicStick, Filter, Picture, Download, User, OfficeBuilding, Goods, View, Document } from '@element-plus/icons-vue'
import { ref, reactive, toRefs, getCurrentInstance } from 'vue'

const { proxy } = getCurrentInstance()

const materialList = ref([])
const loading = ref(true)
const ids = ref([])
const total = ref(0)
const title = ref("")
const open = ref(false)
const generatingShot = ref(false)
const generatingScript = ref(false)
const shotPrompt = ref('')
const scriptProduct = ref('')

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    materialType: undefined,
    materialName: undefined
  },
  rules: {
    materialName: [{ required: true, message: "素材名称不能为空", trigger: "blur" }],
    materialType: [{ required: true, message: "请选择素材类型", trigger: "change" }]
  }
})

const { queryParams, form, rules } = toRefs(data)

// 获取素材类型图标
function getMaterialTypeIcon(type) {
  const iconMap = {
    portrait: 'User',
    background: 'OfficeBuilding',
    product: 'Goods',
    scene: 'View',
    copy: 'Document'
  }
  return iconMap[type] || 'Picture'
}

// 获取素材类型标签
function getMaterialTypeLabel(type) {
  const labelMap = {
    portrait: '人像',
    background: '背景',
    product: '产品展示',
    scene: '使用场景',
    copy: '文案'
  }
  return labelMap[type] || type
}

/** 查询素材列表 */
function getList() {
  loading.value = true
  // 模拟数据
  materialList.value = [
    {
      materialId: 1,
      materialName: '人像素材_01',
      materialType: 'portrait',
      thumbnail: '',
      metadata: '时长: 3.5s 分辨率: 1920x1080',
      createTime: '2026-04-06 11:21:47'
    },
    {
      materialId: 2,
      materialName: '背景素材_渐变蓝',
      materialType: 'background',
      thumbnail: '',
      metadata: '时长: 10.0s 分辨率: 1920x1080',
      createTime: '2026-04-06 11:21:47'
    },
    {
      materialId: 3,
      materialName: '产品展示_耳机特写',
      materialType: 'product',
      thumbnail: '',
      metadata: '时长: 8.2s 分辨率: 1920x1080',
      createTime: '2026-04-06 11:21:47'
    },
    {
      materialId: 4,
      materialName: '使用场景_户外运动',
      materialType: 'scene',
      thumbnail: '',
      metadata: '时长: 6.5s 分辨率: 1920x1080',
      createTime: '2026-04-06 11:21:47'
    }
  ]
  total.value = materialList.value.length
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
  ids.value = selection.map(item => item.materialId)
}

/** 取消按钮 */
function cancel() {
  open.value = false
  reset()
}

/** 表单重置 */
function reset() {
  form.value = {
    materialId: undefined,
    materialName: undefined,
    materialType: undefined,
    fileUrl: undefined,
    remark: undefined
  }
  proxy.resetForm("materialRef")
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加素材"
}

/** 文件选择 */
function handleFileChange(file) {
  form.value.fileUrl = file.raw
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["materialRef"].validate(valid => {
    if (valid) {
      proxy.$modal.msgSuccess("添加成功")
      open.value = false
      getList()
    }
  })
}

/** AI生成分镜素材 */
function handleGenerateShot() {
  if (!shotPrompt.value.trim()) {
    proxy.$modal.msgError('请输入提示词')
    return
  }
  generatingShot.value = true
  setTimeout(() => {
    generatingShot.value = false
    proxy.$modal.msgSuccess('分镜素材生成成功')
    materialList.value.unshift({
      materialId: Date.now(),
      materialName: 'AI生成素材_' + new Date().getTime(),
      materialType: 'product',
      thumbnail: '',
      metadata: '时长: 5.2s 分辨率: 1920x1080 (AI生成)',
      createTime: new Date().toISOString()
    })
    total.value = materialList.value.length
  }, 2000)
}

/** AI生成视频脚本 */
function handleGenerateScript() {
  if (!scriptProduct.value) {
    proxy.$modal.msgError('请选择商品')
    return
  }
  generatingScript.value = true
  setTimeout(() => {
    generatingScript.value = false
    const productName = scriptProduct.value === '1' ? '智能降噪蓝牙耳机' : '便携折叠按摩椅'
    proxy.$modal.msgSuccess('视频脚本生成成功')
    materialList.value.unshift({
      materialId: Date.now(),
      materialName: `${productName}_AI脚本`,
      materialType: 'copy',
      thumbnail: '',
      metadata: '视频脚本文案 (AI生成)',
      createTime: new Date().toISOString()
    })
    total.value = materialList.value.length
  }, 2000)
}

/** 下载素材 */
function handleDownload(row) {
  proxy.$modal.msgSuccess('开始下载：' + row.materialName)
}

/** 删除按钮操作 */
function handleDelete(row) {
  const materialIds = row.materialId || ids.value
  proxy.$modal.confirm('是否确认删除素材编号为"' + materialIds + '"的数据项？').then(function() {
    const index = materialList.value.findIndex(item => item.materialId === row.materialId)
    if (index > -1) {
      materialList.value.splice(index, 1)
    }
    total.value = materialList.value.length
    return Promise.resolve()
  }).then(() => {
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 批量删除按钮操作 */
function handleBatchDelete() {
  const materialIds = ids.value
  proxy.$modal.confirm('是否确认删除选中的' + materialIds.length + '个素材？').then(function() {
    materialList.value = materialList.value.filter(item => !materialIds.includes(item.materialId))
    total.value = materialList.value.length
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

.ai-cards {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
  margin-bottom: 20px;

  .ai-card {
    border-radius: 8px;

    .ai-card-header {
      display: flex;
      align-items: center;
      gap: 8px;
      margin-bottom: 16px;

      .ai-icon {
        font-size: 18px;

        &.sparkle {
          color: #409EFF;
        }

        &.document {
          color: #67C23A;
        }
      }

      .ai-title {
        font-size: 16px;
        font-weight: 600;
        color: #303133;
      }
    }

    .ai-content {
      .input-label {
        font-size: 14px;
        color: #606266;
        margin-bottom: 8px;
      }

      .generate-btn {
        width: 100%;
        margin-top: 12px;
        display: flex;
        align-items: center;
        justify-content: center;
        gap: 6px;
      }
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

.material-type {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
  color: #606266;
}

.preview-cell {
  height: 60px;
  display: flex;
  align-items: center;

  .preview-img {
    height: 50px;
    width: 80px;
    object-fit: cover;
    border-radius: 4px;
    background: #f5f7fa;
  }

  .preview-placeholder {
    width: 80px;
    height: 50px;
    background: #f5f7fa;
    border-radius: 4px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    color: #909399;
    font-size: 12px;

    .el-icon {
      font-size: 20px;
      margin-bottom: 2px;
    }
  }
}

.metadata {
  color: #606266;
  font-size: 13px;
}
</style>
