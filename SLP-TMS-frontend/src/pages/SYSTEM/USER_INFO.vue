<template>
  <v-card flat class="ma-0 pa-0" elevation="3">
    <v-card-title>
      <PageTitle :title="t('userInfoEdit.title')" />
    </v-card-title>
    <v-form>
      <v-row class="ma-3">
        <v-col cols="12" md="6">
          <v-text-field
            v-model="memberList.usrEmail"
            :label="t('userInfoEdit.idEmail')"
            variant="solo-filled"
            readonly
            density="compact"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="6">
          <v-text-field
            v-model="memberList.comNm"
            :label="t('userInfoEdit.companyName')"
            variant="solo-filled"
            readonly
            density="compact"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="6">
          <v-text-field
            v-model="memberList.usrHhpNo"
            :label="t('userInfoEdit.mobileNumber')"
            required
            variant="solo-filled"
            density="compact"
            :rules="[rules.required, rules.maxLength(memberList.usrHhpNo, 11)]"
            type="tel"
            @input="filterNumbers"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="6">
          <v-text-field
            v-model="memberList.usrNm"
            :label="t('userInfoEdit.name')"
            :rules="[rules.required, rules.maxLength(memberList.usrNm, 50)]"
            required
            variant="solo-filled"
            density="compact"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="6">
          <v-text-field
            v-model="passwd"
            :label="t('userInfoEdit.password')"
            type="password"
            required
            :rules="passwordConfirmRules"
            variant="solo-filled"
            density="compact"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="6">
          <v-text-field
            v-model="passwdCheck"
            :label="t('userInfoEdit.passwordConfirm')"
            type="password"
            :rules="[passwdCheckRule]"
            required
            variant="solo-filled"
            density="compact"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="6">
          <v-text-field
            v-model="currentPasswd"
            :label="t('userInfoEdit.passwordCheck')"
            type="password"
            :rules="[rules.required]"
            required
            variant="solo-filled"
            density="compact"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="6" class="d-flex justify-end">
          <v-btn color="primary" @click="checkPw" variant="flat"
            >{{ t('userInfoEdit.save') }}
          </v-btn>
        </v-col>
      </v-row>
    </v-form>
  </v-card>
  <v-card flat class="mt-3 pa-0" elevation="3">
    <template v-slot:text>
      <PageTitle :title="t('userInfoEdit.businessField')" :isCircle="true" />
    </template>

    <div class="ma-3">
      <v-data-table
        :headers="headers"
        :items="bizList"
        :loading="loading"
        :hide-default-footer="false"
        height="calc(100vh - 800px)"
        v-model:page="page"
        v-model:items-per-page="itemsPerPage"
        :items-per-page-options="itemsPerPageOptions"
        :page-text="t('common.pageTextFormat')"
        :items-per-page-text="t('common.itemsPerPageText')"
      >
        <template v-slot:headers="{}">
          <th class="text-center bg-primary text-no-wrap" style="width: 30px">
            <v-checkbox
              v-model="allSelected"
              color="white"
              @click="checkAll(allSelected)"
              hide-details
            ></v-checkbox>
          </th>
          <template v-for="header in headers" :key="header.key">
            <th class="text-center bg-primary" :style="{ width: header.width }">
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
            <div class="text-grey">{{ t('common.noData') }}</div>
          </div>
        </template>
      </v-data-table>
    </div>
  </v-card>
  <v-dialog v-model="dialog" max-width="500">
    <v-card>
      <v-card-title class="headline">{{
        t('userInfoEdit.update')
      }}</v-card-title>
      <v-card-text>{{ t('userInfoEdit.updateMessage') }}</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="confirmUpdate">{{
          t('userInfoEdit.confirm')
        }}</v-btn>
        <v-btn color="red darken-1" text @click="dialog = false">{{
          t('userInfoEdit.cancel')
        }}</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="confirmDelete" max-width="500">
    <v-card>
      <v-card-title class="headline">{{
        t('userInfoEdit.deleteConfirm')
      }}</v-card-title>
      <v-card-text>{{ t('userInfoEdit.deleteMessage') }}</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="deleteItem">{{
          t('userInfoEdit.confirm')
        }}</v-btn>
        <v-btn color="red darken-1" text @click="confirmDelete = false">{{
          t('userInfoEdit.cancel')
        }}</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, computed } from 'vue'
import { formatDate } from '@/utils'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()

const list = ref([])
const bizList = ref([])

const passwd = ref('')
const passwdCheck = ref('')
const currentPasswd = ref('')
const search = ref('')
const dialog = ref(false)
const loading = ref(false)
const confirmDelete = ref(false)
let itemToDelete = null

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

const rules = {
  required: (value) => !!value || t('userInfoEdit.validation.requiredField'),
  maxLength: (value, max) =>
    !value || value.length <= max || t('validation.maxLength', [max]),
}
const memberList = ref([]) // 맴버 리스트
const fetchList = async () => {
  try {
    loading.value = true
    console.log('appStore.usrId : ', appStore.user.userId)
    console.log('appStore.comCd : ', appStore.comCd)
    console.log('appStore.houseCd : ', appStore.houseCd)
    const response = await api.post('/user/info', {
      usrId: appStore.user.userId,
      //comId: appStore.comId,
      comCd: appStore.comCd,
      houseCd: appStore.houseCd,
    })

    if (response.status === 'OK') {
      console.log('response.data : ', response.data)
      memberList.value = response.data[0]

      console.log('memberList.value : ', memberList.value)
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

fetchList()

const headers = computed(() => [
  {
    title: t('userInfoEdit.tableHeaders.businessField'),
    key: 'bizFldNm',
    align: 'center',
    sortable: true,
  },
])

const selectBizList = async () => {
  try {
    loading.value = true
    const response = await api.post('/user/comp/biz/list', {
      comId: appStore.comId,
    })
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
selectBizList()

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

const passwdCheckRule = (value) => {
  if (passwd.value !== value) {
    return t('userInfoEdit.validation.passwordMismatch')
  }
  return true
}

const filterNumbers = (event) => {
  // 숫자가 아닌 문자 제거
  memberList.value.usrHhpNo = event.target.value.replace(/[^0-9]/g, '')
}

const checkPw = async () => {
  // 변경 비밀번호와 변경 비밀번호 확인이 모두 비어있으면 기존 비밀번호만 체크
  if (!passwd.value && !passwdCheck.value) {
    if (!currentPasswd.value) {
      useToast.error(t('userInfoEdit.validation.passwordCheckRequired'))
      return
    }

    try {
      const response = await api.post('/passwd/check', {
        username: memberList.value.usrId,
        password: currentPasswd.value,
      })

      if (response.message === 'Success') {
        saveItem()
      } else {
        useToast.error(t('userInfoEdit.validation.passwordCheckFailed'))
      }
    } catch (error) {
      if (error.response?.status === 500) {
        useToast.error(t('userInfoEdit.validation.passwordCheckFailed'))
      } else {
        useToast.error(
          t('userInfoEdit.validation.networkError') ||
            '비밀번호 체크 중 오류가 발생했습니다.'
        )
      }
    }
    return
  }

  // 변경 비밀번호가 입력된 경우 기존 로직 실행
  if (passwd.value !== passwdCheck.value) {
    useToast.error(t('userInfoEdit.validation.passwordMismatch'))
    return
  }

  try {
    const response = await api.post('/passwd/check', {
      username: memberList.value.usrId,
      password: currentPasswd.value,
    })

    if (response.message === 'Success') {
      saveItem()
    } else {
      useToast.error(t('userInfoEdit.validation.passwordCheckFailed'))
    }
  } catch (error) {
    if (error.response?.status === 500) {
      useToast.error(t('userInfoEdit.validation.passwordCheckFailed'))
    } else {
      useToast.error(
        t('userInfoEdit.validation.networkError') ||
          '비밀번호 체크 중 오류가 발생했습니다.'
      )
    }
  }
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

const saveItem = async () => {
  // 필수값 체크
  if (!memberList.value.usrHhpNo || !memberList.value.usrNm) {
    useToast.error(t('userInfoEdit.validation.allRequiredFields'))
    return
  }
  if (memberList.value.usrHhpNo.length !== 11) {
    useToast.error(
      t('userInfoEdit.mobileNumber') + ' ' + t('validation.length', [11])
    )
    return
  }
  if (memberList.value.usrNm.length > 50) {
    useToast.error(t('userInfoEdit.name') + ' ' + t('validation.length', [50]))
    return
  }

  if (passwd.value !== passwdCheck.value) {
    useToast.error(t('userInfoEdit.validation.passwordMismatch'))
    return
  }

  // passwordConfirmRules의 모든 룰을 검사하여 하나라도 통과하지 못하면 저장 중단
  if (Array.isArray(passwordConfirmRules.value)) {
    for (const rule of passwordConfirmRules.value) {
      // rule이 함수일 경우에만 검사
      if (typeof rule === 'function') {
        const result = rule(passwd.value)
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
    appStore.setProgress(true)
    const response = await api.post('/user/update/info', {
      usrHhpNo: memberList.value.usrHhpNo,
      usrNm: memberList.value.usrNm,
      usrId: appStore.user.userId,
      comId: appStore.comCd,
      houseCd: appStore.houseCd,
      passwd: passwd.value,
      newPasswd: passwdCheck.value,
      bizList: bizList.value,
    })

    if (response.status === 'OK') {
      useToast.success(t('userInfoEdit.messages.saved'))
      fetchList()
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to save item')
    useToast.error(t('userInfoEdit.messages.saveFailed'))
  } finally {
    appStore.setProgress(false)
  }
}

// 업데이트 확인 시 실행될 함수
const confirmUpdate = async () => {
  dialog.value = false
  await saveData()
}

const policy = ref({})
const fetchPolicy = async () => {
  try {
    loading.value = true
    const response = await api.post('/policy/list')

    if (response.status === 'OK') {
      policy.value = response.data
    } else {
      useToast.error(response.message || '정책 로드에 실패했습니다.')
    }
  } catch (err) {
    console.error('정책 로드 실패:', err)
    useToast.error('정책 로드 중 오류가 발생했습니다.')
  } finally {
    loading.value = false
  }
}
fetchPolicy()

// 대문자 최소 개수 검증을 위한 computed 속성
const uppercaseMinLimitRule = computed(() => (v) => {
  if (!policy.value) return true
  const uppercaseCount = (v.match(/[A-Z]/g) || []).length
  return (
    uppercaseCount >= policy.value.uppercaseMinLimit ||
    t('common.passwordUppercaseMinLength', [policy.value.uppercaseMinLimit])
  )
})

// 숫자 최소 개수 검증을 위한 computed 속성
const numcaseMinLimitRule = computed(() => (v) => {
  if (!policy.value) return true
  const numberCount = (v.match(/[0-9]/g) || []).length
  return (
    numberCount >= policy.value.numcaseMinLimit ||
    t('common.passwordNumberMinLength', [policy.value.numcaseMinLimit])
  )
})

// 특수문자 최소 개수 검증을 위한 computed 속성
const specialcharMinLimitRule = computed(() => (v) => {
  if (!policy.value) return true
  const specialCharCount = (
    v.match(/[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/g) || []
  ).length
  return (
    specialCharCount >= policy.value.specialcharMinLimit ||
    t('common.passwordSpecialcharMinLength', [policy.value.specialcharMinLimit])
  )
})

// 비밀번호 확인 필드의 검증 규칙을 computed 속성으로 만듦
const passwordConfirmRules = computed(() => {
  console.log('############# passwordConfirmRules ::: ', policy.value)
  console.log(
    'passwdMinLimit type:',
    typeof policy.value?.passwdMinLimit,
    'value:',
    policy.value?.passwdMinLimit
  )
  if (!policy.value) return []

  return [
    // 비밀번호와 비밀번호 확인이 모두 비어있으면 체크하지 않음
    (v) => {
      if (!passwd.value && !v) return true
      return v === passwd.value || t('common.passwordMismatch')
    },
    (v) => {
      // 비밀번호가 비어있으면 체크하지 않음
      if (!passwd.value) return true
      console.log(
        'Validating password length:',
        v.length,
        'against min:',
        policy.value.passwdMinLimit
      )
      return (
        v.length >= policy.value.passwdMinLimit ||
        t('common.passwordMinLength', [policy.value.passwdMinLimit])
      )
    },
    // 비밀번호가 비어있으면 특수문자 체크하지 않음
    (v) => {
      if (!passwd.value) return true
      return policy.value.passwdSpecialchar === 'Y'
        ? specialcharMinLimitRule.value(v)
        : true
    },
    // 비밀번호가 비어있으면 대문자 체크하지 않음
    (v) => {
      if (!passwd.value) return true
      return policy.value.passwdUppercase === 'Y'
        ? uppercaseMinLimitRule.value(v)
        : true
    },
    // 비밀번호가 비어있으면 숫자 체크하지 않음
    (v) => {
      if (!passwd.value) return true
      return policy.value.passwdNumcase === 'Y'
        ? numcaseMinLimitRule.value(v)
        : true
    },
  ]
})

// width 클래스를 위한 CSS 변수 추가
</script>

<style scoped>
.custom-header :deep(th) {
  background-color: rgb(var(--v-theme-primary)) !important;
  color: white !important;
  font-weight: bold !important;
}

/* hover 효과도 같이 적용하고 싶다면 */
.custom-header :deep(th:hover) {
  background-color: rgba(var(--v-theme-primary), 0.7) !important;
  transition: background-color 0.3s;
}

/* 정렬 아이콘 색상도 맞춰줍니다 */
.custom-header :deep(.v-data-table-header__sort-icon) {
  color: white !important;
}

/* 테이블 셀 말줄임표 스타일 추가 */
.custom-header :deep(td) {
  max-width: 0;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

/* 특정 컬럼에 대해 다른 너비 설정 */
.custom-header :deep(td:nth-child(1)) {
  /* ID 컬럼 */
  max-width: 80px;
}

.custom-header :deep(td:nth-child(2)) {
  /* 게시판명 컬럼 */
  max-width: 150px;
}

.custom-header :deep(td:nth-child(3)) {
  /* 설명 컬럼 */
  max-width: 200px;
}

.custom-header :deep(td:nth-child(4)) {
  /* 타입 컬럼 */
  max-width: 100px;
}

/* 체크박스 컬럼은 말줄임표 적용하지 않음 */
.custom-header :deep(td:nth-child(5)),
.custom-header :deep(td:nth-child(6)),
.custom-header :deep(td:nth-child(7)),
.custom-header :deep(td:nth-child(8)) {
  max-width: none;
  overflow: visible;
  text-overflow: clip;
  white-space: normal;
}

/* 날짜 컬럼 */
.custom-header :deep(td:nth-child(9)),
.custom-header :deep(td:nth-child(10)) {
  max-width: 180px;
}

/* 삭제 버튼 컬럼 */
.custom-header :deep(td:nth-child(11)) {
  max-width: 80px;
}
</style>
