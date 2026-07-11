<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="68px"
    >
      <el-form-item label="房源名称" prop="houseName">
        <el-input
          v-model="queryParams.houseName"
          placeholder="请输入房源名称"
          clearable
          class="!w-240px"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="城市" prop="city">
        <el-input
          v-model="queryParams.city"
          placeholder="请输入城市"
          clearable
          class="!w-240px"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable class="!w-240px">
          <el-option label="待出租" :value="1" />
          <el-option label="已出租" :value="2" />
          <el-option label="已下架" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          plain
          @click="openForm('create')"
          v-hasPermi="['rent:landlord:house:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column label="房源名称" align="center" prop="houseName" min-width="150" />
      <el-table-column label="地址" align="center" prop="address" min-width="200" show-overflow-tooltip />
      <el-table-column label="房型" align="center" width="100">
        <template #default="scope">
          {{ scope.row.roomCount }}室{{ scope.row.bathroomCount }}卫
        </template>
      </el-table-column>
      <el-table-column label="面积" align="center" prop="area" width="80">
        <template #default="scope">{{ scope.row.area }}㎡</template>
      </el-table-column>
      <el-table-column label="租金" align="center" width="100">
        <template #default="scope">
          <span class="text-red-500 font-bold">¥{{ scope.row.rentAmount }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : scope.row.status === 2 ? 'info' : 'danger'">
            {{ scope.row.status === 1 ? '待出租' : scope.row.status === 2 ? '已出租' : '已下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160" :formatter="dateFormatter" />
      <el-table-column label="操作" align="center" width="200">
        <template #default="scope">
          <el-button link type="primary" @click="openForm('update', scope.row.id)">编辑</el-button>
          <el-button link type="success" @click="handlePublish(scope.row.id)" v-if="scope.row.status === 0">上架</el-button>
          <el-button link type="warning" @click="handleUnpublish(scope.row.id)" v-if="scope.row.status === 1">下架</el-button>
          <el-button link type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>

  <!-- 表单弹窗 -->
  <HouseForm ref="formRef" @success="getList" />
</template>

<script lang="ts" setup>
import { dateFormatter } from '@/utils/formatTime'
import * as HouseApi from '@/api/rent/landlord/house'
import HouseForm from './HouseForm.vue'

defineOptions({ name: 'RentLandlordHouse' })

const message = useMessage()
const loading = ref(true)
const total = ref(0)
const list = ref([])
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  houseName: '',
  city: '',
  status: undefined
})
const queryFormRef = ref()

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await HouseApi.getHousePage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value.resetFields()
  handleQuery()
}

/** 添加/修改操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    await message.delConfirm()
    await HouseApi.deleteHouse(id)
    message.success('删除成功')
    await getList()
  } catch {}
}

/** 上架 */
const handlePublish = async (id: number) => {
  try {
    await HouseApi.publishHouse(id)
    message.success('上架成功')
    await getList()
  } catch {}
}

/** 下架 */
const handleUnpublish = async (id: number) => {
  try {
    await HouseApi.unpublishHouse(id)
    message.success('下架成功')
    await getList()
  } catch {}
}

/** 初始化 */
onMounted(() => {
  getList()
})
</script>