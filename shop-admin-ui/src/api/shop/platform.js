import request from '@/utils/request'

// 查询商品来源平台列表
export function listPlatform(query) {
  return request({
    url: '/shop/product/platform/list',
    method: 'get',
    params: query
  })
}

// 查询商品来源平台详细
export function getPlatform(platformId) {
  return request({
    url: '/shop/product/platform/' + platformId,
    method: 'get'
  })
}

// 新增商品来源平台
export function addPlatform(data) {
  return request({
    url: '/shop/product/platform',
    method: 'post',
    data: data
  })
}

// 修改商品来源平台
export function updatePlatform(data) {
  return request({
    url: '/shop/product/platform',
    method: 'put',
    data: data
  })
}

// 删除商品来源平台
export function delPlatform(platformId) {
  return request({
    url: '/shop/product/platform/' + platformId,
    method: 'delete'
  })
}
