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
        <el-form-item label="订单编号" prop="orderNo">
          <el-input v-model="queryParams.orderNo" placeholder="请输入订单编号" clearable style="width: 180px" @keyup.enter="handleQuery" />
        </el-form-item>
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
        <el-form-item label="商品名称" prop="productName">
          <el-input v-model="queryParams.productName" placeholder="请输入商品名称" clearable style="width: 180px" @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="订单状态" prop="orderStatus">
          <el-select v-model="queryParams.orderStatus" placeholder="请选择订单状态" clearable style="width: 130px">
            <el-option label="待结算" value="0" />
            <el-option label="已结算" value="1" />
            <el-option label="已退款" value="2" />
          </el-select>
        </el-form-item>
        <el-form-item label="下单时间" prop="orderTimeRange">
          <el-date-picker
            v-model="queryParams.orderTimeRange"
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

    <!-- 统计卡片 -->
    <el-row :gutter="15" class="statistics-row" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-label">订单总数</div>
          <div class="stat-value">{{ statistics.totalCount }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-label">订单总金额</div>
          <div class="stat-value">¥{{ formatAmount(statistics.totalAmount) }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-label">佣金总金额</div>
          <div class="stat-value" style="color: #f56c6c;">¥{{ formatAmount(statistics.totalCommission) }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-label">待结算订单</div>
          <div class="stat-value" style="color: #e6a23c;">{{ statistics.pendingCount }}</div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 订单列表 -->
    <el-card class="list-card">
      <template #header>
        <div class="card-header">
          <span>订单列表</span>
        </div>
      </template>

      <!-- 操作按钮栏 -->
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['talent:order:add']">新增订单</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="success" plain icon="Check" :disabled="multiple" @click="handleBatchSettle" v-hasPermi="['talent:order:settle']">批量结算</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['talent:order:export']">导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <!-- 数据表格 -->
      <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="订单编号" align="center" prop="orderNo" width="180" :show-overflow-tooltip="true" />
        <el-table-column label="达人" align="center" prop="talentName" width="120" />
        <el-table-column label="商品名称" align="left" prop="productName" min-width="200" :show-overflow-tooltip="true" />
        <el-table-column label="订单金额" align="center" prop="orderAmount" width="100">
          <template #default="{ row }">
            <span style="color: #f56c6c; font-weight: bold;">¥{{ row.orderAmount }}</span>
          </template>
        </el-table-column>
        <el-table-column label="佣金" align="center" width="120">
          <template #default="{ row }">
            <div style="color: #67c23a;">¥{{ row.commissionAmount }}</div>
            <div style="font-size: 12px; color: #909399;">{{ row.commissionRate }}%</div>
          </template>
        </el-table-column>
        <el-table-column label="订单状态" align="center" prop="orderStatus" width="100">
          <template #default="{ row }">
            <el-tag :type="row.orderStatus === '0' ? 'warning' : row.orderStatus === '1' ? 'success' : 'info'">
              {{ row.orderStatus === '0' ? '待结算' : row.orderStatus === '1' ? '已结算' : '已退款' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="下单时间" align="center" prop="orderTime" width="150">
          <template #default="{ row }">
            <span>{{ parseTime(row.orderTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="结算时间" align="center" prop="settleTime" width="150">
          <template #default="{ row }">
            <span v-if="row.settleTime">{{ parseTime(row.settleTime) }}</span>
            <span v-else class="text-muted">-</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
          <template #default="{ row }">
            <el-button 
              v-if="row.orderStatus === '0'" 
              link
              type="primary" 
              icon="Check" 
              @click="handleSettle(row)" 
              v-hasPermi="['talent:order:settle']"
            >结算</el-button>
            <el-button link type="primary" icon="Edit" @click="handleUpdate(row)" v-hasPermi="['talent:order:edit']">修改</el-button>
            <el-button link type="primary" icon="Delete" @click="handleDelete(row)" v-hasPermi="['talent:order:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <!-- 添加或修改订单对话框 -->
    <el-dialog :title="title" v-model="open" width="650px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="订单编号" prop="orderNo">
          <el-input v-model="form.orderNo" placeholder="请输入订单编号" :disabled="form.orderId != null" />
        </el-form-item>
        <el-form-item label="选择达人" prop="talentId">
          <el-select v-model="form.talentId" placeholder="请选择达人" style="width: 100%" filterable @change="handleTalentChange">
            <el-option
              v-for="item in talentOptions"
              :key="item.talentId"
              :label="item.talentName"
              :value="item.talentId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="商品名称" prop="productName">
          <el-input v-model="form.productName" placeholder="请输入商品名称" />
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="商品ID" prop="productId">
              <el-input-number v-model="form.productId" :min="1" placeholder="商品ID" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="平台订单ID" prop="platformOrderId">
              <el-input v-model="form.platformOrderId" placeholder="第三方平台订单号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="订单金额" prop="orderAmount">
              <el-input-number v-model="form.orderAmount" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="佣金比例" prop="commissionRate">
              <el-input-number v-model="form.commissionRate" :min="0" :max="100" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="佣金金额" prop="commissionAmount">
              <el-input-number v-model="form.commissionAmount" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="订单状态" prop="orderStatus">
          <el-radio-group v-model="form.orderStatus">
            <el-radio label="0">待结算</el-radio>
            <el-radio label="1">已结算</el-radio>
            <el-radio label="2">已退款</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="下单时间" prop="orderTime">
              <el-date-picker v-model="form.orderTime" type="datetime" placeholder="选择下单时间" style="width: 100%" value-format="YYYY-MM-DD HH:mm:ss" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结算时间" prop="settleTime">
              <el-date-picker v-model="form.settleTime" type="datetime" placeholder="选择结算时间" style="width: 100%" value-format="YYYY-MM-DD HH:mm:ss" />
            </el-form-item>
          </el-col>
        </el-row>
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
import { listTalentOrder, getTalentOrder, addTalentOrder, updateTalentOrder, delTalentOrder, exportTalentOrder, settleOrder, settleBatch } from '@/api/talent/order'
import { listAllTalent } from '@/api/talent/talent'

export default {
  name: 'TalentOrder',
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
      // 订单表格数据
      orderList: [],
      // 达人选项
      talentOptions: [],
      // 统计数据
      statistics: {
        totalCount: 0,
        totalAmount: 0,
        totalCommission: 0,
        pendingCount: 0
      },
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNo: undefined,
        talentId: undefined,
        productName: undefined,
        orderStatus: undefined,
        orderTimeRange: []
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        orderNo: [{ required: true, message: '订单编号不能为空', trigger: 'blur' }],
        talentId: [{ required: true, message: '请选择达人', trigger: 'change' }],
        productName: [{ required: true, message: '商品名称不能为空', trigger: 'blur' }],
        productId: [{ required: true, message: '商品ID不能为空', trigger: 'blur' }],
        orderAmount: [{ required: true, message: '订单金额不能为空', trigger: 'blur' }],
        orderStatus: [{ required: true, message: '请选择订单状态', trigger: 'change' }],
        orderTime: [{ required: true, message: '下单时间不能为空', trigger: 'change' }]
      }
    }
  },
  created() {
    this.getList()
    this.getTalentOptions()
  },
  methods: {
    /** 查询订单列表 */
    getList() {
      this.loading = true
      // 处理时间范围参数
      const params = { ...this.queryParams }
      if (params.orderTimeRange && params.orderTimeRange.length === 2) {
        params.beginOrderTime = params.orderTimeRange[0]
        params.endOrderTime = params.orderTimeRange[1]
      }
      listTalentOrder(params).then(response => {
        this.orderList = response.data
        this.total = response.total
        this.loading = false
        this.calculateStatistics()
      })
    },
    /** 获取达人选项 */
    getTalentOptions() {
      listAllTalent().then(response => {
        this.talentOptions = response.data || []
      })
    },
    /** 计算统计数据 */
    calculateStatistics() {
      this.statistics.totalCount = this.total
      this.statistics.totalAmount = this.orderList.reduce((sum, item) => sum + (parseFloat(item.orderAmount) || 0), 0)
      this.statistics.totalCommission = this.orderList.reduce((sum, item) => sum + (parseFloat(item.commissionAmount) || 0), 0)
      this.statistics.pendingCount = this.orderList.filter(item => item.orderStatus === '0').length
    },
    /** 格式化金额 */
    formatAmount(amount) {
      if (!amount) return '0.00'
      return parseFloat(amount).toFixed(2)
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.queryParams.orderTimeRange = []
      this.handleQuery()
    },
    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.orderId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 达人选择变化 */
    handleTalentChange(talentId) {
      const talent = this.talentOptions.find(item => item.talentId === talentId)
      if (talent) {
        this.form.talentName = talent.talentName
      }
    },
    /** 取消按钮 */
    cancel() {
      this.open = false
      this.reset()
    },
    /** 表单重置 */
    reset() {
      this.form = {
        orderId: undefined,
        orderNo: undefined,
        talentId: undefined,
        talentName: undefined,
        productId: undefined,
        productName: undefined,
        platformOrderId: undefined,
        orderAmount: 0,
        commissionAmount: 0,
        commissionRate: 0,
        orderStatus: '0',
        orderTime: undefined,
        settleTime: undefined,
        remark: undefined
      }
      this.resetForm('form')
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加达人订单'
      // 生成默认订单号
      this.form.orderNo = 'TD' + new Date().getTime()
      this.form.orderTime = this.parseTime(new Date())
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const orderId = row.orderId || this.ids[0]
      getTalentOrder(orderId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改达人订单'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          if (this.form.orderId != null) {
            updateTalentOrder(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addTalentOrder(this.form).then(response => {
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
      const orderIds = row.orderId || this.ids
      this.$modal.confirm('是否确认删除订单编号为"' + orderIds + '"的数据项？').then(() => {
        return delTalentOrder(orderIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    /** 结算按钮操作 */
    handleSettle(row) {
      this.$modal.confirm('确认结算该订单？结算后佣金将计入达人账户').then(function () {
        return settleOrder(row.orderId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('结算成功')
      }).catch(() => {})
    },
    /** 批量结算 */
    handleBatchSettle() {
      const orderIds = this.ids
      this.$modal.confirm('确认批量结算选中的 ' + orderIds.length + ' 个订单？').then(() => {
        return settleBatch(orderIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('批量结算成功')
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('/talent/order/export', {
        ...this.queryParams
      }, `talent_order_${new Date().getTime()}.xlsx`)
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

  .statistics-row {
    .stat-card {
      text-align: center;
      
      .stat-label {
        font-size: 14px;
        color: #909399;
        margin-bottom: 8px;
      }
      
      .stat-value {
        font-size: 24px;
        font-weight: bold;
        color: #303133;
      }
    }
  }
  
  .text-muted {
    color: #909399;
  }
}
</style>
