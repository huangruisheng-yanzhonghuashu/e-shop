<template>
  <div class="app-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-left">
        <h1 class="page-title">模板管理</h1>
        <p class="page-subtitle">管理视频剪辑模板，包括模板名称、模板分类和文案</p>
      </div>
      <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['video:template:add']">添加模板</el-button>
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
        <el-form-item label="模板名称" prop="templateName">
          <el-input
            v-model="queryParams.templateName"
            placeholder="请输入模板名称"
            clearable
            style="width: 200px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="模板分类" prop="category">
          <el-select v-model="queryParams.category" placeholder="全部分类" clearable style="width: 160px">
            <el-option label="电子产品" value="electronics" />
            <el-option label="健康护理" value="health" />
            <el-option label="通用" value="general" />
            <el-option label="AI生成" value="ai" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          <el-button type="primary" icon="Search" @click="handleQuery">筛选</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 模板列表 -->
    <el-card class="list-card">
      <template #header>
        <div class="card-header">
          <span>模板列表</span>
          <el-button
            type="danger"
            plain
            icon="Delete"
            :disabled="ids.length === 0"
            @click="handleBatchDelete"
            v-hasPermi="['video:template:remove']"
          >批量删除</el-button>
        </div>
      </template>
      <el-table v-loading="loading" :data="templateList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column label="模板名称" min-width="200">
          <template #default="scope">
            <div class="template-name">
              <el-icon class="template-icon"><Document /></el-icon>
              <span>{{ scope.row.templateName }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="模板分类" align="center" width="120">
          <template #default="scope">
            <el-tag size="small" :type="getCategoryType(scope.row.category)">
              {{ getCategoryLabel(scope.row.category) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="文案" min-width="350" show-overflow-tooltip>
          <template #default="scope">
            <span class="template-script">{{ scope.row.script }}</span>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" align="center" prop="createTime" width="160">
          <template #default="scope">
            <span>{{ parseTime(scope.row.createTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['video:template:edit']">修改</el-button>
            <el-button link type="danger" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['video:template:remove']">删除</el-button>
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

    <!-- 添加/修改模板对话框 -->
    <el-dialog :title="title" v-model="open" width="650px" append-to-body>
      <el-form :model="form" :rules="rules" ref="templateRef" label-width="100px">
        <el-form-item label="模板名称" prop="templateName">
          <el-input v-model="form.templateName" placeholder="请输入模板名称" maxlength="100" />
        </el-form-item>
        <el-form-item label="模板分类" prop="category">
          <el-select v-model="form.category" placeholder="请选择模板分类" style="width: 100%">
            <el-option label="电子产品" value="electronics" />
            <el-option label="健康护理" value="health" />
            <el-option label="通用" value="general" />
            <el-option label="AI生成" value="ai" />
          </el-select>
        </el-form-item>
        <el-form-item label="文案" prop="script">
          <el-input
            v-model="form.script"
            type="textarea"
            :rows="6"
            placeholder="请输入视频文案脚本"
            maxlength="2000"
            show-word-limit
          />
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

<script setup name="VideoTemplate">
import { Filter, Document } from '@element-plus/icons-vue'

const { proxy } = getCurrentInstance()

const templateList = ref([])
const loading = ref(true)
const ids = ref([])
const total = ref(0)
const title = ref("")
const open = ref(false)


const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    templateName: undefined,
    category: undefined
  },
  rules: {
    templateName: [{ required: true, message: "模板名称不能为空", trigger: "blur" }],
    category: [{ required: true, message: "请选择模板分类", trigger: "change" }],
    script: [{ required: true, message: "文案不能为空", trigger: "blur" }]
  }
})

const { queryParams, form, rules } = toRefs(data)

// 获取分类标签
function getCategoryLabel(category) {
  const labelMap = {
    electronics: '电子产品',
    health: '健康护理',
    general: '通用',
    ai: 'AI生成'
  }
  return labelMap[category] || category
}

// 获取分类样式
function getCategoryType(category) {
  const typeMap = {
    electronics: 'primary',
    health: 'success',
    general: 'info',
    ai: 'warning'
  }
  return typeMap[category] || ''
}

/** 查询模板列表 */
function getList() {
  loading.value = true
  // 模拟数据
  templateList.value = [
    {
      templateId: 1,
      templateName: '耳机销售模板V1',
      category: 'electronics',
      script: '【开场】震撼音效展示 → 【产品】外观特写 → 【功能】降噪演示 → 【结尾】购买引导',
      createTime: '2026-04-06 11:21:47'
    },
    {
      templateId: 2,
      templateName: '按摩椅推广模板',
      category: 'health',
      script: '【痛点】疲劳场景 → 【解决方案】产品展示 → 【体验】舒适按摩 → 【行动】限时优惠',
      createTime: '2026-04-06 11:21:47'
    },
    {
      templateId: 3,
      templateName: '数码产品通用模板',
      category: 'general',
      script: '【吸引】问题引入 → 【介绍】产品特点 → 【证明】用户评价 → 【转化】促销信息',
      createTime: '2026-04-06 11:21:47'
    }
  ]
  total.value = templateList.value.length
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
  ids.value = selection.map(item => item.templateId)
}

/** 取消按钮 */
function cancel() {
  open.value = false
  reset()
}

/** 表单重置 */
function reset() {
  form.value = {
    templateId: undefined,
    templateName: undefined,
    category: undefined,
    script: undefined,
    remark: undefined
  }
  proxy.resetForm("templateRef")
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加模板"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  form.value = { ...row }
  open.value = true
  title.value = "修改模板"
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["templateRef"].validate(valid => {
    if (valid) {
      if (form.value.templateId != undefined) {
        const index = templateList.value.findIndex(item => item.templateId === form.value.templateId)
        if (index > -1) {
          templateList.value[index] = { ...form.value }
        }
        proxy.$modal.msgSuccess("修改成功")
      } else {
        form.value.templateId = Date.now()
        form.value.createTime = new Date().toISOString()
        templateList.value.unshift({ ...form.value })
        total.value = templateList.value.length
        proxy.$modal.msgSuccess("新增成功")
      }
      open.value = false
      getList()
    }
  })
}

/** AI生成视频脚本 */
function handleGenerateScript() {
  if (!scriptProduct.value) {
    proxy.$modal.msgError('请选择商品')
    return
  }
  generating.value = true
  setTimeout(() => {
    generating.value = false
    const productName = scriptProduct.value === '1' ? '智能降噪蓝牙耳机' : '便携折叠按摩椅'
    templateList.value.unshift({
      templateId: Date.now(),
      templateName: `${productName}_AI脚本`,
      category: 'ai',
      script: `【爆款文案】🎉${productName}限时特惠！✨功能强大品质保证，现在下单立享优惠！🔥限量抢购中...【开场】吸引注意 → 【介绍】产品亮点 → 【证明】用户好评 → 【转化】立即购买`,
      createTime: new Date().toISOString()
    })
    total.value = templateList.value.length
    proxy.$modal.msgSuccess('视频脚本生成成功')
  }, 2000)
}

/** 删除按钮操作 */
function handleDelete(row) {
  const templateIds = row.templateId || ids.value
  proxy.$modal.confirm('是否确认删除模板编号为"' + templateIds + '"的数据项？').then(function() {
    if (Array.isArray(templateIds)) {
      templateList.value = templateList.value.filter(item => !templateIds.includes(item.templateId))
    } else {
      const index = templateList.value.findIndex(item => item.templateId === row.templateId)
      if (index > -1) {
        templateList.value.splice(index, 1)
      }
    }
    total.value = templateList.value.length
    return Promise.resolve()
  }).then(() => {
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 批量删除按钮操作 */
function handleBatchDelete() {
  const templateIds = ids.value
  proxy.$modal.confirm('是否确认删除选中的' + templateIds.length + '个模板？').then(function() {
    templateList.value = templateList.value.filter(item => !templateIds.includes(item.templateId))
    total.value = templateList.value.length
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

.ai-card {
  margin-bottom: 20px;
  border-radius: 8px;

  .ai-card-header {
    display: flex;
    align-items: center;
    gap: 8px;
    margin-bottom: 16px;

    .ai-icon {
      font-size: 18px;
      color: #67C23A;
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

.template-name {
  display: flex;
  align-items: center;
  gap: 8px;

  .template-icon {
    color: #409EFF;
  }
}

.template-script {
  color: #606266;
  font-size: 13px;
}
</style>
