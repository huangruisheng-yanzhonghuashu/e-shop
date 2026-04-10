<template>
  <div class="app-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-left">
        <h1 class="page-title">来源平台</h1>
        <p class="page-subtitle">管理商品来源平台信息，便于追踪商品数据来源</p>
      </div>
      <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['shop:platform:add']">添加平台</el-button>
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
        <el-form-item label="平台名称" prop="platformName">
          <el-input
            v-model="queryParams.platformName"
            placeholder="请输入平台名称"
            clearable
            style="width: 200px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="平台编码" prop="platformCode">
          <el-input
            v-model="queryParams.platformCode"
            placeholder="请输入平台编码"
            clearable
            style="width: 200px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="queryParams.status" placeholder="全部状态" clearable style="width: 160px">
            <el-option label="正常" value="0" />
            <el-option label="停用" value="1" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          <el-button type="primary" icon="Search" @click="handleQuery">筛选</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 平台列表 -->
    <el-card class="list-card">
      <template #header>
        <div class="card-header">
          <span>平台列表</span>
          <el-button
            type="danger"
            plain
            icon="Delete"
            :disabled="ids.length === 0"
            @click="handleBatchDelete"
            v-hasPermi="['shop:platform:remove']"
          >批量删除</el-button>
        </div>
      </template>
      <el-table v-loading="loading" :data="platformList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column label="平台名称" min-width="150" show-overflow-tooltip>
          <template #default="scope">
            <div class="platform-name">
              <el-icon class="platform-icon"><Platform /></el-icon>
              <span>{{ scope.row.platformName }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="平台编码" align="center" prop="platformCode" min-width="120" />
        <el-table-column label="API地址" align="left" prop="apiUrl" min-width="200" show-overflow-tooltip>
          <template #default="scope">
            <span v-if="scope.row.apiUrl">{{ scope.row.apiUrl }}</span>
            <span v-else class="text-gray">-</span>
          </template>
        </el-table-column>
        <el-table-column label="显示顺序" align="center" prop="orderNum" width="100" />
        <el-table-column label="状态" align="center" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === '0' ? 'success' : 'info'">
              {{ scope.row.status === '0' ? '正常' : '停用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="备注" align="left" prop="remark" min-width="180" show-overflow-tooltip />
        <el-table-column label="创建时间" align="center" prop="createTime" width="160">
          <template #default="scope">
            <span>{{ parseTime(scope.row.createTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="180" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['shop:platform:edit']">修改</el-button>
            <el-button link type="primary" icon="View" @click="handleDetail(scope.row)">详情</el-button>
            <el-button link type="danger" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['shop:platform:remove']">删除</el-button>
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

    <!-- 添加/修改平台对话框 -->
    <el-dialog :title="title" v-model="open" width="550px" append-to-body>
      <el-form :model="form" :rules="rules" ref="platformRef" label-width="100px">
        <el-form-item label="平台名称" prop="platformName">
          <el-input v-model="form.platformName" placeholder="请输入平台名称" maxlength="50" />
        </el-form-item>
        <el-form-item label="平台编码" prop="platformCode">
          <el-input v-model="form.platformCode" placeholder="请输入平台编码" maxlength="50" :disabled="form.platformId != undefined" />
        </el-form-item>
        <el-form-item label="API地址" prop="apiUrl">
          <el-input v-model="form.apiUrl" placeholder="请输入API地址（选填）" maxlength="200" />
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="显示顺序" prop="orderNum">
              <el-input-number v-model="form.orderNum" :min="0" :max="9999" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">正常</el-radio>
                <el-radio label="1">停用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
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

    <!-- 平台详情对话框 -->
    <el-dialog title="平台详情" v-model="detailOpen" width="500px" append-to-body>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="平台名称">{{ detail.platformName }}</el-descriptions-item>
        <el-descriptions-item label="平台编码">{{ detail.platformCode }}</el-descriptions-item>
        <el-descriptions-item label="API地址">{{ detail.apiUrl || '-' }}</el-descriptions-item>
        <el-descriptions-item label="显示顺序">{{ detail.orderNum }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="detail.status === '0' ? 'success' : 'info'">
            {{ detail.status === '0' ? '正常' : '停用' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="备注">{{ detail.remark || '-' }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ parseTime(detail.createTime) }}</el-descriptions-item>
        <el-descriptions-item label="更新时间">{{ parseTime(detail.updateTime) }}</el-descriptions-item>
      </el-descriptions>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="detailOpen = false">关 闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="ShopPlatform">
import { listPlatform, getPlatform, addPlatform, updatePlatform, delPlatform } from '@/api/shop/platform';
import { Filter, Platform } from '@element-plus/icons-vue';

const { proxy } = getCurrentInstance();

const platformList = ref([]);
const loading = ref(true);
const ids = ref([]);
const total = ref(0);
const title = ref("");
const open = ref(false);
const detailOpen = ref(false);
const detail = ref({});

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    platformName: undefined,
    platformCode: undefined,
    status: undefined
  },
  rules: {
    platformName: [{ required: true, message: "平台名称不能为空", trigger: "blur" }],
    platformCode: [
      { required: true, message: "平台编码不能为空", trigger: "blur" },
      { pattern: /^[a-zA-Z0-9_]+$/, message: "只能输入字母、数字和下划线", trigger: "blur" }
    ]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询平台列表 */
function getList() {
  loading.value = true;
  listPlatform(queryParams.value).then(response => {
    platformList.value = response.data;
    total.value = response.total;
    loading.value = false;
  });
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef");
  handleQuery();
}

/** 多选框选中数据 */
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.platformId);
}

/** 取消按钮 */
function cancel() {
  open.value = false;
  reset();
}

/** 表单重置 */
function reset() {
  form.value = {
    platformId: undefined,
    platformName: undefined,
    platformCode: undefined,
    apiUrl: undefined,
    orderNum: 0,
    status: "0",
    remark: undefined
  };
  proxy.resetForm("platformRef");
}

/** 新增按钮操作 */
function handleAdd() {
  reset();
  open.value = true;
  title.value = "添加平台";
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset();
  const platformId = row.platformId;
  getPlatform(platformId).then(response => {
    form.value = response.data;
    open.value = true;
    title.value = "修改平台";
  });
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["platformRef"].validate(valid => {
    if (valid) {
      if (form.value.platformId != undefined) {
        updatePlatform(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          getList();
        });
      } else {
        addPlatform(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功");
          open.value = false;
          getList();
        });
      }
    }
  });
}

/** 详情按钮操作 */
function handleDetail(row) {
  detail.value = row;
  detailOpen.value = true;
}

/** 删除按钮操作 */
function handleDelete(row) {
  const platformIds = row.platformId || ids.value;
  proxy.$modal.confirm('是否确认删除平台编号为"' + platformIds + '"的数据项？').then(function() {
    return delPlatform(platformIds);
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {});
}

/** 批量删除按钮操作 */
function handleBatchDelete() {
  const platformIds = ids.value;
  proxy.$modal.confirm('是否确认删除选中的' + platformIds.length + '个平台？').then(function() {
    return delPlatform(platformIds);
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {});
}

getList();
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

.platform-name {
  display: flex;
  align-items: center;
  gap: 8px;
  
  .platform-icon {
    color: #67C23A;
  }
}

.text-gray {
  color: #909399;
}
</style>
