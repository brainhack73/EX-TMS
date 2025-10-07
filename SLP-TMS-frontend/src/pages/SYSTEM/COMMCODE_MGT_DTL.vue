<template>
  <v-card flat class="mt-3 pa-0" elevation="3">
    <v-row class="ma-3">
      <v-col
        cols="12"
        md="8"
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
            :label="t('commcodeMgtDtl.filterLabel')"
            prepend-inner-icon="mdi-filter-outline"
            size="30"
            single-line
            class="rounded-0"
          ></v-text-field>
          <v-btn
            icon="mdi-plus"
            @click="addRow"
            :title="t('commcodeMgtDtl.addRow')"
          ></v-btn>
          <v-btn
            icon="mdi-minus"
            @click="deleteRow(selectedItems)"
            :title="t('commcodeMgtDtl.deleteRow')"
          ></v-btn>
          <v-btn
            icon="mdi-microsoft-excel"
            color="green"
            @click="downloadExcel(t('commcodeMgtDtl.title'))"
            :title="t('commcodeMgtDtl.downloadExcel')"
          ></v-btn>
          <v-btn
            icon="mdi-table-arrow-down"
            color="green"
            @click="
              downloadExcelTemp(
                t('commcodeMgtDtl.title') +
                  ' ' +
                  t('commcodeMgtDtl.downloadExcelTemp')
              )
            "
            :title="t('commcodeMgtDtl.downloadExcelTemp')"
          ></v-btn>
          <v-btn
            icon="mdi-table-arrow-up"
            color="green"
            @click="openUpload"
            :title="t('commcodeMgtDtl.uploadExcel')"
          ></v-btn>
        </v-btn-group>
      </v-col>
      <v-spacer></v-spacer>
      <div class="mt-3">
        <v-btn
          color="white"
          density="compact"
          elevation="3"
          @click="SaveMultiConfirm"
          variant="flat"
          size="large"
          class="ml-2 mr-2"
          >{{ t('commcodeMgtDtl.newSave') }}</v-btn
        >
        <v-btn
          color="grey"
          density="compact"
          elevation="3"
          @click="removeMultiItemConfirm"
          variant="flat"
          size="large"
          class="mr-2"
          >{{ t('commcodeMgtDtl.delete') }}</v-btn
        >
      </div>
    </v-row>
    <div class="ma-4">
      <v-data-table
        :headers="headers"
        :items="list"
        height="calc(100vh - 380px)"
        class="ma-0 pa-0 justify-center"
        item-value="idx"
        :loading="loading"
        :search="search"
        items-per-page="-1"
        hide-default-footer
        @click:row="onRowClick"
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
            <div class="text-grey">{{ t('common.noData') }}</div>
          </div>
        </template>
        <template v-slot:headers="{}">
          <th class="text-center bg-primary text-no-wrap" style="width: 30px">
            <v-checkbox
              v-model="allSelected"
              color="white"
              @click="checkAll(allSelected)"
              hide-details
            ></v-checkbox>
          </th>
          <th
            class="text-center bg-primary text-no-wrap"
            style="width: 40px"
          ></th>
          <th class="text-center bg-primary text-no-wrap" style="width: 30px">
            {{ t('commcodeMgtDtl.number') }}
          </th>
          <template v-for="header in headers" :key="header.key">
            <th class="text-center bg-primary" :style="{ width: header.width }">
              <span v-html="header.title"></span>
            </th>
          </template>
        </template>

        <template v-slot:item="{ index, item }">
          <tr
            @click="onRowClick(item, index)"
            :class="{ 'bg-blue-grey-lighten-5': isSelected === index }"
          >
            <td class="ma-0 pa-0 text-center">
              <v-checkbox
                class="ma-0 pa-0"
                hide-details
                v-model="item.isChecked"
                color="primary"
                @click="checkClick(item)"
              ></v-checkbox>
            </td>
            <td class="ma-0 pa-0 text-center align-center">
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
            </td>
            <td class="ma-0 pa-0 text-center align-center">
              {{ index + 1 }}
            </td>
            <!-- 그룹코드 -->
            <td class="text-center">
              <template v-if="item.isNew">
                <v-text-field
                  v-model="item.code"
                  :label="t('commcodeMgtDtl.detailCode')"
                  variant="solo-filled"
                  density="comfortable"
                  :rules="[
                    (v) =>
                      v !== null ||
                      v !== '' ||
                      t('commcodeMgtDtl.validation.inputFieldRequired'),
                  ]"
                ></v-text-field>
              </template>
              <template v-else>
                {{ item.code }}
              </template>
            </td>
            <td class="text-center">
              <template v-if="item.isNew">
                <v-text-field
                  v-model="item.codeNm"
                  :label="t('commcodeMgtDtl.detailCodeName')"
                  variant="solo-filled"
                  density="comfortable"
                  :rules="[
                    (v) =>
                      v !== null ||
                      v !== '' ||
                      t('commcodeMgtDtl.validation.inputFieldRequired'),
                  ]"
                ></v-text-field>
              </template>
              <template v-else>
                {{ item.codeNm }}
              </template>
            </td>
            <td class="text-center">
              <template v-if="item.isNew">
                <v-text-field
                  v-model="item.ref1"
                  :label="t('commcodeMgtDtl.ref1')"
                  variant="solo-filled"
                  density="comfortable"
                  :rules="[
                    (v) =>
                      v !== null ||
                      v !== '' ||
                      t('commcodeMgtDtl.validation.inputFieldRequired'),
                  ]"
                ></v-text-field>
              </template>
              <template v-else>
                {{ item.ref1 }}
              </template>
            </td>
            <td class="text-center">
              <template v-if="item.isNew">
                <v-text-field
                  v-model="item.ref2"
                  :label="t('commcodeMgtDtl.ref2')"
                  variant="solo-filled"
                  density="comfortable"
                  :rules="[
                    (v) =>
                      v !== null ||
                      v !== '' ||
                      t('commcodeMgtDtl.validation.inputFieldRequired'),
                  ]"
                ></v-text-field>
              </template>
              <template v-else>
                {{ item.ref2 }}
              </template>
            </td>
            <td class="text-center">
              <template v-if="item.isNew">
                <v-text-field
                  v-model="item.ref3"
                  :label="t('commcodeMgtDtl.ref3')"
                  variant="solo-filled"
                  density="comfortable"
                  :rules="[
                    (v) =>
                      v !== null ||
                      v !== '' ||
                      t('commcodeMgtDtl.validation.inputFieldRequired'),
                  ]"
                ></v-text-field>
              </template>
              <template v-else>
                {{ item.ref3 }}
              </template>
            </td>
            <td class="text-center">
              <template v-if="item.isNew">
                <v-text-field
                  v-model="item.ref4"
                  :label="t('commcodeMgtDtl.ref4')"
                  variant="solo-filled"
                  density="comfortable"
                  :rules="[
                    (v) =>
                      v !== null ||
                      v !== '' ||
                      t('commcodeMgtDtl.validation.inputFieldRequired'),
                  ]"
                ></v-text-field>
              </template>
              <template v-else>
                {{ item.ref4 }}
              </template>
            </td>
            <td class="text-center">
              <template v-if="item.isNew">
                <v-text-field
                  v-model="item.ref5"
                  :label="t('commcodeMgtDtl.ref5')"
                  variant="solo-filled"
                  density="comfortable"
                  :rules="[
                    (v) =>
                      v !== null ||
                      v !== '' ||
                      t('commcodeMgtDtl.validation.inputFieldRequired'),
                  ]"
                ></v-text-field>
              </template>
              <template v-else>
                {{ item.ref5 }}
              </template>
            </td>
            <td class="text-center">
              {{ item.frstUsrId }}
            </td>
            <td class="text-center">
              {{ formatDateToYyyyMmDd(item.frstRgstDttm) }}
            </td>
          </tr>
        </template>
      </v-data-table>
    </div>
  </v-card>

  <v-dialog v-model="dialogUpload" width="500">
    <v-card>
      <v-card-title>
        <span class="text-h6">{{ t('commcodeMgtDtl.excelUpload') }}</span>
      </v-card-title>
      <v-card-text>
        <v-file-input
          v-model="selectedFile"
          @change="changeFile"
          :label="t('commcodeMgtDtl.excelFileUpload')"
          accept=".xlsx, .xls"
        />
      </v-card-text>
      <v-card-actions>
        <v-btn @click="closeUpload">{{ t('commcodeMgtDtl.close') }}</v-btn>
        <v-btn @click="handleFileUpload">{{
          t('commcodeMgtDtl.upload')
        }}</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>

  <v-dialog v-model="showEdit" width="800">
    <v-card>
      <v-card-title class="bg-primary d-flex justify-space-between">
        <span class="text-h6">{{ t('commcodeMgtDtl.editTitle') }}</span>
        <v-icon @click="closeEdit">mdi-close</v-icon>
      </v-card-title>
      <v-card-text>
        <v-row>
          <v-col cols="12" sm="6" md="4">
            <v-text-field
              v-model="selectedRow.code"
              :label="t('commcodeMgtDtl.detailCode')"
              variant="solo-filled"
              density="comfortable"
              disabled
              hide-details
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="4">
            <v-text-field
              v-model="selectedRow.codeNm"
              :label="t('commcodeMgtDtl.detailCodeName')"
              variant="solo-filled"
              density="comfortable"
              :rules="[
                (v) =>
                  v !== null ||
                  v !== '' ||
                  t('commcodeMgtDtl.validation.inputFieldRequired'),
              ]"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="4">
            <v-text-field
              v-model="selectedRow.ref1"
              :label="t('commcodeMgtDtl.ref1')"
              variant="solo-filled"
              density="comfortable"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="4">
            <v-text-field
              v-model="selectedRow.ref2"
              :label="t('commcodeMgtDtl.ref2')"
              variant="solo-filled"
              density="comfortable"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="4">
            <v-text-field
              v-model="selectedRow.ref3"
              :label="t('commcodeMgtDtl.ref3')"
              variant="solo-filled"
              density="comfortable"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="4">
            <v-text-field
              v-model="selectedRow.ref4"
              :label="t('commcodeMgtDtl.ref4')"
              variant="solo-filled"
              density="comfortable"
            ></v-text-field>
          </v-col>
          <v-col cols="12" sm="6" md="4">
            <v-text-field
              v-model="selectedRow.ref5"
              :label="t('commcodeMgtDtl.ref5')"
              variant="solo-filled"
              density="comfortable"
            ></v-text-field>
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
            @click="SaveConfirm(selectedRow)"
            >{{ t('commcodeMgtDtl.save') }}</v-btn
          >
          <v-btn color="grey" elevation="3" variant="flat" @click="closeEdit">{{
            t('commcodeMgtDtl.close')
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
import { useAppStore } from '@/stores/app'
import { ref, watch, defineEmits, defineProps, computed } from 'vue'
import { formatDate } from '@/utils'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'
const { t } = useI18n()
const useToast = useToastStore()
import ExcelJS from 'exceljs'
const appStore = useAppStore()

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

const search = ref('') // 검색 조건
const dialog = ref(false) // 모달 조건
const loading = ref(false) // 로딩 조건
const confirmDelete = ref(false) // 삭제 조건
const allSelected = ref(false) // 모든 행 체크 조건
const list = ref([]) // 리스트 조건
const selectedRow = ref(null) // 선택된 행 조건
const selectedItem = ref(null) // 선택된 아이템 조건
const showEdit = ref(false) // 프로젝트 수정 모달 조건
const today = new Date() // 오늘 날짜 조건
const lastMonth = new Date(today) // 한달 전 날짜 조건
const dialogUpload = ref(false) // 엑셀 업로드 모달 조건
const selectedFile = ref(null) // 선택된 파일을 저장할 변수

const selectedItems = ref([]) // 선택된 아이템 조건
const closeType = ref('')
const addItems = ref([])
const pjtStatusList = ref([])

const props = defineProps({
  codeGrp: {
    type: String,
    default: '',
  },
})

watch(
  () => props.codeGrp,
  (newValue) => {
    fetchList()
    console.log('codeGrp : ', newValue)
  }
)

const headers = computed(() => [
  {
    title: t('commcodeMgtDtl.detailCode'),
    key: 'code',
    align: 'center',
    text: t('commcodeMgtDtl.detailCode'),
  },
  {
    title: t('commcodeMgtDtl.detailCodeName'),
    key: 'codeNm',
    align: 'center',
    text: t('commcodeMgtDtl.detailCodeName'),
  },
  {
    title: t('commcodeMgtDtl.ref1'),
    key: 'ref1',
    align: 'center',
    text: t('commcodeMgtDtl.ref1'),
  },
  {
    title: t('commcodeMgtDtl.ref2'),
    key: 'ref2',
    align: 'center',
    text: t('commcodeMgtDtl.ref2'),
  },
  {
    title: t('commcodeMgtDtl.ref3'),
    key: 'ref3',
    align: 'center',
    text: t('commcodeMgtDtl.ref3'),
  },
  {
    title: t('commcodeMgtDtl.ref4'),
    key: 'ref4',
    align: 'center',
    text: t('commcodeMgtDtl.ref4'),
  },
  {
    title: t('commcodeMgtDtl.ref5'),
    key: 'ref5',
    align: 'center',
    text: t('commcodeMgtDtl.ref5'),
  },
  {
    title: t('commcodeMgtDtl.registrant'),
    key: 'frstUsrId',
    align: 'center',
    text: t('commcodeMgtDtl.registrant'),
  },
  {
    title: t('commcodeMgtDtl.registrationDate'),
    key: 'frstRgstDttm',
    align: 'center',
    text: t('commcodeMgtDtl.registrationDate'),
  },
])

//#############################################
//######### 함수 영역                 ###########
//#############################################

// 공통코드 조회 함수
const fetchCommCodeList = async (codeGrp, listObj, ref1) => {
  try {
    loading.value = true
    let params = {
      codeGrp: codeGrp,
    }

    // console.log('params : ', params)
    const response = await api.post('/CommCode/commCodeDtlList', params)

    if (response.status === 'OK') {
      listObj.value = response.data.codeDtlList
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

// 공통코드 조회 함수
const commCodeProcess = async () => {
  fetchList()
}

// 공통코드 조회 함수
const codeToCodeNm = (code, listObj) => {
  const codeNm = listObj.value.find((item) => item.code === code)
  return codeNm ? codeNm.codeNm : ''
}

const addRow = () => {
  const newIdx = list.value.length
  list.value.push({
    isNew: true,
    isChecked: true,
    idx: newIdx,
    codeGrp: props.codeGrp,
  })
  // 추가된 행을 선택 상태로 변경 걍우 사용 isChecked = true 필요
  selectedItems.value.push(list.value.find((i) => i.idx === newIdx))
}

const deleteRow = (selectedItems) => {
  list.value = list.value.filter((i) => !selectedItems.includes(i) || !i.isNew)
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
    console.log(selectedItems.value)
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
  // console.log(selectedItems.value)
}
const checkAllCancel = () => {
  list.value.forEach((item) => {
    item.isChecked = false
  })
  selectedItems.value = []

  allSelected.value = false
}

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
  return `${year}-${month}-${day}`
}

const isSelected = ref(null)
const onRowClick = (item, index) => {
  isSelected.value = index
  selectedItem.value = item
}

const downloadExcel = async (fileName) => {
  const workbook = new ExcelJS.Workbook()
  const worksheet = workbook.addWorksheet(fileName)

  // prjId를 제외한 헤더만 필터링
  const filteredHeaders = headers.value

  // 필터링된 헤더 추가
  worksheet.columns = filteredHeaders.map((header) => ({
    header: header.text,
    key: header.key,
    width: 20, // 원하는 너비 설정
  }))

  // 데이터 추가
  list.value.forEach((item) => {
    const row = {}
    filteredHeaders.forEach((header) => {
      row[header.key] = item[header.key]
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
  filteredHeaders.forEach((header, index) => {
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

const downloadExcelTemp = async (fileName) => {
  const workbook = new ExcelJS.Workbook()
  const worksheet = workbook.addWorksheet(fileName)

  // prjId를 제외한 헤더만 필터링
  const filteredHeaders = headers.value.filter(
    (header) => header.key !== 'frstUsrId' && header.key !== 'frstRgstDttm'
  )
  // 필터링된 헤더 추가
  worksheet.columns = filteredHeaders.map((header) => ({
    header: header.text,
    key: header.key,
    width: 20, // 원하는 너비 설정
  }))

  // 헤더 스타일 설정
  filteredHeaders.forEach((header, index) => {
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

const handleFileUpload = () => {
  if (!selectedFile.value) {
    // console.log('파일이 선택되지 않았습니다.')
    return
  }

  const file = selectedFile.value
  const reader = new FileReader()

  reader.onload = async (e) => {
    try {
      const data = new Uint8Array(e.target.result)
      const workbook = new ExcelJS.Workbook() // new 키워드 추가
      await workbook.xlsx.load(data)

      // 첫 번째 시트 가져오기
      const worksheet = workbook.worksheets[0]

      // 엑셀 데이터를 배열로 변환
      const excelData = []
      worksheet.eachRow((row, rowNumber) => {
        if (rowNumber === 1) return

        const rowData = []
        // 필요한 열 수만큼 반복 (예: 16개 열)
        for (let i = 1; i <= 16; i++) {
          const cell = row.getCell(i)
          console.log(
            `Row ${rowNumber}, Column ${i} is empty:`,
            !cell || cell.value === null || cell.value === undefined
          )
          rowData.push(
            cell && cell.value !== null && cell.value !== undefined
              ? cell.value
              : ''
          )
        }
        excelData.push(rowData)
      })

      addRowWithData(excelData)

      console.log('엑셀 파일 내용:', excelData)
    } catch (error) {
      console.error('엑셀 파일 읽기 오류:', error)
    }
  }

  reader.readAsArrayBuffer(file)
  closeUpload()
}

const addRowWithData = (excelData) => {
  excelData.forEach((rowData) => {
    console.log('rowData : ' + JSON.stringify(rowData))
    const newRow = {
      isNew: true,
      isChecked: true,
      codeGrp: props.codeGrp,
      code: rowData[0] || '',
      codeNm: rowData[1] || '',
      ref1: rowData[2] || '',
      ref2: rowData[3] || '',
      ref3: rowData[4] || '',
      ref4: rowData[5] || '',
      ref5: rowData[6] || '',
      useYn: 'Y',
    }

    list.value.push(newRow) // 리스트에 새 행 추가
    selectedItems.value.push(newRow) // 선택된 아이템에 추가
  })
}

const closeUpload = () => {
  dialogUpload.value = false
  selectedFile.value = null
}

const openUpload = () => {
  dialogUpload.value = true
}

const changeFile = async (event) => {
  // console.log('changeFile : ' + selectedFile.value)
  if (!selectedFile.value) {
    console.log('파일이 선택되지 않았습니다.')
    return
  }

  const file = selectedFile.value
  const reader = new FileReader()

  reader.onload = async (e) => {
    try {
      const data = new Uint8Array(e.target.result)
      const workbook = new ExcelJS.Workbook() // new 키워드 추가
      await workbook.xlsx.load(data)

      // 첫 번째 시트 가져오기
      const worksheet = workbook.worksheets[0]

      // 엑셀 데이터를 배열로 변환
      const excelData = []
      worksheet.eachRow((row, rowNumber) => {
        const rowData = []
        // 필요한 열 수만큼 반복 (예: 16개 열)
        for (let i = 1; i <= 16; i++) {
          const cell = row.getCell(i)
          console.log(
            `Row ${rowNumber}, Column ${i} is empty:`,
            !cell || cell.value === null || cell.value === undefined
          )
          rowData.push(
            cell && cell.value !== null && cell.value !== undefined
              ? cell.value
              : ''
          )
        }
        excelData.push(rowData)
      })

      // console.log('엑셀 파일 내용:', excelData)
    } catch (error) {
      console.error('엑셀 파일 읽기 오류:', error)
    }
  }

  reader.readAsArrayBuffer(file)
}

const openEdit = (item) => {
  selectedRow.value = {
    ...item,
    id: { ...item.id },
  }
  showEdit.value = true
  // console.log('selectedRow.value : ' + JSON.stringify(selectedRow.value))
}

const closeEdit = () => {
  showEdit.value = false
  fetchList()
}

const validationCheck = (item) => {
  if (
    item.code == null ||
    item.code == '' ||
    item.code == undefined ||
    item.code == 'undefined' ||
    item.code.length > 20
  ) {
    useToast.error(t('commcodeMgtDtl.validation.detailCodeRequired'), {
      position: 'bottom-right',
    })
    return false
  }
  if (
    item.codeNm == null ||
    item.codeNm == '' ||
    item.codeNm == undefined ||
    item.codeNm == 'undefined' ||
    item.codeNm.length > 20
  ) {
    useToast.error(t('commcodeMgtDtl.validation.detailCodeNameRequired'), {
      position: 'bottom-right',
    })
    return false
  }

  return true
}

//#############################################
//######### API 영역                 ###########
//#############################################

// 리스트 조회 함수
const fetchList = async () => {
  try {
    loading.value = true
    let params = {
      codeGrp: props.codeGrp,
    }

    // console.log('params : ', params)
    const response = await api.post('/CommCode/commCodeDtlList', {
      ...params,
    })

    if (response.status === 'OK') {
      console.log('response.data : ', response.data)
      list.value = Array.isArray(response.data.codeDtlList)
        ? response.data.codeDtlList
        : []
      // console.log(list.value)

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

// 다중 행 삭제 모달 함수
const removeMultiItemConfirm = async () => {
  //validate 함수영역
  console.log('selectedItems : ' + JSON.stringify(selectedItems.value))
  // 삭제 확인 모달 생성
  showConfirm.value = true
  // console.log(showConfirm.value)
  confirmDialog(
    showConfirm.value,
    t('commcodeMgtDtl.confirm.deleteTitle'),
    t('commcodeMgtDtl.confirm.deleteMessage', {
      count: selectedItems.value.length,
    }),
    t('commcodeMgtDtl.confirm.delete'),
    t('commcodeMgtDtl.confirm.cancel'),
    () => {
      for (const item of selectedItems.value) {
        if (item.isNew) {
          list.value = list.value.filter((i) => i.idx !== item.idx)
          selectedItems.value = selectedItems.value.filter(
            (i) => i.idx !== item.idx
          )
        }
      }

      if (selectedItems.value.length > 0) {
        removeMultiItem(selectedItems.value)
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
    const response = await api.post('/CommCode/list/dtl/delete', selectedItems)
    if (response.message === 'SUCCESS') {
      useToast.success(t('commcodeMgtDtl.message.deleteSuccess'))
      closeType.value = 'SUCCESS'
      checkAllCancel() // 모든 행 체크 취소
    } else {
      useToast.error(t('commcodeMgtDtl.message.deleteFailed'))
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

// 다중 행 저장 모달 함수
const SaveMultiConfirm = async () => {
  addItems.value = []
  for (const item of list.value) {
    if (item.isNew) {
      addItems.value.push(item)
      // console.log('addItems.value : ' + JSON.stringify(addItems.value))
    }
  }

  if (addItems.value.length === 0) {
    useToast.error(t('commcodeMgtDtl.validation.addItemRequired'), {
      position: 'bottom-right',
    })
    return
  }

  for (const item of addItems.value) {
    // console.log('item : ' + JSON.stringify(item))
    if (!validationCheck(item)) {
      useToast.error(t('commcodeMgtDtl.validation.invalidItem'), {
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
    t('commcodeMgtDtl.confirm.saveTitle'),
    t('commcodeMgtDtl.confirm.saveMessage', { count: addItems.value.length }),
    t('commcodeMgtDtl.confirm.save'),
    t('commcodeMgtDtl.confirm.cancel'),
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
    // console.log('saveMultiItem : ' + JSON.stringify(addItems.value))
    appStore.setProgress(true)

    addItems.value.forEach((item) => {
      item.delYn = 'N'
      item.useYn = 'Y'
      item.codeGrp = props.codeGrp // 다중 저장 시에도 codeGrp 설정
    })
    
    console.log('다중 상세코드 저장 시 codeGrp:', props.codeGrp)
    console.log('다중 상세코드 저장 데이터:', addItems.value)

    const response = await api.post('/CommCode/list/dtl/save', addItems.value)
    if (response.message === 'SUCCESS') {
      useToast.success(t('commcodeMgtDtl.message.saveSuccess'))
      fetchList()
      checkAllCancel() // 모든 행 체크 취소
    } else {
      useToast.error(t('commcodeMgtDtl.message.saveFailed'))
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    appStore.setProgress(false)
  }
}

// 행 저장 모달 함수
const SaveConfirm = async (item) => {
  //Validate 함수영역
  // console.log('item : ' + JSON.stringify(item))

  if (!validationCheck(item)) {
    useToast.error(t('commcodeMgtDtl.validation.invalidSaveValue'), {
      position: 'bottom-right',
    })
    return // 저장 로직을 중단
  }
  // 삭제 확인 모달 생성
  showConfirm.value = true
  console.log(showConfirm.value)
  confirmDialog(
    showConfirm.value,
    t('commcodeMgtDtl.confirm.saveSingleTitle'),
    t('commcodeMgtDtl.confirm.saveSingleMessage'),
    t('commcodeMgtDtl.confirm.save'),
    t('commcodeMgtDtl.confirm.cancel'),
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

    item.delYn = 'N'

    console.log('saveItem Params : ' + JSON.stringify(item))
    var params = {}

    params.code = item.code
    params.codeNm = item.codeNm
    params.ref1 = item.ref1
    params.ref2 = item.ref2
    params.ref3 = item.ref3
    params.ref4 = item.ref4
    params.ref5 = item.ref5
    params.useYn = 'Y'
    params.codeGrp = props.codeGrp
    
    console.log('상세코드 저장 시 codeGrp:', props.codeGrp)
    console.log('상세코드 저장 파라미터:', params)

    const response = await api.post('/CommCode/commCodeDtlSave', params)

    if (response.message === 'SUCCESS') {
      useToast.success(t('commcodeMgtDtl.message.saveSuccess'))
      checkAllCancel() // 모든 행 체크 취소
      closeEdit()
    } else {
      useToast.error(t('commcodeMgtDtl.message.saveFailed'))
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
  search.value = ''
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
/* 필요시 스타일 추가 */
</style>
