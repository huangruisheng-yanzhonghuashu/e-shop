<template>
  <div class="app-container">
    <!-- 筛选条件 -->
    <el-card class="filter-card">
      <template #header>
        <div class="card-header">
          <el-icon><Filter /></el-icon>
          <span>筛选条件</span>
        </div>
      </template>
      <el-form :model="queryParams" ref="queryForm" :inline="true" label-width="100px">
        <el-form-item label="达人" prop="talentId">
          <el-select v-model="queryParams.talentId" placeholder="请选择达人" clearable filterable style="width: 180px">
            <el-option
              v-for="item in talentOptions"
              :key="item.talentId"
              :label="item.talentName"
              :value="item.talentId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="商品ID" prop="productId">
          <el-input v-model="queryParams.productId" placeholder="请输入商品ID" clearable style="width: 180px" @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="推广状态" prop="promoteStatus">
          <el-select v-model="queryParams.promoteStatus" placeholder="请选择推广状态" clearable style="width: 130px">
            <el-option label="推广中" value="0" />
            <el-option label="已暂停" value="1" />
            <el-option label="已结束" value="2" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          <el-button type="primary" icon="Search" @click="handleQuery">筛选</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 选品列表 -->
    <el-card class="list-card">
      <template #header>
        <div class="card-header">
          <span>选品列表</span>
        </div>
      </template>

      <!-- 操作按钮栏 -->
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['talent:product:add']">新增选品</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate" v-hasPermi="['talent:product:edit']">修改</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete" v-hasPermi="['talent:product:remove']">删除</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <!-- 数据表格 -->
      <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="ID" align="center" prop="id" width="60" />
        <el-table-column label="达人" align="center" prop="talent.talentName" width="120">
          <template #default="{ row }">
            <span>{{ row.talent ? row.talent.talentName : '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="商品信息" align="left" min-width="200">
          <template #default="{ row }">
            <div class="product-info">
              <el-image 
                v-if="row.product && row.product.imageUrl" 
                :src="row.product.imageUrl" 
                class="product-image"
                :preview-src-list="[row.product.imageUrl]"
              />
              <div class="product-detail">
                <div class="product-name">{{ row.product ? row.product.productName : '商品ID: ' + row.productId }}</div>
                <div class="product-price" v-if="row.product">原价: ¥{{ row.product.currentPrice }}</div>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="自定义售价" align="center" prop="customPrice" width="100">
          <template #default="{ row }">
            <span v-if="row.customPrice">¥{{ row.customPrice }}</span>
            <span v-else class="text-muted">-</span>
          </template>
        </el-table-column>
        <el-table-column label="自定义佣金" align="center" prop="customCommission" width="100">
          <template #default="{ row }">
            <span v-if="row.customCommission">{{ row.customCommission }}%</span>
            <span v-else class="text-muted">-</span>
          </template>
        </el-table-column>
        <el-table-column label="推广状态" align="center" prop="promoteStatus" width="100">
          <template #default="{ row }">
            <el-tag :type="row.promoteStatus === '0' ? 'success' : row.promoteStatus === '1' ? 'warning' : 'info'">
              {{ row.promoteStatus === '0' ? '推广中' : row.promoteStatus === '1' ? '已暂停' : '已结束' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="推广时间" align="center" width="180">
          <template #default="{ row }">
            <div v-if="row.promoteStartTime">
              {{ parseTime(row.promoteStartTime, '{y}-{m}-{d}') }}
              <span v-if="row.promoteEndTime"> ~ {{ parseTime(row.promoteEndTime, '{y}-{m}-{d}') }}</span>
            </div>
            <span v-else class="text-muted">-</span>
          </template>
        </el-table-column>
        <el-table-column label="销量" align="center" prop="salesCount" width="80" />
        <el-table-column label="创建时间" align="center" prop="createTime" width="150">
          <template #default="{ row }">
            <span>{{ parseTime(row.createTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
          <template #default="{ row }">
            <el-button link type="primary" icon="Edit" @click="handleUpdate(row)" v-hasPermi="['talent:product:edit']">修改</el-button>
            <el-button link type="primary" icon="Delete" @click="handleDelete(row)" v-hasPermi="['talent:product:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <!-- 添加或修改选品对话框 -->
    <el-dialog :title="title" v-model="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="选择达人" prop="talentId">
          <el-select v-model="form.talentId" placeholder="请选择达人" style="width: 100%" filterable :disabled="form.id != null">
            <el-option
              v-for="item in talentOptions"
              :key="item.talentId"
              :label="item.talentName + ' (' + (item.platformType === 'douyin' ? '抖音' : item.platformType === 'kuaishou' ? '快手' : '小红书') + ')'"
              :value="item.talentId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="选择商品" prop="productId">
          <el-select v-model="form.productId" placeholder="请输入商品ID" style="width: 100%" filterable :disabled="form.id != null">
            <el-option
              v-for="item in productOptions"
              :key="item.productId"
              :label="item.productName + ' (¥' + item.currentPrice + ')'"
              :value="item.productId"
            />
          </el-select>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="自定义售价" prop="customPrice">
              <el-input-number v-model="form.customPrice" :min="0" :precision="2" placeholder="留空使用原价" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="自定义佣金" prop="customCommission">
              <el-input-number v-model="form.customCommission" :min="0" :max="100" :precision="2" placeholder="%" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="推广状态" prop="promoteStatus">
          <el-radio-group v-model="form.promoteStatus">
            <el-radio label="0">推广中</el-radio>
            <el-radio label="1">已暂停</el-radio>
            <el-radio label="2">已结束</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="推广时间" prop="promoteTimeRange">
          <el-date-picker
            v-model="form.promoteTimeRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注内容" />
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

<script>
import { listTalentProduct, getTalentProduct, addTalentProduct, updateTalentProduct, delTalentProduct } from '@/api/talent/product'
import { listAllTalent } from '@/api/talent/talent'
import { listProduct } from '@/api/shop/product'

export default {
  name: 'TalentProduct',
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 选品表格数据
      productList: [],
      // 达人选项
      talentOptions: [],
      // 商品选项
      productOptions: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        talentId: undefined,
        productId: undefined,
        promoteStatus: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        talentId: [{ required: true, message: '请选择达人', trigger: 'change' }],
        productId: [{ required: true, message: '请选择商品', trigger: 'change' }],
        promoteStatus: [{ required: true, message: '请选择推广状态', trigger: 'change' }]
      }
    }
  },
  created() {
    this.getList()
    this.getTalentOptions()
    this.getProductOptions()
  },
  methods: {
    /** 查询选品列表 */
    getList() {
      this.loading = true
      listTalentProduct(this.queryParams).then(response => {
        this.productList = response.data
        this.total = response.total
        this.loading = false
      })
    },
    /** 获取达人选项 */
    getTalentOptions() {
      listAllTalent().then(response => {
        this.talentOptions = response.data || []
      })
    },
    /** 获取商品选项 */
    getProductOptions() {
      const params = { pageNum: 1, pageSize: 1000, status: '0' }
      listProduct(params).then(response => {
        this.productOptions = response.data || []
      })
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 取消按钮 */
    cancel() {
      this.open = false
      this.reset()
    },
    /** 表单重置 */
    reset() {
      this.form = {
        id: undefined,
        talentId: undefined,
        productId: undefined,
        customPrice: undefined,
        customCommission: undefined,
        promoteStatus: '0',
        promoteTimeRange: [],
        promoteStartTime: undefined,
        promoteEndTime: undefined,
        remark: undefined
      }
      this.resetForm('form')
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加达人选品'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getTalentProduct(id).then(response => {
        this.form = response.data
        // 处理时间范围
        if (this.form.promoteStartTime && this.form.promoteEndTime) {
          this.form.promoteTimeRange = [
            this.parseTime(this.form.promoteStartTime, '{y}-{m}-{d}'),
            this.parseTime(this.form.promoteEndTime, '{y}-{m}-{d}')
          ]
        }
        this.open = true
        this.title = '修改达人选品'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          // 处理时间范围
          if (this.form.promoteTimeRange && this.form.promoteTimeRange.length === 2) {
            this.form.promoteStartTime = this.form.promoteTimeRange[0] + ' 00:00:00'
            this.form.promoteEndTime = this.form.promoteTimeRange[1] + ' 23:59:59'
          }
          if (this.form.id != null) {
            updateTalentProduct(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addTalentProduct(this.form).then(response => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除该选品关联？').then(function () {
        return delTalentProduct(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    }
  }
}
</script>

<style lang="scss" scoped>
.app-container {
  .filter-card {
    margin-bottom: 20px;
  }

  .card-header {
    display: flex;
    align-items: center;
    font-weight: 600;

    .el-icon {
      margin-right: 8px;
      font-size: 16px;
    }
  }

  .product-info {
    display: flex;
    align-items: center;
    padding: 5px 0;
    
    .product-image {
      width: 50px;
      height: 50px;
      border-radius: 4px;
      margin-right: 10px;
      flex-shrink: 0;
    }
    
    .product-detail {
      flex: 1;
      min-width: 0;
      
      .product-name {
        font-size: 14px;
        color: #303133;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
      
      .product-price {
        font-size: 12px;
        color: #909399;
        margin-top: 4px;
      }
    }
  }
  
  .text-muted {
    color: #909399;
  }
}
</style>
