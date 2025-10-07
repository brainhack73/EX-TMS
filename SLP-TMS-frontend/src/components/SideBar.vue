<template>
  <v-list-item
    lines="two"
    prepend-avatar=""
    subtitle="Logged in"
    style="background: #142036; border-bottom: 1px solid #46627f"
  >
    <v-list-item-title class="text-white">
      {{ appStore.user.userName }}
    </v-list-item-title>
    <div class="d-flex align-center logout-area" @click="logoutDialog = true">
      <v-icon size="18">mdi-logout</v-icon>
      <span class="logout-text">Logout</span>
    </div>
  </v-list-item>

  <v-dialog v-model="logoutDialog" max-width="400">
    <v-card>
      <v-card-title>{{ $t('common.logout') }}</v-card-title>
      <v-card-text> {{ $t('common.logoutConfirm') }} </v-card-text>
      <v-card-actions>
        <v-btn @click="logoutDialog = false">{{ $t('common.cancel') }}</v-btn>
        <v-btn @click="logout">{{ $t('common.logout') }}</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>

  <v-expansion-panels
    v-model="openPanels"
    color="#142036"
    variant="accordion"
    class="sidebar-menu"
  >
    <v-expansion-panel
      style="border-radius: 0px; border-bottom: 1px solid #46627f"
      v-for="menu in menuItems"
      :key="menu.uid"
      :value="
        currentLocale === 'en' && menu.menuEnTitle
          ? menu.menuEnTitle
          : menu.menuTitle
      "
      elevation="0"
      class="main-menu-panel"
    >
      <v-expansion-panel-title class="main-menu-title">
        <template v-slot:default>
          <span class="main-menu-text">{{
            currentLocale === 'en' && menu.menuEnTitle
              ? menu.menuEnTitle
              : menu.menuTitle
          }}</span>
        </template>
      </v-expansion-panel-title>
      <v-expansion-panel-text id="innerExPan" class="submenu-container">
        <!-- subMenus가 있는 경우: 기존 중메뉴 구조 -->
        <v-expansion-panels
          v-if="menu.subMenus && menu.subMenus.length > 0"
          v-model="openSubPanels"
          color="#2c3e50"
          class="submenu-panels"
        >
          <v-expansion-panel
            style="border-radius: 0px; border-bottom: 1px solid #34495e"
            v-for="subMenu in menu.subMenus"
            :key="subMenu.uid"
            :value="
              currentLocale === 'en' && subMenu.menuEnTitle
                ? subMenu.menuEnTitle
                : subMenu.menuTitle
            "
            id="innerExPanTop"
            class="submenu-panel"
          >
            <v-expansion-panel-title class="submenu-title">
              <template v-slot:default>
                <span
                  class="submenu-text pl-5"
                  @click="handleSubMenuClick(subMenu)"
                  :class="{ 'clickable-submenu': subMenu.prgUrl }"
                  >{{
                    currentLocale === 'en' && subMenu.menuEnTitle
                      ? subMenu.menuEnTitle
                      : subMenu.menuTitle
                  }}</span
                >
              </template>
            </v-expansion-panel-title>
            <v-expansion-panel-text id="innerExPan" class="item-container">
              <v-list
                style="
                  background: #2c3e50 !important;
                  color: #bdc3c7 !important;
                "
                class="menu-item-list"
              >
                <v-list-item
                  class="pl-16 menu-item"
                  v-for="item in subMenu.items"
                  :key="item[0]"
                  :title="currentLocale === 'en' && item[2] ? item[2] : item[1]"
                  :active="selectedKey === item[0]"
                  @click="handleItemClick(item)"
                  :class="{ 'active-menu-item': selectedKey === item[0] }"
                ></v-list-item>
              </v-list>
            </v-expansion-panel-text>
          </v-expansion-panel>
        </v-expansion-panels>

        <!-- subMenus가 없는 경우: items를 직접 표시 -->
        <v-list
          v-else-if="menu.items && menu.items.length > 0"
          style="background: #2c3e50 !important; color: #bdc3c7 !important"
          class="menu-item-list"
        >
          <v-list-item
            class="pl-5 menu-item"
            v-for="item in menu.items"
            :key="item[0]"
            :title="currentLocale === 'en' && item[2] ? item[2] : item[1]"
            :active="selectedKey === item[0]"
            @click="handleItemClick(item)"
            :class="{ 'active-menu-item': selectedKey === item[0] }"
          ></v-list-item>
        </v-list>
      </v-expansion-panel-text>
    </v-expansion-panel>
  </v-expansion-panels>
</template>

<script>
import { useAppStore } from '@/stores/app'
import { useRouter } from 'vue-router'
import { watch, computed } from 'vue'
import { useI18n } from 'vue-i18n'

export default {
  data: () => ({
    infoMenu: ['Home'],
    menuItems: [],
    selectedKey: null,
    board: [],
    logoutDialog: false,
  }),
  computed: {
    openPanels: {
      get() {
        return this.appStore.selectedMenu.mainMenus || []
      },
      set(value) {
        this.appStore.updateSelectedMenu({ mainMenus: value })
      },
    },
    openSubPanels: {
      get() {
        const subMenus = this.appStore.selectedMenu.subMenus || []
        return Array.isArray(subMenus) ? subMenus : [subMenus]
      },
      set(value) {
        this.appStore.updateSelectedMenu({ subMenus: value })
      },
    },
  },
  setup() {
    const router = useRouter()
    const appStore = useAppStore()
    const { locale } = useI18n()

    // 반응형으로 현재 언어 추적
    const currentLocale = computed(() => locale.value)

    return {
      router,
      appStore,
      currentLocale,
    }
  },
  watch: {
    'appStore.menu': {
      handler(newMenu) {
        if (newMenu?.length > 0) {
          this.initializeMenu()
        }
      },
      immediate: true,
    },
    'appStore.board': {
      handler(newBoard) {
        if (newBoard?.length > 0) {
          this.initializeMenu()
        }
      },
      immediate: true,
    },
    currentLocale: {
      handler() {
        // 언어가 변경되면 메뉴를 다시 렌더링
        this.$forceUpdate()
      },
      immediate: false,
    },
  },
  methods: {
    async initializeMenu() {
      // console.log('initializeMenu', this.appStore.menu)
      if (!this.appStore.menu || !this.appStore.board) return

      this.board = this.boardMenuCreate(this.appStore.board)
      
      // 임시 TMS 메뉴 생성
      const tempTmsMenu = this.createTempTmsMenu()
      
      const menu = [...this.appStore.menu, ...this.board, ...tempTmsMenu]
      // console.log('menu', menu)
      this.menuItems = this.buildMenuTree(menu)
      // console.log('menuItems', this.menuItems)
    },
    createTempTmsMenu() {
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
    },
    buildMenuTree(menus, parentCode = '') {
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

          if (menu.level === 1) {
            // 레벨 1 다음에 레벨 2가 있는지 확인
            const hasLevel2 = menus.some(
              (m) => m.pCode === menu.menuCode && m.level === 2
            )

            if (hasLevel2) {
              // 레벨 2가 있으면 기존처럼 subMenus로 구성
              menuItem.subMenus = this.buildMenuTree(menus, menu.menuCode)
            } else {
              // 레벨 2가 없으면 레벨 3을 직접 items로 구성
              menuItem.items = this.buildMenuTree(menus, menu.menuCode).map(
                (item) => [
                  item.uid,
                  item.menuTitle,
                  item.menuEnTitle,
                  item.prgUrl,
                ]
              )
            }
          } else if (menu.level === 2) {
            menuItem.items = this.buildMenuTree(menus, menu.menuCode).map(
              (item) => [
                item.uid,
                item.menuTitle,
                item.menuEnTitle,
                item.prgUrl,
              ]
            )
            // console.log('menuItem.items', menuItem.items)
          }

          menuTree.push(menuItem)
        })

      return menuTree
    },
    boardMenuCreate(boards) {
      const boardMenu = [
        // 상위 메뉴: 게시판
        {
          isActive: 'Y',
          level: 1,
          menuCode: 'BRD001',
          pCode: '',
          sortNo: 5,
          title: '게시판',
          enTitle: 'Board',
        },
        {
          isActive: 'Y',
          level: 2,
          menuCode: 'BRD002',
          pCode: 'BRD001',
          sortNo: 1,
          title: '게시판',
          enTitle: 'Board',
        },
      ]
      boards.forEach((board, index) => {
        boardMenu.push({
          isActive: board.useYn,
          level: 3,
          menuCode: `BRD${String(index + 1).padStart(3, '0')}`,
          pCode: 'BRD002',
          sortNo: board.id,
          title: board.boardName,
          enTitle: board.boardNameEn,
          prgUrl: `/system/board_list?boardId=${board.id}`,
        })
      })
      return boardMenu
    },
    handleItemClick(item) {
      this.selectedKey = item[0]
      this.appStore.updateSelectedMenu({
        items: this.currentLocale === 'en' && item[2] ? item[2] : item[1],
      })
      this.router.push(item[3])
    },
    handleSubMenuClick(subMenu) {
      if (subMenu.prgUrl) {
        this.router.push(subMenu.prgUrl)
      } else {
        this.openSubPanels = [subMenu.uid]
      }
    },
    logout() {
      this.logoutDialog = false
      localStorage.clear()
      location.href = '/login/manage_login'
    },
  },
}
const logoutDialog = ref(false)
const logout = () => {
  logoutDialog.value = false
  localStorage.clear()
  location.href = '/login/manage_login'
}
</script>
<style scoped>
/* 사이드바 전체 스타일 */
.sidebar-menu {
  background: #142036 !important;
}

/* 메인 메뉴 패널 */
.main-menu-panel {
  background: #142036 !important;
  border-bottom: 1px solid #46627f !important;
}

.main-menu-title {
  background: #142036 !important;
  color: #fff !important;
  font-weight: bold !important;
  padding: 12px 20px !important;
  min-height: 48px !important;
}

.main-menu-title:hover {
  background: #2c3e50 !important;
}

.main-menu-text {
  color: #fff !important;
  font-size: 14px !important;
  font-weight: 500 !important;
}

/* 서브메뉴 컨테이너 */
.submenu-container {
  background: #142036 !important;
  padding: 0 !important;
}

.submenu-panels {
  background: #142036 !important;
}

/* 서브메뉴 패널 */
.submenu-panel {
  background: #2c3e50 !important;
  border-bottom: 1px solid #34495e !important;
  margin-left: 0 !important;
}

/* 서브메뉴 제목 */
.submenu-title {
  background: #2c3e50 !important;
  color: #bdc3c7 !important;
  padding: 12px 20px 12px 30px !important;
  min-height: 40px !important;
}

.submenu-title:hover {
  background: #34495e !important;
}

.submenu-text {
  color: #bdc3c7 !important;
  font-size: 14px !important;
  font-weight: 500 !important;
}

.clickable-submenu {
  cursor: pointer !important;
  color: #fbcb43 !important;
}

.clickable-submenu:hover {
  color: #fff !important;
  text-decoration: underline !important;
}

/* 아이템 컨테이너 */
.item-container {
  background: #2c3e50 !important;
  padding: 0 !important;
}

.menu-item-list {
  background: #2c3e50 !important;
  color: #bdc3c7 !important;
}

/* 메뉴 아이템 */
.menu-item {
  background: #2c3e50 !important;
  color: #bdc3c7 !important;
  padding: 12px 20px !important;
  min-height: 40px !important;
  border-bottom: 1px solid #34495e !important;
  cursor: pointer !important;
  transition: all 0.2s ease !important;
}

.menu-item:hover {
  background: #34495e !important;
  color: #fff !important;
}

.menu-item.active-menu-item {
  background: #34495e !important;
  color: #fbcb43 !important;
  font-weight: bold !important;
}

/* 로그아웃 영역 */
.logout-area {
  gap: 6px;
  cursor: pointer;
  color: #bdc3c7;
  transition: color 0.2s ease;
  padding: 8px 12px;
  border-radius: 4px;
}

.logout-text {
  font-size: 14px;
  font-weight: 500;
}

.logout-area:hover {
  color: #fff;
  background: rgba(255, 255, 255, 0.1);
}

/* Vuetify 기본 스타일 오버라이드 */
#innerExPan > * {
  padding: 0 !important;
  width: 100%;
}

#innerExPanTop > * {
  padding: 0 !important;
  width: 100%;
}

/* 확장 패널 애니메이션 제거 */
.v-expansion-panel-text__wrapper {
  transition: none !important;
  animation: none !important;
}

.v-expansion-panel-text,
.v-expansion-panel-text__wrapper {
  background: transparent !important;
}

/* Vuetify 기본 스타일 오버라이드  */
:deep(.v-expansion-panel-title__overlay) {
  background: transparent !important;
}

:deep(.v-expansion-panel-title__icon) {
  display: none !important;
}

:deep(.v-list-item-title) {
  color: inherit !important;
  font-size: 14px !important;
  font-weight: 500 !important;
}

:deep(.v-list-item) {
  border-radius: 0 !important;
}

:deep(.v-expansion-panels) {
  background: transparent !important;
}

:deep(.v-expansion-panel) {
  background: transparent !important;
}

:deep(.v-expansion-panel-title) {
  background: transparent !important;
}

:deep(.v-expansion-panel-text) {
  background: transparent !important;
}
</style>
