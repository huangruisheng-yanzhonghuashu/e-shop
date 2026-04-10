import request from '@/utils/request'

// 查询选品列表
export function listProduct(query) {
  return request({
    url: '/shop/product/list',
    method: 'get',
    params: query
  })
}

// 查询选品详细
export function getProduct(productId) {
  return request({
    url: '/shop/product/' + productId,
    method: 'get'
  })
}

// 新增选品
export function addProduct(data) {
  return request({
    url: '/shop/product',
    method: 'post',
    data: data
  })
}

// 修改选品
export function updateProduct(data) {
  return request({
    url: '/shop/product',
    method: 'put',
    data: data
  })
}

// 删除选品
export function delProduct(productId) {
  return request({
    url: '/shop/product/' + productId,
    method: 'delete'
  })
}

// 导出选品
export function exportProduct(query) {
  return request({
    url: '/shop/product/export',
    method: 'post',
    data: query,
    responseType: 'blob'
  })
}

// 查询商品分类列表
export function listCategory(query) {
  return request({
    url: '/shop/product/category/list',
    method: 'get',
    params: query
  })
}

// 查询商品来源平台列表
export function listPlatform(query) {
  return request({
    url: '/shop/product/platform/list',
    method: 'get',
    params: query
  })
}
