import request from '@/config/axios'

export interface HouseVO {
  id?: number
  houseName: string
  address: string
  city?: string
  district?: string
  street?: string
  houseNumber?: string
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
  createTime?: Date
}

// 房东端 - 房源管理 API

// 获取房源分页
export const getHousePage = async (params: any) => {
  return await request.get({ url: '/rent/landlord/house/page', params })
}

// 获取房源详情
export const getHouse = async (id: number) => {
  return await request.get({ url: '/rent/landlord/house/get?id=' + id })
}

// 创建房源
export const createHouse = async (data: HouseVO) => {
  return await request.post({ url: '/rent/landlord/house/create', data })
}

// 更新房源
export const updateHouse = async (data: HouseVO) => {
  return await request.put({ url: '/rent/landlord/house/update', data })
}

// 删除房源
export const deleteHouse = async (id: number) => {
  return await request.delete({ url: '/rent/landlord/house/delete?id=' + id })
}

// 上架房源
export const publishHouse = async (id: number) => {
  return await request.put({ url: '/rent/landlord/house/publish?id=' + id })
}

// 下架房源
export const unpublishHouse = async (id: number) => {
  return await request.put({ url: '/rent/landlord/house/unpublish?id=' + id })
}