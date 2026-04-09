import request from '@/utils/request'

// 查询素材列表
export function listMaterial(query) {
  return request({
    url: '/video/material/list',
    method: 'get',
    params: query
  })
}

// 查询素材详细
export function getMaterial(materialId) {
  return request({
    url: '/video/material/' + materialId,
    method: 'get'
  })
}

// 新增素材
export function addMaterial(data) {
  return request({
    url: '/video/material',
    method: 'post',
    data: data
  })
}

// 修改素材
export function updateMaterial(data) {
  return request({
    url: '/video/material',
    method: 'put',
    data: data
  })
}

// 删除素材
export function delMaterial(materialIds) {
  return request({
    url: '/video/material/' + materialIds,
    method: 'delete'
  })
}

// AI分镜素材生成
export function generateShotMaterial(data) {
  return request({
    url: '/video/material/generate/shot',
    method: 'post',
    data: data
  })
}
