import request from '@/utils/request'

// 获取投放数据分析统计
export function getAnalysisStats(query) {
  return request({
    url: '/shop/data/analysis/stats',
    method: 'get',
    params: query
  })
}

// 获取趋势数据
export function getTrendData(query) {
  return request({
    url: '/shop/data/analysis/trend',
    method: 'get',
    params: query
  })
}

// 获取订单统计数据
export function getOrderStats(query) {
  return request({
    url: '/shop/data/analysis/order/stats',
    method: 'get',
    params: query
  })
}

// 获取订单列表
export function getOrderList(query) {
  return request({
    url: '/shop/data/analysis/order/list',
    method: 'get',
    params: query
  })
}

// 获取收支统计数据
export function getIncomeStats(query) {
  return request({
    url: '/shop/data/analysis/income/stats',
    method: 'get',
    params: query
  })
}

// 获取收支明细列表
export function getIncomeExpenseList(query) {
  return request({
    url: '/shop/data/analysis/income/list',
    method: 'get',
    params: query
  })
}

// 导出订单
export function exportOrder(query) {
  return request({
    url: '/shop/data/analysis/order/export',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}

// 导出收支明细
export function exportIncomeExpense(query) {
  return request({
    url: '/shop/data/analysis/income/export',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
