<template>
  <div class="role-menu-container">
    <div class="content-container">
      <!-- 좌측: 권한 목록 -->
      <div class="permission-section">
        <v-card class="permission-card">
          <v-card-title>
            <PageTitle :title="t('roleMenuMgt.permissionList')" />
          </v-card-title>
          <div class="table-container">
            <div ref="permissionTable" class="tabulator-table"></div>
          </div>
        </v-card>
      </div>

      <!-- 우측: 메뉴 트리 -->
      <div class="menu-section">
        <v-card class="menu-card">
          <v-card-title class="d-flex justify-space-between align-center">
            <PageTitle :title="t('roleMenuMgt.menuList')" />

            <v-btn
              color="primary"
              @click="newRow"
              prepend-icon="mdi-plus"
              class="mr-2"
            >
              {{ t('roleMenuMgt.new') }}
            </v-btn>
            <v-btn
              color="primary"
              @click="saveMenu"
              prepend-icon="mdi-content-save"
            >
              {{ t('roleMenuMgt.save') }}
            </v-btn>
            <v-btn
              color="danger"
              class="ml-2"
              @click="deleteMenu"
              prepend-icon="mdi-delete"
            >
              {{ t('roleMenuMgt.delete') }}
            </v-btn>
          </v-card-title>

          <div class="table-container">
            <div ref="menuTable" class="tabulator-table"></div>
          </div>
        </v-card>
      </div>
    </div>

    <!-- 메뉴 추가 다이얼로그 -->
    <v-dialog v-model="addMenuDialog" max-width="500px">
      <v-card>
        <v-card-title>{{ t('roleMenuMgt.addMenu') }}</v-card-title>
        <v-card-text>
          <v-select
            v-model="newMenu.pcode"
            :items="menuOptions"
            :label="t('roleMenuMgt.parentMenu')"
            item-title="title"
            item-value="code"
            return-object
          ></v-select>
          <v-text-field
            v-model="newMenu.code"
            :label="t('roleMenuMgt.menuId')"
            required
          ></v-text-field>
          <v-text-field
            v-model="newMenu.title"
            :label="t('roleMenuMgt.menuName')"
            required
          ></v-text-field>
          <v-text-field
            v-model="newMenu.enTitle"
            :label="t('roleMenuMgt.menuEnName')"
            required
          ></v-text-field>
          <v-text-field
            v-model="newMenu.sortNo"
            :label="t('roleMenuMgt.sortOrder')"
            type="number"
            required
          ></v-text-field>
          <v-select
            v-model="newMenu.menuType"
            :items="menuTypes"
            :label="t('roleMenuMgt.menuType')"
            item-title="text"
            item-value="value"
            @update:model-value="handleMenuTypeChange"
          ></v-select>
          <v-switch
            v-model="newMenu.isActive"
            :label="t('roleMenuMgt.useYn')"
            color="primary"
          ></v-switch>
          <v-text-field
            v-if="newMenu.menuType === '3'"
            v-model="newMenu.prgNm"
            :label="t('roleMenuMgt.programName')"
            readonly
            append-inner-icon="mdi-magnify"
            @click:append-inner="openProgramSearchForNewMenu"
          ></v-text-field>
        </v-card-text>
        <v-card-actions>
          <v-spacer></v-spacer>
          <v-btn color="primary" @click="saveNewMenu">{{
            t('roleMenuMgt.save')
          }}</v-btn>
          <v-btn color="error" @click="closeAddMenuDialog">{{
            t('common.cancel')
          }}</v-btn>
        </v-card-actions>
      </v-card>
    </v-dialog>

    <!-- 프로그램 검색 팝업 -->
    <v-dialog v-model="programSearchDialog" max-width="800">
      <v-card>
        <v-card-text>
          <ProgramPopup @data-selected="selectData" />
        </v-card-text>
      </v-card>
    </v-dialog>

    <!-- 삭제 확인 다이얼로그 -->
    <v-dialog v-model="deleteConfirmDialog" max-width="500">
      <v-card>
        <v-card-title class="text-h5">{{
          t('roleMenuMgt.confirm.deleteTitle')
        }}</v-card-title>
        <v-card-text>{{ t('roleMenuMgt.confirm.deleteMessage') }}</v-card-text>
        <v-card-actions>
          <v-spacer></v-spacer>
          <v-btn color="primary" @click="confirmDelete">{{
            t('roleMenuMgt.confirm.delete')
          }}</v-btn>
          <v-btn color="error" @click="deleteConfirmDialog = false">{{
            t('roleMenuMgt.confirm.cancel')
          }}</v-btn>
        </v-card-actions>
      </v-card>
    </v-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed, watch } from 'vue'
const api = inject('$api')
import { TabulatorFull as Tabulator } from 'tabulator-tables'
import 'tabulator-tables/dist/css/tabulator_semanticui.min.css'
import PageTitle from '@/components/common/PageTitle.vue'
import '@/assets/styles/common.css'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'
import { useAppStore } from '@/stores/app'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()

// ===== 상태 관리 변수들 =====
const loading = ref(false)
const permissionTable = ref(null)
const menuTable = ref(null)
const menuList = ref([])
const menuTreeData = ref([])
const permissionTabulator = ref(null)
const menuTabulator = ref(null)
const addMenuDialog = ref(false)
const programSearchDialog = ref(false)
const selectedMenuUid = ref(null)
const deleteConfirmDialog = ref(false)
const selectedMenuUids = ref([])
// 선택된 권한 정보를 저장할 ref 추가
const selectedRole = ref(null)

// 권한 데이터
const roleList = ref([])

// 페이징 관련 변수
const page = ref(1)
const itemsPerPage = ref(10) // 기본값
const itemsPerPageOptions = computed(() => [
  { value: 5, title: '5' },
  { value: 10, title: '10' },
  { value: 20, title: '20' },
  { value: 50, title: '50' },
  { value: -1, title: t('roleMenuMgt.pagination.itemsPerPageAllText') },
])

// 메뉴 타입 정의
const menuTypes = computed(() => [
  { value: '1', text: t('roleMenuMgt.menuTypes.1') },
  { value: '2', text: t('roleMenuMgt.menuTypes.2') },
  { value: '3', text: t('roleMenuMgt.menuTypes.3') },
])

// 새 메뉴 데이터
const newMenu = reactive({
  code: '',
  title: '',
  pcode: null,
  sortNo: 1,
  isActive: 1,
  menuType: '1',
  _children: [],
})

// 메뉴 옵션 목록 (상위 메뉴 선택용)
const menuOptions = computed(() => {
  const options = [{ code: null, title: t('roleMenuMgt.topLevelMenu') }]
  const addMenuOption = (menu) => {
    options.push({ code: menu.code, title: menu.title })
    if (menu._children) {
      menu._children.forEach((child) => addMenuOption(child))
    }
  }
  menuList.value.forEach((menu) => addMenuOption(menu))
  return options
})

// ===== API 호출 함수들 =====
const fetchRoleList = async () => {
  try {
    loading.value = true
    const response = await api.post('/role/list', {})

    if (response.status === 'OK') {
      roleList.value = Array.isArray(response.data) ? response.data : []
      console.log('### 권한 목록:', roleList.value)

      // 권한 테이블 데이터 업데이트
      if (permissionTabulator.value) {
        permissionTabulator.value.setData(roleList.value)
      }
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.error('권한 목록 조회 실패:', err)
    useToast.error(t('roleMenuMgt.messages.fetchRoleListFailed'))
  } finally {
    loading.value = false
  }
}

// 권한별 메뉴 저장 함수 수정
const saveRoleMenu = async (menu) => {
  if (!selectedRole.value) {
    useToast.error(t('roleMenuMgt.validation.selectPermissionFirst'))
    return
  }

  try {
    const response = await api.post('/mrole/save', {
      ...selectedRole.value,
      roleId: selectedRole.value.id,
      menuCode: menu.code,
      isActive: menu.isActive === 1 ? 'Y' : 'N',
    })

    if (response.status === 'OK') {
      useToast.success(t('roleMenuMgt.messages.roleMenuSaved'))
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.error('권한별 메뉴 저장 실패:', err)
    useToast.error(t('roleMenuMgt.messages.roleMenuSaveFailed'))
  }
}

// 권한별 메뉴 목록 조회 함수 수정
const fetchRoleMenuList = async (selectedRoleData) => {
  try {
    selectedRole.value = selectedRoleData
    const response = await api.post('/mrole/list', {
      ...selectedRoleData,
      roleId: selectedRoleData.id,
    })

    if (response.status === 'OK') {
      const roleMenuList = response.data || []

      // 모든 메뉴의 isActive를 0으로 초기화
      menuList.value.forEach((menu) => {
        menu.isActive = 0
      })

      // 권한에 해당하는 메뉴만 isActive를 1로 설정
      roleMenuList.forEach((roleMenu) => {
        const menu = menuList.value.find((m) => m.code === roleMenu.menuCode)
        if (menu) {
          menu.isActive = roleMenu.isActive === 'Y' ? 1 : 0
        }
      })

      //   console.log('### 권한별 메뉴 목록:', roleMenuList)
      menuTabulator.value.clearData()
      const processedData = buildMenuTree(menuList.value)
      menuTabulator.value.setData(processedData)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.error('권한별 메뉴 목록 조회 실패:', err)
    useToast.error(t('roleMenuMgt.messages.fetchRoleMenuListFailed'))
  }
}

const saveMenu = async () => {
  const allData = menuTabulator.value.getData()
  const flattenedData = flattenData(allData)

  // 필수 항목 체크
  const invalidRows = flattenedData.filter((row) => {
    return !row.code || !row.title
  })

  if (invalidRows.length > 0) {
    useToast.error(t('roleMenuMgt.validation.requiredFields'))
    return
  }

  // 대메뉴(level 1)에서 상위코드가 입력된 경우 체크
  const invalidTopLevelRows = flattenedData.filter((row) => {
    return row.level === 1 && row.pcode
  })

  if (invalidTopLevelRows.length > 0) {
    useToast.error(t('roleMenuMgt.validation.topLevelMenuCannotHaveParent'))
    return
  }

  // 중메뉴(level 2)와 화면(level 3)에서 상위코드가 없는 경우 체크
  const invalidSubMenuRows = flattenedData.filter((row) => {
    return (row.level === 2 || row.level === 3) && !row.pcode
  })

  if (invalidSubMenuRows.length > 0) {
    useToast.error(t('roleMenuMgt.validation.subMenuMustHaveParent'))
    return
  }

  // 중복 메뉴 코드 체크 (신규 추가된 메뉴만)
  const existingMenuCodes = new Set(menuList.value.map((menu) => menu.code))
  const duplicateCodeRows = flattenedData.filter((row) => {
    // 신규 추가된 메뉴(uid가 없는 경우)만 체크
    if (!row.uid && existingMenuCodes.has(row.code)) {
      return true
    }
    return false
  })

  if (duplicateCodeRows.length > 0) {
    const duplicateMenus = duplicateCodeRows.map(
      (row) => `${row.title}(${row.code})`
    )
    useToast.error(
      `${t('roleMenuMgt.validation.duplicateMenuCode')} - ${duplicateMenus.join(
        ', '
      )}`
    )
    return
  }

  // P_CODE 유효성 검사 - 존재하지 않는 상위메뉴코드 체크
  const menuCodes = new Set(flattenedData.map((row) => row.code))
  const invalidPCodeRows = flattenedData.filter((row) => {
    if (!row.pcode) return false // pcode가 없는 경우는 유효함 (최상위 메뉴)
    return !menuCodes.has(row.pcode) // pcode가 존재하지 않는 메뉴를 참조하는 경우
  })

  if (invalidPCodeRows.length > 0) {
    const invalidMenus = invalidPCodeRows.map(
      (row) => `${row.title}(${row.code})`
    )
    useToast.error(
      `${t('roleMenuMgt.validation.invalidParentMenu')} - ${invalidMenus.join(
        ', '
      )}`
    )
    return
  }

  // 수정된 메뉴가 있는지 확인
  const hasModifiedRows = flattenedData.some((row) => {
    if (!row.uid) return false // 새로 추가된 메뉴는 제외
    const editedCells = menuTabulator.value.getEditedCells()
    return editedCells.some(
      (editedCell) => editedCell.getRow().getData().uid === row.uid
    )
  })

  // 수정된 메뉴가 있고 권한이 선택되지 않은 경우
  if (hasModifiedRows && !selectedRole.value) {
    useToast.error(t('roleMenuMgt.validation.selectPermissionForEdit'))
    return
  }

  try {
    // 저장할 데이터 준비
    const dataToSave = flattenedData.map((row) => {
      // 새로 추가된 메뉴인 경우
      if (!row.uid) {
        return {
          code: row.code,
          title: row.title,
          enTitle: row.enTitle,
          pcode: row.pcode,
          sortNo: row.sortNo,
          level: row.level,
          icon: row.icon,
          houseCd: appStore.houseCd,
          comCd: appStore.comCd,
          prgCd: row.prgCd,
          prgNm: row.prgNm,
        }
      }
      // 기존 메뉴인 경우
      return {
        uid: row.uid,
        code: row.code,
        title: row.title,
        enTitle: row.enTitle,
        pcode: row.pcode,
        sortNo: row.sortNo,
        level: row.level,
        icon: row.icon,
        houseCd: row.houseCd,
        comCd: row.comCd,
        prgCd: row.prgCd,
        prgNm: row.prgNm,
      }
    })

    // console.log('저장할 데이터:', dataToSave)

    const param = {
      menus: dataToSave,
    }

    const response = await api.post('/menu/save', param)
    if (response.status === 'OK') {
      useToast.success(t('roleMenuMgt.messages.menuSaved'))
      await fetchMenuData()

      // 현재 선택된 권한이 있으면 해당 권한의 메뉴 목록을 다시 불러옴
      if (selectedRole.value) {
        await fetchRoleMenuList(selectedRole.value)
      }
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.error('메뉴 저장 중 오류 발생:', err)
    useToast.error(t('roleMenuMgt.messages.menuSaveFailed'))
  }
}

const fetchMenuData = async () => {
  try {
    //   console.log('메뉴 데이터 조회 시작...')
    const response = await api.post('/menu/list', {})
    //   console.log('메뉴 데이터 API 응답:', response)

    if (response.status === 'OK' && Array.isArray(response.data)) {
      // console.log('### 메뉴 목록:', response.data)
      menuList.value = response.data

      // 테이블 데이터 지우고 다시 설정
      if (menuTabulator.value) {
        //     console.log('메뉴 테이블에 데이터 설정...')
        menuTabulator.value.clearData() // 기존 데이터 지우기
        const processedData = buildMenuTree(response.data)
        //   console.log('처리된 메뉴 데이터:', processedData)
        menuTabulator.value.setData(processedData) // 새 데이터 설정
      } else {
        //console.warn('menuTabulator가 아직 초기화되지 않음')
      }
    } else {
      console.error('메뉴 데이터 API 오류:', response)
      useToast.error(t('roleMenuMgt.messages.fetchMenuDataFailed'))
    }
  } catch (err) {
    console.error('메뉴 데이터 조회 실패:', err)
    useToast.error(t('roleMenuMgt.messages.menuDataFetchError'))
  }
}

const selectData = async (item) => {
  //console.log('선택된 프로그램 데이터:', item)
  if (selectedMenuUid.value) {
    const menuIndex = menuList.value.findIndex((menu) => {
      return menu?.uid === Number(selectedMenuUid.value)
    })

    if (menuIndex !== -1) {
      // menuList 업데이트 - programInfo는 null로 설정
      const updatedMenu = {
        ...menuList.value[menuIndex],
        prgNm: item.title || item.prgNm,
        prgCd: item.code || item.prgCd,
        programInfo: null, // programInfo는 null로 설정
      }
      menuList.value[menuIndex] = updatedMenu

      // 테이블 데이터 지우고 다시 설정
      menuTabulator.value.clearData()
      const processedData = buildMenuTree(menuList.value)
      menuTabulator.value.setData(processedData)
    }
  } else {
    newMenu.prgNm = item.title || item.prgNm
    newMenu.prgCd = item.code || item.prgCd
  }
  programSearchDialog.value = false
  selectedMenuUid.value = null
}

// ===== 유틸리티 함수들 =====
/**
 * 메뉴 데이터를 평면화하여 배열로 변환
 * @param {Array} data - 계층 구조의 메뉴 데이터
 * @returns {Array} - 평면화된 메뉴 데이터 배열
 */
const flattenData = (data) => {
  let result = []
  data.forEach((row) => {
    result.push({
      ...row,
      _children: undefined,
    })
    if (row._children && row._children.length > 0) {
      result = result.concat(flattenData(row._children))
    }
  })
  return result
}

/**
 * 메뉴 데이터를 계층 구조로 재구성
 * @param {Array} items - 평면화된 메뉴 데이터
 * @returns {Array} - 계층 구조의 메뉴 데이터
 */
const buildMenuTree = (items) => {
  // console.log('buildMenuTree 시작, 입력 데이터:', items)

  const menuMap = new Map()
  const codeMap = new Map()
  const rootMenus = []

  items.forEach((menu) => {
    const menuObj = {
      uid: menu.uid,
      code: menu.code,
      sortNo: menu.sortNo,
      level: menu.level,
      title: menu.title,
      enTitle: menu.enTitle,
      isActive: menu.isActive,
      icon: menu.icon,
      pcode: menu.pcode,
      houseCd: menu.houseCd,
      comCd: menu.comCd,
      prgCd: menu.prgCd,
      prgNm: menu.prgNm,
      programInfo: menu.programInfo || {},
      _children: [],
    }
    menuMap.set(menu.uid, menuObj)
    codeMap.set(menu.code, menuObj)
  })

  //console.log('메뉴 맵 생성 완료, 총 메뉴 수:', menuMap.size)

  menuMap.forEach((menu) => {
    if (!menu.pcode) {
      //   console.log('루트 메뉴 추가:', menu.title)
      rootMenus.push(menu)
    } else {
      const parent = codeMap.get(menu.pcode)
      if (parent) {
        if (!parent._children) {
          parent._children = []
        }
        parent._children.push(menu)
        // console.log(`메뉴 "${menu.title}"을 부모 "${parent.title}"에 추가`)
      } else {
        // console.warn(
        //   `부모 메뉴를 찾을 수 없음: ${menu.pcode} (메뉴: ${menu.title})`
        // )
      }
    }
  })

  //console.log('계층 구조 완성, 루트 메뉴 수:', rootMenus.length)
  //console.log('최종 메뉴 트리:', rootMenus)

  return rootMenus
}

/**
 * 상위 메뉴를 찾는 재귀 함수
 * @param {Array} menus - 메뉴 배열
 * @param {string} pcode - 찾을 상위 메뉴 코드
 * @returns {Object|null} - 찾은 상위 메뉴 객체 또는 null
 */
const findParent = (menus, pcode) => {
  for (const menu of menus) {
    if (menu.code === pcode) {
      return menu
    }
    if (menu._children) {
      const found = findParent(menu._children, pcode)
      if (found) return found
    }
  }
  return null
}

// ===== UI 이벤트 핸들러 =====
const newRow = () => {
  const currentData = menuTabulator.value.getData()
  const hasNewRow = currentData.some((row) => !row.uid)
  if (hasNewRow) {
    useToast.error(t('roleMenuMgt.validation.alreadyNewRow'))
    return
  }

  const newRowData = {
    uid: '',
    code: '',
    sortNo: '',
    level: 1,
    title: '',
    enTitle: '',
    isActive: 1,
    icon: '',
    pcode: '',
    prgCd: '',
    prgNm: '',
    houseCd: '',
    comCd: '',
    _children: [],
  }

  if (currentData.length === 0) {
    menuTabulator.value.setData([newRowData])
  } else {
    menuTabulator.value.addRow(newRowData, false)
  }
}

const closeAddMenuDialog = () => {
  addMenuDialog.value = false
  newMenu.code = ''
  newMenu.title = ''
  newMenu.enTitle = ''
  newMenu.pcode = null
  newMenu.sortNo = 1
  newMenu.isActive = 1
  newMenu.menuType = '1'
}

const handleMenuTypeChange = (value) => {
  if (value !== '3') {
    newMenu.prgNm = ''
    newMenu.prgCd = ''
  }
}

const openProgramSearchForNewMenu = () => {
  programSearchDialog.value = true
}

const saveNewMenu = async () => {
  if (!newMenu.code || !newMenu.title) {
    alert(t('roleMenuMgt.validation.requiredItems'))
    return
  }

  if (newMenu.menuType === '3' && !newMenu.prgCd) {
    alert(t('roleMenuMgt.validation.selectProgram'))
    return
  }

  const menuToAdd = { ...newMenu }

  if (newMenu.pcode) {
    const parentMenu = findParent(menuList.value, newMenu.pcode)
    if (parentMenu) {
      if (!parentMenu._children) {
        parentMenu._children = []
      }
      parentMenu._children.push(menuToAdd)
    }
  } else {
    menuList.value.push(menuToAdd)
  }

  closeAddMenuDialog()
}

const openProgramSearch = (menuUid) => {
  console.log('menuUid', menuUid)
  selectedMenuUid.value = menuUid
  programSearchDialog.value = true
}

// 메뉴 삭제 함수 수정
const deleteMenu = async () => {
  const selectedRows = menuTabulator.value.getSelectedData()
  if (selectedRows.length === 0) {
    useToast.error(t('roleMenuMgt.validation.selectMenuToDelete'))
    return
  }

  const selectedMenu = selectedRows[0]

  // 하위 메뉴가 있는지 확인
  if (selectedMenu._children && selectedMenu._children.length > 0) {
    useToast.error(t('roleMenuMgt.validation.cannotDeleteWithChildren'))
    return
  }

  // 선택된 메뉴의 UID 저장
  selectedMenuUids.value = selectedMenu.uid
  deleteConfirmDialog.value = true
}

// 삭제 확인 후 실제 삭제 처리
const confirmDelete = async () => {
  try {
    const response = await api.post('/menu/delete', {
      uid: selectedMenuUids.value,
    })
    console.log('삭제 응답:', response)

    if (response.status === 'OK') {
      useToast.success(t('roleMenuMgt.messages.menuDeleted'))
      await fetchMenuData()
    } else {
      useToast.error(response.message)
    }
  } catch (error) {
    console.error('메뉴 삭제 중 오류 발생:', error)
    useToast.error(t('roleMenuMgt.messages.deleteError'))
  } finally {
    deleteConfirmDialog.value = false
    selectedMenuUids.value = null
  }
}

onMounted(async () => {
  // window.vm에 현재 컴포넌트의 메서드를 바인딩
  window.vm = {
    openProgramSearch: (uid) => openProgramSearch(uid),
  }

  // 권한 테이블 초기화
  permissionTabulator.value = new Tabulator(permissionTable.value, {
    data: roleList.value, // 초기 데이터 설정
    reactiveData: true,
    selectable: true,
    selectableRows: 1,
    selectableRangeMode: 'click',
    columns: [
      {
        title: t('roleMenuMgt.tableHeaders.permission'),
        field: 'roleName',
        width: 200,
      },
      {
        title: t('roleMenuMgt.tableHeaders.description'),
        field: 'description',
        width: 400,
      },
    ],
    layout: 'fitColumns',
    height: 'calc(100vh - 310px)',
  })

  // 권한 테이블 이벤트 바인딩
  permissionTabulator.value.on('rowClick', function (e, row) {
    const selectedRole = row.getData()
    var param = JSON.parse(JSON.stringify(selectedRole))
    if (param.id) {
      fetchRoleMenuList(param)
    }
  })

  // 메뉴 테이블 초기화

  menuTabulator.value = new Tabulator(menuTable.value, {
    data: [], // 초기에는 빈 배열로 시작
    reactiveData: false, // reactiveData 옵션 비활성화
    dataTree: true,
    selectable: true,
    selectableRows: 1, // 한 번에 하나의 행만 선택 가능
    dataTreeStartExpanded: true,
    dataTreeChildField: '_children',
    initialSort: [{ column: 'sortNo', dir: 'asc' }],
    layout: 'fitColumns',
    height: 'calc(100vh - 310px)',

    columns: [
      {
        title: 'uid',
        field: 'uid',
        visible: false,
      },
      {
        title: 'pcode',
        field: 'pcode',
        visible: false,
      },
      {
        title: 'status',
        field: 'status',
        visible: false,
        formatter: function (cell) {
          const data = cell.getData()
          if (!data.uid) return 'I'
          const editedCells = menuTabulator.value.getEditedCells()
          const isEdited = editedCells.some(
            (editedCell) => editedCell.getRow() === cell.getRow()
          )
          return isEdited ? 'U' : 'S'
        },
      },
      {
        title: t('roleMenuMgt.tableHeaders.menuName'),
        field: 'title',
        width: 180,
        editor: 'input',
        formatter: function (cell) {
          const data = cell.getData()
          const hasChildren = data._children && data._children.length > 0
          return hasChildren ? `<strong>${data.title}</strong>` : data.title
        },
      },
      {
        title: t('roleMenuMgt.tableHeaders.menuEnName'),
        field: 'enTitle',
        width: 180,
        editor: 'input',
      },
      {
        title: t('roleMenuMgt.tableHeaders.menuId'),
        field: 'code',
        width: 150,
        sorter: 'string',
        editor: 'input',
      },
      {
        title: t('roleMenuMgt.tableHeaders.parentMenuId'),
        field: 'pcode',
        width: 150,
        editor: 'input',
      },
      {
        title: t('roleMenuMgt.tableHeaders.sortOrder'),
        field: 'sortNo',
        width: 100,
        hozAlign: 'center',
        sorter: 'number',
        editor: 'input',
      },
      {
        title: t('roleMenuMgt.tableHeaders.type'),
        field: 'level',
        width: 150,
        editor: 'list',
        editorParams: {
          values: {
            1: t('roleMenuMgt.menuTypes.1'),
            2: t('roleMenuMgt.menuTypes.2'),
            3: t('roleMenuMgt.menuTypes.3'),
          },
        },
        formatter: function (cell) {
          const value = cell.getValue()
          const menuTypeMap = {
            1: t('roleMenuMgt.menuTypes.1'),
            2: t('roleMenuMgt.menuTypes.2'),
            3: t('roleMenuMgt.menuTypes.3'),
          }
          return menuTypeMap[value] || value
        },
      },
      {
        title: t('roleMenuMgt.tableHeaders.useYn'),
        field: 'isActive',
        width: 100,
        hozAlign: 'center',
        formatter: function (cell) {
          const value = cell.getValue()
          const isDisabled = !selectedRole.value
          return `<input type="checkbox" class="menu-checkbox" ${
            value === 1 ? 'checked' : ''
          } ${isDisabled ? 'disabled' : ''} style="width: 16px; height: 16px;">`
        },
        cellClick: function (e, cell) {
          // 체크박스가 클릭된 경우에만 처리
          if (e.target.type === 'checkbox') {
            if (!selectedRole.value) {
              useToast.error(t('roleMenuMgt.validation.selectPermissionFirst'))
              return
            }
            const row = cell.getRow()
            const data = row.getData()
            data.isActive = data.isActive === 1 ? 0 : 1
            row.update()

            // 체크박스 변경 시 해당 메뉴만 저장
            saveRoleMenu(data)
          }
        },
      },
      {
        title: t('roleMenuMgt.tableHeaders.programCode'),
        field: 'prgCd',
        width: 150,
      },
      {
        title: t('roleMenuMgt.tableHeaders.programName'),
        field: 'prgNm',
        width: 150,
        formatter: function (cell) {
          const data = cell.getData()
          const isLevel3 = data.level === 3
          return `
            <div style="display: flex; align-items: center; gap: 5px;">
              ${
                isLevel3
                  ? `
                <button
                  class="btn-search"
                  onclick="window.vm.openProgramSearch('${data.uid || ''}')"
                  style="flex-shrink: 0;"
                >
                  <i class="mdi mdi-magnify" style="font-size: 18px;"></i>
                </button>
              `
                  : ''
              }
              <span style="white-space: nowrap; overflow: hidden; text-overflow: ellipsis;">${
                data?.programInfo?.prgNm || data.prgNm || ''
              }</span>
            </div>
          `
        },
      },
    ],
  })

  // 테이블 초기화 완료 후 데이터 로드
  await fetchRoleList() // 권한 목록 먼저 로드
  await fetchMenuData() // 메뉴 데이터 로드

  // 언어 변경 시 테이블 헤더 업데이트
  watch(
    () => t('roleMenuMgt.tableHeaders.menuName'),
    () => {
      if (menuTabulator.value) {
        menuTabulator.value.setColumns([
          {
            title: 'uid',
            field: 'uid',
            visible: false,
          },
          {
            title: 'pcode',
            field: 'pcode',
            visible: false,
          },
          {
            title: 'status',
            field: 'status',
            visible: false,
            formatter: function (cell) {
              const data = cell.getData()
              if (!data.uid) return 'I'
              const editedCells = menuTabulator.value.getEditedCells()
              const isEdited = editedCells.some(
                (editedCell) => editedCell.getRow() === cell.getRow()
              )
              return isEdited ? 'U' : 'S'
            },
          },
          {
            title: t('roleMenuMgt.tableHeaders.menuName'),
            field: 'title',
            width: 180,
            editor: 'input',
            formatter: function (cell) {
              const data = cell.getData()
              const hasChildren = data._children && data._children.length > 0
              return hasChildren ? `<strong>${data.title}</strong>` : data.title
            },
          },
          {
            title: t('roleMenuMgt.tableHeaders.menuEnName'),
            field: 'enTitle',
            width: 180,
            editor: 'input',
          },
          {
            title: t('roleMenuMgt.tableHeaders.menuId'),
            field: 'code',
            width: 150,
            sorter: 'string',
            editor: 'input',
          },
          {
            title: t('roleMenuMgt.tableHeaders.parentMenuId'),
            field: 'pcode',
            width: 150,
            editor: 'input',
          },
          {
            title: t('roleMenuMgt.tableHeaders.sortOrder'),
            field: 'sortNo',
            width: 100,
            hozAlign: 'center',
            sorter: 'number',
            editor: 'input',
          },
          {
            title: t('roleMenuMgt.tableHeaders.type'),
            field: 'level',
            width: 150,
            editor: 'list',
            editorParams: {
              values: {
                1: t('roleMenuMgt.menuTypes.1'),
                2: t('roleMenuMgt.menuTypes.2'),
                3: t('roleMenuMgt.menuTypes.3'),
              },
            },
            formatter: function (cell) {
              const value = cell.getValue()
              const menuTypeMap = {
                1: t('roleMenuMgt.menuTypes.1'),
                2: t('roleMenuMgt.menuTypes.2'),
                3: t('roleMenuMgt.menuTypes.3'),
              }
              return menuTypeMap[value] || value
            },
          },
          {
            title: t('roleMenuMgt.tableHeaders.useYn'),
            field: 'isActive',
            width: 100,
            hozAlign: 'center',
            formatter: function (cell) {
              const value = cell.getValue()
              const isDisabled = !selectedRole.value
              return `<input type="checkbox" class="menu-checkbox" ${
                value === 1 ? 'checked' : ''
              } ${
                isDisabled ? 'disabled' : ''
              } style="width: 16px; height: 16px;">`
            },
            cellClick: function (e, cell) {
              // 체크박스가 클릭된 경우에만 처리
              if (e.target.type === 'checkbox') {
                if (!selectedRole.value) {
                  useToast.error(
                    t('roleMenuMgt.validation.selectPermissionFirst')
                  )
                  return
                }
                const row = cell.getRow()
                const data = row.getData()
                data.isActive = data.isActive === 1 ? 0 : 1
                row.update()

                // 체크박스 변경 시 해당 메뉴만 저장
                saveRoleMenu(data)
              }
            },
          },
          {
            title: t('roleMenuMgt.tableHeaders.programCode'),
            field: 'prgCd',
            width: 150,
          },
          {
            title: t('roleMenuMgt.tableHeaders.programName'),
            field: 'prgNm',
            width: 150,
            formatter: function (cell) {
              const data = cell.getData()
              const isLevel3 = data.level === 3
              return `
              <div style="display: flex; align-items: center; gap: 5px;">
                ${
                  isLevel3
                    ? `
                  <button
                    class="btn-search"
                    onclick="window.vm.openProgramSearch('${data.uid || ''}')"
                    style="flex-shrink: 0;"
                  >
                    <i class="mdi mdi-magnify" style="font-size: 18px;"></i>
                  </button>
                `
                    : ''
                }
                <span style="white-space: nowrap; overflow: hidden; text-overflow: ellipsis;">${
                  data?.programInfo?.prgNm || data.prgNm || ''
                }</span>
              </div>
            `
            },
          },
        ])
      }

      if (permissionTabulator.value) {
        permissionTabulator.value.setColumns([
          {
            title: t('roleMenuMgt.tableHeaders.permission'),
            field: 'roleName',
            width: 200,
          },
          {
            title: t('roleMenuMgt.tableHeaders.description'),
            field: 'description',
            width: 400,
          },
        ])
      }
    }
  )
})
</script>

<style scoped>
/* Add your styles here */
</style>
