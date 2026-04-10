import request from '@/utils/request'

// 查询达人带货订单列表
export function listTalentOrder(query) {
  return request({
    url: '/talent/order/list',
    method: 'get',
    params: query
  })
}

// 查询达人带货订单详细
export function getTalentOrder(orderId) {
  return request({
    url: '/talent/order/' + orderId,
    method: 'get'
  })
}

// 新增达人带货订单
export function addTalentOrder(data) {
  return request({
    url: '/talent/order',
    method: 'post',
    data: data
  })
}

// 修改达人带货订单
export function updateTalentOrder(data) {
  return request({
    url: '/talent/order',
    method: 'put',
    data: data
  })
}

// 删除达人带货订单
export function delTalentOrder(orderId) {
  return request({
    url: '/talent/order/' + orderId,
    method: 'delete'
  })
}

// 导出达人带货订单
export function exportTalentOrder(query) {
  return request({
    url: '/talent/order/export',
    method: 'post',
    data: query
  })
}

// 结算订单
export function settleOrder(orderId) {
  return request({
    url: '/talent/order/settle/' + orderId,
    method: 'put'
  })
}

// 批量结算订单
export function settleBatch(orderIds) {
  return request({
    url: '/talent/order/settleBatch',
    method: 'put',
    data: orderIds
  })
}
