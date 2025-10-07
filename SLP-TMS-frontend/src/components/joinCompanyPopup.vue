<template>
  <v-dialog v-model="isVisible" max-width="50%" persistent>
    <v-card class="bg-background pa-3">
      <v-card-title class="d-flex align-center justify-start bg-primary">
        <span class="ml-1 font-weight-bold text-h6">회원사 가입</span>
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
          <v-label class="text-h6 font-weight-bold"> 회원사 정보</v-label>
          <v-spacer></v-spacer>
        </div>
      </v-card-title>
      <v-card-text class="bg-grey-lighten-3">
        <v-row class="mx-auto">
          <v-col cols="6">
            <v-text-field
              ref="comNmField"
              v-model="formDataCompanyInfo.comNm"
              label="회사명"
              :loading="loading"
              placeholder="회사명"
              style="font-weight: 1000"
              variant="outlined"
              ><template v-slot:label>
                회사명 <span class="required-star">*</span>
              </template></v-text-field
            >
          </v-col>
          <v-col cols="5">
            <v-text-field
              ref="regNoField"
              v-model="formDataCompanyInfo.comRegNo"
              label="사업자번호"
              variant="outlined"
              placeholder="사업자번호"
              style="font-weight: 1000"
              clearable
            >
              <template v-slot:label>
                사업자번호 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="1">
            <v-btn
              color="primary"
              style="height: 56px"
              @click="checkDuplicateRegNo"
            >
              중복 체크
            </v-btn>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="2">
            <v-text-field
              v-model="areaNumber"
              label="대표전화"
              placeholder="---"
              style="font-weight: 1000"
              :counter="3"
              :maxlength="3"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                대표전화 지역번호 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="nationalNumber"
              label="국번"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                국번 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="phoneNumber"
              label="전화번호"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                전화번호 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="5">
            <v-text-field
              ref="repEmailField"
              v-model="formDataCompanyInfo.repEmail"
              label="대표 이메일"
              prepend-inner-icon="mdi-email-outline"
              variant="outlined"
              placeholder="대표 이메일"
              :rules="[
                emailRequiredRule,
                emailFormatRule,
                emailDuplicateCheckRule,
              ]"
              style="font-weight: 1000"
              clearable
            >
              <template v-slot:label>
                대표 이메일 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="1">
            <v-btn
              color="primary"
              style="height: 56px"
              @click="checkDuplicateRepEmail"
            >
              중복 체크
            </v-btn>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="2">
            <v-text-field
              v-model="formDataCompanyInfo.zipCd"
              label="우편번호"
              placeholder="우편번호"
              style="font-weight: 1000"
              variant="outlined"
              clearable
              :readonly="true"
              ref="zipCdField"
            >
              <template v-slot:label>
                우편번호 <span class="required-star">*</span>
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
                우편번호 찾기
              </v-btn>
              <v-text-field
                class="mr-3"
                v-model="formDataCompanyInfo.bsAddr"
                label="주소"
                placeholder="주소"
                style="font-weight: 1000"
                variant="outlined"
                clearable
                ref="bsAddrField"
                :readonly="true"
              >
                <template v-slot:label>
                  주소 <span class="required-star">*</span>
                </template>
              </v-text-field>
            </v-row>
          </v-col>
          <v-col cols="6">
            <v-text-field
              v-model="formDataCompanyInfo.dtAddr"
              label="상세주소"
              placeholder="상세주소"
              style="font-weight: 1000"
              variant="outlined"
              clearable
              ref="dtAddrField"
            >
              <template v-slot:label>
                상세주소 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
        </v-row>
      </v-card-text>
      <v-card-title>
        <div color="primary" class="d-flex justify-space-between pa-0 pb-0">
          <v-icon class="ma-0 pa-0" icon="mdi-square" color="primary"></v-icon>
          <v-label class="text-h6 font-weight-bold"> 관리자 정보</v-label>
          <v-spacer></v-spacer>
        </div>
      </v-card-title>
      <v-card-text class="bg-grey-lighten-3">
        <v-row class="mx-auto">
          <v-col cols="5">
            <v-text-field
              ref="emailField"
              v-model="formDataMngInfo.usrEmail"
              label="ID(이메일)"
              prepend-inner-icon="mdi-email-outline"
              variant="outlined"
              placeholder="ID(이메일)"
              :rules="[
                emailRequiredRule,
                emailFormatRule,
                emailDuplicateCheckRule,
              ]"
              style="font-weight: 1000"
              clearable
            >
              <template v-slot:label>
                ID(이메일) <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="1">
            <v-btn
              color="primary"
              style="height: 56px"
              @click="checkDuplicateEmail"
            >
              중복 체크
            </v-btn>
          </v-col>
          <v-col cols="6">
            <v-text-field
              v-model="formDataMngInfo.usrNm"
              label="사용자명"
              placeholder="사용자명"
              style="font-weight: 1000"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                사용자명 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="2">
            <v-text-field
              v-model="usrAreaNumber"
              label="지역번호"
              placeholder="---"
              style="font-weight: 1000"
              :counter="3"
              :maxlength="3"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                지역번호 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="usrNationalNumber"
              label="국번"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                국번 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="usrPhoneNumber"
              label="전화번호"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                전화번호 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneFirstnum"
              label="핸드폰 첫번째"
              placeholder="---"
              style="font-weight: 1000"
              :counter="3"
              :maxlength="3"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                핸드폰 첫번째 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneSecondnum"
              label="핸드폰 두번째"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                핸드폰 두번째 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneThirdnum"
              label="핸드폰 세번째"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[(v) => /^\d+$/.test(v) || '숫자만 입력해주세요']"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                핸드폰 세번째 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="6">
            <v-text-field
              v-model="formDataMngInfo.usrPw"
              label="비밀번호"
              placeholder="비밀번호"
              style="font-weight: 1000"
              :append-inner-icon="firstPwVisible ? 'mdi-eye-off' : 'mdi-eye'"
              :type="firstPwVisible ? 'text' : 'password'"
              prepend-inner-icon="mdi-lock-outline"
              @click:append-inner="firstPwVisible = !firstPwVisible"
              @blur="$refs.pwCheckField.focus()"
              variant="outlined"
              clearable
              :rules="[(v) => !!v || '비밀번호는 필수입니다.']"
            >
              <template v-slot:label>
                비밀번호 <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="6">
            <v-text-field
              ref="pwCheckField"
              v-model="formDataMngInfo.pwCheck"
              label="비밀번호 확인"
              placeholder="비밀번호 확인"
              style="font-weight: 1000"
              :append-inner-icon="secondPwVisible ? 'mdi-eye-off' : 'mdi-eye'"
              :type="secondPwVisible ? 'text' : 'password'"
              @click:append-inner="secondPwVisible = !secondPwVisible"
              variant="outlined"
              clearable
              :rules="[
                (v) => !!v || '비밀번호 확인은 필수입니다.',
                (v) =>
                  v === formDataMngInfo.usrPw ||
                  '비밀번호가 일치하지 않습니다.',
              ]"
            ></v-text-field>
          </v-col>
        </v-row>
      </v-card-text>
      <v-card-title>
        <div color="primary" class="d-flex justify-space-between pa-0 pb-0">
          <v-icon class="ma-0 pa-0" icon="mdi-square" color="primary"></v-icon>
          <v-label class="text-h6 font-weight-bold"> 업무 분야</v-label>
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
            >취소</v-btn
          >
          <v-btn
            color="primary"
            class="ml-2 mr-3"
            @click="saveMembership"
            style="height: 45px; width: 100px"
            >저장</v-btn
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
} from 'vue'
import { useAppStore } from '@/stores/app'
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
import { fi } from 'vuetify/locale'
import CompanySearchPopup from '@/components/CompanySearchPopup.vue'
const toast = useToast
const api = inject('$api')
const appStore = useAppStore()
const emit = defineEmits(['update:value', 'close'])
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
const headers = [
  { title: '업무분야', key: 'bizFldNm', align: 'center', sortable: true },
]
const formDataCompanyInfo = ref({
  comNm: '',
  comId: '', //시퀀스 채번
  comRegNo: '', //사업자번호
  repTelNo: areaNumber.value + nationalNumber.value + phoneNumber.value, //대표전화번호
  repEmail: '', //대표이메일
  bsAddr: '', //주소
  dtAddr: '', //상세주소
  zipCd: '', //우편번호
  houseCd: '', // HOUSE CO
  delYn: 'N', // 삭제여부
})
const formDataMngInfo = ref({
  usrId: '', // 사용자ID
  usrPw: '', // 사용자비밀번호
  usrNm: '', // 사용자명
  usrEmail: '', // 사용자이메일
  aprvdEmailYn: 'N', // 이메일승인여부
  usrTelNo:
    usrAreaNumber.value + usrNationalNumber.value + usrPhoneNumber.value, // 사용자전화번호
  usrHhpNo: foneFirstnum.value + foneSecondnum.value + foneThirdnum.value, // 사용자휴대폰번호
  lstLginDttm: '', // 마지막로그인일시
  wthdrwlDttm: '', // 탈퇴일시
  rgtAprvlDttm: '', // 가입승인일시
  admYn: 'Y', // 관리자여부
  delYn: 'N', // 삭제여부
  frstUsrId: '', // 최초입력자ID
  frstRgstDttm: '', // 최조등록상세일시
  lstChgUsrId: '',
  lstChgDttm: '',
  pwCheck: '',
  usrStCd: '02', // 사용자상태코드
})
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

const emailRequiredRule = (v) => !!v || 'ID(이메일)은 필수입니다.'
const emailFormatRule = (v) => {
  const emailRegex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,6}$/
  return emailRegex.test(v) || '올바른 이메일 형식이 아닙니다.'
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

// 주소 관련 필드가 변경되면 확인
watch(
  () => formDataCompanyInfo.value.zipCd,
  (newValue) => {
    if (newValue) {
      toast.success(
        '우편번호가 설정되었습니다: 상세주소를 입력 하세요',
        newValue
      )
    }
  }
)

// DOM이 마운트되면 Daum 우편번호 스크립트 로드
onMounted(() => {
  // 이미 로드되어 있지 않다면 스크립트 로드
  if (!window.daum || !window.daum.Postcode) {
    const script = document.createElement('script')
    script.src = '//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js'
    script.async = true
    document.head.appendChild(script)
  }
  selectBizList()
  allSelected.value = false
})
const selectBizList = async () => {
  try {
    loading.value = true
    const response = await api.post('/user/comp/biz/master/list', {
      houseCd: appStore.houseCd
    })
    console.log('업무분야 목록 조회 (tpa014d):', response)
    if (response.status === 'OK') {
      bizList.value = Array.isArray(response.data) ? response.data : []
      // 각 항목에 isChecked 속성 추가
      bizList.value = bizList.value.map(item => ({
        ...item,
        isChecked: false
      }))
      console.log('업무분야 목록:', bizList.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.error('업무분야 목록 조회 실패:', err)
    useToast.error('업무분야 목록을 불러오는데 실패했습니다.')
  } finally {
    loading.value = false
  }
}

const checkDuplicateRegNo = async () => {
  if (regNoField.value.validate()) {
    try {
      const response = await api.post('/user/comp/check', {
        checkNo: formDataCompanyInfo.value.comRegNo,
        checkType: 'REG_NO',
      })
      console.log(response)
      if (response.data) {
        checkedRegNos.value.add(formDataCompanyInfo.value.comRegNo) // 중복 체크 성공한 사업자번호 저장
        toast.success('사용 가능한 사업자번호입니다.')
      } else {
        formDataCompanyInfo.value.comRegNo = ''
        toast.error('이미 사용중인 사업자번호입니다.')
      }
    } catch (error) {
      toast.error('중복 체크 중 오류가 발생했습니다.')
    }
  } else {
    toast.error('사업자번호 형식이 올바르지 않습니다.')
  }
}

const checkDuplicateEmail = async () => {
  if (emailField.value.validate()) {
    try {
      const response = await api.post('/user/comp/check', {
        checkNo: formDataMngInfo.value.usrEmail,
        checkType: 'USR_EMAIL',
      })
      console.log(response)
      if (response.data) {
        checkedEmails.value.add(formDataMngInfo.value.usrEmail) // 중복 체크 성공한 이메일 저장
        toast.success('사용 가능한 아이디입니다.')
      } else {
        formDataMngInfo.value.usrEmail = ''
        checkedEmails.value.delete(formDataMngInfo.value.usrEmail) // 중복된 이메일 제거
        toast.error('이미 사용중인 아이디입니다.')
      }
    } catch (error) {
      toast.error('중복 체크 중 오류가 발생했습니다.')
    }
  } else {
    toast.error('이메일 형식이 올바르지 않습니다.')
  }
}

const checkDuplicateRepEmail = async () => {
  if (repEmailField.value.validate()) {
    try {
      const response = await api.post('/user/comp/check', {
        checkNo: formDataCompanyInfo.value.repEmail,
        checkType: 'REP_EMAIL',
      })

      if (response.data) {
        checkedRepEmails.value.add(formDataCompanyInfo.value.repEmail) // 중복 체크 성공한 이메일 저장
        toast.success('사용 가능한 아이디입니다.')
      } else {
        formDataCompanyInfo.value.repEmail = ''
        checkedRepEmails.value.delete(formDataCompanyInfo.value.repEmail) // 중복된 이메일 제거
        toast.error('이미 사용중인 아이디입니다.')
      }
    } catch (error) {
      toast.error('중복 체크 중 오류가 발생했습니다.')
    }
  } else {
    toast.error('이메일 형식이 올바르지 않습니다.')
  }
}
const saveMembership = async () => {
  //회원사 정보 체크
  if (!formDataCompanyInfo.value.comNm) {
    toast.error('회사명을 입력해주세요.')
    return
  }
  if (!formDataCompanyInfo.value.comRegNo) {
    toast.error('사업자번호를 입력해주세요.')
    return
  }
  if (!formDataCompanyInfo.value.repEmail) {
    toast.error('대표이메일을 입력해주세요.')
    return
  }
  if (!areaNumber.value || !nationalNumber.value || !phoneNumber.value) {
    toast.error('대표전화번호를 입력해주세요.')
    return
  }

  if (!formDataCompanyInfo.value.bsAddr) {
    toast.error('주소를 입력해주세요.')
    return
  }
  if (!formDataCompanyInfo.value.dtAddr) {
    toast.error('상세주소를 입력해주세요.')
    return
  }
  if (!formDataCompanyInfo.value.zipCd) {
    toast.error('우편번호를 입력해주세요.')
    return
  }
  // 사업자번호 중복 체크 여부 확인
  if (!checkedRegNos.value.has(formDataCompanyInfo.value.comRegNo)) {
    toast.error('사업자번호 중복 체크를 먼저 진행해주세요.')
    return
  }
  // 대표이메일 중복 체크 여부 확인
  if (!checkedRepEmails.value.has(formDataCompanyInfo.value.repEmail)) {
    toast.error('대표이메일 중복 체크를 먼저 진행해주세요.')
    return
  }
  //관리자 정보 체크
  // 이메일 중복 체크 여부 확인
  if (!checkedEmails.value.has(formDataMngInfo.value.usrEmail)) {
    toast.error('이메일 중복 체크를 먼저 진행해주세요.')
    return
  }

  // 필수 입력 체크
  if (!formDataMngInfo.value.usrEmail) {
    toast.error('이메일을 입력해주세요.')
    return
  }

  if (!formDataMngInfo.value.usrPw) {
    toast.error('비밀번호를 입력해주세요.')
    return
  }

  if (!formDataMngInfo.value.pwCheck) {
    toast.error('비밀번호 확인을 입력해주세요.')
    return
  }

  if (formDataMngInfo.value.usrPw !== formDataMngInfo.value.pwCheck) {
    toast.error('비밀번호가 일치하지 않습니다.')
    return
  }

  if (!formDataMngInfo.value.usrNm) {
    toast.error('사용자명을 입력해주세요.')
    return
  } // 휴대폰 번호 검증

  // 휴대폰 번호 검증
  if (
    !usrAreaNumber.value ||
    !usrNationalNumber.value ||
    !usrPhoneNumber.value
  ) {
    toast.error('유선번호를 모두 입력해주세요.')
    return
  }
  if (!foneFirstnum.value || !foneSecondnum.value || !foneThirdnum.value) {
    toast.error('휴대폰 번호를 입력해주세요.')
    return
  }
  // 휴대폰 번호 형식 검증
  if (
    !/^\d{3}$/.test(foneFirstnum.value) ||
    !/^\d{4}$/.test(foneSecondnum.value) ||
    !/^\d{4}$/.test(foneThirdnum.value)
  ) {
    toast.error('올바른 휴대폰 번호 형식이 아닙니다.')
    return
  }

  // 이메일 형식 검증
  const emailRegex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,6}$/
  if (!emailRegex.test(formDataMngInfo.value.usrEmail)) {
    toast.error('올바른 이메일 형식이 아닙니다.')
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
    console.log('selectedItems.value   ', selectedItems.value)
    const url = '/user/comp/save'
    const response = await api.post(url, {
      user: formDataMngInfo.value,
      company: formDataCompanyInfo.value,
      bizList: selectedItems.value,
      houseCd: '',
    })
    console.log(response)
    if (response.status === 'OK') {
      toast.success('회원사 및 관리자 가입이 완료되었습니다.')
      close()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('회원사 가입 실패', err)
    toast.error('회원사 가입에 실패했습니다.')
  } finally {
    loading.value = false
  }
}

// 이메일이 변경되면 중복 체크 상태 초기화
watch(
  () => formDataMngInfo.value.usrEmail,
  (newEmail) => {
    checkedEmails.value.delete(newEmail)
  }
)

/*팝업 비/활성화 체크 */
const props = defineProps(['value'])
const isVisible = ref(props.value)
watch(
  () => props.value,
  (newValue) => {
    isVisible.value = newValue // 부모의 value가 변경될 때 isVisible 업데이트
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
