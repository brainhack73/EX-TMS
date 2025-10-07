<template>
  <v-list-item lines="two" prepend-avatar="" style="background: #19202a">
    <v-btn
      variant="outlined"
      color="white"
      width="100%"
      @click="loginDialog = true"
    >
      {{ $t('common.login') }}
    </v-btn>
    <v-btn variant="text" color="white" width="45%" @click="fnFindIdDialog()">
      {{ $t('common.findId') }}
    </v-btn>
    |
    <v-btn
      variant="text"
      color="white"
      width="45%"
      @click="openJoinMemberDialog()"
    >
      {{ $t('common.join') }}
    </v-btn>
  </v-list-item>

  <v-dialog v-model="loginDialog">
    <Login :policy="policy" />
  </v-dialog>
  <v-dialog v-model="findIdDialog">
    <FindId
      @closeFindIdDialog="openFindPwDialog"
      @openLoginDialogAndCloseFindIdDialog="openLoginDialogAndCloseFindIdDialog"
    />
  </v-dialog>
  <v-dialog v-model="findPwDialog">
    <FindPw
      @openFindIdDialog="openFindIdDialog"
      @openLoginDialogAndCloseFindPwDialog="openLoginDialogAndCloseFindPwDialog"
    />
  </v-dialog>
  <joinMembershipPopup
    v-if="isModalJoinMembershipOpen"
    :value="isModalJoinMembershipOpen"
    :policy="policy"
    @close="closeModal()"
  />
  <v-expansion-panels v-model="openPanels" color="#232c38" variant="accordion">
    <v-expansion-panel
      style="border-radius: 0px"
      v-for="menu in menuItems"
      :key="menu.uid"
      :value="
        currentLocale === 'en' && menu.menuEnTitle
          ? menu.menuEnTitle
          : menu.menuTitle
      "
      elevation="0"
    >
      <v-expansion-panel-title>
        <template v-slot:default>
          {{
            currentLocale === 'en' && menu.menuEnTitle
              ? menu.menuEnTitle
              : menu.menuTitle
          }}
        </template>
      </v-expansion-panel-title>
      <v-expansion-panel-text id="innerExPan">
        <v-expansion-panels v-model="openSubPanels" color="#18202d">
          <v-expansion-panel
            style="border-radius: 0px"
            v-for="subMenu in menu.subMenus"
            :key="subMenu.uid"
            :value="
              currentLocale === 'en' && subMenu.menuEnTitle
                ? subMenu.menuEnTitle
                : subMenu.menuTitle
            "
            id="innerExPanTop"
          >
            <v-expansion-panel-title>
              <template v-slot:default>
                <!-- <v-icon class="mr-2 ml-2">{{ subMenu.icon }}</v-icon> -->
                <span style="padding-left: 30px">{{
                  currentLocale === 'en' && subMenu.menuEnTitle
                    ? subMenu.menuEnTitle
                    : subMenu.menuTitle
                }}</span>
              </template>
            </v-expansion-panel-title>
            <v-expansion-panel-text id="innerExPan">
              <v-list
                style="background: #18202d !important; color: #fff !important"
              >
                <v-list-item
                  class="pl-8"
                  v-for="item in subMenu.items"
                  :key="item[0]"
                  :title="currentLocale === 'en' && item[2] ? item[2] : item[1]"
                  :active="selectedKey === item[0]"
                  @click="handleItemClick(item)"
                ></v-list-item>
              </v-list>
            </v-expansion-panel-text>
          </v-expansion-panel>
        </v-expansion-panels>
      </v-expansion-panel-text>
    </v-expansion-panel>
  </v-expansion-panels>
</template>

<script setup>
import { useAppStore } from '@/stores/app'
import { useRouter } from 'vue-router'
import { watch, computed, inject, ref, onMounted } from 'vue'
import FindId from '@/components/common/FindId.vue'
import { useI18n } from 'vue-i18n'
import { useToastStore } from '@/stores/useToastStore'

const router = useRouter()
const appStore = useAppStore()
const { locale, t } = useI18n()
const useToast = useToastStore()
const toast = useToast
const api = inject('$api')

// 반응형 데이터
const infoMenu = ref(['Home'])
const menuItems = ref([])
const selectedKey = ref(null)
const board = ref([])
const loginDialog = ref(false)
const findIdDialog = ref(false)
const findPwDialog = ref(false)
const isModalJoinMembershipOpen = ref(false)
const policy = ref({})
const loading = ref(false)

// 반응형으로 현재 언어 추적
const currentLocale = computed(() => locale.value)

// computed 속성들
const openPanels = computed({
  get() {
    return appStore.selectedMenu.mainMenus || []
  },
  set(value) {
    appStore.updateSelectedMenu({ mainMenus: value })
  },
})

const openSubPanels = computed({
  get() {
    const subMenus = appStore.selectedMenu.subMenus || []
    return Array.isArray(subMenus) ? subMenus : [subMenus]
  },
  set(value) {
    appStore.updateSelectedMenu({ subMenus: value })
  },
})

// 정책 데이터 가져오기 함수
const fetchPolicy = async () => {
  try {
    const response = await api.post('/policy/list')

    if (response.status === 'OK') {
      return response.data
    } else {
      useToast.error(response.message || '정책 로드에 실패했습니다.')
      return null
    }
  } catch (err) {
    console.error('정책 로드 실패:', err)
    useToast.error('정책 로드 중 오류가 발생했습니다.')
    return null
  }
}

// 메뉴 초기화 함수
const initializeMenu = async () => {
  // store(appStore)의 값을 직접 변경하지 않는다!
  // 게시판 메뉴 생성
  board.value = boardMenuCreate(appStore.board || [])
  
  // 임시 TMS 메뉴 생성
  const tempTmsMenu = createTempTmsMenu()
  
  const menu = [...(appStore.menu || []), ...board.value, ...tempTmsMenu]
  menuItems.value = buildMenuTree(menu)
  // console.log('SideBarGuest: menuItems updated:', menuItems.value)
}

// 메뉴 트리 구축 함수
const buildMenuTree = (menus, parentCode = '') => {
  const menuTree = []
  menus
    .filter((menu) => menu.pCode === parentCode)
    .sort((a, b) => a.sortNo - b.sortNo)
    .forEach((menu) => {
      const menuItem = {
        uid: menu.menuCode,
        menuTitle: menu.title,
        menuEnTitle: menu.enTitle,
        menuLevel:
          menu.level === 1 ? 'main' : menu.level === 2 ? 'sub' : 'item',
        menuOrder: menu.sortNo,
        isActive: menu.isActive === 'Y' ? 1 : 0,
        parentUid: menu.pCode,
        prgUrl: menu.prgUrl,
      }
      console.log('menuItem', menuItem)

      if (menu.level === 1) {
        // 메인 메뉴인 경우 하위 서브 메뉴들을 찾습니다
        menuItem.subMenus = buildMenuTree(menus, menu.menuCode)
        console.log('menuItem.subMenus', menuItem.subMenus)
      } else if (menu.level === 2) {
        // 서브 메뉴인 경우 하위 아이템들을 찾습니다
        const subItems = buildMenuTree(menus, menu.menuCode)
        menuItem.items = subItems.map((item) => [
          item.uid,
          item.menuTitle,
          item.menuEnTitle,
          item.prgUrl,
        ])
        console.log('menuItem.items', menuItem.items)
      }

      menuTree.push(menuItem)
    })

  return menuTree
}

// 임시 TMS 메뉴 생성 함수
const createTempTmsMenu = () => {
  return [
    // 임시 TMS 대분류 (레벨 1)
    {
      menuCode: 'TEMP_TMS',
      pCode: '',
      title: '임시 - 운송관리',
      enTitle: 'Temporary - Transportation Management',
      level: 1,
      sortNo: 999,
      isActive: 'Y',
      prgUrl: '',
      remark: '임시 TMS 메뉴'
    },
    // 기본정보관리 (레벨 2)
    {
      menuCode: 'TEMP_TMS_BASIC',
      pCode: 'TEMP_TMS',
      title: '기본정보관리',
      enTitle: 'Basic Information Management',
      level: 2,
      sortNo: 1,
      isActive: 'Y',
      prgUrl: '',
      remark: '기본정보관리'
    },
    // 주문배차관리 (레벨 2)
    {
      menuCode: 'TEMP_TMS_ORDER',
      pCode: 'TEMP_TMS',
      title: '주문배차관리',
      enTitle: 'Order & Dispatch Management',
      level: 2,
      sortNo: 2,
      isActive: 'Y',
      prgUrl: '',
      remark: '주문배차관리'
    },
    // 비상상황관리 (레벨 2)
    {
      menuCode: 'TEMP_TMS_EMERGENCY',
      pCode: 'TEMP_TMS',
      title: '비상상황관리',
      enTitle: 'Emergency Management',
      level: 2,
      sortNo: 3,
      isActive: 'Y',
      prgUrl: '',
      remark: '비상상황관리'
    },
    // 통계관리 (레벨 2)
    {
      menuCode: 'TEMP_TMS_STATS',
      pCode: 'TEMP_TMS',
      title: '통계관리',
      enTitle: 'Statistics Management',
      level: 2,
      sortNo: 4,
      isActive: 'Y',
      prgUrl: '',
      remark: '통계관리'
    },
    // 기본정보관리 하위 메뉴들 (레벨 3)
    {
      menuCode: 'TEMP_TMS_CARRIER',
      pCode: 'TEMP_TMS_BASIC',
      title: '운송사관리',
      enTitle: 'Carrier Management',
      level: 3,
      sortNo: 1,
      isActive: 'Y',
      prgUrl: '/tms/carrier-management',
      remark: '운송사 정보 관리'
    },
    {
      menuCode: 'TEMP_TMS_CLIENT',
      pCode: 'TEMP_TMS_BASIC',
      title: '거래처관리',
      enTitle: 'Client Management',
      level: 3,
      sortNo: 2,
      isActive: 'Y',
      prgUrl: '/tms/client-management',
      remark: '거래처 정보 관리'
    },
    {
      menuCode: 'TEMP_TMS_VEHICLE',
      pCode: 'TEMP_TMS_BASIC',
      title: '차량관리',
      enTitle: 'Vehicle Management',
      level: 3,
      sortNo: 3,
      isActive: 'Y',
      prgUrl: '/tms/vehicle-management',
      remark: '차량 정보 관리'
    },
    // 주문배차관리 하위 메뉴들 (레벨 3)
    {
      menuCode: 'TEMP_TMS_ORDER_MGT',
      pCode: 'TEMP_TMS_ORDER',
      title: '주문관리',
      enTitle: 'Order Management',
      level: 3,
      sortNo: 1,
      isActive: 'Y',
      prgUrl: '/tms/order-management',
      remark: '주문 정보 관리'
    },
    {
      menuCode: 'TEMP_TMS_DISPATCH_MGT',
      pCode: 'TEMP_TMS_ORDER',
      title: '배차관리',
      enTitle: 'Dispatch Management',
      level: 3,
      sortNo: 2,
      isActive: 'Y',
      prgUrl: '/tms/dispatch-management',
      remark: '배차 정보 관리'
    },
    {
      menuCode: 'TEMP_TMS_ORDER_DISPATCH_DETAIL',
      pCode: 'TEMP_TMS_ORDER',
      title: '주문/배차상세정보',
      enTitle: 'Order/Dispatch Detail',
      level: 3,
      sortNo: 3,
      isActive: 'Y',
      prgUrl: '/tms/order-dispatch-detail',
      remark: '주문/배차 상세정보'
    },
    // 비상상황관리 하위 메뉴들 (레벨 3)
    {
      menuCode: 'TEMP_TMS_EMERGENCY_MGT',
      pCode: 'TEMP_TMS_EMERGENCY',
      title: '비상상황관리',
      enTitle: 'Emergency Management',
      level: 3,
      sortNo: 1,
      isActive: 'Y',
      prgUrl: '/tms/emergency-management',
      remark: '비상상황 정보 관리'
    },
    // 통계관리 하위 메뉴들 (레벨 3)
    {
      menuCode: 'TEMP_TMS_TRANSPORT_STATS',
      pCode: 'TEMP_TMS_STATS',
      title: '운송통계',
      enTitle: 'Transportation Statistics',
      level: 3,
      sortNo: 1,
      isActive: 'Y',
      prgUrl: '/tms/transportation-statistics',
      remark: '운송 통계 조회'
    }
  ]
}

// 게시판 메뉴 생성 함수
const boardMenuCreate = () => {
  const boardMenu = [
    // 상위 메뉴: 게시판
    {
      icon: '',
      isActive: 1,
      level: 1,
      menuId: '80000',
      menuLevel: 'main',
      menuOrder: 5,
      prgUrl: '',
      menuTitle: '게시판',
      enTitle: 'Board',
      parentUid: null,
      roleId: 0,
      uid: 80000, // 게시판 상위 메뉴의 uid
    },
    {
      icon: 'mdi-clipboard-list-outline',
      isActive: 1,
      level: 2,
      menuId: '80001',
      menuLevel: 'sub',
      menuOrder: 1,
      prgUrl: '',
      menuTitle: '게시판',
      enTitle: 'Board',
      parentUid: 80000,
      roleId: 0,
      uid: 80001, // 게시판 상위 메뉴의 uid
    },
  ]
  appStore.board.forEach((board, index) => {
    boardMenu.push({
      icon: 'mdi-clipboard-list-outline',
      isActive: board.useYn === 'Y' ? 1 : 0,
      level: 3,
      menuId: `B${String(index + 1).padStart(5, '0')}`, // B00001 형식으로 생성
      menuLevel: 'item',
      menuOrder: board.id,
      menuTitle: board.boardName,
      enTitle: board.boardNameEn,
      parentUid: 80001, // 상위 메뉴 UID
      roleId: 0,
      uid: 8000 + index,
      programInfo: { prgUrl: `/system/board_list?boardId=${board.id}` }, // 라우팅을 위한 경로 추가
    })
  })
  return boardMenu
}

// 이벤트 핸들러들
const handleItemClick = (item) => {
  selectedKey.value = item[0]
  console.log('item', item)
  appStore.updateSelectedMenu({
    items: currentLocale.value === 'en' && item[2] ? item[2] : item[1],
  })
  router.push(item[3])
}

const logout = () => {
  localStorage.clear()
  location.href = '/login/manage_login'
}

const fnFindIdDialog = () => {
  console.log('findIdDialog')
  findIdDialog.value = true
}

const openFindPwDialog = () => {
  console.log('closeFindIdDialog')
  findIdDialog.value = false
  findPwDialog.value = true
}

const openFindIdDialog = () => {
  console.log('openFindIdDialog')
  findPwDialog.value = false
  findIdDialog.value = true
}

const openLoginDialogAndCloseFindIdDialog = () => {
  console.log('openLoginDialog')
  findIdDialog.value = false
  loginDialog.value = true
}

const openLoginDialogAndCloseFindPwDialog = () => {
  console.log('openLoginDialog')
  findPwDialog.value = false
  loginDialog.value = true
}

const openJoinMemberDialog = () => {
  console.log('openJoinMemberDialog, current policy:', policy.value)
  isModalJoinMembershipOpen.value = true
}

const closeModal = () => {
  console.log('closeModal')
  isModalJoinMembershipOpen.value = false
}

// 컴포넌트 마운트 시 실행
onMounted(() => {
  console.log('SideBarGuest mounted, policy before fetch:', policy.value)
  fetchPolicy().then((policyData) => {
    console.log('Policy data received:', policyData)
    if (policyData) {
      policy.value = policyData
      console.log('Policy set to:', policy.value)
    }
  })
})

// watch 설정
watch(
  () => appStore.menu,
  (newMenu, oldMenu) => {
    if (JSON.stringify(newMenu) !== JSON.stringify(oldMenu)) {
      initializeMenu()
    }
  },
  { immediate: true }
)

watch(
  () => appStore.board,
  (newBoard, oldBoard) => {
    if (JSON.stringify(newBoard) !== JSON.stringify(oldBoard)) {
      initializeMenu()
    }
  },
  { immediate: true }
)

watch(
  currentLocale,
  () => {
    // 언어가 변경되면 메뉴를 다시 렌더링
    // Vue 3에서는 $forceUpdate가 필요하지 않음
  },
  { immediate: false }
)
</script>

<style scoped>
#innerExPan > * {
  padding-top: 0px;
  padding-right: 0px;
  padding-bottom: 0px;
  padding-left: 0px;
  width: 100%;
}
#innerExPanTop > * {
  padding-top: 0px;
  padding-bottom: 0px;
  padding-left: 0px;
  width: 100%;
}
.logout-area {
  gap: 6px;
  cursor: pointer;
  color: #b0b0b0; /* 회색조 */
  transition: color 0.2s ease;
}

.logout-text {
  font-size: 14px;
}

.logout-area:hover {
  color: white;
}

.v-expansion-panel-title:hover {
  background-color: #18202d !important;
}
</style>
