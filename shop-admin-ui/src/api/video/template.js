import request from '@/utils/request'

// 查询模板列表
export function listTemplate(query) {
  return request({
    url: '/video/template/list',
    method: 'get',
    params: query
  })
}

// 查询模板详细
export function getTemplate(templateId) {
  return request({
    url: '/video/template/' + templateId,
    method: 'get'
  })
}

// 新增模板
export function addTemplate(data) {
  return request({
    url: '/video/template',
    method: 'post',
    data: data
  })
}

// 修改模板
export function updateTemplate(data) {
  return request({
    url: '/video/template',
    method: 'put',
    data: data
  })
}

// 删除模板
export function delTemplate(templateIds) {
  return request({
    url: '/video/template/' + templateIds,
    method: 'delete'
  })
}

// AI视频脚本生成
export function generateVideoScript(data) {
  return request({
    url: '/video/template/generate/script',
    method: 'post',
    data: data
  })
}
