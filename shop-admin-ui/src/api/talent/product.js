import request from '@/utils/request'

// 查询达人选品关联列表
export function listTalentProduct(query) {
  return request({
    url: '/talent/product/list',
    method: 'get',
    params: query
  })
}

// 查询达人选品关联详细
export function getTalentProduct(id) {
  return request({
    url: '/talent/product/' + id,
    method: 'get'
  })
}

// 新增达人选品关联
export function addTalentProduct(data) {
  return request({
    url: '/talent/product',
    method: 'post',
    data: data
  })
}

// 修改达人选品关联
export function updateTalentProduct(data) {
  return request({
    url: '/talent/product',
    method: 'put',
    data: data
  })
}

// 删除达人选品关联
export function delTalentProduct(id) {
  return request({
    url: '/talent/product/' + id,
    method: 'delete'
  })
}

// 批量删除达人选品关联
export function delTalentProducts(ids) {
  return request({
    url: '/talent/product/' + ids.join(','),
    method: 'delete'
  })
}
