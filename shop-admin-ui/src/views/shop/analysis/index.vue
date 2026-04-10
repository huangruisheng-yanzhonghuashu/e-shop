<template>
  <div class="app-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <div class="header-left">
        <h1 class="page-title">投放数据分析</h1>
        <p class="page-subtitle">查看广告投放效果和收支数据，优化投放策略</p>
      </div>
      <div class="header-right">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :shortcuts="dateShortcuts"
          style="width: 240px"
          @change="handleDateChange"
        />
      </div>
    </div>

    <!-- 统计卡片 -->
    <div class="stat-cards">
      <el-card class="stat-card" shadow="hover">
        <div class="stat-label">总投放金额</div>
        <div class="stat-value">
          <span class="currency">¥</span>
          <span class="amount">{{ formatNumber(statData.totalSpend) }}</span>
        </div>
        <div class="stat-icon blue">
          <el-icon><Money /></el-icon>
        </div>
      </el-card>
      <el-card class="stat-card" shadow="hover">
        <div class="stat-label">平均完播率</div>
        <div class="stat-value">
          <span class="percentage">{{ statData.avgCompletionRate }}%</span>
        </div>
        <div class="stat-icon purple">
          <el-icon><VideoPlay /></el-icon>
        </div>
      </el-card>
      <el-card class="stat-card" shadow="hover">
        <div class="stat-label">总订单量</div>
        <div class="stat-value">
          <span class="number">{{ formatNumber(statData.totalOrders) }}</span>
        </div>
        <div class="stat-icon orange">
          <el-icon><ShoppingCart /></el-icon>
        </div>
      </el-card>
      <el-card class="stat-card" shadow="hover">
        <div class="stat-label">佣金收入</div>
        <div class="stat-value">
          <span class="currency">¥</span>
          <span class="amount">{{ formatNumber(statData.commissionIncome) }}</span>
        </div>
        <div class="stat-icon green">
          <el-icon><TrendCharts /></el-icon>
        </div>
      </el-card>
      <el-card class="stat-card" shadow="hover">
        <div class="stat-label">平均ROI</div>
        <div class="stat-value">
          <span class="percentage">{{ statData.avgRoi }}%</span>
        </div>
        <div class="stat-icon cyan">
          <el-icon><DataLine /></el-icon>
        </div>
      </el-card>
    </div>

    <!-- 标签页 -->
    <el-tabs v-model="activeTab" class="analysis-tabs" @tab-change="handleTabChange">
      <!-- 趋势概览 -->
      <el-tab-pane label="趋势概览" name="trend">
        <el-card class="chart-card">
          <template #header>
            <div class="card-header">
              <div>
                <h3 class="chart-title">投放趋势</h3>
                <p class="chart-subtitle">投放消耗、佣金收入与ROI变化趋势</p>
              </div>
            </div>
          </template>
          <div class="chart-container">
            <div class="chart-legend">
              <span class="legend-item">
                <span class="legend-dot" style="background: #5470c6;"></span>
                投放消耗
              </span>
              <span class="legend-item">
                <span class="legend-dot" style="background: #91cc75;"></span>
                佣金收入
              </span>
              <span class="legend-item">
                <span class="legend-dot" style="background: #fac858;"></span>
                ROI
              </span>
            </div>
            <div ref="trendChartRef" class="trend-chart"></div>
          </div>
        </el-card>
      </el-tab-pane>
      
      <!-- 订单分析 -->
      <el-tab-pane label="订单分析" name="order">
        <!-- 订单统计卡片 -->
        <div class="order-stats">
          <el-card class="order-stat-item" shadow="hover">
            <div class="order-stat-label">总订单数</div>
            <div class="order-stat-value">{{ formatNumber(orderStat.totalOrders) }}</div>
            <div class="order-stat-trend" :class="orderStat.orderTrend >= 0 ? 'up' : 'down'">
              <el-icon><ArrowUp v-if="orderStat.orderTrend >= 0" /><ArrowDown v-else /></el-icon>
              {{ Math.abs(orderStat.orderTrend) }}%
            </div>
          </el-card>
          <el-card class="order-stat-item" shadow="hover">
            <div class="order-stat-label">订单总金额</div>
            <div class="order-stat-value">¥{{ formatNumber(orderStat.totalAmount) }}</div>
            <div class="order-stat-trend" :class="orderStat.amountTrend >= 0 ? 'up' : 'down'">
              <el-icon><ArrowUp v-if="orderStat.amountTrend >= 0" /><ArrowDown v-else /></el-icon>
              {{ Math.abs(orderStat.amountTrend) }}%
            </div>
          </el-card>
          <el-card class="order-stat-item" shadow="hover">
            <div class="order-stat-label">平均客单价</div>
            <div class="order-stat-value">¥{{ formatNumber(orderStat.avgOrderAmount) }}</div>
          </el-card>
          <el-card class="order-stat-item" shadow="hover">
            <div class="order-stat-label">退款订单数</div>
            <div class="order-stat-value">{{ formatNumber(orderStat.refundOrders) }}</div>
            <div class="order-stat-sub">退款率 {{ orderStat.refundRate }}%</div>
          </el-card>
        </div>

        <!-- 订单分析图表和列表 -->
        <el-row :gutter="20" class="order-content">
          <!-- 平台分布图表 -->
          <el-col :span="8">
            <el-card class="chart-card">
              <template #header>
                <div class="card-header">
                  <h3 class="chart-title">平台订单分布</h3>
                </div>
              </template>
              <div ref="platformChartRef" class="platform-chart"></div>
            </el-card>
          </el-col>
          
          <!-- 订单列表 -->
          <el-col :span="16">
            <el-card class="list-card">
              <template #header>
                <div class="card-header">
                  <h3 class="chart-title">订单明细</h3>
                  <el-button type="primary" size="small" @click="exportOrders" v-hasPermi="['data:analysis:export']">导出</el-button>
                </div>
              </template>
              <el-table v-loading="orderLoading" :data="orderList" stripe>
                <el-table-column label="订单编号" prop="orderNo" min-width="140" show-overflow-tooltip />
                <el-table-column label="商品名称" prop="productName" min-width="150" show-overflow-tooltip />
                <el-table-column label="平台" width="100">
                  <template #default="scope">
                    <el-tag :type="getPlatformType(scope.row.platform)" size="small">
                      {{ getPlatformLabel(scope.row.platform) }}
                    </el-tag>
                  </template>
                </el-table-column>
                <el-table-column label="订单金额" prop="orderAmount" width="120" align="right">
                  <template #default="scope">¥{{ scope.row.orderAmount }}</template>
                </el-table-column>
                <el-table-column label="佣金" prop="commissionAmount" width="100" align="right">
                  <template #default="scope">¥{{ scope.row.commissionAmount }}</template>
                </el-table-column>
                <el-table-column label="状态" width="100">
                  <template #default="scope">
                    <el-tag :type="getOrderStatusType(scope.row.orderStatus)" size="small">
                      {{ getOrderStatusLabel(scope.row.orderStatus) }}
                    </el-tag>
                  </template>
                </el-table-column>
                <el-table-column label="下单时间" prop="orderTime" width="160" />
              </el-table>
              <pagination
                v-show="orderTotal > 0"
                :total="orderTotal"
                v-model:page="orderQuery.pageNum"
                v-model:limit="orderQuery.pageSize"
                @pagination="getOrderList"
              />
            </el-card>
          </el-col>
        </el-row>
      </el-tab-pane>
      
      <!-- 收支明细 -->
      <el-tab-pane label="收支明细" name="detail">
        <!-- 收支统计 -->
        <div class="income-stats">
          <el-card class="income-stat-item income" shadow="hover">
            <div class="income-stat-label">总收入</div>
            <div class="income-stat-value">¥{{ formatNumber(incomeStat.totalIncome) }}</div>
          </el-card>
          <el-card class="income-stat-item expense" shadow="hover">
            <div class="income-stat-label">总支出</div>
            <div class="income-stat-value">¥{{ formatNumber(incomeStat.totalExpense) }}</div>
          </el-card>
          <el-card class="income-stat-item balance" shadow="hover">
            <div class="income-stat-label">净收益</div>
            <div class="income-stat-value" :class="incomeStat.netProfit >= 0 ? 'positive' : 'negative'">
              ¥{{ formatNumber(incomeStat.netProfit) }}
            </div>
          </el-card>
        </div>

        <!-- 收支图表和列表 -->
        <el-row :gutter="20" class="detail-content">
          <!-- 收支分类图表 -->
          <el-col :span="8">
            <el-card class="chart-card">
              <template #header>
                <div class="card-header">
                  <h3 class="chart-title">收支分类占比</h3>
                </div>
              </template>
              <div ref="categoryChartRef" class="category-chart"></div>
            </el-card>
          </el-col>
          
          <!-- 收支明细列表 -->
          <el-col :span="16">
            <el-card class="list-card">
              <template #header>
                <div class="card-header">
                  <h3 class="chart-title">收支明细</h3>
                  <div class="header-actions">
                    <el-radio-group v-model="detailType" size="small" @change="getIncomeExpenseList">
                      <el-radio-button label="all">全部</el-radio-button>
                      <el-radio-button label="income">收入</el-radio-button>
                      <el-radio-button label="expense">支出</el-radio-button>
                    </el-radio-group>
                    <el-button type="primary" size="small" @click="exportDetail" v-hasPermi="['data:analysis:export']">导出</el-button>
                  </div>
                </div>
              </template>
              <el-table v-loading="detailLoading" :data="incomeExpenseList" stripe>
                <el-table-column label="类型" width="80">
                  <template #default="scope">
                    <el-tag :type="scope.row.recordType === '1' ? 'success' : 'danger'" size="small">
                      {{ scope.row.recordType === '1' ? '收入' : '支出' }}
                    </el-tag>
                  </template>
                </el-table-column>
                <el-table-column label="分类" width="120">
                  <template #default="scope">
                    {{ getCategoryLabel(scope.row.category) }}
                  </template>
                </el-table-column>
                <el-table-column label="金额" width="120" align="right">
                  <template #default="scope">
                    <span :class="scope.row.recordType === '1' ? 'text-success' : 'text-danger'">
                      {{ scope.row.recordType === '1' ? '+' : '-' }}¥{{ scope.row.amount }}
                    </span>
                  </template>
                </el-table-column>
                <el-table-column label="平台" width="100">
                  <template #default="scope">
                    {{ getPlatformLabel(scope.row.platform) }}
                  </template>
                </el-table-column>
                <el-table-column label="描述" prop="description" min-width="200" show-overflow-tooltip />
                <el-table-column label="日期" prop="recordDate" width="120" />
              </el-table>
              <pagination
                v-show="detailTotal > 0"
                :total="detailTotal"
                v-model:page="detailQuery.pageNum"
                v-model:limit="detailQuery.pageSize"
                @pagination="getIncomeExpenseList"
              />
            </el-card>
          </el-col>
        </el-row>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script setup name="DataAnalysis">
import { ref, reactive, onMounted, onUnmounted, nextTick, getCurrentInstance } from 'vue'
import { Money, VideoPlay, ShoppingCart, TrendCharts, DataLine, ArrowUp, ArrowDown } from '@element-plus/icons-vue'
import * as echarts from 'echarts'
import { getAnalysisStats, getTrendData, getOrderList as getOrderListApi, getIncomeExpenseList as getIncomeExpenseListApi, getOrderStats, getIncomeStats } from '@/api/shop/analysis'
import { parseTime } from '@/utils/ruoyi'

const { proxy } = getCurrentInstance()

// 日期范围
const dateRange = ref([])
const activeTab = ref('trend')
const trendChartRef = ref(null)
const platformChartRef = ref(null)
const categoryChartRef = ref(null)
let trendChart = null
let platformChart = null
let categoryChart = null

// 统计数据
const statData = reactive({
  totalSpend: 0,
  avgCompletionRate: 0.0,
  totalOrders: 0,
  commissionIncome: 0,
  avgRoi: 0.0
})

// 趋势数据
const trendData = ref({
  dates: [],
  spend: [],
  income: [],
  roi: []
})

// 订单统计
const orderStat = reactive({
  totalOrders: 0,
  totalAmount: 0,
  avgOrderAmount: 0,
  refundOrders: 0,
  refundRate: 0,
  orderTrend: 12.5,
  amountTrend: 8.3
})

// 订单列表
const orderLoading = ref(false)
const orderList = ref([])
const orderTotal = ref(0)
const orderQuery = reactive({
  pageNum: 1,
  pageSize: 10
})

// 收支统计
const incomeStat = reactive({
  totalIncome: 0,
  totalExpense: 0,
  netProfit: 0
})

// 收支明细
const detailType = ref('all')
const detailLoading = ref(false)
const incomeExpenseList = ref([])
const detailTotal = ref(0)
const detailQuery = reactive({
  pageNum: 1,
  pageSize: 10
})

// 日期快捷选项
const dateShortcuts = [
  {
    text: '近7天',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    }
  },
  {
    text: '近30天',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    }
  },
  {
    text: '本月',
    value: () => {
      const end = new Date()
      const start = new Date(end.getFullYear(), end.getMonth(), 1)
      return [start, end]
    }
  }
]

// 平台映射
const platformMap = {
  'douyin': { label: '抖音', type: 'primary' },
  'kuaishou': { label: '快手', type: 'warning' },
  'xiaohongshu': { label: '小红书', type: 'danger' }
}

// 订单状态映射
const orderStatusMap = {
  '0': { label: '待支付', type: 'info' },
  '1': { label: '已支付', type: 'warning' },
  '2': { label: '已发货', type: 'primary' },
  '3': { label: '已完成', type: 'success' },
  '4': { label: '已退款', type: 'danger' }
}

// 分类映射
const categoryMap = {
  'ad_spend': '广告投放',
  'commission': '佣金收入',
  'refund': '退款',
  'other': '其他'
}

// 格式化数字
function formatNumber(num) {
  if (num === undefined || num === null) return '0'
  return num.toLocaleString('zh-CN')
}

// 获取平台标签
function getPlatformLabel(platform) {
  return platformMap[platform]?.label || platform
}

// 获取平台类型
function getPlatformType(platform) {
  return platformMap[platform]?.type || ''
}

// 获取订单状态标签
function getOrderStatusLabel(status) {
  return orderStatusMap[status]?.label || status
}

// 获取订单状态类型
function getOrderStatusType(status) {
  return orderStatusMap[status]?.type || ''
}

// 获取分类标签
function getCategoryLabel(category) {
  return categoryMap[category] || category
}

// 初始化日期（默认近7天）
function initDateRange() {
  const end = new Date()
  const start = new Date()
  start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
  dateRange.value = [start, end]
}

// 获取统计数据
async function getStats() {
  try {
    const params = {
      startDate: dateRange.value[0] ? parseTime(dateRange.value[0], '{y}-{m}-{d}') : undefined,
      endDate: dateRange.value[1] ? parseTime(dateRange.value[1], '{y}-{m}-{d}') : undefined
    }
    const res = await getAnalysisStats(params)
    if (res.code === 200 && res.data) {
      Object.assign(statData, res.data)
    }
  } catch (error) {
    console.error('获取统计数据失败', error)
  }
}

// 获取趋势数据
async function getTrend() {
  try {
    const params = {
      startDate: dateRange.value[0] ? parseTime(dateRange.value[0], '{y}-{m}-{d}') : undefined,
      endDate: dateRange.value[1] ? parseTime(dateRange.value[1], '{y}-{m}-{d}') : undefined
    }
    const res = await getTrendData(params)
    if (res.code === 200 && res.data) {
      trendData.value = res.data
    }
  } catch (error) {
    console.error('获取趋势数据失败', error)
  }
  initTrendChart()
}

// 获取订单统计
async function getOrderStatistics() {
  try {
    const params = {
      startDate: dateRange.value[0] ? parseTime(dateRange.value[0], '{y}-{m}-{d}') : undefined,
      endDate: dateRange.value[1] ? parseTime(dateRange.value[1], '{y}-{m}-{d}') : undefined
    }
    const res = await getOrderStats(params)
    if (res.code === 200 && res.data) {
      Object.assign(orderStat, res.data)
    }
  } catch (error) {
    console.error('获取订单统计失败', error)
  }
}

// 获取订单列表
async function getOrderList() {
  orderLoading.value = true
  try {
    const params = {
      ...orderQuery,
      startDate: dateRange.value[0] ? parseTime(dateRange.value[0], '{y}-{m}-{d}') : undefined,
      endDate: dateRange.value[1] ? parseTime(dateRange.value[1], '{y}-{m}-{d}') : undefined
    }
    const res = await getOrderListApi(params)
    if (res.code === 200 && res.rows) {
      orderList.value = res.rows
      orderTotal.value = res.total
    }
  } catch (error) {
    console.error('获取订单列表失败', error)
  } finally {
    orderLoading.value = false
  }
}

// 获取收支统计
async function getIncomeStatistics() {
  try {
    const params = {
      startDate: dateRange.value[0] ? parseTime(dateRange.value[0], '{y}-{m}-{d}') : undefined,
      endDate: dateRange.value[1] ? parseTime(dateRange.value[1], '{y}-{m}-{d}') : undefined
    }
    const res = await getIncomeStats(params)
    if (res.code === 200 && res.data) {
      Object.assign(incomeStat, res.data)
    }
  } catch (error) {
    console.error('获取收支统计失败', error)
  }
}

// 获取收支明细列表
async function getIncomeExpenseList() {
  detailLoading.value = true
  try {
    const params = {
      ...detailQuery,
      recordType: detailType.value === 'all' ? undefined : (detailType.value === 'income' ? '1' : '2'),
      startDate: dateRange.value[0] ? parseTime(dateRange.value[0], '{y}-{m}-{d}') : undefined,
      endDate: dateRange.value[1] ? parseTime(dateRange.value[1], '{y}-{m}-{d}') : undefined
    }
    const res = await getIncomeExpenseListApi(params)
    if (res.code === 200 && res.rows) {
      incomeExpenseList.value = res.rows
      detailTotal.value = res.total
    }
  } catch (error) {
    console.error('获取收支明细失败', error)
  } finally {
    detailLoading.value = false
  }
}

// 初始化趋势图表
function initTrendChart() {
  if (!trendChartRef.value) return
  
  if (trendChart) {
    trendChart.dispose()
  }
  
  trendChart = echarts.init(trendChartRef.value)
  
  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: trendData.value.dates,
      axisLine: { lineStyle: { color: '#dcdfe6' } },
      axisLabel: { color: '#606266' }
    },
    yAxis: [
      {
        type: 'value',
        name: '金额 (元)',
        position: 'left',
        axisLine: { show: true, lineStyle: { color: '#dcdfe6' } },
        axisLabel: { color: '#606266', formatter: '¥{value}' },
        splitLine: { lineStyle: { color: '#ebeef5' } }
      },
      {
        type: 'value',
        name: 'ROI',
        position: 'right',
        axisLine: { show: true, lineStyle: { color: '#dcdfe6' } },
        axisLabel: { color: '#606266', formatter: '{value}%' },
        splitLine: { show: false }
      }
    ],
    series: [
      {
        name: '投放消耗',
        type: 'line',
        smooth: true,
        data: trendData.value.spend,
        itemStyle: { color: '#5470c6' },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(84, 112, 198, 0.3)' },
            { offset: 1, color: 'rgba(84, 112, 198, 0.05)' }
          ])
        }
      },
      {
        name: '佣金收入',
        type: 'line',
        smooth: true,
        data: trendData.value.income,
        itemStyle: { color: '#91cc75' },
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(145, 204, 117, 0.3)' },
            { offset: 1, color: 'rgba(145, 204, 117, 0.05)' }
          ])
        }
      },
      {
        name: 'ROI',
        type: 'line',
        smooth: true,
        yAxisIndex: 1,
        data: trendData.value.roi,
        itemStyle: { color: '#fac858' }
      }
    ]
  }
  
  trendChart.setOption(option)
}

// 初始化平台分布图表
function initPlatformChart() {
  if (!platformChartRef.value) return
  
  if (platformChart) {
    platformChart.dispose()
  }
  
  platformChart = echarts.init(platformChartRef.value)
  
  const option = {
    tooltip: { trigger: 'item' },
    legend: { bottom: '5%' },
    series: [
      {
        name: '订单分布',
        type: 'pie',
        radius: ['40%', '70%'],
        center: ['50%', '45%'],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 10,
          borderColor: '#fff',
          borderWidth: 2
        },
        label: { show: false },
        emphasis: {
          label: { show: true, fontSize: 16, fontWeight: 'bold' }
        },
        data: [
          { value: 45, name: '抖音', itemStyle: { color: '#409EFF' } },
          { value: 30, name: '快手', itemStyle: { color: '#FF9400' } },
          { value: 25, name: '小红书', itemStyle: { color: '#FF4D4F' } }
        ]
      }
    ]
  }
  
  platformChart.setOption(option)
}

// 初始化分类占比图表
function initCategoryChart() {
  if (!categoryChartRef.value) return
  
  if (categoryChart) {
    categoryChart.dispose()
  }
  
  categoryChart = echarts.init(categoryChartRef.value)
  
  const option = {
    tooltip: { trigger: 'item' },
    legend: { bottom: '5%' },
    series: [
      {
        name: '收支分类',
        type: 'pie',
        radius: '60%',
        center: ['50%', '45%'],
        data: [
          { value: 55, name: '佣金收入', itemStyle: { color: '#67C23A' } },
          { value: 35, name: '广告投放', itemStyle: { color: '#F56C6C' } },
          { value: 10, name: '其他', itemStyle: { color: '#909399' } }
        ]
      }
    ]
  }
  
  categoryChart.setOption(option)
}

// 导出订单
function exportOrders() {
  proxy.$modal.msgSuccess('订单导出功能开发中')
}

// 导出明细
function exportDetail() {
  proxy.$modal.msgSuccess('明细导出功能开发中')
}

// 日期改变
function handleDateChange() {
  getStats()
  if (activeTab.value === 'trend') {
    getTrend()
  } else if (activeTab.value === 'order') {
    getOrderStatistics()
    getOrderList()
  } else if (activeTab.value === 'detail') {
    getIncomeStatistics()
    getIncomeExpenseList()
  }
}

// 标签页切换
function handleTabChange(tab) {
  nextTick(() => {
    if (tab === 'trend') {
      getTrend()
    } else if (tab === 'order') {
      getOrderStatistics()
      getOrderList()
      initPlatformChart()
    } else if (tab === 'detail') {
      getIncomeStatistics()
      getIncomeExpenseList()
      initCategoryChart()
    }
  })
}

// 窗口大小改变时重新渲染图表
function handleResize() {
  trendChart?.resize()
  platformChart?.resize()
  categoryChart?.resize()
}

onMounted(() => {
  initDateRange()
  getStats()
  getTrend()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  trendChart?.dispose()
  platformChart?.dispose()
  categoryChart?.dispose()
})
</script>

<style scoped lang="scss">
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 20px;

  .header-left {
    .page-title {
      font-size: 20px;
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

  .header-right {
    display: flex;
    align-items: center;
  }
}

.stat-cards {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 16px;
  margin-bottom: 20px;

  @media (max-width: 1400px) { grid-template-columns: repeat(3, 1fr); }
  @media (max-width: 992px) { grid-template-columns: repeat(2, 1fr); }
  @media (max-width: 576px) { grid-template-columns: 1fr; }

  .stat-card {
    position: relative;
    border-radius: 8px;
    overflow: hidden;

    :deep(.el-card__body) {
      padding: 20px;
    }

    .stat-label {
      font-size: 14px;
      color: #606266;
      margin-bottom: 8px;
    }

    .stat-value {
      display: flex;
      align-items: baseline;
      gap: 2px;

      .currency {
        font-size: 16px;
        color: #303133;
        font-weight: 500;
      }

      .amount, .percentage, .number {
        font-size: 28px;
        font-weight: 600;
        color: #303133;
      }
    }

    .stat-icon {
      position: absolute;
      top: 20px;
      right: 20px;
      width: 40px;
      height: 40px;
      border-radius: 8px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 20px;

      &.blue { background: rgba(64, 158, 255, 0.1); color: #409eff; }
      &.purple { background: rgba(178, 142, 255, 0.1); color: #b28eff; }
      &.orange { background: rgba(255, 148, 0, 0.1); color: #ff9400; }
      &.green { background: rgba(103, 194, 58, 0.1); color: #67c23a; }
      &.cyan { background: rgba(0, 200, 200, 0.1); color: #00c8c8; }
    }
  }
}

.analysis-tabs {
  :deep(.el-tabs__header) {
    margin-bottom: 20px;
  }

  :deep(.el-tabs__nav-wrap::after) {
    height: 1px;
    background-color: #e4e7ed;
  }

  :deep(.el-tabs__item) {
    font-size: 14px;
    color: #606266;

    &.is-active {
      color: #409eff;
      font-weight: 500;
    }
  }
}

.chart-card {
  :deep(.el-card__header) {
    padding: 16px 20px;
    border-bottom: 1px solid #ebeef5;
  }

  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;

    .chart-title {
      font-size: 16px;
      font-weight: 600;
      color: #303133;
      margin: 0;
    }

    .chart-subtitle {
      font-size: 13px;
      color: #909399;
      margin: 4px 0 0 0;
    }

    .header-actions {
      display: flex;
      gap: 12px;
      align-items: center;
    }
  }

  .chart-container {
    padding: 20px 0;

    .chart-legend {
      display: flex;
      justify-content: center;
      gap: 24px;
      margin-bottom: 16px;

      .legend-item {
        display: flex;
        align-items: center;
        gap: 6px;
        font-size: 13px;
        color: #606266;

        .legend-dot {
          width: 10px;
          height: 10px;
          border-radius: 2px;
        }
      }
    }

    .trend-chart {
      width: 100%;
      height: 320px;
    }
  }

  .platform-chart, .category-chart {
    width: 100%;
    height: 280px;
  }
}

.list-card {
  :deep(.el-card__header) {
    padding: 16px 20px;
    border-bottom: 1px solid #ebeef5;
  }

  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;

    .chart-title {
      font-size: 16px;
      font-weight: 600;
      color: #303133;
      margin: 0;
    }

    .header-actions {
      display: flex;
      gap: 12px;
      align-items: center;
    }
  }
}

// 订单统计
.order-stats {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 16px;
  margin-bottom: 20px;

  @media (max-width: 1200px) { grid-template-columns: repeat(2, 1fr); }
  @media (max-width: 576px) { grid-template-columns: 1fr; }

  .order-stat-item {
    :deep(.el-card__body) {
      padding: 20px;
      text-align: center;
    }

    .order-stat-label {
      font-size: 14px;
      color: #606266;
      margin-bottom: 8px;
    }

    .order-stat-value {
      font-size: 24px;
      font-weight: 600;
      color: #303133;
      margin-bottom: 8px;
    }

    .order-stat-trend {
      font-size: 12px;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 4px;

      &.up { color: #67c23a; }
      &.down { color: #f56c6c; }
    }

    .order-stat-sub {
      font-size: 12px;
      color: #909399;
    }
  }
}

.order-content, .detail-content {
  margin-top: 0;
}

// 收支统计
.income-stats {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
  margin-bottom: 20px;

  @media (max-width: 992px) { grid-template-columns: 1fr; }

  .income-stat-item {
    :deep(.el-card__body) {
      padding: 20px;
      text-align: center;
    }

    .income-stat-label {
      font-size: 14px;
      color: #606266;
      margin-bottom: 8px;
    }

    .income-stat-value {
      font-size: 28px;
      font-weight: 600;

      &.positive { color: #67c23a; }
      &.negative { color: #f56c6c; }
    }

    &.income {
      border-top: 3px solid #67c23a;
    }

    &.expense {
      border-top: 3px solid #f56c6c;
    }

    &.balance {
      border-top: 3px solid #409eff;
    }
  }
}

.text-success {
  color: #67c23a;
}

.text-danger {
  color: #f56c6c;
}
</style>
