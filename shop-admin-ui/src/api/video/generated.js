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

// 删除生成视频
export function delGenerated(videoIds) {
  return request({
    url: '/video/generated/' + videoIds,
    method: 'delete'
  })
}

// 导入视频
export function importVideo(data) {
  return request({
    url: '/video/generated/import',
    method: 'post',
    data: data
  })
}

// AI分镜素材生成
export function generateShot(data) {
  return request({
    url: '/video/generated/generate/shot',
    method: 'post',
    data: data
  })
}

// AI视频脚本生成
export function generateScript(data) {
  return request({
    url: '/video/generated/generate/script',
    method: 'post',
    data: data
  })
}
