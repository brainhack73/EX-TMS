<template>
  <v-row class="ma-3">
    <v-col
      cols="12"
      md="4"
      class="ma-0 pa-0 d-flex align-center justify-start ml-1 mt-1 pt-1"
    >
      <v-btn-group
        variant="outlined"
        divided
        elevation="3"
        style="border-radius: 5px; margin-top: -3px; height: 54px"
      >
        <v-text-field
          style="left: -3px; border-radius: 0"
          v-model="search"
          rounded="0"
          :label="t('systemConfig.filterInterface')"
          prepend-inner-icon="mdi-filter-outline"
          size="30"
          single-line
          class="rounded-0"
        ></v-text-field>
        <!-- <v-btn icon="mdi-plus" @click="addRow"></v-btn>
        <v-btn icon="mdi-minus" @click="deleteRow(selectedItems)"></v-btn> -->
        <!-- <v-btn
                icon="mdi-microsoft-excel"
                color="green"
                @click="downloadExcel"
              ></v-btn> -->
      </v-btn-group>
    </v-col>
    <v-spacer></v-spacer>
    <div class="mt-3">
      <v-btn
        color="white"
        density="compact"
        elevation="3"
        @click="openAdd"
        variant="flat"
        size="large"
        class="ml-2 mr-2"
        >{{ t('common.add') }}</v-btn
      >
      <!-- <v-btn
        color="grey"
        density="compact"
        elevation="3"
        @click="removeMultiItemConfirm"
        variant="flat"
        size="large"
        class="mr-2"
        >{{ $t('commcode.deleteButton') }}</v-btn
      > -->
    </div>
  </v-row>
  <div class="ma-4">
    <v-data-table
      :headers="headers"
      :items="list"
      height="calc(100vh - 570px)"
      class="ma-0 pa-0"
      item-value="idx"
      :loading="loading"
      :search="search"
      items-per-page="-1"
      @click:row="rowClick"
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
        <!-- <th class="text-center bg-primary text-no-wrap" style="width: 30px">
          <v-checkbox
            v-model="allSelected"
            color="white"
            @click="checkAll(allSelected)"
            hide-details
          ></v-checkbox>
        </th> -->
        <!-- <th
          class="text-center bg-primary text-no-wrap"
          style="width: 40px; height: 56px"
        ></th> -->
        <th
          class="text-center bg-primary text-wrap text-no-wrap"
          style="width: 30px; height: 56px; padding-left: 10px"
        >
          {{ $t('common.number') }}
        </th>
        <template v-for="header in headers" :key="header.key">
          <th class="text-center bg-primary" :style="{ width: header.width }">
            {{ header.title }}
          </th>
        </template>
      </template>

      <template v-slot:item="{ index, item }">
        <tr
          @click="rowClick(item)"
          :class="{ 'bg-blue-grey-lighten-5': item.selected }"
        >
          <!-- <td class="ma-0 pa-0 text-center">
            <v-checkbox
              class="ma-0 pa-0"
              hide-details
              v-model="item.isChecked"
              color="primary"
              @click="checkClick(item)"
            ></v-checkbox>
          </td> -->
          <!-- <td class="ma-0 pa-0 text-center align-center">
            <div>
              <v-icon
                v-if="item.isNew"
                class="mt-0 mb-0 ml-2"
                variant="flat"
                size="x-large"
                color="success"
                icon="mdi-plus"
              ></v-icon>

              <v-icon
                v-else
                class="mt-0 mb-0 ml-2"
                variant="flat"
                size="large"
                color="success"
                icon="mdi-pencil"
                @click="openEdit({ ...item })"
              ></v-icon>
            </div>
          </td> -->
          <td
            class="ma-0 pa-0 text-center align-center"
            style="padding-left: 10px"
          >
            {{ index + 1 }}
          </td>

          <td class="text-center">
            <template v-if="item.isNew">
              <v-text-field
                v-model="item.comCd"
                :label="$t('systemConfig.comId')"
                variant="solo-filled"
                density="comfortable"
                hide-details
              ></v-text-field>
            </template>
            <template v-else>
              <a href="javascript:void(0)" @click="openEdit(item)">
                {{ item.comCd }}
              </a>
            </template>
          </td>
          <td class="text-center">
            <template v-if="item.isNew">
              <v-text-field
                v-model="item.comNm"
                :label="$t('systemConfig.company')"
                variant="solo-filled"
                density="comfortable"
                maxlength="100"
                counter="100"
                :rules="[
                  (v) =>
                    !v ||
                    v.length <= 100 ||
                    $t('common.maxLength', { max: 100 }),
                ]"
                hide-details="auto"
              ></v-text-field>
            </template>
            <template v-else>
              {{ item.comNm }}
            </template>
          </td>
          <td class="text-center">
            <template v-if="item.isNew">
              <v-text-field
                v-model="item.comRegNo"
                :label="$t('systemConfig.bizRegNo')"
                variant="solo-filled"
                density="comfortable"
                maxlength="50"
                counter="50"
                :rules="[
                  (v) =>
                    !v || v.length <= 50 || $t('common.maxLength', { max: 50 }),
                ]"
                hide-details="auto"
              ></v-text-field>
            </template>
            <template v-else>
              {{ item.comRegNo }}
            </template>
          </td>
          <td class="text-center">
            <template v-if="item.isNew">
              <v-text-field
                v-model="item.delYn"
                :label="$t('systemConfig.status')"
                variant="solo-filled"
                density="comfortable"
                maxlength="1"
                counter="1"
                :rules="[
                  (v) =>
                    !v || v.length <= 1 || $t('common.maxLength', { max: 1 }),
                ]"
                hide-details="auto"
              ></v-text-field>
            </template>
            <template v-else>
              {{ item.delYn }}
            </template>
          </td>
          <td class="text-center">
            <template v-if="item.isNew">
              <v-text-field
                v-model="item.vlFrstRegYn"
                :label="$t('systemConfig.priorityRegistration')"
                variant="solo-filled"
                density="comfortable"
                maxlength="1"
                counter="1"
                :rules="[
                  (v) =>
                    !v || v.length <= 1 || $t('common.maxLength', { max: 1 }),
                ]"
                hide-details="auto"
              ></v-text-field>
            </template>
            <template v-else>
              {{ item.vlFrstRegYn }}
            </template>
          </td>
        </tr>
      </template>
    </v-data-table>
  </div>

  <v-dialog v-model="showAdd" width="1200">
    <v-card>
      <v-card-title class="bg-primary d-flex justify-space-between">
        <span class="text-h6">{{ $t('systemConfig.addCompanyTitle') }}</span>
        <v-icon @click="closeAdd">mdi-close</v-icon>
      </v-card-title>
      <v-card-text>
        <v-row>
          <v-col cols="12" sm="12" md="12">
            <div class="text-h6">
              <v-icon
                class="ma-0 pa-0"
                icon="mdi-square"
                size="small"
                color="primary"
              ></v-icon>
              company base infomation
            </div>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.comCd"
              :label="$t('systemConfig.comId')"
              variant="solo-filled"
              density="comfortable"
              maxlength="10"
              counter="10"
              :rules="[
                (v) =>
                  !v || v.length <= 10 || $t('common.maxLength', { max: 10 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.comNm"
              :label="$t('systemConfig.company')"
              variant="solo-filled"
              density="comfortable"
              maxlength="100"
              counter="100"
              :rules="[
                (v) =>
                  !v || v.length <= 100 || $t('common.maxLength', { max: 100 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.comRegNo"
              :label="$t('systemConfig.bizRegNo')"
              variant="solo-filled"
              density="comfortable"
              maxlength="50"
              counter="50"
              :rules="[
                (v) =>
                  !v || v.length <= 50 || $t('common.maxLength', { max: 50 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.repTelNo"
              :label="$t('systemConfig.repTelNo')"
              variant="solo-filled"
              density="comfortable"
              maxlength="30"
              counter="30"
              :rules="[
                (v) =>
                  !v || v.length <= 30 || $t('common.maxLength', { max: 30 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>

          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.bsAddr"
              :label="$t('systemConfig.bsAddr')"
              variant="solo-filled"
              density="comfortable"
              hide-details
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.dtAddr"
              :label="$t('systemConfig.dtAddr')"
              variant="solo-filled"
              density="comfortable"
              hide-details
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.zipCd"
              :label="$t('systemConfig.zipCd')"
              variant="solo-filled"
              density="comfortable"
              maxlength="5"
              counter="5"
              :rules="[
                (v) =>
                  !v || v.length <= 5 || $t('common.maxLength', { max: 5 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.repEmail"
              :label="$t('systemConfig.repEmail')"
              variant="solo-filled"
              density="comfortable"
              maxlength="40"
              counter="40"
              :rules="[
                (v) =>
                  !v || v.length <= 40 || $t('common.maxLength', { max: 40 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedRow.delYn"
              :label="$t('systemConfig.status')"
              variant="solo-filled"
              density="comfortable"
              maxlength="1"
              counter="1"
              :rules="[
                (v) =>
                  !v || v.length <= 1 || $t('common.maxLength', { max: 1 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="12" md="12">
            <div class="text-h6">
              <v-icon
                class="ma-0 pa-0"
                icon="mdi-square"
                size="small"
                color="primary"
              ></v-icon>
              process
            </div>
          </v-col>
          <v-col cols="12" sm="12" md="12">
            <v-switch
              v-model="selectedRow.vlFrstRegYn"
              :label="$t('systemConfig.priorityRegistration')"
              variant="solo-filled"
              density="comfortable"
              hide-details
              color="primary"
              :true-value="'Y'"
              :false-value="'N'"
            ></v-switch>
          </v-col>
        </v-row>

        <v-row class="mt-4 d-flex justify-end">
          <div></div>
          <v-spacer></v-spacer>
          <v-btn
            color="white"
            elevation="3"
            variant="flat"
            class="mr-2"
            @click="SaveAddConfirm(selectedRow)"
            >{{ $t('common.save') }}</v-btn
          >
          <v-btn color="grey" elevation="3" variant="flat" @click="closeAdd">{{
            $t('commcode.closeButton')
          }}</v-btn>
        </v-row>
      </v-card-text>
    </v-card>
  </v-dialog>

  <v-dialog v-model="showEdit" width="1200">
    <v-card>
      <v-card-title class="bg-primary d-flex justify-space-between">
        <span class="text-h6">{{ $t('systemConfig.editCompanyTitle') }}</span>
        <v-icon @click="closeEdit">mdi-close</v-icon>
      </v-card-title>
      <v-card-text>
        <v-row>
          <v-col cols="12" sm="12" md="12">
            <div class="text-h6">
              <v-icon
                class="ma-0 pa-0"
                icon="mdi-square"
                size="small"
                color="primary"
              ></v-icon>
              company base infomation
            </div>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.comCd"
              :label="$t('systemConfig.comId')"
              variant="solo-filled"
              density="comfortable"
              readonly
              hide-details
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.comNm"
              :label="$t('systemConfig.company')"
              variant="solo-filled"
              density="comfortable"
              maxlength="100"
              counter="100"
              :rules="[
                (v) =>
                  !v || v.length <= 100 || $t('common.maxLength', { max: 100 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.comRegNo"
              :label="$t('systemConfig.bizRegNo')"
              variant="solo-filled"
              density="comfortable"
              maxlength="50"
              counter="50"
              :rules="[
                (v) =>
                  !v || v.length <= 50 || $t('common.maxLength', { max: 50 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.repTelNo"
              :label="$t('systemConfig.repTelNo')"
              variant="solo-filled"
              density="comfortable"
              maxlength="30"
              counter="30"
              :rules="[
                (v) =>
                  !v || v.length <= 30 || $t('common.maxLength', { max: 30 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>

          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.bsAddr"
              :label="$t('systemConfig.bsAddr')"
              variant="solo-filled"
              density="comfortable"
              hide-details
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.dtAddr"
              :label="$t('systemConfig.dtAddr')"
              variant="solo-filled"
              density="comfortable"
              hide-details
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.zipCd"
              :label="$t('systemConfig.zipCd')"
              variant="solo-filled"
              density="comfortable"
              maxlength="5"
              counter="5"
              :rules="[
                (v) =>
                  !v || v.length <= 5 || $t('common.maxLength', { max: 5 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.repEmail"
              :label="$t('systemConfig.repEmail')"
              variant="solo-filled"
              density="comfortable"
              maxlength="40"
              counter="40"
              :rules="[
                (v) =>
                  !v || v.length <= 40 || $t('common.maxLength', { max: 40 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="6">
            <v-text-field
              v-model="selectedEditRow.delYn"
              :label="$t('systemConfig.status')"
              variant="solo-filled"
              density="comfortable"
              maxlength="1"
              counter="1"
              :rules="[
                (v) =>
                  !v || v.length <= 1 || $t('common.maxLength', { max: 1 }),
              ]"
              hide-details="auto"
            ></v-text-field>
          </v-col>

          <v-col cols="12" sm="12" md="12">
            <div class="text-h6">
              <v-icon
                class="ma-0 pa-0"
                icon="mdi-square"
                size="small"
                color="primary"
              ></v-icon>
              process
            </div>
          </v-col>
          <v-col cols="12" sm="12" md="12">
            <v-switch
              v-model="selectedEditRow.vlFrstRegYn"
              :label="$t('systemConfig.priorityRegistration')"
              variant="solo-filled"
              density="comfortable"
              hide-details
              color="primary"
              :true-value="'Y'"
              :false-value="'N'"
            ></v-switch>
          </v-col>
        </v-row>

        <v-row class="mt-4 d-flex justify-end">
          <div></div>
          <v-spacer></v-spacer>
          <v-btn
            color="white"
            elevation="3"
            variant="flat"
            class="mr-2"
            @click="SaveConfirm(selectedEditRow)"
            >{{ $t('common.save') }}</v-btn
          >
          <v-btn color="grey" elevation="3" variant="flat" @click="closeEdit">{{
            $t('commcode.closeButton')
          }}</v-btn>
        </v-row>
      </v-card-text>
    </v-card>
  </v-dialog>

  <ConfirmDialog
    :value="showConfirm"
    :title="confirmTitle"
    :message="confirmMessage"
    :confirmText="confirmText"
    :cancelText="cancelText"
    :confirmFunction="handleConfirm"
    :cancelFunction="handleClose"
  />
</template>

<script setup>
const api = inject('$api')
import { ref, onMounted, inject, computed } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import * as XLSX from 'xlsx'
import { useI18n } from 'vue-i18n'
const { t } = useI18n()
import { useAppStore } from '@/stores/app'
const appStore = useAppStore()
const useToast = useToastStore()
const toast = useToast

//#############################################
//#########  모달 필수 영역            ###########
//#############################################
const showConfirm = ref(false)
const confirmTitle = ref('')
const confirmMessage = ref('')
const confirmText = ref('')
const cancelText = ref('')
const handleConfirm = ref(null)
const handleClose = ref(null)

const confirmDialog = async (
  isShow,
  title,
  message,
  Ytext,
  Ntext,
  confirmFunction,
  cancelFunction
) => {
  showConfirm.value = isShow
  confirmTitle.value = title
  confirmMessage.value = message
  confirmText.value = Ytext
  cancelText.value = Ntext
  handleConfirm.value = confirmFunction
  handleClose.value = cancelFunction
}

const closeConfirm = () => {
  showConfirm.value = false
  // console.log('삭제 확인 모달 닫기')
  initConfirm()
}

const initConfirm = () => {
  showConfirm.value = false
  confirmTitle.value = ''
  confirmMessage.value = ''
  confirmText.value = ''
  cancelText.value = ''
  handleConfirm.value = null
  handleClose.value = null
  // console.log('삭제 확인 모달 초기화')
}
//#############################################
//#########  변수 선언 영역            ###########
//#############################################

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

// 탭 관련 변수
const activeTab = ref('tab1')

// 검색 조건 필드
const searchKeyword1 = ref(appStore.houseCd)
const searchKeyword2 = ref(appStore.houseDesc)
const showAdd = ref(false)
const selectedEditRow = ref({})
// 기본 변수 설정
const search = ref('')
const loading = ref(false)
const allSelected = ref(false)
const selectedItem = ref(null)

const checkedItem = ref([])
const EXCEL_TYPE =
  'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'

// 데이터 테이블 헤더 - computed로 변경하여 동적 번역 적용
const headers = computed(() => [
  {
    title: t('systemConfig.comId'),
    text: t('systemConfig.comId'),
    align: 'left',
    key: 'comCd',
    sortable: true,
  },
  {
    title: t('systemConfig.company'),
    text: t('systemConfig.company'),
    align: 'left',
    key: 'comNm',
    sortable: true,
  },
  {
    title: t('systemConfig.bizRegNo'),
    text: t('systemConfig.bizRegNo'),
    align: 'left',
    key: 'comRegNo',
    sortable: true,
  },
  {
    title: t('systemConfig.status'),
    text: t('systemConfig.status'),
    align: 'center',
    key: 'delYn',
    sortable: true,
  },
  {
    title: t('systemConfig.priorityRegistration'),
    text: t('systemConfig.priorityRegistration'),
    align: 'center',
    key: 'vlFrstRegYn',
    sortable: true,
  },
])

// 추가 탭 변수 설정
const showEdit = ref(false)
const selectedRow = ref({})
const searchTab2 = ref('')
const loadingTab2 = ref(false)
const allSelectedTab2 = ref(false)
const listTab2 = ref([])
const selectedItemTab2 = ref(null)
const checkedItemTab2 = ref([])
const selectedItems = ref([])
const addItems = ref([])

onMounted(() => {
  init()
  selectedItems.value = []
  selectedRow.value = null
  addItems.value = []
  allSelected.value = false
})

//#############################################
//######### 함수 영역                 ###########
//#############################################

// 공통코드 조회 함수
const fetchCommCodeList = async (codeGrp, listObj, ref1, isAll) => {
  try {
    loading.value = true
    let params = {
      codeGrp: codeGrp,
    }

    // console.log('params : ', params)
    const response = await api.post('/CommCode/commCodeDtlList', params)

    if (response.status === 'OK') {
      if (isAll) {
        listObj.value.push({
          code: '',
          codeNm: t('common.all'),
        })
      }
      listObj.value.push(...response.data.codeDtlList)
      if (ref1) {
        listObj.value = listObj.value.filter((item) => item.ref1 === ref1)
      }
      // console.log('pjtStatusList : ', listObj.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

// 날짜 포맷 변환 함수
// 날짜 포맷 변환 함수
const formatDateToYyyyMmDd = (date) => {
  if (date == null || date == '') {
    return ''
  }

  // date가 문자열인 경우 Date 객체로 변환
  if (typeof date === 'string') {
    // YYYYMMDD 형식의 문자열인 경우
    if (date.length === 8 && /^\d{8}$/.test(date)) {
      const year = parseInt(date.substring(0, 4), 10)
      const month = parseInt(date.substring(4, 6), 10) - 1
      const day = parseInt(date.substring(6, 8), 10)
      date = new Date(year, month, day)
    } else {
      // ISO 형식의 문자열인 경우
      date = new Date(date)
    }
  }

  // Date 객체가 아닌 경우 빈 문자열 반환
  if (!(date instanceof Date) || isNaN(date)) {
    return ''
  }

  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  const hour = String(date.getHours()).padStart(2, '0')
  const minute = String(date.getMinutes()).padStart(2, '0')
  const second = String(date.getSeconds()).padStart(2, '0')
  return `${year}-${month}-${day} ${hour}:${minute}:${second}`
}

// 날짜 선택 시 호출되는 함수
const changestartDt = (newDate) => {
  search.value.startDt = new Date(
    newDate.getFullYear(),
    newDate.getMonth(),
    newDate.getDate(),
    0,
    0,
    0
  )
}

// 날짜 선택 시 호출되는 함수
const changeEndDt = (newDate) => {
  search.value.endDt = new Date(
    newDate.getFullYear(),
    newDate.getMonth(),
    newDate.getDate(),
    23,
    59,
    59
  )
}

// 날짜 변경 함수 (yyyyMMdd 포맷으로 변환)
const changeDt = (index, newDate, item, field) => {
  item[field] = newDate
}

// 상태 변경 함수
const changeStatus = (value) => {
  iObject.value.status = value
}

// 공통코드 조회 함수
const commCodeProcess = async () => {
  // await fetchCommCodeList('prj_sts_cd', pjtStatusList, null, false)
  // await fetchCommCodeList('prj_sts_cd', pjtStatusListAll, null, true)
  fetchList()
}

// 공통코드 조회 함수
const codeToCodeNm = (code, listObj) => {
  const codeNm = listObj.value.find((item) => item.code === code)
  return codeNm ? codeNm.codeNm : ''
}

const codeNmToCode = (codeNm, listObj) => {
  const code = listObj.value.find((item) => item.codeNm === codeNm)
  return code ? code.code : ''
}

// 행 추가 함수
const addRow = () => {
  const newIdx = list.value.length
  list.value.push({
    isNew: true,
    isChecked: true,
    idx: newIdx,
    comCd: '',
    comNm: '',
    comRegNo: '',
    repTelNo: '',
    repEmail: '',
    bsAddr: '',
    dtAddr: '',
    delYn: '',
    vlFrstRegYn: '',
    houseCd: appStore.houseCd,
  })

  // 추가된 행을 선택 상태로 변경 걍우 사용 isChecked = true 필요
  selectedItems.value.push(list.value.find((i) => i.idx === newIdx))

  console.log('selectedItems.value : ', selectedItems.value)
}

const deleteRow = (selectedItems) => {
  list.value = list.value.filter((i) => !selectedItems.includes(i))
  selectedItems.value = []
  checkAllCancel()
}

// 행 체크 함수
const checkClick = (item) => {
  // console.log('checkClick : ' + item)
  if (!item.isChecked) {
    selectedItems.value.push(item)
  } else {
    selectedItems.value = selectedItems.value.filter((i) => i.idx !== item.idx)
    // console.log(selectedItems.value)
  }
  if (selectedItems.value.length !== list.value.length) {
    allSelected.value = false
  } else {
    allSelected.value = true
  }
}

// 모든 행 체크 함수
const checkAll = (isBool) => {
  // console.log('checkAll : ' + isBool)
  if (!isBool) {
    selectedItems.value = list.value
    list.value.forEach((item) => {
      item.isChecked = true
    })
  } else {
    selectedItems.value = []
    list.value.forEach((item) => {
      item.isChecked = false
    })
  }
  //console.log(selectedItems.value)
}
const checkAllCancel = () => {
  list.value.forEach((item) => {
    item.isChecked = false
  })
  selectedItems.value = []
}

const downloadExcel = async (fileName) => {
  const workbook = new ExcelJS.Workbook()
  const worksheet = workbook.addWorksheet(fileName)

  // 헤더 추가
  worksheet.columns = headers.value.map((header) => ({
    header: header.text,
    key: header.key,
    width: 20, // 원하는 너비 설정
  }))

  // 데이터 추가
  list.value.forEach((item) => {
    const row = {}
    headers.value.forEach((header) => {
      if (
        header.key === 'plcyNo' ||
        header.key === 'houseCd' ||
        header.key === 'comCd'
      ) {
        row[header.key] = item[header.key]
      } else {
        row[header.key] = item[header.key]
      }
    })

    // 새로운 행 추가
    const newRow = worksheet.addRow(row)

    // 데이터가 있는 행의 셀을 가운데 정렬하고 테두리 추가
    newRow.eachCell((cell) => {
      cell.alignment = { horizontal: 'center', vertical: 'middle' } // 가운데 정렬
      cell.border = {
        top: { style: 'thin' },
        left: { style: 'thin' },
        bottom: { style: 'thin' },
        right: { style: 'thin' },
      } // 테두리 추가
    })
  })

  // 헤더 스타일 설정
  headers.value.forEach((header, index) => {
    const cell = worksheet.getCell(1, index + 1) // 첫 번째 행의 헤더 셀
    if (header.text) {
      // 헤더에 글씨가 있는 경우
      cell.fill = {
        type: 'pattern',
        pattern: 'solid',
        fgColor: { argb: '1c88e5' }, // 배경색
      }
      cell.font = {
        color: { argb: 'FFFFFF' }, // 글씨색을 흰색으로 설정
        bold: true,
      }
      cell.alignment = { horizontal: 'center' } // 중앙 정렬
    }
  })

  // 엑셀 파일 생성
  const buffer = await workbook.xlsx.writeBuffer()
  const blob = new Blob([buffer], {
    type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
  })
  const url = window.URL.createObjectURL(blob)
  const link = document.createElement('a')
  link.href = url
  link.setAttribute('download', fileName + '.xlsx') // 다운로드할 파일 이름
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}

const closeProjectDetail = () => {
  showProjectDetail.value = false
}

const openProjectDetail = (item) => {
  // console.log('openProjectDetail : ' + item)
  // console.log('showProjectDetail : ' + showProjectDetail.value)
  showProjectDetail.value = true
  prjIdItem.value = item
}

const rowClick = (item) => {
  // for (const row of list.value) {
  //   row.selected = false
  // }
  // item.selected = !item.selected
}

const openEdit = (item) => {
  selectedEditRow.value = {
    ...item,
  }
  showEdit.value = true
  // console.log('selectedRow.value : ' + JSON.stringify(selectedRow.value))
}

const closeEdit = () => {
  showEdit.value = false
  fetchList()
}

const openAdd = () => {
  showAdd.value = true
  selectedRow.value = {}
}

const closeAdd = () => {
  showAdd.value = false
  fetchList()
}

function formatStringToDate(dateString) {
  // 8자리 문자열이 YYYYMMDD 형식인지 확인
  if (dateString.length !== 8) {
    throw new Error('Invalid date string format. Expected format is YYYYMMDD.')
  }

  // 문자열을 연도, 월, 일로 분리
  const year = parseInt(dateString.substring(0, 4), 10)
  const month = parseInt(dateString.substring(4, 6), 10) - 1 // 월은 0부터 시작
  const day = parseInt(dateString.substring(6, 8), 10)

  // Date 객체 생성
  const date = new Date(year, month, day)
  return date
}

const dateUpdate = (newDate, item, field) => {
  item[field] = newDate
}

const validationCheck = (item) => {
  console.log(item)
  // if (
  //   item.plcyNo == null ||
  //   item.plcyNo == '' ||
  //   item.plcyNo == undefined ||
  //   item.plcyNo == 'undefined' ||
  //   item.plcyNo.length > 8
  // ) {
  //   useToast.error(t('asPolicyManagement.validation.invalidPolicyNo'), {
  //     position: 'bottom-right',
  //   })
  //   return false
  // }
  return true
}

//#############################################
//######### API 영역                 ###########
//#############################################

// 리스트 조회 함수
const list = ref([])
const fetchList = async () => {
  try {
    loading.value = true
    let params = {
      houseCd: appStore.houseCd,
    }

    // console.log('params : ', params)
    const response = await api.post('/sysconfig/company/list', params)

    if (response.status === 'OK') {
      list.value = Array.isArray(response.data) ? response.data : []
      console.log(list.value)

      list.value.forEach((item, index) => {
        item.isChecked = false
        item.idx = index
      })
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

// 행 삭제 함수
// const removeItemConfirmRow = async (item, idx) => {
//   if (item.isNew) {
//     list.value = list.value.filter((i) => i.idx !== idx)
//   } else {
//     // 삭제 확인 모달 생성
//     showConfirm.value = true
//     // console.log(showConfirm.value)
//     confirmDialog(
//       showConfirm.value,
//       t('asPolicyManagement.deleteConfirm'),
//       t('asPolicyManagement.deleteConfirmMessage', { name: item.mdlNo }),
//       t('asPolicyManagement.delete'),
//       t('common.cancel'),
//       () => {
//         removeItem(item)
//         closeConfirm()
//       },
//       () => closeConfirm()
//     )
//   }
// }
// // 행 삭제 API 함수
// const removeItem = async (item) => {
//   try {
//     appStore.setProgress(true)
//     // api 인스턴스를  사용하여 POST 요청
//     const response = await api.post('/info/model/delete', item)
//     if (response.message === 'SUCCESS') {
//       useToast.success(t('common.deleted'))
//       closeType.value = 'SUCCESS'
//       checkAllCancel() // 모든 행 체크 취소
//     } else {
//       useToast.error(t('common.deleteFailed'))
//       closeType.value = 'FAIL'
//     }
//   } catch (err) {
//     console.log(err)
//     console.log('Failed to create post')
//   } finally {
//     appStore.setProgress(false)
//     fetchList()
//   }
// }

// 다중 행 삭제 모달 함수
const removeMultiItemConfirm = async () => {
  //validate 함수영역
  if (selectedItems.value.length === 0) {
    useToast.error(t('common.selectDeleteItems'), {
      position: 'bottom-right',
    })
    return
  }
  // 삭제 확인 모달 생성
  showConfirm.value = true
  // console.log(showConfirm.value)
  confirmDialog(
    showConfirm.value,
    t('asPolicyManagement.deleteConfirm'),
    t('asPolicyManagement.deleteMultipleConfirmMessage', {
      count: selectedItems.value.length,
    }),
    t('asPolicyManagement.delete'),
    t('common.cancel'),
    () => {
      for (const item of selectedItems.value) {
        if (item.isNew) {
          list.value = list.value.filter((i) => i.ifId !== item.ifId)
          selectedItems.value = selectedItems.value.filter(
            (i) => i.ifId !== item.ifId
          )
        }
      }

      if (selectedItems.value.length > 0) {
        removeMultiItem(selectedItems.value)
      } else {
        useToast.success(t('common.deleted'))
      }
      closeConfirm()
    },
    () => closeConfirm()
  )
}
// 다중 행 삭제 API 함수
const removeMultiItem = async (selectedItems) => {
  try {
    appStore.setProgress(true)
    // api 인스턴스를  사용하여 POST 요청
    const response = await api.post(
      '/sysconfig/interface/delete',
      selectedItems
    )

    if (response.message === 'SUCCESS') {
      useToast.success(t('common.deleted'))
      closeType.value = 'SUCCESS'
      checkAllCancel() // 모든 행 체크 취소
    } else {
      useToast.error(t('common.deleteFailed'))
      closeType.value = 'FAIL'
    }
  } catch (err) {
    console.log(err)
    console.log('Failed to create post')
  } finally {
    appStore.setProgress(false)
    fetchList()
  }
}

// 행 저장 모달 함수
const SaveConfirm = async (item) => {
  //Validate 함수영역
  console.log('SaveConfirm params : ' + JSON.stringify(item))
  if (!validationCheck(item)) {
    useToast.error(t('common.invalidSaveData'), {
      position: 'bottom-right',
    })
    return
  }
  // 삭제 확인 모달 생성
  showConfirm.value = true
  // console.log(showConfirm.value)
  confirmDialog(
    showConfirm.value,
    t('asPolicyManagement.saveConfirm'),
    t('asPolicyManagement.saveConfirmMessage'),
    t('asPolicyManagement.save'),
    t('common.cancel'),
    () => {
      saveItem(item)
      closeConfirm()
    },
    () => closeConfirm()
  )
}
// 행 저장 API 함수
const saveItem = async (item) => {
  try {
    appStore.setProgress(true)

    const copyItem = { ...item }
    copyItem.comCdParam = copyItem.comCd

    console.log('saveItem Params : ' + item)
    const response = await api.post('/sysconfig/company/update', copyItem)

    if (response.message === 'SUCCESS') {
      useToast.success(t('common.saved'))
      closeEdit()
    } else {
      useToast.error(t('common.saveFailed'))
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    appStore.setProgress(false)
  }
}

// 행 저장 모달 함수
const SaveAddConfirm = async (item) => {
  //Validate 함수영역
  console.log('SaveConfirm params : ' + JSON.stringify(item))
  if (!validationCheck(item)) {
    useToast.error(t('common.invalidSaveData'), {
      position: 'bottom-right',
    })
    return
  }
  // 삭제 확인 모달 생성
  showConfirm.value = true
  // console.log(showConfirm.value)
  confirmDialog(
    showConfirm.value,
    t('asPolicyManagement.saveConfirm'),
    t('asPolicyManagement.saveConfirmMessage'),
    t('asPolicyManagement.save'),
    t('common.cancel'),
    () => {
      saveAddItem(item)
      closeConfirm()
    },
    () => closeConfirm()
  )
}

const saveAddItem = async (item) => {
  try {
    appStore.setProgress(true)

    const copyItem = { ...item }
    copyItem.houseCd = appStore.houseCd
    copyItem.comCdParam = copyItem.comCd

    console.log('saveAddItem Params : ' + item)
    const response = await api.post('/sysconfig/company/insert', copyItem)

    if (response.message === 'SUCCESS') {
      useToast.success(t('common.saved'))
      closeAdd()
    } else {
      useToast.error(t('common.saveFailed'))
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    appStore.setProgress(false)
  }
}

// 다중 행 저장 모달 함수
const SaveMultiConfirm = async () => {
  addItems.value = []
  for (const item of list.value) {
    if (item.isNew) {
      const copyItem = { ...item }
      addItems.value.push(copyItem)
    }
  }

  if (addItems.value.length === 0) {
    useToast.error(t('asPolicyManagement.addItemsToSave'), {
      position: 'bottom-right',
    })
    return
  }

  for (const item of addItems.value) {
    if (!validationCheck(item)) {
      useToast.error(t('common.invalidSaveData'), {
        position: 'bottom-right',
      })
      return
    }
  }

  // 삭제 확인 모달 생성
  showConfirm.value = true
  // console.log(showConfirm.value)
  confirmDialog(
    showConfirm.value,
    t('asPolicyManagement.saveConfirm'),
    t('asPolicyManagement.saveMultipleConfirmMessage', {
      count: addItems.value.length,
    }),
    t('asPolicyManagement.save'),
    t('common.cancel'),
    () => {
      saveMultiItem()
      closeConfirm()
    },
    () => closeConfirm()
  )
}
// 다중 행 저장 API 함수
const saveMultiItem = async () => {
  try {
    appStore.setProgress(true)

    const response = await api.post(
      '/sysconfig/interface/insert',
      addItems.value
    )
    if (response.message === 'SUCCESS') {
      useToast.success(t('common.saved'))
      fetchList()
      checkAllCancel() // 모든 행 체크 취소
    } else {
      useToast.error(t('common.saveFailed'))
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    appStore.setProgress(false)
  }
}

//#############################################
//#########  init 영역               ###########
//#############################################

const init = () => {
  selectedItems.value = []
  addItems.value = []

  fetchList()
}
init()

//#############################################
//######### 함수 init실행 영역         ###########
//#############################################

commCodeProcess()
</script>

<style scoped>
.selected-row {
  background-color: #d0f0f4;
}

.custom-tab {
  background-color: rgb(226, 226, 226);
}
.custom-tab.v-tab--selected {
  background-color: #3c5b82;
  font-weight: bold;
}
</style>
