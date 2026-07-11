import request from '@/config/axios'

export interface ApplicationVO {
  id?: number
  houseId?: number
  houseName?: string
  renterId?: number
  renterName?: string
  landlordId?: number
  expectedLeaseTerm?: number
  content?: string
  status?: number
  remark?: string
  createTime?: Date
}

// 房东端 - 申请管理 API

// 获取申请分页
export const getApplicationPage = async (params: any) => {
  return await request.get({ url: '/rent/landlord/application/page', params })
}

// 获取申请详情
export const getApplication = async (id: number) => {
  return await request.get({ url: '/rent/landlord/application/get?id=' + id })
}

// 同意申请
export const approveApplication = async (id: number) => {
  return await request.post({ url: '/rent/landlord/application/approve?id=' + id })
}

// 拒绝申请
export const rejectApplication = async (data: { id: number; remark: string }) => {
  return await request.post({ url: '/rent/landlord/application/reject', data })
}