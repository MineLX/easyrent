<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible" width="800px">
    <el-form ref="formRef" :model="formData" :rules="formRules" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="房源名称" prop="houseName">
            <el-input v-model="formData.houseName" placeholder="请输入房源名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="城市" prop="city">
            <el-input v-model="formData.city" placeholder="请输入城市" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item label="详细地址" prop="address">
        <el-input v-model="formData.address" placeholder="请输入详细地址" />
      </el-form-item>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="区/县" prop="district">
            <el-input v-model="formData.district" placeholder="请输入区/县" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="街道" prop="street">
            <el-input v-model="formData.street" placeholder="请输入街道" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="门牌号" prop="houseNumber">
            <el-input v-model="formData.houseNumber" placeholder="请输入门牌号" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="房间数" prop="roomCount">
            <el-input-number v-model="formData.roomCount" :min="1" :max="10" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="卫生间数" prop="bathroomCount">
            <el-input-number v-model="formData.bathroomCount" :min="1" :max="5" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="面积(㎡)" prop="area">
            <el-input-number v-model="formData.area" :min="1" :precision="1" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="所在楼层" prop="floor">
            <el-input-number v-model="formData.floor" :min="1" :max="99" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="总楼层" prop="totalFloor">
            <el-input-number v-model="formData.totalFloor" :min="1" :max="99" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="装修情况" prop="decoration">
            <el-select v-model="formData.decoration" placeholder="请选择">
              <el-option label="毛坯" :value="0" />
              <el-option label="简装" :value="1" />
              <el-option label="精装" :value="2" />
              <el-option label="豪华" :value="3" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="租金(元/月)" prop="rentAmount">
            <el-input-number v-model="formData.rentAmount" :min="0" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="付款方式" prop="paymentType">
            <el-select v-model="formData.paymentType" placeholder="请选择">
              <el-option label="押一付一" :value="1" />
              <el-option label="押一付三" :value="2" />
              <el-option label="押二付一" :value="3" />
              <el-option label="半年付" :value="4" />
              <el-option label="年付" :value="5" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="最短租期(月)" prop="leaseTerm">
            <el-input-number v-model="formData.leaseTerm" :min="1" :max="36" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item label="房源描述" prop="description">
        <el-input v-model="formData.description" type="textarea" :rows="3" placeholder="请输入房源描述" />
      </el-form-item>
      <el-form-item label="配套设施" prop="facilities">
        <el-input v-model="formData.facilities" placeholder="如：空调,洗衣机,冰箱" />
      </el-form-item>
      <el-form-item label="标签" prop="tags">
        <el-input v-model="formData.tags" placeholder="如：近地铁,精装修" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="submitForm">确 定</el-button>
    </template>
  </Dialog>
</template>

<script lang="ts" setup>
import * as HouseApi from '@/api/rent/landlord/house'

defineOptions({ name: 'HouseForm' })

const message = useMessage()
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formLoading = ref(false)
const formType = ref('')
const formData = ref<HouseApi.HouseVO>({
  id: undefined,
  houseName: '',
  address: '',
  city: '',
  district: '',
  street: '',
  houseNumber: '',
  roomCount: 1,
  bathroomCount: 1,
  floor: 1,
  totalFloor: 1,
  area: 50,
  decoration: 2,
  rentAmount: 2000,
  paymentType: 1,
  leaseTerm: 12,
  description: '',
  facilities: '',
  tags: ''
})
const formRules = reactive({
  houseName: [{ required: true, message: '房源名称不能为空', trigger: 'blur' }],
  address: [{ required: true, message: '详细地址不能为空', trigger: 'blur' }],
  city: [{ required: true, message: '城市不能为空', trigger: 'blur' }],
  rentAmount: [{ required: true, message: '租金不能为空', trigger: 'blur' }]
})
const formRef = ref()

/** 打开弹窗 */
const open = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新增房源' : '编辑房源'
  formType.value = type
  resetForm()
  if (id) {
    formLoading.value = true
    try {
      formData.value = await HouseApi.getHouse(id)
    } finally {
      formLoading.value = false
    }
  }
}
defineExpose({ open })

/** 提交表单 */
const emit = defineEmits(['success'])
const submitForm = async () => {
  if (!formRef.value) return
  const valid = await formRef.value.validate()
  if (!valid) return
  formLoading.value = true
  try {
    const data = { ...formData.value }
    if (formType.value === 'create') {
      await HouseApi.createHouse(data)
      message.success('新增成功')
    } else {
      await HouseApi.updateHouse(data)
      message.success('更新成功')
    }
    dialogVisible.value = false
    emit('success')
  } finally {
    formLoading.value = false
  }
}

/** 重置表单 */
const resetForm = () => {
  formData.value = {
    id: undefined,
    houseName: '',
    address: '',
    city: '',
    district: '',
    street: '',
    houseNumber: '',
    roomCount: 1,
    bathroomCount: 1,
    floor: 1,
    totalFloor: 1,
    area: 50,
    decoration: 2,
    rentAmount: 2000,
    paymentType: 1,
    leaseTerm: 12,
    description: '',
    facilities: '',
    tags: ''
  }
  formRef.value?.resetFields()
}
</script>