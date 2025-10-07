<template>
  <v-dialog v-model="isVisible" max-width="50%" persistent>
    <v-card class="bg-background pa-3">
      <v-card-title class="d-flex align-center justify-start bg-primary">
        <span class="ml-1 font-weight-bold text-h6">{{
          t('companyMgt.companyInfoTitle')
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
              v-model="formDataCompanyInfo.comNm"
              :label="t('companyMgt.companyNameLabel')"
              :loading="loading"
              :placeholder="t('companyMgt.companyNameLabel')"
              style="font-weight: 1000"
              variant="outlined"
              ><template v-slot:label>
                {{ t('companyMgt.companyNameLabel') }}
                <span class="required-star">*</span>
              </template></v-text-field
            >
          </v-col>
          <v-col cols="4">
            <v-text-field
              ref="regNoField"
              v-model="formDataCompanyInfo.comRegNo"
              :label="t('companyMgt.businessNumber')"
              variant="outlined"
              :placeholder="t('companyMgt.businessNumber')"
              style="font-weight: 1000"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.businessNumber') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-btn
              color="primary"
              style="height: 56px; width: 200px"
              @click="checkDuplicateRegNo"
            >
              {{ t('companyMgt.duplicateCheck') }}
            </v-btn>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="2">
            <v-text-field
              v-model="areaNumber"
              :label="t('companyMgt.areaCode')"
              placeholder="---"
              style="font-weight: 1000"
              :counter="3"
              :maxlength="3"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.areaCode') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="nationalNumber"
              :label="t('companyMgt.exchangeCode')"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.exchangeCode') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="phoneNumber"
              :label="t('companyMgt.phoneNumberLabel')"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.phoneNumberLabel') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="4">
            <v-text-field
              ref="repEmailField"
              v-model="formDataCompanyInfo.repEmail"
              :label="t('companyMgt.representativeEmail')"
              prepend-inner-icon="mdi-email-outline"
              variant="outlined"
              :placeholder="t('companyMgt.representativeEmail')"
              :rules="[
                emailRequiredRule,
                emailFormatRule,
                emailDuplicateCheckRule,
              ]"
              style="font-weight: 1000"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.representativeEmail') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-btn
              color="primary"
              style="height: 56px; width: 200px"
              @click="checkDuplicateRepEmail"
            >
              {{ t('companyMgt.duplicateCheck') }}
            </v-btn>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="2">
            <v-text-field
              v-model="formDataCompanyInfo.zipCd"
              :label="t('companyMgt.postalCode')"
              :placeholder="t('companyMgt.postalCode')"
              style="font-weight: 1000"
              variant="outlined"
              clearable
              :readonly="true"
              ref="zipCdField"
            >
              <template v-slot:label>
                {{ t('companyMgt.postalCode') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>

          <v-col cols="4" class="ma-0 pl-0 pr-0">
            <v-row class="ma-0 pa-0">
              <v-btn
                class="mr-2"
                color="primary"
                style="height: 56px"
                @click="checkDuplicate"
              >
                {{ t('companyMgt.findPostalCode') }}
              </v-btn>
              <v-text-field
                class="mr-3"
                v-model="formDataCompanyInfo.bsAddr"
                :label="t('companyMgt.addressLabel')"
                :placeholder="t('companyMgt.addressLabel')"
                style="font-weight: 1000"
                variant="outlined"
                clearable
                ref="bsAddrField"
                :readonly="true"
              >
                <template v-slot:label>
                  {{ t('companyMgt.addressLabel') }}
                  <span class="required-star">*</span>
                </template>
              </v-text-field>
            </v-row>
          </v-col>
          <v-col cols="6">
            <v-text-field
              v-model="formDataCompanyInfo.dtAddr"
              :label="t('companyMgt.detailAddress')"
              :placeholder="t('companyMgt.detailAddress')"
              style="font-weight: 1000"
              variant="outlined"
              clearable
              ref="dtAddrField"
            >
              <template v-slot:label>
                {{ t('companyMgt.detailAddress') }}
                <span class="required-star">*</span>
              </template>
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
              ref="emailField"
              v-model="formDataMngInfo.usrId"
              :label="t('companyMgt.userId')"
              prepend-inner-icon="mdi-email-outline"
              variant="outlined"
              :placeholder="t('companyMgt.userId')"
              style="font-weight: 1000"
              readonly
              disabled="true"
            >
              <template v-slot:label>
                {{ t('companyMgt.userId') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="6">
            <v-text-field
              v-model="formDataMngInfo.usrNm"
              :label="t('companyMgt.userName')"
              :placeholder="t('companyMgt.userName')"
              style="font-weight: 1000"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.userName') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="2">
            <v-text-field
              v-model="usrAreaNumber"
              :label="t('companyMgt.areaCode')"
              placeholder="---"
              style="font-weight: 1000"
              :counter="3"
              :maxlength="3"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.areaCode') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="usrNationalNumber"
              :label="t('companyMgt.exchangeCode')"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.exchangeCode') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="usrPhoneNumber"
              :label="t('companyMgt.phoneNumberLabel')"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.phoneNumberLabel') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneFirstnum"
              :label="t('companyMgt.mobileFirst')"
              placeholder="---"
              style="font-weight: 1000"
              :counter="3"
              :maxlength="3"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.mobileFirst') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneSecondnum"
              :label="t('companyMgt.mobileSecond')"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.mobileSecond') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneThirdnum"
              :label="t('companyMgt.mobileThird')"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[
                (v) => /^\d+$/.test(v) || t('companyMgt.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ t('companyMgt.mobileThird') }}
                <span class="required-star">*</span>
              </template>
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
            :items="bizAllFldList"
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
              <th
                class="text-center bg-primary text-no-wrap"
                style="width: 30px"
              >
                <v-checkbox
                  v-model="allSelected"
                  color="white"
                  @click="checkAll(allSelected)"
                  hide-details
                ></v-checkbox>
              </th>
              <template v-for="header in headers" :key="header.key">
                <th
                  class="text-center bg-primary"
                  :style="{ width: header.width }"
                >
                  {{ header.title }}
                </th>
              </template>
            </template>
            <template v-slot:item="{ item }">
              <tr :class="{ 'bg-blue-grey-lighten-5': item.isChecked }">
                <td class="ma-0 pa-0 text-center">
                  <v-checkbox
                    class="ma-0 pa-0"
                    hide-details
                    v-model="item.isChecked"
                    color="primary"
                    @click="checkClick(item)"
                  ></v-checkbox>
                </td>
                <td class="ma-0 pa-0 text-center">{{ item.bizFldNm }}</td>
              </tr>
            </template>
          </v-data-table>
        </div>
        <v-row class="mx-auto">
          <v-spacer></v-spacer>
          <v-btn
            color="secondary"
            @click="close"
            style="height: 45px; width: 100px"
            >{{ t('common.cancel') }}</v-btn
          >
          <v-btn
            color="primary"
            class="ml-2 mr-3"
            @click="saveMembership"
            style="height: 45px; width: 100px"
            >{{ t('common.save') }}</v-btn
          >
        </v-row>
      </v-card-text>
    </v-card>
  </v-dialog>
</template>

<script setup>
import {
  defineProps,
  defineEmits,
  computed,
  ref,
  reactive,
  onMounted,
  watch,
  inject,
} from 'vue'
import { useI18n } from 'vue-i18n'
import { useAppStore } from '@/stores/app'
import { useToastStore } from '@/stores/useToastStore'

const { t } = useI18n()
const useToast = useToastStore()
import { fi } from 'vuetify/locale'
import CompanySearchPopup from '@/components/CompanySearchPopup.vue'
const toast = useToast
const api = inject('$api')
const appStore = useAppStore()
const emit = defineEmits(['update:value', 'close', 'refreshList'])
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
/*저장시 필요한 데이터 */
const foneFirstnum = ref('')
const foneSecondnum = ref('')
const foneThirdnum = ref('')

const usrAreaNumber = ref('')
const usrNationalNumber = ref('')
const usrPhoneNumber = ref('')
const areaNumber = ref('')
const nationalNumber = ref('')
const phoneNumber = ref('')
const bizList = ref([])
const bizAllFldList = ref([])
const headers = computed(() => [
  {
    title: t('companyMgt.businessField'),
    key: 'bizFldNm',
    align: 'center',
    sortable: true,
  },
])
const formDataCompanyInfo = ref({
  houseCd: '', // HOUSE CO
  comId: '', // 회사ID
  comNm: '',
  comRegNo: '', //사업자번호
  repTelNo: areaNumber.value + nationalNumber.value + phoneNumber.value, //대표전화번호
  repEmail: '', //대표이메일
  bsAddr: '', //주소
  dtAddr: '', //상세주소
  zipCd: '', //우편번호
  delYn: 'N', // 삭제여부
})
const formDataMngInfo = ref({
  houseCd: '', // HOUSE CO
  comId: '', // 회사ID
  usrId: '', // 사용자ID
  usrNm: '', // 사용자명
  usrTelNo:
    usrAreaNumber.value + usrNationalNumber.value + usrPhoneNumber.value, // 사용자전화번호
  usrHhpNo: foneFirstnum.value + foneSecondnum.value + foneThirdnum.value, // 사용자휴대폰번호
  lstChgUsrId: '',
  lstChgDttm: '',
})
const setBizAllFldList = () => {
  bizAllFldList.value.forEach((item) => {
    item.isChecked = bizList.value.some(
      (bizItem) => bizItem.bizFldCd === item.bizFldCd
    )
  })
}
const mgtDtlList = async (comId) => {
  try {
    loading.value = true
    console.log('item : ', comId)
    const response = await api.post('/company/appr/dtl/list', { comId: comId })
    console.log('response   ', response)
    if (response.status === 'OK') {
      formDataCompanyInfo.value = response.data.companyInfo
      formDataMngInfo.value = response.data.mngInfo
      bizList.value = Array.isArray(response.data.bizFldList)
        ? response.data.bizFldList
        : []
      bizAllFldList.value = Array.isArray(response.data.bizAllFldList)
        ? response.data.bizAllFldList
        : []
      setBizAllFldList()
      foneFirstnum.value = formDataMngInfo.value.usrHhpNo.slice(0, 3)
      foneSecondnum.value = formDataMngInfo.value.usrHhpNo.slice(3, 7)
      foneThirdnum.value = formDataMngInfo.value.usrHhpNo.slice(7, 11)

      usrAreaNumber.value = formDataMngInfo.value.usrTelNo.slice(0, 3)
      usrNationalNumber.value = formDataMngInfo.value.usrTelNo.slice(3, 7)
      usrPhoneNumber.value = formDataMngInfo.value.usrTelNo.slice(7, 11)

      areaNumber.value = formDataCompanyInfo.value.repTelNo.slice(0, 3)
      nationalNumber.value = formDataCompanyInfo.value.repTelNo.slice(3, 7)
      phoneNumber.value = formDataCompanyInfo.value.repTelNo.slice(7, 11)
      checkedRegNos.value.add(formDataCompanyInfo.value.comRegNo)
      checkedRepEmails.value.add(formDataCompanyInfo.value.repEmail)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}
/*저장시 필요한 데이터 */
/*회사명 팝업 로딩및 팝업 체크 펑션*/
const loaded = ref(false)
const loading = ref(false)
const firstPwVisible = ref(false)
const secondPwVisible = ref(false)
const passwordMismatchMessage = ref('비밀번호가 일치하지 않습니다.')
const isPasswordMatch = computed(() => {
  return formDataMngInfo.value.usrPw === formDataMngInfo.value.pwCheck
})
const emailDuplicateCheckRule = ref(() => true)

const emailField = ref(null)
const repEmailField = ref(null)
const regNoField = ref(null)
const dtAddrField = ref(null)
const allSelected = ref(false)
const selectedItems = ref([])
// 모든 행 체크 함수
const checkAll = (isBool) => {
  // console.log('checkAll : ' + isBool)
  if (!isBool) {
    bizList.value.forEach((item) => {
      item.isChecked = true
    })
  } else {
    bizList.value.forEach((item) => {
      item.isChecked = false
    })
  }
  //console.log(selectedItems.value)
}

// 행 체크 함수
const checkClick = (item) => {
  // console.log('checkClick : ' + item)
  if (!item.isChecked) {
    selectedItems.value.push(item)
  } else {
    selectedItems.value = selectedItems.value.filter(
      (i) => i.bizFldCd !== item.bizFldCd
    )
    // console.log(selectedItems.value)
  }
  if (selectedItems.value.length !== bizList.value.length) {
    allSelected.value = false
  } else {
    allSelected.value = true
  }
}

const emailRequiredRule = (v) =>
  !!v || t('companyMgt.userId') + t('common.requiredField')
const emailFormatRule = (v) => {
  const emailRegex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,6}$/
  return emailRegex.test(v) || t('companyMgt.invalidEmailFormat')
}
const checkedRegNos = ref(new Set()) // 중복 체크가 완료된 사업자번호들을 저장
const checkedRepEmails = ref(new Set()) // 중복 체크가 완료된 대표이메일들을 저장
const checkedEmails = ref(new Set()) // 중복 체크가 완료된 이메일들을 저장

// Daum 우편번호 검색 API 함수
const checkDuplicate = () => {
  new window.daum.Postcode({
    oncomplete: function (data) {
      // 팝업에서 검색결과 항목을 클릭했을때 실행할 코드를 작성하는 부분
      formDataCompanyInfo.value.zipCd = data.zonecode // 우편번호
      formDataCompanyInfo.value.bsAddr = data.address // 기본 주소

      // 상세주소 입력 필드로 포커스 이동
      setTimeout(() => {
        if (dtAddrField.value) {
          dtAddrField.value.focus()
        }
      }, 100)
    },
  }).open()
}

// DOM이 마운트되면 Daum 우편번호 스크립트 로드
onMounted(async () => {
  // 이미 로드되어 있지 않다면 스크립트 로드
  if (!window.daum || !window.daum.Postcode) {
    const script = document.createElement('script')
    script.src = '//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js'
    script.async = true
    document.head.appendChild(script)
  }
  //await mgtDtlList(props.company.comId)

  // bizList에 있는 항목을 기반으로 bizAllFldList의 체크 상태 설정
})

const selectBizList = async () => {
  try {
    loading.value = true
    const response = await api.post('/user/comp/biz/list', {})
    console.log('bizList   ', response)
    if (response.status === 'OK') {
      bizList.value = Array.isArray(response.data) ? response.data : []
      console.log('bizList.value   ', bizList.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

const checkDuplicateRegNo = async () => {
  if (regNoField.value.validate()) {
    try {
      const response = await api.post('/company/appr/duplicate', {
        comRegNo: formDataCompanyInfo.value.comRegNo,
        comId: formDataCompanyInfo.value.comId,
        dupliType: 'regNo',
      })
      console.log(response)
      if (response.data) {
        checkedRegNos.value.add(formDataCompanyInfo.value.comRegNo) // 중복 체크 성공한 사업자번호 저장
        toast.success(t('companyMgt.availableBusinessNumber'))
      } else {
        toast.error(t('companyMgt.businessNumberInUse'))
      }
    } catch (error) {
      toast.error(t('companyMgt.duplicateCheckError'))
    }
  } else {
    toast.error(t('companyMgt.invalidBusinessNumberFormat'))
  }
}

const checkDuplicateRepEmail = async () => {
  if (repEmailField.value.validate()) {
    try {
      const response = await api.post('/company/appr/duplicate', {
        repEmail: formDataCompanyInfo.value.repEmail,
        comId: formDataCompanyInfo.value.comId,
        dupliType: 'email',
      })

      if (response.data) {
        checkedRepEmails.value.add(formDataCompanyInfo.value.repEmail) // 중복 체크 성공한 이메일 저장
        toast.success(t('companyMgt.availableEmail'))
      } else {
        checkedRepEmails.value.delete(formDataCompanyInfo.value.repEmail) // 중복된 이메일 제거
        toast.error(t('companyMgt.emailInUse'))
      }
    } catch (error) {
      toast.error(t('companyMgt.duplicateCheckError'))
    }
  } else {
    toast.error(t('companyMgt.invalidEmailFormat'))
  }
}
const saveMembership = async () => {
  //회원사 정보 체크
  if (!formDataCompanyInfo.value.comNm) {
    toast.error(t('companyMgt.pleaseEnterCompanyName'))
    return
  }
  if (!formDataCompanyInfo.value.comRegNo) {
    toast.error(t('companyMgt.pleaseEnterBusinessNumber'))
    return
  }
  if (!formDataCompanyInfo.value.repEmail) {
    toast.error(t('companyMgt.pleaseEnterRepresentativeEmail'))
    return
  }
  if (!areaNumber.value || !nationalNumber.value || !phoneNumber.value) {
    toast.error(t('companyMgt.pleaseEnterRepresentativePhone'))
    return
  }

  if (!formDataCompanyInfo.value.bsAddr) {
    toast.error(t('companyMgt.pleaseEnterAddress'))
    return
  }
  if (!formDataCompanyInfo.value.dtAddr) {
    toast.error(t('companyMgt.pleaseEnterDetailAddress'))
    return
  }
  if (!formDataCompanyInfo.value.zipCd) {
    toast.error(t('companyMgt.pleaseEnterPostalCode'))
    return
  }
  // 사업자번호 중복 체크 여부 확인
  if (!checkedRegNos.value.has(formDataCompanyInfo.value.comRegNo)) {
    toast.error(t('companyMgt.pleaseCheckBusinessNumberDuplicate'))
    return
  }
  // 대표이메일 중복 체크 여부 확인
  if (!checkedRepEmails.value.has(formDataCompanyInfo.value.repEmail)) {
    toast.error(t('companyMgt.pleaseCheckRepresentativeEmailDuplicate'))
    return
  }

  if (!formDataMngInfo.value.usrNm) {
    toast.error(t('companyMgt.pleaseEnterUserName'))
    return
  } // 휴대폰 번호 검증

  // 휴대폰 번호 검증
  if (
    !usrAreaNumber.value ||
    !usrNationalNumber.value ||
    !usrPhoneNumber.value
  ) {
    toast.error(t('companyMgt.pleaseEnterAllPhoneNumbers'))
    return
  }
  if (!foneFirstnum.value || !foneSecondnum.value || !foneThirdnum.value) {
    toast.error(t('companyMgt.pleaseEnterMobileNumber'))
    return
  }
  // 휴대폰 번호 형식 검증
  if (
    !/^\d{3}$/.test(foneFirstnum.value) ||
    !/^\d{4}$/.test(foneSecondnum.value) ||
    !/^\d{4}$/.test(foneThirdnum.value)
  ) {
    toast.error(t('companyMgt.invalidMobileFormat'))
    return
  }

  try {
    loading.value = true
    // 휴대폰 번호 조합
    formDataMngInfo.value.usrHhpNo =
      foneFirstnum.value + foneSecondnum.value + foneThirdnum.value
    formDataMngInfo.value.usrTelNo =
      usrAreaNumber.value + usrNationalNumber.value + usrPhoneNumber.value
    formDataCompanyInfo.value.repTelNo =
      areaNumber.value + nationalNumber.value + phoneNumber.value

    console.log('getCheckedData   ', getCheckedData())
    const url = '/company/appr/update'
    const response = await api.post(url, {
      user: formDataMngInfo.value,
      company: formDataCompanyInfo.value,
      comId: formDataCompanyInfo.value.comId,
      bizList: getCheckedData(),
      houseCd: formDataCompanyInfo.value.houseCd,
    })
    console.log(response)
    if (response.status === 'OK') {
      toast.success(t('companyMgt.companyAndAdminUpdateComplete'))
      emit('refreshList')
      close()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('회원사 수정 실패', err)
    toast.error(t('companyMgt.companyUpdateFailed'))
  } finally {
    loading.value = false
  }
}
const getCheckedData = () => {
  return bizAllFldList.value.filter((item) => item.isChecked)
}
// 이메일이 변경되면 중복 체크 상태 초기화
watch(
  () => formDataMngInfo.value.usrEmail,
  (newEmail) => {
    checkedEmails.value.delete(newEmail)
  }
)

/*팝업 비/활성화 체크 */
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
const isVisible = ref(props.value)
watch(
  () => props.value,
  (newValue) => {
    isVisible.value = newValue // 부모의 value가 변경될 때 isVisible 업데이트
    mgtDtlList(props.company.comId)
  }
)

const close = () => {
  isVisible.value = false
  emit('close')
}
</script>

<style scoped>
.required-star {
  color: red;
}
</style>
