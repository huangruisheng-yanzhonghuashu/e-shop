import request from '@/utils/request'

// 查询生成视频列表
export function listGenerated(query) {
  return request({
    url: '/video/generated/list',
    method: 'get',
    params: query
  })
}

// 查询生成视频详细
export function getGenerated(videoId) {
  return request({
    url: '/video/generated/' + videoId,
    method: 'get'
  })
}

// 新增生成视频
export function addGenerated(data) {
  return request({
    url: '/video/generated',
    method: 'post',
    data: data
  })
}

// 修改生成视频
export function updateGenerated(data) {
  return request({
    url: '/video/generated',
    method: 'put',
    data: data
  })
}

// 删除生成视频
export function delGenerated(videoId) {
  return request({
    url: '/video/generated/' + videoId,
    method: 'delete'
  })
}

// 导出生成视频
export function exportGenerated(query) {
  return request({
    url: '/video/generated/export',
    method: 'post',
    data: query,
    responseType: 'blob'
  })
}
