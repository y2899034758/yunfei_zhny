import request from '@/utils/request'

// 查询农田信息列表
export function listFarm(query) {
  return request({
    url: '/agrifarm/farm/list',
    method: 'get',
    params: query
  })
}

// 查询农田信息详细
export function getFarm(id) {
  return request({
    url: '/agrifarm/farm/' + id,
    method: 'get'
  })
}

// 新增农田信息
export function addFarm(data) {
  return request({
    url: '/agrifarm/farm',
    method: 'post',
    data: data
  })
}

// 修改农田信息
export function updateFarm(data) {
  return request({
    url: '/agrifarm/farm',
    method: 'put',
    data: data
  })
}

// 删除农田信息
export function delFarm(id) {
  return request({
    url: '/agrifarm/farm/' + id,
    method: 'delete'
  })
}
