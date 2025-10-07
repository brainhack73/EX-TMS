<template>
  <div class="realgrid-component">
    <!-- 필터 패널 -->
    <v-card flat class="ma-0 pa-0" elevation="3" v-if="showFilter">
      <v-container fluid>
        <v-row>
          <v-col
            cols="12"
            md="4"
            v-for="(filter, index) in filters"
            :key="index"
          >
            <v-text-field
              v-model="filterValues[filter.field]"
              :label="filter.label"
              variant="solo-filled"
              density="comfortable"
              @input="onFilterChange"
            ></v-text-field>
          </v-col>
        </v-row>
      </v-container>
    </v-card>

    <!-- 버튼 그룹 패널 -->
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
            v-model="searchValue"
            rounded="0"
            :label="searchLabel"
            prepend-inner-icon="mdi-filter-outline"
            size="30"
            single-line
            class="rounded-0"
            @input="onSearch"
          ></v-text-field>
          <v-btn
            v-if="showAddRowButton"
            icon="mdi-plus"
            @click="addNewRow"
            :disabled="!gridReady"
          ></v-btn>
          <v-btn
            v-if="showDeleteRowButton"
            icon="mdi-minus"
            @click="deleteSelectedRows"
            :disabled="!gridReady"
          ></v-btn>
          <v-btn
            v-if="showExcelButton"
            icon="mdi-microsoft-excel"
            color="green"
            @click="downloadExcel"
            :disabled="!gridReady"
          ></v-btn>
        </v-btn-group>
      </v-col>
      <v-spacer></v-spacer>
      <div class="mt-3">
        <v-btn
          v-if="showSaveButton"
          color="white"
          density="compact"
          elevation="3"
          @click="saveData"
          variant="flat"
          size="large"
          class="ml-2 mr-2"
          :disabled="!gridReady"
          >{{ saveButtonText }}</v-btn
        >
        <v-btn
          v-if="showClearButton"
          color="grey"
          density="compact"
          elevation="3"
          @click="clearSelection"
          variant="flat"
          size="large"
          class="mr-2"
          :disabled="!gridReady"
          >{{ clearButtonText }}</v-btn
        >
        <v-btn
          v-if="showRefreshButton"
          color="white"
          density="compact"
          elevation="3"
          @click="refreshData"
          variant="flat"
          size="large"
          :disabled="!gridReady"
          >{{ refreshButtonText }}</v-btn
        >
      </div>
    </v-row>

    <!-- 그리드 컨테이너 -->
    <div
      ref="gridRef"
      class="grid-wrapper"
      :class="[`realgrid-${selectedTheme}`, customClass]"
      :style="gridStyle"
    ></div>

    <!-- 선택된 데이터 표시 -->
    <div
      v-if="showSelectedData && selectedData.length > 0"
      class="selected-data"
    >
      <h3>{{ selectedDataText }} ({{ selectedData.length }}개)</h3>
      <pre>{{ JSON.stringify(selectedData, null, 2) }}</pre>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick, watch, computed, onUnmounted } from 'vue'

// Props 정의
const props = defineProps({
  // 데이터 관련
  data: { type: Array, default: () => [] },
  fields: { type: Array, default: () => [] },
  columns: { type: Array, default: () => [] },

  // 스타일 관련
  height: { type: String, default: '400px' },
  width: { type: String, default: '100%' },
  theme: { type: String, default: 'default' },
  showThemeSelector: { type: Boolean, default: false },
  customClass: { type: String, default: '' },
  rowHeight: { type: Number, default: 50 },
  headerRowHeight: { type: Number, default: 60 },

  // 그리드 옵션
  showHeader: { type: Boolean, default: true },
  showRowNumber: { type: Boolean, default: false },
  showCheckBar: { type: Boolean, default: false },
  editable: { type: Boolean, default: false },
  selectable: { type: Boolean, default: true },
  sortable: { type: Boolean, default: true },
  filterable: { type: Boolean, default: false },

  // 페이징 관련
  pageable: { type: Boolean, default: false },
  pageSize: { type: Number, default: 20 },

  // 검색 관련
  searchable: { type: Boolean, default: false },
  searchValue: { type: String, default: '' },
  searchLabel: { type: String, default: '전체 데이터 필터' },

  // 필터 관련
  showFilter: { type: Boolean, default: false },
  filters: { type: Array, default: () => [] },

  // UI 관련
  showSelectedData: { type: Boolean, default: false },
  selectedDataText: { type: String, default: '선택된 데이터' },

  // 버튼 텍스트
  saveButtonText: { type: String, default: '저장' },
  clearButtonText: { type: String, default: '선택 해제' },
  refreshButtonText: { type: String, default: '새로고침' },

  // Excel 관련
  excelFileName: { type: String, default: 'data' },
  excelSheetName: { type: String, default: 'Sheet1' },

  // 버튼 표시 옵션
  showAddRowButton: { type: Boolean, default: true },
  showDeleteRowButton: { type: Boolean, default: true },
  showExcelButton: { type: Boolean, default: true },
  showSaveButton: { type: Boolean, default: true },
  showClearButton: { type: Boolean, default: true },
  showRefreshButton: { type: Boolean, default: true },
  summaryBarVisible: { type: Boolean, default: false },
})

// Emits 정의
const emit = defineEmits([
  'row-click',
  'row-dblclick',
  'cell-click',
  'cell-dblclick',
  'selection-changed',
  'data-changed',
  'grid-ready',
  'filter-changed',
  'search-changed',
  'add-row',
  'rows-deleted',
  'excel-downloaded',
  'excel-download-error',
  'data-refreshed',
  'add-row-error',
  'filter-applied',
  'save-data',
])

// Reactive 변수들
const gridRef = ref(null)
const selectedTheme = ref(props.theme)
const gridReady = ref(false)
const searchValue = ref(props.searchValue)
const selectedData = ref([])
const filterValues = ref({})
const resizeTimeout = ref(null)
let gridView = null
let dataProvider = null

// 그리드 너비 계산 유틸리티 함수들
const calculateColumnWidth = (width, containerWidth) => {
  if (typeof width === 'string' && width.includes('%')) {
    const percentage = parseFloat(width) / 100
    return Math.floor(containerWidth * percentage)
  } else if (typeof width === 'string' && width.includes('px')) {
    return parseInt(width)
  } else if (typeof width === 'number') {
    return width
  }
  return width
}

const getGridContainerWidth = () => {
  return gridRef.value ? gridRef.value.offsetWidth : 0
}

const updateColumnWidths = (columns) => {
  const containerWidth = getGridContainerWidth()
  if (containerWidth <= 0) return columns

  return columns.map((col) => ({
    ...col,
    width: calculateColumnWidth(col.width, containerWidth),
  }))
}

// Computed
const gridStyle = computed(() => ({
  height: props.height,
  width: props.width,
}))

// 필터 값 초기화
const initFilterValues = () => {
  const values = {}
  props.filters.forEach((filter) => {
    values[filter.field] = ''
  })
  filterValues.value = values
}

// 통합 검색/필터링 함수
const performUnifiedFilter = () => {
  if (!gridView || !dataProvider) return

  try {
    let filteredData = [...props.data]

    // 전체 검색어 필터링
    if (searchValue.value && searchValue.value.trim() !== '') {
      const searchText = searchValue.value.toLowerCase()
      filteredData = filteredData.filter((row) => {
        return Object.values(row).some((value) =>
          String(value).toLowerCase().includes(searchText)
        )
      })
    }

    // 개별 필터 조건 적용
    const activeFilters = Object.entries(filterValues.value).filter(
      ([field, value]) => value && value.trim() !== ''
    )

    if (activeFilters.length > 0) {
      filteredData = filteredData.filter((row) => {
        return activeFilters.every(([field, filterValue]) => {
          const rowValue = row[field]
          return String(rowValue)
            .toLowerCase()
            .includes(filterValue.toLowerCase())
        })
      })
    }

    // 필터링된 데이터로 그리드 업데이트
    if (dataProvider.clearRows) {
      dataProvider.clearRows()
    } else if (dataProvider.clearData) {
      dataProvider.clearData()
    }

    if (filteredData.length > 0) {
      dataProvider.setRows(filteredData)
    }

    emit('filter-applied', {
      searchValue: searchValue.value,
      filterValues: filterValues.value,
      filteredCount: filteredData.length,
      totalCount: props.data.length,
    })
  } catch (error) {
    console.error('통합 필터링 오류:', error)
  }
}

// 검색 이벤트
const onSearch = () => {
  emit('search-changed', searchValue.value)
  performUnifiedFilter()
}

// 필터 변경 이벤트
const onFilterChange = () => {
  emit('filter-changed', filterValues.value)
  performUnifiedFilter()
}

// 새 행 추가
const addNewRow = () => {
  if (!gridView || !dataProvider) {
    console.warn('그리드가 초기화되지 않았습니다.')
    return
  }

  try {
    const newRowData = {}
    props.fields.forEach((field) => {
      newRowData[field.fieldName] = ''
    })

    const newRowIndex = dataProvider.addRow(newRowData)

    if (newRowIndex >= 0) {
      gridView.selectRow(newRowIndex)

      if (props.editable && gridView.setEditOptions) {
        gridView.setEditOptions({
          editable: true,
          insertable: true,
          appendable: true,
        })
      }

      setTimeout(() => {
        if (gridView.focusCell) {
          const firstEditableColumn = props.columns.find(
            (col) => col.editable !== false && col.fieldName
          )
          if (firstEditableColumn) {
            gridView.focusCell(newRowIndex, firstEditableColumn.fieldName)
          }
        }
      }, 100)

      emit('add-row', { rowIndex: newRowIndex, rowData: newRowData })
    }
  } catch (error) {
    console.error('새 행 추가 오류:', error)
    emit('add-row-error', error)
  }
}

// 선택된 행 삭제
const deleteSelectedRowsInternal = () => {
  if (!gridView) return false

  try {
    const selectedRows = getSelectedRows()
    if (selectedRows.length === 0) {
      console.warn('선택된 행이 없습니다.')
      return false
    }

    selectedRows
      .sort((a, b) => b - a)
      .forEach((index) => {
        deleteRow(index)
      })

    return true
  } catch (error) {
    console.error('선택된 행 삭제 오류:', error)
    return false
  }
}

// Excel 다운로드
const downloadExcel = async () => {
  try {
    const ExcelJS = await import('exceljs')
    const workbook = new ExcelJS.Workbook()
    const worksheet = workbook.addWorksheet(props.excelSheetName)

    // 헤더 추가
    const headers = props.columns.map((col) => col.header?.text || col.name)
    worksheet.addRow(headers)

    // 데이터 추가
    props.data.forEach((row) => {
      const rowData = props.columns.map((col) => row[col.fieldName] || '')
      worksheet.addRow(rowData)
    })

    // 스타일 적용
    worksheet.getRow(1).font = { bold: true }
    worksheet.getRow(1).fill = {
      type: 'pattern',
      pattern: 'solid',
      fgColor: { argb: 'FFE0E0E0' },
    }

    // 컬럼 너비 자동 조정
    props.columns.forEach((col, index) => {
      const column = worksheet.getColumn(index + 1)
      column.width = Math.max(
        (col.header?.text || col.name).length + 2,
        col.width ? col.width / 7 : 15
      )
    })

    // 파일 다운로드
    const buffer = await workbook.xlsx.writeBuffer()
    const blob = new Blob([buffer], {
      type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
    })
    const url = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = `${props.excelFileName}_${
      new Date().toISOString().split('T')[0]
    }.xlsx`
    link.click()
    window.URL.revokeObjectURL(url)

    emit('excel-downloaded')
  } catch (error) {
    console.error('Excel 다운로드 오류:', error)
    emit('excel-download-error', error)
  }
}

// 데이터 저장
const saveData = () => {
  emit('save-data', props.data)
}

// 데이터 새로고침
const refreshData = () => {
  refresh()
  emit('data-refreshed')
}

// 테마 적용 함수
const applyTheme = (theme) => {
  if (!gridView) return

  const container = gridRef.value

  // 기존 테마 클래스 제거
  container.classList.remove(
    'realgrid-default',
    'realgrid-dark',
    'realgrid-blue',
    'realgrid-green'
  )

  // 새 테마 클래스 추가
  container.classList.add(`realgrid-${theme}`)

  const themeOptions = {
    default: {
      backgroundColor: '#ffffff',
      foregroundColor: '#2d3748',
      selectionBackground: '#e2e8f0',
      selectionForeground: '#2d3748',
    },
  }

  try {
    if (gridView.setDisplayOptions) {
      gridView.setDisplayOptions(themeOptions.default)
    }
  } catch (error) {
    console.warn('테마 적용 중 오류:', error)
  }
}

// 그리드 초기화 함수
const initGrid = async () => {
  if (!gridRef.value) {
    console.warn('그리드 컨테이너가 없습니다.')
    return
  }

  try {
    const RealGrid = await import('realgrid')

    dataProvider = new RealGrid.LocalDataProvider()
    gridView = new RealGrid.GridView(gridRef.value)

    gridView.setDataSource(dataProvider)

    const displayOptions = {
      showHeader: props.showHeader,
      showRowNumber: props.showRowNumber,
      editable: props.editable,
      selectable: props.selectable,
      sortable: props.sortable,
      filterable: props.filterable,
      rowHeight: props.rowHeight,
      headerRowHeight: props.headerRowHeight,
    }

    if (gridView.setDisplayOptions) {
      gridView.setDisplayOptions(displayOptions)
    }

    if (props.editable && gridView.setEditOptions) {
      gridView.setEditOptions({
        editable: true,
        insertable: true,
        appendable: true,
        deletable: true,
        selectOnEnter: true,
        enterToTab: true,
        tabToNext: true,
      })
    }

    // 행별 편집 가능 여부 설정을 위한 이벤트 리스너
    if (gridView.onShowEditor) {
      gridView.onShowEditor = (grid, index, column) => {
        console.log('onShowEditor 호출:', { index, column })
        // 새로 추가된 행인지 확인
        const rowData = props.data[index]
        console.log('행 데이터:', rowData)

        if (rowData && rowData.isNew) {
          // 새로 추가된 행은 모든 컬럼 편집 가능
          console.log('새 행 - 편집 허용')
          return true
        } else {
          // 기존 행은 컬럼별 편집 가능 여부 확인
          const colConfig = props.columns.find(
            (col) => col.fieldName === column.fieldName
          )
          const isEditable = colConfig ? colConfig.editable !== false : true
          console.log('기존 행 - 편집 여부:', isEditable, '컬럼:', colConfig)
          return isEditable
        }
      }
    }

    // 셀 클릭 활성화
    if (gridView.setOptions) {
      gridView.setOptions({
        selectable: true,
        cellClickable: true,
        cellSelectable: true,
      })
    }

    if (props.pageable && gridView.setPagingOptions) {
      gridView.setPagingOptions({
        pageSize: props.pageSize,
      })
    }

    applyTheme(selectedTheme.value)
    setData()
    setupEventListeners() // 데이터 설정 후 이벤트 리스너 설정
    initFilterValues()

    if (gridView && gridView.setFooter) {
      gridView.setFooter({ visible: props.summaryBarVisible })
    }
    if (gridView && gridView.setSummaryBar) {
      gridView.setSummaryBar({ visible: props.summaryBarVisible })
    }

    emit('grid-ready', { gridView, dataProvider })
    gridReady.value = true
  } catch (error) {
    console.error('RealGrid 초기화 오류:', error)
  }
}

// 이벤트 리스너 설정
const setupEventListeners = () => {
  if (!gridView) return

  try {
    gridView.onRowClicked = (grid, index) => {
      const rowData = props.data[index] || null
      emit('row-click', { grid, index, data: rowData })
    }

    gridView.onRowDblClicked = (grid, index) => {
      const rowData = props.data[index] || null
      emit('row-dblclick', { grid, index, data: rowData })
    }

    // 셀 클릭 이벤트 설정 - 여러 방법 시도
    console.log('RealGrid 이벤트 핸들러 설정 시작')

    // onCellClicked 이벤트 설정
    gridView.onCellClicked = (grid, index, column) => {
      console.log('셀 클릭 이벤트 발생:', { index, column })
      const rowData = props.data[index] || null
      emit('cell-click', {
        grid,
        index,
        column,
        data: rowData,
      })
    }
    console.log('onCellClicked 설정 완료')

    gridView.onCellDblClicked = (grid, index, column) => {
      const rowData = props.data[index] || null
      emit('cell-dblclick', {
        grid,
        index,
        column,
        data: rowData,
      })
    }

    gridView.onSelectionChanged = (grid) => {
      const selectedRows = grid.getSelectedRows()
      selectedData.value = selectedRows
        .map((index) => props.data[index] || null)
        .filter(Boolean)
      emit('selection-changed', {
        grid,
        selectedRows,
        selectedData: selectedData.value,
      })
    }

    if (dataProvider) {
      dataProvider.onDataChanged = (
        provider,
        row,
        field,
        oldValue,
        newValue
      ) => {
        emit('data-changed', { provider, row, field, oldValue, newValue })
      }
    }
  } catch (error) {
    console.error('이벤트 리스너 설정 오류:', error)
  }
}

// 데이터 설정 함수
const setData = () => {
  if (!dataProvider || !gridView) {
    console.warn('setData 그리드가 초기화되지 않았습니다.')
    return
  }

  try {
    if (dataProvider.clearRows) dataProvider.clearRows()
    if (gridView.setColumns) gridView.setColumns([])

    // 필드 설정
    let fields = [...props.fields]
    if (props.showCheckBar) {
      if (!fields.find((f) => f.fieldName === '_checked')) {
        fields = [{ fieldName: '_checked', dataType: 'boolean' }, ...fields]
      }
    } else {
      fields = fields.filter((f) => f.fieldName !== '_checked')
    }
    dataProvider.setFields(fields)

    // 컬럼 설정
    let columns = [...props.columns]
    if (props.showCheckBar) {
      if (!columns.find((c) => c.fieldName === '_checked')) {
        columns = [
          {
            name: 'checkbox',
            fieldName: '_checked',
            type: 'check',
            width: 40,
            header: { text: '' },
            editable: true,
            renderer: {
              type: 'check',
              trueValues: 'true',
              falseValues: 'false',
            },
            styleName: 'centered',
          },
          ...columns,
        ]
      }
    } else {
      columns = columns.filter((c) => c.fieldName !== '_checked')
    }

    const adjustedColumns = adjustColumnWidths(columns)
    const columnsWithEditOptions = adjustedColumns.map((col) => {
      const columnConfig = { ...col }
      if (props.editable) {
        // 컬럼별 편집 가능 여부 유지
        columnConfig.editable = col.editable !== false
      }
      return columnConfig
    })
    gridView.setColumns(columnsWithEditOptions)

    // 셀렉트 박스 컬럼 설정 및 스타일 적용
    console.log('columnsWithEditOptions', columnsWithEditOptions)
    columnsWithEditOptions.forEach((col, index) => {
      // 셀렉트 박스 설정
      if (col.selectOptions) {
        try {
          if (gridView.setColumnProperty) {
            gridView.setColumnProperty(index, 'editor', {
              type: 'dropdown',
              values: col.selectOptions.values || [],
              labels: col.selectOptions.labels || [],
              strict: col.selectOptions.strict !== false,
              displayLabels: false, // 라벨 표시 활성화
            })
          }
        } catch (error) {
          console.warn('셀렉트 박스 설정 오류:', error)
        }
      }

      // 스타일 적용
      if (col.styleName) {
        try {
          if (gridView.setColumnProperty) {
            gridView.setColumnProperty(index, 'styleName', col.styleName)
          }
        } catch (error) {
          console.warn('스타일 설정 오류:', error)
        }
      }
    })

    // 데이터 설정
    if (props.data && props.data.length > 0) {
      dataProvider.setRows(props.data)
    }

    // Row 높이 설정
    if (gridView.setRowHeight) {
      gridView.setRowHeight(props.rowHeight)
    }
    if (gridView.setHeaderRowHeight) {
      gridView.setHeaderRowHeight(props.headerRowHeight)
    }
    if (gridView.setDisplayOptions) {
      gridView.setDisplayOptions({
        ...gridView.getDisplayOptions(),
        headerRowHeight: props.headerRowHeight,
        rowHeight: props.rowHeight,
      })
    }

    // 합계/요약 바 표시 여부 설정
    if (gridView && gridView.setFooter) {
      gridView.setFooter({ visible: props.summaryBarVisible })
    }
    if (gridView && gridView.setSummaryBar) {
      gridView.setSummaryBar({ visible: props.summaryBarVisible })
    }
  } catch (error) {
    console.error('데이터 설정 오류:', error)
  }

  gridView.refresh()

  // 클릭 가능한 셀 스타일 적용
  setTimeout(() => {
    applyClickableCellStyles()
  }, 100)
}

// 컬럼 너비 자동 조정 함수
const adjustColumnWidths = (columns) => {
  if (!gridRef.value) return columns

  try {
    const containerWidth = gridRef.value.offsetWidth
    if (containerWidth <= 0) return columns

    const fixedWidth = 40
    let totalFixedWidth = 0

    const adjustedColumns = columns.map((col) => {
      // 퍼센트 기반 너비를 픽셀로 변환
      let width = col.width
      if (typeof width === 'string' && width.includes('%')) {
        const percentage = parseFloat(width) / 100
        width = Math.floor(containerWidth * percentage)
      } else if (typeof width === 'string' && width.includes('px')) {
        width = parseInt(width)
      } else if (typeof width === 'number') {
        width = width
      }

      if (
        col.type === 'rowIndicator' ||
        col.type === 'check' ||
        col.type === 'state' ||
        col.name === 'rowIndicator' ||
        col.name === 'checkbox' ||
        col.name === 'state' ||
        col.fieldName === '_checked'
      ) {
        const finalWidth = width || fixedWidth
        totalFixedWidth += finalWidth
        return { ...col, width: finalWidth }
      }
      return { ...col, width }
    })

    const autoColumns = adjustedColumns.filter(
      (col) => !col.width || col.width === '*'
    )

    const safeWidth = containerWidth - 50
    const remainingWidth = Math.max(0, safeWidth - totalFixedWidth)

    if (autoColumns.length > 0) {
      const autoWidth = Math.floor(remainingWidth / autoColumns.length)
      const minWidth = 60

      return adjustedColumns.map((col) => {
        if (!col.width || col.width === '*') {
          return { ...col, width: Math.max(autoWidth, minWidth) }
        }
        return col
      })
    }

    return adjustedColumns
  } catch (error) {
    console.error('컬럼 너비 조정 오류:', error)
    return columns
  }
}

// 컬럼 너비 재조정 함수
const resizeColumns = () => {
  if (!gridView || !props.columns) return

  try {
    const adjustedColumns = adjustColumnWidths(props.columns)
    gridView.setColumns(adjustedColumns)
  } catch (error) {
    console.error('컬럼 너비 재조정 오류:', error)
  }
}

// 클릭 가능한 셀 스타일 강제 적용 함수
const applyClickableCellStyles = () => {
  if (!gridRef.value) return

  nextTick(() => {
    try {
      // clickable 속성이 true인 컬럼들의 셀에 스타일 적용
      props.columns.forEach((col, index) => {
        if (col.clickable) {
          const cells = gridRef.value.querySelectorAll(
            `.rg-cell[data-field-name="${col.fieldName}"]`
          )
          cells.forEach((cell, cellIndex) => {
            // 행 인덱스 추출
            const rowIndex = cell.getAttribute('data-row-index')
            const rowData =
              rowIndex !== null ? props.data[parseInt(rowIndex)] : null

            // 새로 추가된 행이 아닌 경우에만 클릭 가능한 스타일 적용
            if (!rowData || !rowData.isNew) {
              cell.style.cursor = 'pointer'
              cell.style.color = '#1976d2'
              cell.style.textDecoration = 'underline'
              cell.style.fontWeight = '500'
              cell.style.transition = 'all 0.2s ease'

              // 마우스 오버 이벤트 추가
              cell.addEventListener('mouseenter', () => {
                cell.style.backgroundColor = '#e3f2fd'
                cell.style.color = '#1565c0'
              })

              cell.addEventListener('mouseleave', () => {
                cell.style.backgroundColor = ''
                cell.style.color = '#1976d2'
              })
            } else {
              // 새로 추가된 행은 일반 텍스트 스타일
              cell.style.cursor = 'text'
              cell.style.color = '#000000'
              cell.style.textDecoration = 'none'
              cell.style.fontWeight = 'normal'
            }
          })
        }
      })
    } catch (error) {
      console.warn('클릭 가능한 셀 스타일 적용 오류:', error)
    }
  })
}

// 검색 함수
const search = (value) => {
  performUnifiedFilter()
}

// 데이터 새로고침 함수
const refresh = () => {
  setData()
}

// 행 추가 함수
const addRow = (rowData, index = -1) => {
  if (!dataProvider) return false

  try {
    if (index >= 0) {
      dataProvider.insertRow(index, rowData)
    } else {
      dataProvider.addRow(rowData)
    }
    return true
  } catch (error) {
    console.error('행 추가 오류:', error)
    return false
  }
}

// 행 삭제 함수
const deleteRow = (index) => {
  if (!dataProvider) return false

  try {
    dataProvider.removeRow(index)
    return true
  } catch (error) {
    console.error('행 삭제 오류:', error)
    return false
  }
}

// 행 수정 함수
const updateRow = (index, rowData) => {
  if (!dataProvider) return false

  try {
    dataProvider.setRowData(index, rowData)
    return true
  } catch (error) {
    console.error('행 수정 오류:', error)
    return false
  }
}

// 선택된 행 삭제 함수
const deleteSelectedRows = () => {
  const success = deleteSelectedRowsInternal()
  if (success) {
    emit('rows-deleted')
  }
}

// 모든 행 삭제 함수
const clearAllRows = () => {
  if (!dataProvider) return false

  try {
    if (dataProvider.clearRows) {
      dataProvider.clearRows()
    } else if (dataProvider.clearData) {
      dataProvider.clearData()
    } else {
      const rowCount = dataProvider.getRowCount()
      for (let i = rowCount - 1; i >= 0; i--) {
        dataProvider.removeRow(i)
      }
    }
    return true
  } catch (error) {
    console.error('모든 행 삭제 오류:', error)
    return false
  }
}

// 선택된 행 가져오기
const getSelectedRows = () => {
  if (!gridView) return []
  try {
    if (gridView.getSelectedRows) {
      return gridView.getSelectedRows()
    } else if (gridView.getSelection) {
      return gridView.getSelection()
    }
    return []
  } catch (error) {
    console.error('선택된 행 가져오기 오류:', error)
    return []
  }
}

// 특정 행 선택
const selectRow = (index) => {
  if (!gridView) return
  try {
    if (gridView.selectRow) {
      gridView.selectRow(index)
    } else if (gridView.setSelection) {
      gridView.setSelection(index)
    }
  } catch (error) {
    console.error('행 선택 오류:', error)
  }
}

// 모든 행 선택 해제
const clearSelection = () => {
  if (!gridView) return
  try {
    if (gridView.clearSelection) {
      gridView.clearSelection()
    }
  } catch (error) {
    console.error('선택 해제 오류:', error)
  }
}

// 리사이즈 핸들러
const handleResize = () => {
  if (gridReady.value) {
    clearTimeout(resizeTimeout.value)
    resizeTimeout.value = setTimeout(() => {
      resizeColumns()
    }, 200)
  }
}

// Watch
watch(
  () => props.data,
  () => {
    nextTick(() => {
      setData()
    })
  },
  { deep: true }
)

watch(
  () => props.fields,
  () => {
    nextTick(() => {
      setData()
    })
  },
  { deep: true }
)

watch(
  () => props.columns,
  () => {
    nextTick(() => {
      setData()
    })
  },
  { deep: true }
)

// 그리드 컨테이너 크기 변경 감지
watch(
  () => getGridContainerWidth(),
  (newWidth, oldWidth) => {
    if (newWidth !== oldWidth && newWidth > 0) {
      nextTick(() => {
        resizeColumns()
      })
    }
  }
)

watch(
  () => props.searchValue,
  (newValue) => {
    searchValue.value = newValue
    performUnifiedFilter()
  }
)

watch(
  () => props.filters,
  () => {
    initFilterValues()
  },
  { deep: true }
)

// Lifecycle
onMounted(async () => {
  await nextTick()
  setTimeout(() => {
    initGrid()
  }, 100)

  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
})

// Expose methods
defineExpose({
  gridView,
  dataProvider,
  search,
  refresh,
  addRow,
  deleteRow,
  updateRow,
  deleteSelectedRows: deleteSelectedRowsInternal,
  clearAllRows,
  getSelectedRows,
  selectRow,
  clearSelection,
  applyTheme,
  resizeColumns,
  downloadExcel,
  saveData,
  refreshData,
  addNewRow,
  deleteSelectedRows,
  selectedData,
  filterValues,
  searchValue,
  // 동적 너비 계산 메서드들
  calculateColumnWidth,
  getGridContainerWidth,
  updateColumnWidths,
  // 스타일 적용 메서드
  applyClickableCellStyles,
})
</script>

<style scoped>
.realgrid-component {
  width: 100%;
  max-width: 100%;
}

.grid-wrapper {
  border: 1px solid #ddd;
  border-radius: 8px;
  overflow: hidden;
  box-sizing: border-box;
  width: 100%;
  max-width: 100%;
  font-size: 14px;
}

:deep(.rg-grid) {
  font-size: 16px !important;
}

:deep(.rg-header) {
  font-size: 16px !important;
}

:deep(.rg-cell) {
  font-size: 16px !important;
}

.realgrid-default {
}

.realgrid-dark {
  background-color: #2d3748 !important;
  color: #e2e8f0 !important;
}

.realgrid-blue {
  background-color: #ebf8ff !important;
  color: #2d3748 !important;
}

.realgrid-green {
  background-color: #f0fff4 !important;
  color: #2d3748 !important;
}

:deep(.rg-header) {
  background: #4771a8 !important;
  color: white !important;
  font-weight: bold !important;
}

:deep(.rg-header-cell) {
  border-right: 1px solid rgba(255, 255, 255, 0.2) !important;
  padding: 4px 16px !important;
  height: v-bind('props.headerRowHeight + "px"') !important;
  min-height: v-bind('props.headerRowHeight + "px"') !important;
  max-height: v-bind('props.headerRowHeight + "px"') !important;
  line-height: v-bind('props.headerRowHeight + "px"') !important;
  vertical-align: middle !important;
}

:deep(.rg-header-cell *) {
  line-height: v-bind('props.headerRowHeight + "px"') !important;
  height: v-bind('props.headerRowHeight + "px"') !important;
}

:deep(.rg-row) {
  border-bottom: 1px solid #e2e8f0 !important;
  transition: background-color 0.2s ease !important;
  height: v-bind('props.rowHeight + "px"') !important;
  min-height: v-bind('props.rowHeight + "px"') !important;
}

:deep(.rg-row:hover) {
  background-color: #f7fafc !important;
}

:deep(.rg-row-selected) {
  background-color: #124e86 !important;
  color: white !important;
}

:deep(.rg-header-row) {
  height: v-bind('props.headerRowHeight + "px"') !important;
  min-height: v-bind('props.headerRowHeight + "px"') !important;
  max-height: v-bind('props.headerRowHeight + "px"') !important;
}

:deep(.rg-cell) {
  padding: 8px 16px !important;
  border-right: 1px solid #e2e8f0 !important;
  height: v-bind('props.rowHeight + "px"') !important;
  line-height: 1.4 !important;
}

.realgrid-blue :deep(.rg-cell) {
  border-right-color: #bee3f8 !important;
}

:deep(.rg-head-cell.rg-rowindicator-head) {
  background: #4771a8 !important;
  color: white !important;
}

:deep(.rg-head-cell.rg-check-head) {
  background: #4771a8 !important;
  color: white !important;
}

:deep(.rg-head-cell.rg-statebar-head) {
  background: #4771a8 !important;
  color: white !important;
}

:deep(.rg-head-cell.rg-checkbar-head) {
  background: #4771a8 !important;
  color: white !important;
}

:deep(.rg-header-cell:hover),
:deep(.rg-head-cell:hover) {
  background: #608ab9 !important;
  color: #2d3748 !important;
}

/* 클릭 가능한 셀 스타일 */
:deep(.rg-cell.clickable-cell) {
  cursor: pointer !important;
  color: #1976d2 !important;
  text-decoration: underline !important;
  font-weight: 500 !important;
}

:deep(.rg-cell.clickable-cell:hover) {
  background-color: #e3f2fd !important;
  color: #1565c0 !important;
  text-decoration: underline !important;
  cursor: pointer !important;
}

/* 클릭 가능한 셀 내부의 텍스트 스타일 */
:deep(.rg-cell.clickable-cell .rg-text) {
  color: #1976d2 !important;
  text-decoration: underline !important;
  cursor: pointer !important;
}

:deep(.rg-cell.clickable-cell:hover .rg-text) {
  color: #1565c0 !important;
  text-decoration: underline !important;
  cursor: pointer !important;
}

/* 모든 클릭 가능한 셀에 대한 범용 스타일 */
:deep(.rg-cell[style*='clickable-cell']) {
  cursor: pointer !important;
  color: #1976d2 !important;
  text-decoration: underline !important;
  font-weight: 500 !important;
}

:deep(.rg-cell[style*='clickable-cell']:hover) {
  background-color: #e3f2fd !important;
  color: #1565c0 !important;
  cursor: pointer !important;
}

/* RealGrid 셀에 대한 직접적인 스타일 적용 */
:deep(.rg-cell) {
  transition: all 0.2s ease !important;
}

/* 모든 셀 내부 텍스트에 대한 스타일 */
:deep(.rg-cell span),
:deep(.rg-cell div) {
  transition: all 0.2s ease !important;
}
</style>
