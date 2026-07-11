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
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable class="!w-240px">
          <el-option label="待处理" :value="0" />
          <el-option label="已同意" :value="1" />
          <el-option label="已拒绝" :value="2" />
          <el-option label="已取消" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column label="房源名称" align="center" prop="houseName" min-width="150" />
      <el-table-column label="申请人" align="center" prop="renterName" width="100" />
      <el-form-item label="期望租期" align="center" width="100">
        <template #default="scope">{{ scope.row.expectedLeaseTerm }}个月</template>
      </el-form-item>
      <el-table-column label="申请说明" align="center" prop="content" min-width="200" show-overflow-tooltip />
      <el-table-column label="状态" align="center" width="100">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">
            {{ getStatusText(scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="申请时间" align="center" prop="createTime" width="160" :formatter="dateFormatter" />
      <el-table-column label="操作" align="center" width="150">
        <template #default="scope">
          <el-button link type="primary" @click="handleDetail(scope.row)">查看</el-button>
          <el-button link type="success" @click="handleApprove(scope.row.id)" v-if="scope.row.status === 0">同意</el-button>
          <el-button link type="danger" @click="handleReject(scope.row)" v-if="scope.row.status === 0">拒绝</el-button>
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

  <!-- 详情弹窗 -->
  <el-dialog v-model="detailVisible" title="申请详情" width="500px">
    <el-descriptions :column="1" border v-if="detailData">
      <el-descriptions-item label="房源名称">{{ detailData.houseName }}</el-descriptions-item>
      <el-descriptions-item label="申请人">{{ detailData.renterName }}</el-descriptions-item>
      <el-descriptions-item label="期望租期">{{ detailData.expectedLeaseTerm }}个月</el-descriptions-item>
      <el-descriptions-item label="申请说明">{{ detailData.content }}</el-descriptions-item>
      <el-descriptions-item label="状态">
        <el-tag :type="getStatusType(detailData.status)">{{ getStatusText(detailData.status) }}</el-tag>
      </el-descriptions-item>
      <el-descriptions-item label="申请时间">{{ detailData.createTime }}</el-descriptions-item>
    </el-descriptions>
  </el-dialog>

  <!-- 拒绝弹窗 -->
  <el-dialog v-model="rejectVisible" title="拒绝原因" width="400px">
    <el-input v-model="rejectReason" type="textarea" :rows="3" placeholder="请输入拒绝原因" />
    <template #footer>
      <el-button @click="rejectVisible = false">取消</el-button>
      <el-button type="primary" @click="confirmReject">确定</el-button>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { dateFormatter } from '@/utils/formatTime'
import * as ApplicationApi from '@/api/rent/landlord/application'

defineOptions({ name: 'RentLandlordApplication' })

const message = useMessage()
const loading = ref(true)
const total = ref(0)
const list = ref([])
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  houseName: '',
  status: undefined
})
const queryFormRef = ref()

const getStatusType = (status: number) => {
  const map: Record<number, string> = { 0: 'warning', 1: 'success', 2: 'danger', 3: 'info' }
  return map[status] || 'info'
}

const getStatusText = (status: number) => {
  const map: Record<number, string> = { 0: '待处理', 1: '已同意', 2: '已拒绝', 3: '已取消' }
  return map[status] || '未知'
}

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await ApplicationApi.getApplicationPage(queryParams)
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
const handleDetail = async (row: any) => {
  detailData.value = await ApplicationApi.getApplication(row.id)
  detailVisible.value = true
}

/** 同意申请 */
const handleApprove = async (id: number) => {
  try {
    await message.confirm('确定同意该申请吗？')
    await ApplicationApi.approveApplication(id)
    message.success('操作成功')
    await getList()
  } catch {}
}

/** 拒绝申请 */
const rejectVisible = ref(false)
const rejectReason = ref('')
const rejectId = ref<number>()
const handleReject = (row: any) => {
  rejectId.value = row.id
  rejectReason.value = ''
  rejectVisible.value = true
}

const confirmReject = async () => {
  if (!rejectReason.value) {
    message.warning('请输入拒绝原因')
    return
  }
  try {
    await ApplicationApi.rejectApplication({ id: rejectId.value!, remark: rejectReason.value })
    message.success('操作成功')
    rejectVisible.value = false
    await getList()
  } catch {}
}

/** 初始化 */
onMounted(() => {
  getList()
})
</script>