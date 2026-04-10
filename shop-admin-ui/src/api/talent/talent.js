import request from '@/utils/request'

// 查询达人信息列表
export function listTalent(query) {
  return request({
    url: '/talent/list/list',
    method: 'get',
    params: query
  })
}

// 查询达人信息详细
export function getTalent(talentId) {
  return request({
    url: '/talent/list/' + talentId,
    method: 'get'
  })
}

// 获取所有达人列表
export function listAllTalent() {
  return request({
    url: '/talent/list/all',
    method: 'get'
  })
}

// 新增达人信息
export function addTalent(data) {
  return request({
    url: '/talent/list',
    method: 'post',
    data: data
  })
}

// 修改达人信息
export function updateTalent(data) {
  return request({
    url: '/talent/list',
    method: 'put',
    data: data
  })
}

// 删除达人信息
export function delTalent(talentId) {
  return request({
    url: '/talent/list/' + talentId,
    method: 'delete'
  })
}

// 导出达人信息
export function exportTalent(query) {
  return request({
    url: '/talent/list/export',
    method: 'post',
    data: query
  })
}
