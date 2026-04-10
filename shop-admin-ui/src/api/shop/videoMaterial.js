import request from '@/utils/request'

// 查询视频素材列表
export function listMaterial(query) {
  return request({
    url: '/video/material/list',
    method: 'get',
    params: query
  })
}

// 查询视频素材详细
export function getMaterial(materialId) {
  return request({
    url: '/video/material/' + materialId,
    method: 'get'
  })
}

// 新增视频素材
export function addMaterial(data) {
  return request({
    url: '/video/material',
    method: 'post',
    data: data
  })
}

// 修改视频素材
export function updateMaterial(data) {
  return request({
    url: '/video/material',
    method: 'put',
    data: data
  })
}

// 删除视频素材
export function delMaterial(materialId) {
  return request({
    url: '/video/material/' + materialId,
    method: 'delete'
  })
}

// 导出视频素材
export function exportMaterial(query) {
  return request({
    url: '/video/material/export',
    method: 'post',
    data: query,
    responseType: 'blob'
  })
}
