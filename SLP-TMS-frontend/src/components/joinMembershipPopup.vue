<template>
  <v-dialog v-model="isVisible" max-width="50%" persistent>
    <v-card class="bg-background pa-3">
      <v-card-title class="d-flex align-center justify-start bg-primary">
        <span class="ml-1 font-weight-bold text-h6">{{
          $t('common.join')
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
          <v-label class="text-h6 font-weight-bold">
            {{ $t('common.personalInformation') }}</v-label
          >
          <v-spacer></v-spacer>
        </div>
      </v-card-title>
      <v-card-text class="bg-grey-lighten-3">
        <v-row class="mx-auto">
          <v-col cols="4">
            <v-text-field
              ref="emailField"
              v-model="formData.usrEmail"
              :label="$t('common.idEmail')"
              prepend-inner-icon="mdi-email-outline"
              variant="outlined"
              :placeholder="$t('common.idEmail')"
              :rules="[
                emailRequiredRule,
                emailFormatRule,
                emailDuplicateCheckRule,
              ]"
              style="font-weight: 1000"
              clearable
            >
              <template v-slot:label>
                {{ $t('common.idEmail') }} <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-btn
              color="primary"
              style="height: 56px; width: 200px"
              @click="checkDuplicate"
            >
              {{ $t('common.duplicateCheck') }}
            </v-btn>
          </v-col>
          <v-col cols="6">
            <v-text-field
              ref="comNmField"
              v-model="formData.comNm"
              :label="$t('company.name')"
              :loading="loading"
              :placeholder="$t('company.name')"
              style="font-weight: 1000"
              append-inner-icon="mdi-magnify"
              variant="outlined"
              :readonly="true"
              @click:append-inner="openCompanySearch"
              ><template v-slot:label>
                {{ $t('company.name') }} <span class="required-star">*</span>
              </template></v-text-field
            >
            <input type="hidden" v-model="formData.comId" />
            <input type="hidden" v-model="formData.houseCd" />
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="6">
            <v-text-field
              v-model="formData.usrPw"
              :label="$t('common.password')"
              :placeholder="$t('common.password')"
              style="font-weight: 1000"
              :append-inner-icon="firstPwVisible ? 'mdi-eye-off' : 'mdi-eye'"
              :type="firstPwVisible ? 'text' : 'password'"
              prepend-inner-icon="mdi-lock-outline"
              @click:append-inner="firstPwVisible = !firstPwVisible"
              @blur="$refs.pwCheckField.focus()"
              variant="outlined"
              clearable
              :rules="passwordConfirmRules"
            >
              <template v-slot:label>
                {{ $t('common.password') }} <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="6">
            <v-text-field
              ref="pwCheckField"
              v-model="formData.pwCheck"
              :label="$t('common.passwordConfirm')"
              :placeholder="$t('common.passwordConfirm')"
              style="font-weight: 1000"
              :append-inner-icon="secondPwVisible ? 'mdi-eye-off' : 'mdi-eye'"
              :type="secondPwVisible ? 'text' : 'password'"
              @click:append-inner="secondPwVisible = !secondPwVisible"
              variant="outlined"
              clearable
              :rules="passwordConfirmRules"
            ></v-text-field>
          </v-col>
        </v-row>
        <v-row class="mx-auto ma-0 pa-0">
          <v-col cols="6">
            <v-text-field
              v-model="formData.usrNm"
              :label="$t('common.userName')"
              :placeholder="$t('common.userName')"
              style="font-weight: 1000"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ $t('common.userName') }} <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneFirstnum"
              :label="$t('common.mobileFirst')"
              placeholder="---"
              style="font-weight: 1000"
              :counter="3"
              :maxlength="3"
              :rules="[
                (v) => /^\d+$/.test(v) || $t('common.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ $t('common.mobileFirst') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneSecondnum"
              :label="$t('common.mobileSecond')"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[
                (v) => /^\d+$/.test(v) || $t('common.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ $t('common.mobileSecond') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
          <v-col cols="2">
            <v-text-field
              v-model="foneThirdnum"
              :label="$t('common.mobileThird')"
              placeholder="----"
              style="font-weight: 1000"
              :counter="4"
              :maxlength="4"
              :rules="[
                (v) => /^\d+$/.test(v) || $t('common.onlyNumbersAllowed'),
              ]"
              variant="outlined"
              clearable
            >
              <template v-slot:label>
                {{ $t('common.mobileThird') }}
                <span class="required-star">*</span>
              </template>
            </v-text-field>
          </v-col>
        </v-row>
        <v-row class="mx-auto">
          <v-spacer></v-spacer>
          <v-btn
            color="secondary"
            @click="close"
            style="height: 45px; width: 100px"
            >{{ $t('common.cancel') }}</v-btn
          >
          <v-btn
            color="primary"
            class="ml-2 mr-3"
            @click="saveMembership"
            style="height: 45px; width: 100px"
            >{{ $t('common.save') }}</v-btn
          >
        </v-row>
      </v-card-text>
    </v-card>
  </v-dialog>

  <CompanySearchPopup ref="companySearchPopup" @select="handleCompanySelect" />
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
import { useAppStore } from '@/stores/app'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'
import CompanySearchPopup from '@/components/CompanySearchPopup.vue'

const { t } = useI18n()
const useToast = useToastStore()
const toast = useToast
const api = inject('$api')
const appStore = useAppStore()
const emit = defineEmits(['update:value', 'close'])

/*저장시 필요한 데이터 */
const foneFirstnum = ref('')
const foneSecondnum = ref('')
const foneThirdnum = ref('')

const formData = ref({
  comNm: '',
  comId: '', // 여기서만 관리
  houseCd: '', // HOUSE CODE
  usrId: '', // 사용자ID
  usrPw: '', // 사용자비밀번호
  usrNm: '', // 사용자명
  usrEmail: '', // 사용자이메일
  aprvdEmailYn: '', // 이메일승인여부
  usrTelNo: '', // 사용자전화번호
  usrHhpNo: foneFirstnum.value + foneSecondnum.value + foneThirdnum.value, // 사용자휴대폰번호
  lstLginDttm: '', // 마지막로그인일시
  wthdrwlDttm: '', // 탈퇴일시
  rgtAprvlDttm: '', // 가입승인일시
  admYn: 'N', // 관리자여부
  delYn: 'N', // 삭제여부
  frstUsrId: '', // 최초입력자ID
  frstRgstDttm: '', // 최조등록상세일시
  lstChgUsrId: '',
  lstChgDttm: '',
  pwCheck: '',
  name: '',
  usrStCd: '02', // 사용자상태코드
})

/*저장시 필요한 데이터 */
/*회사명 팝업 로딩및 팝업 체크 펑션*/
const loaded = ref(false)
const loading = ref(false)
const firstPwVisible = ref(false)
const secondPwVisible = ref(false)

// 언어 변경에 반응하는 computed 속성들
const passwordMismatchMessage = computed(() => t('common.passwordMismatch'))
const emailRequiredRule = computed(
  () => (v) => !!v || t('common.idEmailRequired')
)
const emailFormatRule = computed(() => (v) => {
  const emailRegex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,6}$/
  return emailRegex.test(v) || t('common.invalidEmailFormat')
})

// 대문자 최소 개수 검증을 위한 computed 속성
const uppercaseMinLimitRule = computed(() => (v) => {
  if (!props.policy) return true
  const uppercaseCount = (v.match(/[A-Z]/g) || []).length
  return (
    uppercaseCount >= props.policy.uppercaseMinLimit ||
    t('common.passwordUppercaseMinLength', [props.policy.uppercaseMinLimit])
  )
})

// 숫자 최소 개수 검증을 위한 computed 속성
const numcaseMinLimitRule = computed(() => (v) => {
  if (!props.policy) return true
  const numberCount = (v.match(/[0-9]/g) || []).length
  return (
    numberCount >= props.policy.numcaseMinLimit ||
    t('common.passwordNumberMinLength', [props.policy.numcaseMinLimit])
  )
})

// 특수문자 최소 개수 검증을 위한 computed 속성
const specialcharMinLimitRule = computed(() => (v) => {
  if (!props.policy) return true
  const specialCharCount = (
    v.match(/[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/g) || []
  ).length
  return (
    specialCharCount >= props.policy.specialcharMinLimit ||
    t('common.passwordSpecialcharMinLength', [props.policy.specialcharMinLimit])
  )
})

// 비밀번호 확인 필드의 검증 규칙을 computed 속성으로 만듦
const passwordConfirmRules = computed(() => {
  console.log('############# passwordConfirmRules ::: ', props.policy)
  console.log(
    'passwdMinLimit type:',
    typeof props.policy?.passwdMinLimit,
    'value:',
    props.policy?.passwdMinLimit
  )
  if (!props.policy) return []

  return [
    (v) => !!v || t('common.passwordConfirmRequired'),
    (v) => v === formData.value.usrPw || t('common.passwordMismatch'),
    (v) => {
      console.log(
        'Validating password length:',
        v.length,
        'against min:',
        props.policy.passwdMinLimit
      )
      return (
        v.length >= props.policy.passwdMinLimit ||
        t('common.passwordMinLength', [props.policy.passwdMinLimit])
      )
    },
    props.policy.passwdSpecialchar === 'Y'
      ? specialcharMinLimitRule.value
      : true,
    props.policy.passwdUppercase === 'Y' ? uppercaseMinLimitRule.value : true,
    props.policy.passwdNumcase === 'Y' ? numcaseMinLimitRule.value : true,
  ]
})

const isPasswordMatch = computed(() => {
  return formData.value.usrPw === formData.value.pwCheck
})

const emailDuplicateCheckRule = ref(() => true)

const emailField = ref(null)

const checkedEmails = ref(new Set()) // 중복 체크가 완료된 이메일들을 저장

const checkDuplicate = async () => {
  if (emailField.value.validate()) {
    if (!formData.value.comNm) {
      toast.error(t('common.selectCompanyFirst'))
      return
    }

    try {
      const response = await api.post('/user/check', {
        usrId: formData.value.usrEmail,
        comId: formData.value.comId,
        houseCd: formData.value.houseCd,
      })

      if (response.status === 'OK') {
        if (!response.data) {
          checkedEmails.value.add(formData.value.usrEmail) // 중복 체크 성공한 이메일 저장
          toast.success(t('common.idAvailable'))
        } else {
          toast.error(t('common.idInUse'))
        }
      } else {
        formData.value.usrEmail = ''
        checkedEmails.value.delete(formData.value.usrEmail) // 중복된 이메일 제거
        toast.error(t('common.duplicateCheckError'))
      }
    } catch (error) {
      toast.error(t('common.duplicateCheckError'))
    }
  } else {
    toast.error(t('common.invalidEmailFormat'))
  }
}

const saveMembership = async () => {
  // 이메일 중복 체크 여부 확인
  if (!checkedEmails.value.has(formData.value.usrEmail)) {
    toast.error(t('common.checkEmailDuplicateFirst'))
    return
  }

  // 필수 입력 체크
  if (!formData.value.usrEmail) {
    toast.error(t('common.enterEmail'))
    return
  }

  if (!formData.value.comId || !formData.value.comNm) {
    toast.error(t('common.selectCompany'))
    return
  }

  if (!formData.value.usrPw) {
    toast.error(t('common.enterPassword'))
    return
  }

  if (!formData.value.pwCheck) {
    toast.error(t('common.enterPasswordConfirm'))
    return
  }

  if (formData.value.usrPw !== formData.value.pwCheck) {
    toast.error(t('common.passwordMismatch'))
    return
  }

  if (!formData.value.usrNm) {
    toast.error(t('common.enterUserName'))
    return
  }

  // 휴대폰 번호 검증
  if (!foneFirstnum.value || !foneSecondnum.value || !foneThirdnum.value) {
    toast.error(t('common.enterAllPhoneNumbers'))
    return
  }

  // 휴대폰 번호 형식 검증
  if (
    !/^\d{3}$/.test(foneFirstnum.value) ||
    !/^\d{4}$/.test(foneSecondnum.value) ||
    !/^\d{4}$/.test(foneThirdnum.value)
  ) {
    toast.error(t('common.invalidMobileFormat'))
    return
  }

  // 이메일 형식 검증
  const emailRegex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,6}$/
  if (!emailRegex.test(formData.value.usrEmail)) {
    toast.error(t('common.invalidEmailFormat'))
    return
  }

  // passwordConfirmRules의 모든 룰을 검사하여 하나라도 통과하지 못하면 저장 중단
  if (Array.isArray(passwordConfirmRules.value)) {
    for (const rule of passwordConfirmRules.value) {
      // rule이 함수일 경우에만 검사
      if (typeof rule === 'function') {
        const result = rule(formData.value.usrPw)
        if (result !== true) {
          useToast.error(
            result || t('userInfoEdit.validation.passwordRuleFailed')
          )
          return
        }
      }
    }
  }

  try {
    loading.value = true
    // 휴대폰 번호 조합
    formData.value.usrHhpNo =
      foneFirstnum.value + foneSecondnum.value + foneThirdnum.value

    const url = '/user/save'
    const response = await api.post(url, {
      ...formData.value,
      usrId: formData.value.usrEmail,
      up_dt: new Date(),
    })

    if (response.status === 'OK') {
      toast.success(t('common.joinComplete'))
      close()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('회원가입 실패', err)
    toast.error(t('common.joinFailed'))
  } finally {
    loading.value = false
  }
}

// 이메일이 변경되면 중복 체크 상태 초기화
watch(
  () => formData.value.usrEmail,
  (newEmail) => {
    checkedEmails.value.delete(newEmail)
  }
)

function onClick() {
  loading.value = true
  setTimeout(() => {
    loading.value = false
    loaded.value = true
  }, 2000)
}
/*회사명 팝업 로딩및 팝업 체크 펑션*/

/*팝업 비/활성화 체크 */
const props = defineProps(['value', 'policy'])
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
/*팝업 비/활성화 체크 */

const companySearchPopup = ref(null)

const openCompanySearch = () => {
  companySearchPopup.value.openDialog()
}

const handleCompanySelect = (company) => {
  formData.value.comId = company.comId
  formData.value.comNm = company.comNm
  formData.value.houseCd = company.houseCd
}

// // usrEmail 변경 감지하여 usrId 자동 설정
// watch(
//   () => formData.value.usrEmail,
//   (newEmail) => {
//     if (newEmail) {
//       const emailParts = newEmail.split('@')
//       formData.value.usrId = emailParts[0] // @ 앞부분을 usrId로 설정
//     } else {
//       formData.value.usrId = '' // 이메일이 비어있으면 usrId도 비움
//     }
//   }
// )
</script>

<style scoped>
.required-star {
  color: red;
}
</style>
