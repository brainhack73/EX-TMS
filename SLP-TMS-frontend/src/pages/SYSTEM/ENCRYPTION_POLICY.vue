<template>
  <v-card flat class="ma-0 pa-0" elevation="3">
    <v-card-title>
      <PageTitle title="암호화 정책 관리" />
    </v-card-title>
    <v-form ref="form">
      <v-row>
        <!-- -->
        <v-col cols="12">
          <v-card variant="outlined">
            <template v-slot:text>
              <PageTitle
                title="비밀번호 길이 및 로그인 시도 횟수"
                isCircle="true"
              />
            </template>
            <v-row class="pa-5">
              <v-col cols="12" md="6">
                <v-text-field
                  v-model="policy.passwdMinLimit"
                  label="비밀번호 최소 길이"
                  variant="solo-filled"
                  type="number"
                  :rules="[
                    rules.required,
                    rules.minValue(policy.passwdMinLimit, 1),
                    rules.maxValue(policy.passwdMinLimit, 99),
                  ]"
                  hint="최소 8자 이상"
                ></v-text-field>
              </v-col>
              <v-col cols="12" md="6">
                <v-text-field
                  v-model="policy.loginMaxLimit"
                  label="최대 로그인 시도 횟수"
                  variant="solo-filled"
                  type="number"
                  :rules="[
                    rules.required,
                    rules.minValue(policy.loginMaxLimit, 1),
                    rules.maxValue(policy.loginMaxLimit, 99),
                  ]"
                ></v-text-field>
              </v-col>
            </v-row>
          </v-card>
        </v-col>

        <!-- 비밀번호 복잡도 설정 -->
        <v-col cols="12">
          <v-card variant="outlined">
            <template v-slot:text>
              <PageTitle title="비밀번호 복잡도 설정" isCircle="true" />
            </template>
            <v-row class="pa-5">
              <v-col cols="12" md="4">
                <v-checkbox
                  v-model="policy.passwdUppercase"
                  label="대문자 포함 필수"
                  color="primary"
                  hide-details
                  true-value="Y"
                  false-value="N"
                ></v-checkbox>
                <v-text-field
                  v-model="policy.uppercaseMinLimit"
                  label="대문자 최소 개수"
                  variant="solo-filled"
                  type="number"
                  :rules="[
                    rules.required,
                    rules.minValue(policy.uppercaseMinLimit, 1),
                    rules.maxValue(policy.uppercaseMinLimit, 99),
                  ]"
                  hint="최소 1개 이상"
                  class="mt-2"
                ></v-text-field>
              </v-col>

              <v-col cols="12" md="4">
                <v-checkbox
                  v-model="policy.passwdNumcase"
                  label="숫자 포함 필수"
                  color="primary"
                  hide-details
                  true-value="Y"
                  false-value="N"
                ></v-checkbox>
                <v-text-field
                  v-model="policy.numcaseMinLimit"
                  label="숫자 최소 개수"
                  variant="solo-filled"
                  type="number"
                  :rules="[
                    rules.required,
                    rules.minValue(policy.numcaseMinLimit, 1),
                    rules.maxValue(policy.numcaseMinLimit, 99),
                  ]"
                  hint="최소 1개 이상"
                  class="mt-2"
                ></v-text-field>
              </v-col>
              <v-col cols="12" md="4">
                <v-checkbox
                  v-model="policy.passwdSpecialchar"
                  label="특수문자 포함 필수"
                  color="primary"
                  hide-details
                  true-value="Y"
                  false-value="N"
                ></v-checkbox>
                <v-text-field
                  v-model="policy.specialcharMinLimit"
                  label="특수문자 최소 개수"
                  variant="solo-filled"
                  type="number"
                  :rules="[
                    rules.required,
                    rules.minValue(policy.specialcharMinLimit, 1),
                    rules.maxValue(policy.specialcharMinLimit, 99),
                  ]"
                  hint="최소 1개 이상"
                  class="mt-2"
                ></v-text-field>
              </v-col>
            </v-row>
          </v-card>
        </v-col>
      </v-row>
    </v-form>
    <v-card-actions>
      <v-spacer></v-spacer>

      <v-btn
        color="primary"
        @click="savePolicy"
        variant="flat"
        :loading="loading"
      >
        저장
      </v-btn>
    </v-card-actions>
  </v-card>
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

const form = ref(null)
const loading = ref(false)

// 암호화 정책 데이터
const policy = ref({})

// 암호화 알고리즘 옵션

const rules = {
  required: (value) => !!value || t('userInfoEdit.validation.requiredField'),
  maxLength: (value, limit) =>
    !value || value.length <= limit || t('validation.length', [limit]),
  minLength: (value, limit) =>
    !value || value.length >= limit || t('validation.minLength', [limit]),
  minValue: (value, min) =>
    !value || Number(value) >= min || `최소값은 ${min}입니다.`,
  maxValue: (value, max) =>
    !value || Number(value) <= max || `최대값은 ${max}입니다.`,
}
// 정책 데이터 로드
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

// 정책 저장
const savePolicy = async () => {
  try {
    // 폼 유효성 검사
    const { valid } = await form.value.validate()
    if (!valid) {
      useToast.error('입력값을 확인해주세요.')
      return
    }

    loading.value = true
    appStore.setProgress(true)

    const response = await api.post('/policy/save', {
      ...policy.value,
    })

    if (response.status === 'OK') {
      useToast.success('암호화 정책이 저장되었습니다.')
    } else {
      useToast.error(response.message || '정책 저장에 실패했습니다.')
    }
  } catch (err) {
    console.error('정책 저장 실패:', err)
    useToast.error('정책 저장 중 오류가 발생했습니다.')
  } finally {
    loading.value = false
    appStore.setProgress(false)
  }
}

// 폼 초기화

// 컴포넌트 마운트 시 정책 로드
fetchPolicy()

// width 클래스를 위한 CSS 변수 추가
</script>

<style scoped>
.v-card {
  border-radius: 8px;
}

.v-card-title {
  font-weight: 600;
  color: var(--v-theme-primary);
}

.v-text-field {
  margin-bottom: 8px;
}

.v-checkbox {
  margin-bottom: 8px;
}

.v-select {
  margin-bottom: 8px;
}

/* 카드 스타일링 */
.v-card.v-card--variant-outlined {
  border: 1px solid rgba(var(--v-theme-outline), 0.12);
  margin-bottom: 16px;
}

/* 힌트 텍스트 스타일 */
.v-text-field .v-field__hint {
  font-size: 0.75rem;
  color: rgba(var(--v-theme-on-surface), 0.6);
}

/* 버튼 간격 */
.v-card-actions .v-btn {
  margin-left: 8px;
}

/* 로딩 상태 스타일 */
.v-btn--loading {
  pointer-events: none;
}
</style>
