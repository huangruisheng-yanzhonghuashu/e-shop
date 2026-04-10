import request from '@/utils/request'

// 查询视频模板列表
export function listTemplate(query) {
  return request({
    url: '/video/template/list',
    method: 'get',
    params: query
  })
}

// 查询视频模板详细
export function getTemplate(templateId) {
  return request({
    url: '/video/template/' + templateId,
    method: 'get'
  })
}

// 新增视频模板
export function addTemplate(data) {
  return request({
    url: '/video/template',
    method: 'post',
    data: data
  })
}

// 修改视频模板
export function updateTemplate(data) {
  return request({
    url: '/video/template',
    method: 'put',
    data: data
  })
}

// 删除视频模板
export function delTemplate(templateId) {
  return request({
    url: '/video/template/' + templateId,
    method: 'delete'
  })
}

// 导出视频模板
export function exportTemplate(query) {
  return request({
    url: '/video/template/export',
    method: 'post',
    data: query,
    responseType: 'blob'
  })
}
