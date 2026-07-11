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
      <el-form-item label="城市" prop="city">
        <el-input
          v-model="queryParams.city"
          placeholder="请输入城市"
          clearable
          class="!w-240px"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="租金范围">
        <el-input-number v-model="queryParams.minRent" :min="0" placeholder="最低" class="!w-120px" />
        <span class="mx-1">-</span>
        <el-input-number v-model="queryParams.maxRent" :min="0" placeholder="最高" class="!w-120px" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 房源列表 -->
  <ContentWrap>
    <el-row :gutter="20" v-loading="loading">
      <el-col :span="8" v-for="house in list" :key="house.id" class="mb-20px">
        <el-card shadow="hover" @click="handleDetail(house.id)" class="cursor-pointer">
          <div class="text-lg font-bold mb-2">{{ house.houseName }}</div>
          <div class="text-gray-500 text-sm mb-2 truncate">{{ house.address }}</div>
          <div class="flex justify-between items-center">
            <span class="text-red-500 text-xl font-bold">¥{{ house.rentAmount }}/月</span>
            <el-tag type="success">待出租</el-tag>
          </div>
          <div class="mt-2 text-gray-400 text-xs">
            {{ house.roomCount }}室{{ house.bathroomCount }}卫 | {{ house.area }}㎡ | {{ house.floor }}/{{ house.totalFloor }}层
          </div>
        </el-card>
      </el-col>
    </el-row>
    <el-empty v-if="!loading && list.length === 0" description="暂无房源" />
    <!-- 分页 -->
    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>

  <!-- 详情弹窗 -->
  <el-dialog v-model="detailVisible" title="房源详情" width="600px">
    <el-descriptions :column="2" border v-if="detailData">
      <el-descriptions-item label="房源名称" :span="2">{{ detailData.houseName }}</el-descriptions-item>
      <el-descriptions-item label="地址" :span="2">{{ detailData.address }}</el-descriptions-item>
      <el-descriptions-item label="租金">¥{{ detailData.rentAmount }}/月</el-descriptions-item>
      <el-descriptions-item label="付款方式">{{ getPaymentText(detailData.paymentType) }}</el-descriptions-item>
      <el-descriptions-item label="房型">{{ detailData.roomCount }}室{{ detailData.bathroomCount }}卫</el-descriptions-item>
      <el-descriptions-item label="面积">{{ detailData.area }}㎡</el-descriptions-item>
      <el-descriptions-item label="楼层">{{ detailData.floor }}/{{ detailData.totalFloor }}层</el-descriptions-item>
      <el-descriptions-item label="装修">{{ getDecorationText(detailData.decoration) }}</el-descriptions-item>
      <el-descriptions-item label="最短租期">{{ detailData.leaseTerm }}个月</el-descriptions-item>
      <el-descriptions-item label="配套设施" :span="2">{{ detailData.facilities || '暂无' }}</el-descriptions-item>
      <el-descriptions-item label="房源描述" :span="2">{{ detailData.description || '暂无' }}</el-descriptions-item>
    </el-descriptions>
    <template #footer>
      <el-button @click="detailVisible = false">关闭</el-button>
      <el-button type="primary" @click="openApplyForm">申请租房</el-button>
    </template>
  </el-dialog>

  <!-- 申请弹窗 -->
  <el-dialog v-model="applyVisible" title="申请租房" width="500px">
    <el-form ref="applyFormRef" :model="applyForm" :rules="applyRules" label-width="100px">
      <el-form-item label="期望租期" prop="expectedLeaseTerm">
        <el-input-number v-model="applyForm.expectedLeaseTerm" :min="1" :max="36" />
        <span class="ml-2">个月</span>
      </el-form-item>
      <el-form-item label="申请说明" prop="content">
        <el-input v-model="applyForm.content" type="textarea" :rows="4" placeholder="请输入申请说明" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="applyVisible = false">取消</el-button>
      <el-button type="primary" @click="submitApply" :loading="applyLoading">提交申请</el-button>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import * as HouseApi from '@/api/rent/tenant/house'
import * as ApplicationApi from '@/api/rent/tenant/application'

defineOptions({ name: 'RentTenantHouse' })

const message = useMessage()
const loading = ref(true)
const total = ref(0)
const list = ref([])
const queryParams = reactive({
  pageNo: 1,
  pageSize: 9,
  city: '',
  minRent: undefined,
  maxRent: undefined
})
const queryFormRef = ref()

const getPaymentText = (type: number) => {
  const map: Record<number, string> = { 1: '押一付一', 2: '押一付三', 3: '押二付一', 4: '半年付', 5: '年付' }
  return map[type] || '未知'
}

const getDecorationText = (type: number) => {
  const map: Record<number, string> = { 0: '毛坯', 1: '简装', 2: '精装', 3: '豪华' }
  return map[type] || '未知'
}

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

/** 查看详情 */
const detailVisible = ref(false)
const detailData = ref<any>(null)
const handleDetail = async (id: number) => {
  detailData.value = await HouseApi.getHouse(id)
  detailVisible.value = true
}

/** 申请租房 */
const applyVisible = ref(false)
const applyLoading = ref(false)
const applyForm = ref({ houseId: 0, expectedLeaseTerm: 12, content: '' })
const applyRules = {
  expectedLeaseTerm: [{ required: true, message: '请输入期望租期', trigger: 'blur' }]
}
const applyFormRef = ref()

const openApplyForm = () => {
  applyForm.value = { houseId: detailData.value.id, expectedLeaseTerm: 12, content: '' }
  applyVisible.value = true
}

const submitApply = async () => {
  if (!applyFormRef.value) return
  const valid = await applyFormRef.value.validate()
  if (!valid) return
  applyLoading.value = true
  try {
    await ApplicationApi.createApplication(applyForm.value)
    message.success('申请提交成功')
    applyVisible.value = false
    detailVisible.value = false
  } finally {
    applyLoading.value = false
  }
}

/** 初始化 */
onMounted(() => {
  getList()
})
</script>

<style scoped>
.cursor-pointer {
  cursor: pointer;
}
</style>