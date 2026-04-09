<template>
  <div class="app-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-left">
        <h1 class="page-title">选品管理</h1>
        <p class="page-subtitle">管理您的目标商品库，自动抓取符合条件的爆款商品</p>
      </div>
      <el-button type="primary" icon="Plus" @click="handleAdd" v-hasPermi="['shop:product:add']">添加商品</el-button>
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
        <el-form-item label="商品分类" prop="categoryId">
          <el-select v-model="queryParams.categoryId" placeholder="全部分类" clearable style="width: 160px">
            <el-option
              v-for="item in categoryList"
              :key="item.categoryId"
              :label="item.categoryName"
              :value="item.categoryId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="最低佣金比例(%)" prop="minCommissionRate">
          <el-input
            v-model="queryParams.minCommissionRate"
            placeholder="例如: 35"
            clearable
            style="width: 140px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="最低涨幅(%)" prop="minIncreaseRate">
          <el-input
            v-model="queryParams.minIncreaseRate"
            placeholder="例如: 15"
            clearable
            style="width: 140px"
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="涨幅周期" prop="increasePeriod">
          <el-select v-model="increasePeriod" placeholder="选择周期" style="width: 120px" @change="handlePeriodChange">
            <el-option label="近3天" value="3d" />
            <el-option label="近7天" value="7d" />
            <el-option label="近15天" value="15d" />
          </el-select>
        </el-form-item>
        <el-form-item label="创建时间" prop="dateRange">
          <el-date-picker
            v-model="dateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
            style="width: 240px"
          />
        </el-form-item>
        <el-form-item>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          <el-button type="primary" icon="Search" @click="handleQuery">筛选</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 商品列表 -->
    <el-card class="list-card">
      <template #header>
        <div class="card-header">
          <span>商品列表</span>
        </div>
      </template>
      <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column label="商品名称" min-width="200" show-overflow-tooltip>
          <template #default="scope">
            <div class="product-name">
              <el-icon class="product-icon"><Goods /></el-icon>
              <span>{{ scope.row.productName }}</span>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="分类" align="center" prop="categoryName" width="100" />
        <el-table-column label="佣金比例" align="center" width="100">
          <template #default="scope">
            <span class="commission-rate">% {{ scope.row.commissionRate }}</span>
          </template>
        </el-table-column>
        <el-table-column label="近3天涨幅" align="center" width="100">
          <template #default="scope">
            <span :class="getIncreaseClass(scope.row.increaseRate3d)">
              <el-icon><TrendCharts /></el-icon>
              +{{ scope.row.increaseRate3d }}%
            </span>
          </template>
        </el-table-column>
        <el-table-column label="近7天涨幅" align="center" width="100">
          <template #default="scope">
            <span :class="getIncreaseClass(scope.row.increaseRate7d)">
              <el-icon><TrendCharts /></el-icon>
              +{{ scope.row.increaseRate7d }}%
            </span>
          </template>
        </el-table-column>
        <el-table-column label="近15天涨幅" align="center" width="100">
          <template #default="scope">
            <span :class="getIncreaseClass(scope.row.increaseRate15d)">
              <el-icon><TrendCharts /></el-icon>
              +{{ scope.row.increaseRate15d }}%
            </span>
          </template>
        </el-table-column>
        <el-table-column label="来源平台" align="center" prop="platformName" width="120" />
        <el-table-column label="状态" align="center" width="80">
          <template #default="scope">
            <el-tag :type="scope.row.status === '0' ? 'success' : 'info'">
              {{ scope.row.status === '0' ? '活跃' : '停用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="120" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-button link type="primary" @click="handleDetail(scope.row)">详情</el-button>
            <el-button link type="primary" icon="TopRight" @click="handleOpenLink(scope.row)"></el-button>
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

    <!-- 添加/修改商品对话框 -->
    <el-dialog :title="title" v-model="open" width="600px" append-to-body>
      <el-form :model="form" :rules="rules" ref="productRef" label-width="100px">
        <el-form-item label="商品名称" prop="productName">
          <el-input v-model="form.productName" placeholder="请输入商品名称" maxlength="200" />
        </el-form-item>
        <el-form-item label="商品分类" prop="categoryId">
          <el-select v-model="form.categoryId" placeholder="请选择分类" style="width: 100%">
            <el-option
              v-for="item in categoryList"
              :key="item.categoryId"
              :label="item.categoryName"
              :value="item.categoryId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="来源平台" prop="platformId">
          <el-select v-model="form.platformId" placeholder="请选择平台" style="width: 100%">
            <el-option
              v-for="item in platformList"
              :key="item.platformId"
              :label="item.platformName"
              :value="item.platformId"
            />
          </el-select>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="佣金比例(%)" prop="commissionRate">
              <el-input-number v-model="form.commissionRate" :min="0" :max="100" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">活跃</el-radio>
                <el-radio label="1">停用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="近3天涨幅(%)" prop="increaseRate3d">
              <el-input-number v-model="form.increaseRate3d" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="近7天涨幅(%)" prop="increaseRate7d">
              <el-input-number v-model="form.increaseRate7d" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="近15天涨幅(%)" prop="increaseRate15d">
              <el-input-number v-model="form.increaseRate15d" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="商品链接" prop="productUrl">
          <el-input v-model="form.productUrl" placeholder="请输入商品链接" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 商品详情对话框 -->
    <el-dialog title="商品详情" v-model="detailOpen" width="500px" append-to-body>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="商品名称">{{ detail.productName }}</el-descriptions-item>
        <el-descriptions-item label="分类">{{ detail.categoryName }}</el-descriptions-item>
        <el-descriptions-item label="佣金比例">{{ detail.commissionRate }}%</el-descriptions-item>
        <el-descriptions-item label="近3天涨幅">{{ detail.increaseRate3d }}%</el-descriptions-item>
        <el-descriptions-item label="近7天涨幅">{{ detail.increaseRate7d }}%</el-descriptions-item>
        <el-descriptions-item label="近15天涨幅">{{ detail.increaseRate15d }}%</el-descriptions-item>
        <el-descriptions-item label="来源平台">{{ detail.platformName }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="detail.status === '0' ? 'success' : 'info'">
            {{ detail.status === '0' ? '活跃' : '停用' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ parseTime(detail.createTime) }}</el-descriptions-item>
      </el-descriptions>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="detailOpen = false">关 闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="ShopProduct">
import { listProduct, getProduct, addProduct, updateProduct, delProduct } from '@/api/shop/product';
import { listCategory, listPlatform } from '@/api/shop/product';
import { Goods, Filter, TrendCharts, TopRight } from '@element-plus/icons-vue';

const { proxy } = getCurrentInstance();

const productList = ref([]);
const categoryList = ref([]);
const platformList = ref([]);
const loading = ref(true);
const ids = ref([]);
const total = ref(0);
const title = ref("");
const open = ref(false);
const detailOpen = ref(false);
const detail = ref({});
const increasePeriod = ref('3d');
const dateRange = ref([]);

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    categoryId: undefined,
    minCommissionRate: undefined,
    minIncreaseRate: undefined
  },
  rules: {
    productName: [{ required: true, message: "商品名称不能为空", trigger: "blur" }],
    categoryId: [{ required: true, message: "请选择商品分类", trigger: "change" }],
    platformId: [{ required: true, message: "请选择来源平台", trigger: "change" }],
    commissionRate: [{ required: true, message: "请输入佣金比例", trigger: "blur" }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询选品列表 */
function getList() {
  loading.value = true;
  // 根据选择的涨幅周期设置对应的查询参数
  const params = { ...queryParams.value };
  if (params.minIncreaseRate) {
    if (increasePeriod.value === '3d') {
      params.minIncreaseRate3d = params.minIncreaseRate;
    } else if (increasePeriod.value === '7d') {
      params.minIncreaseRate7d = params.minIncreaseRate;
    } else if (increasePeriod.value === '15d') {
      params.minIncreaseRate15d = params.minIncreaseRate;
    }
    delete params.minIncreaseRate;
  }
  // 添加日期范围参数
  if (dateRange.value && dateRange.value.length === 2) {
    params.params = params.params || {};
    params.params.beginTime = dateRange.value[0];
    params.params.endTime = dateRange.value[1];
  }

  listProduct(params).then(response => {
    productList.value = response.rows;
    total.value = response.total;
    loading.value = false;
  });
}

/** 查询分类列表 */
function getCategoryList() {
  listCategory({ pageSize: 100 }).then(response => {
    categoryList.value = response.rows;
  });
}

/** 查询平台列表 */
function getPlatformList() {
  listPlatform({ pageSize: 100 }).then(response => {
    platformList.value = response.rows;
  });
}

/** 涨幅周期切换 */
function handlePeriodChange() {
  queryParams.value.minIncreaseRate = undefined;
}

/** 获取涨幅样式类 */
function getIncreaseClass(rate) {
  if (rate >= 25) return 'increase-high';
  if (rate >= 15) return 'increase-medium';
  return 'increase-low';
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef");
  increasePeriod.value = '3d';
  initDefaultDateRange();
  handleQuery();
}

/** 初始化默认日期范围（最近三个月） */
function initDefaultDateRange() {
  const end = new Date();
  const start = new Date();
  start.setMonth(start.getMonth() - 3);
  dateRange.value = [
    start.toISOString().split('T')[0],
    end.toISOString().split('T')[0]
  ];
}

/** 多选框选中数据 */
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.productId);
}

/** 取消按钮 */
function cancel() {
  open.value = false;
  reset();
}

/** 表单重置 */
function reset() {
  form.value = {
    productId: undefined,
    productName: undefined,
    categoryId: undefined,
    platformId: undefined,
    commissionRate: undefined,
    increaseRate3d: undefined,
    increaseRate7d: undefined,
    increaseRate15d: undefined,
    status: "0",
    productUrl: undefined,
    remark: undefined
  };
  proxy.resetForm("productRef");
}

/** 新增按钮操作 */
function handleAdd() {
  reset();
  open.value = true;
  title.value = "添加商品";
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["productRef"].validate(valid => {
    if (valid) {
      // 设置分类和平台名称
      const category = categoryList.value.find(item => item.categoryId === form.value.categoryId);
      const platform = platformList.value.find(item => item.platformId === form.value.platformId);
      form.value.categoryName = category ? category.categoryName : '';
      form.value.platformName = platform ? platform.platformName : '';
      
      if (form.value.productId != undefined) {
        updateProduct(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          getList();
        });
      } else {
        addProduct(form.value).then(response => {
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

/** 打开商品链接 */
function handleOpenLink(row) {
  if (row.productUrl) {
    window.open(row.productUrl, '_blank');
  } else {
    proxy.$modal.msgError("暂无商品链接");
  }
}

getCategoryList();
getPlatformList();
initDefaultDateRange();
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
    font-weight: 600;
    font-size: 16px;
  }
}

.product-name {
  display: flex;
  align-items: center;
  gap: 8px;
  
  .product-icon {
    color: #909399;
  }
}

.commission-rate {
  color: #67c23a;
  font-weight: 500;
}

.increase-high {
  color: #f56c6c;
  font-weight: 500;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
}

.increase-medium {
  color: #e6a23c;
  font-weight: 500;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
}

.increase-low {
  color: #67c23a;
  font-weight: 500;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
}
</style>
