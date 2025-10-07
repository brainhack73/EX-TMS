<template>
  <v-dialog v-model="isVisible" max-width="50%" persistent>
    <v-card class="bg-background">
      <v-card-title class="d-flex align-center justify-start bg-primary">
        <span class="ml-1 font-weight-bold text-h6">{{
          t('companyMgt.detailTitle')
        }}</span>
        <v-spacer></v-spacer>
        <v-icon
          class="ma-0 pa-0"
          icon="mdi-close"
          @click="close"
          color="white"
        ></v-icon>
      </v-card-title>
      <v-card-title>
        <div color="primary" class="d-flex justify-space-between pa-0 pb-0">
          <v-icon class="ma-0 pa-0" icon="mdi-square" color="primary"></v-icon>
          <v-label class="text-h6 font-weight-bold">{{
            t('companyMgt.companyInfo')
          }}</v-label>
          <v-spacer></v-spacer>
        </div>
      </v-card-title>
      <v-card-text class="bg-grey-lighten-3">
        <v-row class="mx-auto">
          <v-col cols="6">
            <v-text-field
              ref="comNmField"
              v-model="companyInfo.comNm"
              :label="t('companyMgt.companyNameLabel')"
              :placeholder="t('companyMgt.companyNameLabel')"
              style="font-weight: 1000"
              readonly
              density="compact"
              variant="outlined"
            ></v-text-field>
          </v-col>
          <v-col cols="6">
            <v-text-field
              ref="regNoField"
              v-model="companyInfo.comRegNo"
              :label="t('companyMgt.businessNumber')"
              variant="outlined"
              :placeholder="t('companyMgt.businessNumber')"
              style="font-weight: 1000"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
        </v-row>
        <v-row class="mx-auto">
          <v-col cols="6">
            <v-text-field
              v-model="companyInfo.repTelNo"
              :label="t('companyMgt.representativePhone')"
              style="font-weight: 1000"
              variant="outlined"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
          <v-col cols="6">
            <v-text-field
              ref="repEmailField"
              v-model="companyInfo.repEmail"
              :label="t('companyMgt.representativeEmail')"
              prepend-inner-icon="mdi-email-outline"
              variant="outlined"
              :placeholder="t('companyMgt.representativeEmail')"
              style="font-weight: 1000"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="6">
            <v-text-field
              v-model="companyInfo.bsAddr"
              :label="t('companyMgt.address')"
              :placeholder="t('companyMgt.address')"
              style="font-weight: 1000"
              variant="outlined"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
          <v-col cols="6">
            <v-text-field
              v-model="companyInfo.dtAddr"
              :label="t('companyMgt.detailAddress')"
              :placeholder="t('companyMgt.detailAddress')"
              style="font-weight: 1000"
              variant="outlined"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
        </v-row>
      </v-card-text>
      <v-card-title>
        <div color="primary" class="d-flex justify-space-between pa-0 pb-0">
          <v-icon class="ma-0 pa-0" icon="mdi-square" color="primary"></v-icon>
          <v-label class="text-h6 font-weight-bold">{{
            t('companyMgt.administratorInfo')
          }}</v-label>
          <v-spacer></v-spacer>
        </div>
      </v-card-title>
      <v-card-text class="bg-grey-lighten-3">
        <v-row class="mx-auto">
          <v-col cols="6">
            <v-text-field
              v-model="companyInfo.usrNm"
              :label="t('companyMgt.userName')"
              :placeholder="t('companyMgt.userName')"
              style="font-weight: 1000"
              variant="outlined"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
          <v-col cols="6">
            <v-text-field
              ref="emailField"
              v-model="companyInfo.usrEmail"
              :label="t('companyMgt.userId')"
              prepend-inner-icon="mdi-email-outline"
              variant="outlined"
              :placeholder="t('companyMgt.userId')"
              style="font-weight: 1000"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="6">
            <v-text-field
              v-model="companyInfo.usrTelNo"
              :label="t('companyMgt.phoneNumber')"
              style="font-weight: 1000"
              variant="outlined"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
          <v-col cols="6">
            <v-text-field
              v-model="companyInfo.usrHhpNo"
              :label="t('companyMgt.mobilePhoneNumber')"
              style="font-weight: 1000"
              variant="outlined"
              density="compact"
              readonly
            >
            </v-text-field>
          </v-col>
        </v-row>
      </v-card-text>
      <v-card-title>
        <div color="primary" class="d-flex justify-space-between pa-0 pb-0">
          <v-icon class="ma-0 pa-0" icon="mdi-square" color="primary"></v-icon>
          <v-label class="text-h6 font-weight-bold">{{
            t('companyMgt.businessFieldInfo')
          }}</v-label>
          <v-spacer></v-spacer>
        </div>
      </v-card-title>
      <v-card-text class="bg-grey-lighten-3">
        <div class="mb-5">
          <v-data-table
            :headers="headers"
            :items="bizList"
            :loading="loading"
            :hide-default-footer="true"
            height="200px"
            v-model:page="page"
            v-model:items-per-page="itemsPerPage"
            :items-per-page-options="itemsPerPageOptions"
            page-text="{0}-{1} / {2}"
            :items-per-page-text="$t('common.itemsPerPageText')"
          >
            <template v-slot:no-data>
              <div
                class="text-center py-4"
                style="width: 100%; position: absolute; left: 0; right: 0"
              >
                <v-icon
                  icon="mdi-alert-circle-outline"
                  color="grey"
                  size="large"
                  class="mb-2"
                ></v-icon>
                <div class="text-grey">{{ $t('common.noData') }}</div>
              </div>
            </template>
            <template v-slot:headers="{}">
              <template v-for="header in headers" :key="header.key">
                <th
                  class="text-center bg-primary"
                  style="height: 50px"
                  :style="{ width: header.width }"
                >
                  {{ header.title }}
                </th>
              </template>
            </template>
            <template v-slot:item="{ item }">
              <tr>
                <td class="ma-0 pa-0 text-center">{{ item.bizFldNm }}</td>
              </tr>
            </template>
          </v-data-table>
        </div>
        <v-row class="mx-auto"> </v-row>
      </v-card-text>
    </v-card>
  </v-dialog>
</template>

<script setup>
import { defineProps, defineEmits, ref, watch, inject, computed } from 'vue'
import { useI18n } from 'vue-i18n'
import { useAppStore } from '@/stores/app'
import { useToastStore } from '@/stores/useToastStore'

const { t } = useI18n()
const useToast = useToastStore()
const api = inject('$api')
const appStore = useAppStore()
const emit = defineEmits(['update:value', 'close'])

// 페이징 관련 변수
const page = ref(1)
const itemsPerPage = ref(10) // 기본값
const itemsPerPageOptions = computed(() => [
  { value: 5, title: '5' },
  { value: 10, title: '10' },
  { value: 20, title: '20' },
  { value: 50, title: '50' },
  { value: -1, title: t('common.itemsPerPageAllText') },
])
const bizList = ref([])
const companyInfo = ref({
  comNm: '',
  comRegNo: '',
  repTelNo: '',
  repEmail: '',
  bsAddr: '',
  dtAddr: '',
  usrNm: '',
  usrEmail: '',
  usrTelNo: '',
  usrHhpNo: '',
})

const headers = computed(() => [
  {
    title: t('companyMgt.businessFieldLabel'),
    key: 'bizFldNm',
    align: 'center',
    sortable: true,
  },
])

/*저장시 필요한 데이터 */
/*회사명 팝업 로딩및 팝업 체크 펑션*/

const loading = ref(false)

const emailField = ref(null)
const repEmailField = ref(null)
const regNoField = ref(null)

const props = defineProps({
  value: {
    type: Boolean,
    default: false,
  },
  company: {
    type: Object,
    default: () => ({}),
  },
})

const mgtDtlList = async (comId) => {
  try {
    loading.value = true
    console.log('item : ', comId)
    const response = await api.post('/company/mgt/dtl/list', { comId: comId })
    console.log('bizList   ', response)
    if (response.status === 'OK') {
      bizList.value = Array.isArray(response.data.bizFldList)
        ? response.data.bizFldList
        : []
      console.log('bizList.value   ', bizList.value)
      companyInfo.value = response.data.mgtDtlMap || {}
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

/*팝업 비/활성화 체크 */
const isVisible = ref(props.value)
watch(
  () => props.value,
  (newValue) => {
    isVisible.value = newValue
    if (newValue) {
      mgtDtlList(props.company.comId)
    }
  }
)

const close = () => {
  isVisible.value = false
  emit('close')
}
</script>
