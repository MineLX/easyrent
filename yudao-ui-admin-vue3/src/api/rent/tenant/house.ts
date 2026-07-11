import request from '@/config/axios'

export interface HouseVO {
  id?: number
  houseName: string
  address: string
  city?: string
  district?: string
  roomCount?: number
  bathroomCount?: number
  floor?: number
  totalFloor?: number
  area?: number
  houseType?: number
  decoration?: number
  rentAmount?: number
  paymentType?: number
  leaseTerm?: number
  description?: string
  photos?: string
  facilities?: string
  tags?: string
  status?: number
  landlordId?: number
  landlordName?: string
  createTime?: Date
}

// 租客端 - 浏览房源 API

// 获取房源分页
export const getHousePage = async (params: any) => {
  return await request.get({ url: '/rent/tenant/house/page', params })
}

// 获取房源详情
export const getHouse = async (id: number) => {
  return await request.get({ url: '/rent/tenant/house/get?id=' + id })
}