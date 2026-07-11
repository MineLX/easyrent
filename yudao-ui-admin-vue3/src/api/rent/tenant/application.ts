import request from '@/config/axios'

export interface ApplicationVO {
  id?: number
  houseId?: number
  houseName?: string
  renterId?: number
  renterName?: string
  expectedLeaseTerm?: number
  content?: string
  status?: number
  remark?: string
  createTime?: Date
}

// 租客端 - 我的申请 API

// 获取申请分页
export const getApplicationPage = async (params: any) => {
  return await request.get({ url: '/rent/tenant/application/page', params })
}

// 获取申请详情
export const getApplication = async (id: number) => {
  return await request.get({ url: '/rent/tenant/application/get?id=' + id })
}

// 创建申请
export const createApplication = async (data: ApplicationVO) => {
  return await request.post({ url: '/rent/tenant/application/create', data })
}

// 取消申请
export const cancelApplication = async (id: number) => {
  return await request.delete({ url: '/rent/tenant/application/cancel?id=' + id })
}