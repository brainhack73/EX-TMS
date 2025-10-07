<template>
  <v-row style="height: 78vh">
    <v-col cols="12" md="3" style="height: 100%">
      <v-card flat class="ma-0 pa-0" style="height: calc(100vh - 250px)">
        <v-progress-linear
          v-if="loading"
          indeterminate
          color="primary"
        ></v-progress-linear>

        <v-card-title> 권한목록 </v-card-title>

        <div ref="el">
          <div v-for="item in list" :key="item.id" class="ma-3 pa-3">
            <div class="d-flex align-center">
              <v-chip
                class="mb-1"
                :color="
                  selectedItem && selectedItem.id === item.id
                    ? 'red'
                    : 'primary'
                "
                size="small"
                label
                variant="flat"
              >
                {{ item.id }}
              </v-chip>
              <v-label class="ml-3"> {{ item.roleName }} </v-label>
              <v-label class="ml-3"> {{ item.description }} </v-label>
              <v-spacer></v-spacer>
              <v-btn
                variant="text"
                size="small"
                color="primary"
                @click="setFormData(item)"
                icon="mdi-chevron-right"
              ></v-btn>
            </div>
            <v-divider></v-divider>
          </div>
        </div>
      </v-card>
      <v-card>
        <v-card-actions>
          <!-- <v-btn color="primary" @click="addRole">권한 추가</v-btn> -->
        </v-card-actions>
      </v-card>
    </v-col>

    <v-col cols="12" md="3" style="height: 100%">
      <v-card
        flat
        class="ma-0 pa-0"
        style="height: calc(100vh - 250px); overflow-y: auto"
      >
        <v-progress-linear
          v-if="loading2"
          indeterminate
          color="primary"
        ></v-progress-linear>
        <v-card-title>
          <v-row class="ma-1">
            대그룹 목록
            <v-spacer></v-spacer>
            <v-btn
              color="primary"
              size="small"
              variant="text"
              icon="mdi-plus"
              @click="addMainMenu"
            ></v-btn>
          </v-row>
        </v-card-title>

        <div ref="mainEl">
          <template v-if="mainMenuList.length === 0">
            <v-list-item>
              <v-list-item-title class="text-center">
                데이터가 없습니다
              </v-list-item-title>
            </v-list-item>
          </template>

          <template v-else>
            <div v-for="item in mainMenuList" :key="item.id" class="ma-3 pa-3">
              <div class="d-flex align-center" @click="setMainMenuData(item)">
                <v-chip
                  :color="
                    selectedMainMenuItem &&
                    selectedMainMenuItem.uid === item.uid
                      ? 'red'
                      : 'primary'
                  "
                  size="small"
                  label
                  variant="flat"
                >
                  {{ item.menuOrder }}
                </v-chip>

                <v-label class="ml-3"> {{ item.menuTitle }} </v-label>
                <v-spacer></v-spacer>
                <v-switch
                  style="margin-bottom: -35px; margin-top: -15px"
                  color="primary"
                  v-model="item.isActive"
                  :true-value="1"
                  :false-value="0"
                  @click.stop="updateIsActive(item)"
                ></v-switch>
              </div>

              <v-divider></v-divider>
            </div>
          </template>
        </div>
      </v-card>
      <v-card>
        <v-card-actions> </v-card-actions>
      </v-card>
    </v-col>

    <v-col cols="12" md="3" style="height: 100%">
      <v-card
        flat
        class="ma-0 pa-0"
        style="height: calc(100vh - 250px); overflow-y: auto"
      >
        <v-progress-linear
          v-if="loading3"
          indeterminate
          color="primary"
        ></v-progress-linear>
        <v-card-title>
          <v-row class="ma-1">
            소그룹 목록
            <v-spacer></v-spacer>
            <v-btn
              color="primary"
              size="small"
              variant="text"
              icon="mdi-plus"
              @click="addSubGroupMenu"
            ></v-btn>
          </v-row>
        </v-card-title>

        <div ref="subEl">
          <template v-if="subGroupMenuList.length === 0">
            <v-list-item>
              <v-list-item-title class="text-center">
                데이터가 없습니다
              </v-list-item-title>
            </v-list-item>
          </template>

          <template v-else>
            <div
              v-for="item in subGroupMenuList"
              :key="item.id"
              class="ma-3 pa-3"
            >
              <div
                class="d-flex align-center"
                @click="setSubGroupMenuData(item)"
              >
                <v-chip
                  :color="
                    selectedSubGroupItem &&
                    selectedSubGroupItem.uid === item.uid
                      ? 'red'
                      : 'primary'
                  "
                  size="small"
                  label
                  variant="flat"
                >
                  {{ item.menuOrder }}
                </v-chip>

                <v-label class="ml-2">
                  <v-icon class="mr-2" :icon="item.icon" />
                  {{ item.menuTitle }}
                </v-label>

                <v-spacer></v-spacer>
                <v-switch
                  style="margin-bottom: -35px; margin-top: -15px"
                  color="primary"
                  v-model="item.isActive"
                  :true-value="1"
                  :false-value="0"
                  @click.stop="updateIsActive(item)"
                ></v-switch>
              </div>

              <v-divider></v-divider>
            </div>
          </template>
        </div>
      </v-card>
      <v-card>
        <v-card-actions> </v-card-actions>
      </v-card>
    </v-col>

    <v-col cols="12" md="3" style="height: 100%">
      <v-card
        flat
        class="ma-0 pa-0"
        style="height: calc(100vh - 250px); overflow-y: auto"
      >
        <v-progress-linear
          v-if="loading4"
          indeterminate
          color="primary"
        ></v-progress-linear>
        <v-card-title>
          <v-row class="ma-1">
            메뉴 목록
            <v-spacer></v-spacer>
            <v-btn
              color="primary"
              size="small"
              variant="text"
              icon="mdi-plus"
              @click="addMenu"
            ></v-btn>
          </v-row>
        </v-card-title>

        <div ref="itemEl">
          <template v-if="menuList.length === 0">
            <v-list-item>
              <v-list-item-title class="text-center">
                데이터가 없습니다
              </v-list-item-title>
            </v-list-item>
          </template>

          <template v-else>
            <div v-for="item in menuList" :key="item.id" class="ma-3 pa-3">
              <div class="d-flex align-center">
                <v-chip
                  :color="
                    selectedMenuItem && selectedMenuItem.uid === item.uid
                      ? 'red'
                      : 'primary'
                  "
                  size="small"
                  label
                  variant="flat"
                >
                  {{ item.menuOrder }}
                </v-chip>

                <v-label class="ml-2">
                  <v-icon class="mr-2" :icon="item.icon" />
                  {{ item.menuTitle }}
                </v-label>

                <v-spacer></v-spacer>
                <v-switch
                  style="margin-bottom: -35px; margin-top: -15px"
                  color="primary"
                  v-model="item.isActive"
                  :true-value="1"
                  :false-value="0"
                  @click.stop="updateIsActive(item)"
                ></v-switch>
              </div>

              <v-divider></v-divider>
            </div>
          </template>
        </div>
      </v-card>
      <v-card>
        <v-card-actions> </v-card-actions>
      </v-card>
    </v-col>
  </v-row>

  <v-dialog v-model="dialog" max-width="500">
    <v-card>
      <v-card-title class="headline">업데이트</v-card-title>
      <v-card-text>데이터를 업데이트 하시겠습니까?</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="confirmUpdate">확인</v-btn>
        <v-btn color="red darken-1" text @click="dialog = false">취소</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="confirmDelete" max-width="500">
    <v-card>
      <v-card-title class="headline">삭제 확인</v-card-title>
      <v-card-text>삭제하시겠습니까?</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="deleteItem">확인</v-btn>
        <v-btn color="red darken-1" text @click="confirmDelete = false"
          >취소</v-btn
        >
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="addMainMenuDialog" max-width="500">
    <v-card>
      <v-card-title class="headline">대그룹 추가</v-card-title>
      <v-card-text>
        <v-label>권한명 - {{ selectedItem.roleName }}</v-label>
        <v-form ref="form">
          <v-text-field
            v-model="newMainMenu.menuTitle"
            label="Menu Title"
            required
          ></v-text-field>
        </v-form>
      </v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="primary" text @click="saveMainMenu">Save</v-btn>
        <v-btn color="red darken-1" text @click="addMainMenuDialog = false"
          >Cancel</v-btn
        >
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="addSubGroupMenuDialog" max-width="500">
    <v-card>
      <v-card-title class="headline">소그룹 메뉴 추가</v-card-title>
      <v-card-text>
        <v-form ref="form">
          <v-text-field
            v-model="newSubGroupMenu.roleId"
            label="Role ID"
            required
            readonly
          ></v-text-field>
          <v-text-field
            v-model="newSubGroupMenu.parentUid"
            label="Parent UID"
            required
            readonly
          ></v-text-field>
          <v-text-field
            v-model="newSubGroupMenu.menuTitle"
            label="Menu Title"
            required
          ></v-text-field>
          <v-text-field
            v-model="newSubGroupMenu.menuOrder"
            label="Menu Order"
            type="number"
          ></v-text-field>
          <v-text-field
            v-model="newSubGroupMenu.level"
            label="Level"
            readonly
            type="number"
          ></v-text-field>
          <v-text-field
            v-model="newSubGroupMenu.icon"
            label="Icon"
            required
          ></v-text-field>
        </v-form>
      </v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="primary" text @click="saveSubGroupMenu">Save</v-btn>
        <v-btn color="red darken-1" text @click="addSubGroupMenuDialog = false"
          >Cancel</v-btn
        >
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="addMenuDialog" max-width="800">
    <v-card>
      <v-card-text>
        <ProgramPopup @data-selected="selectData" :menu-list="menuList" />
      </v-card-text>
    </v-card>
  </v-dialog>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
import ProgramPopup from '@/components/SYSTEM/programPopup.vue'

import { VueDraggable, useDraggable } from 'vue-draggable-plus'

const appStore = useAppStore()

const list = ref([])

const valueObject = ref({
  id: '',
  roleName: '',
  description: '',
})

const selectData = (selectedData) => {
  console.log('선택된 데이터:', selectedData)

  newMenuItem.value.menuId = selectedData.prgCd
  newMenuItem.value.roleId = selectedSubGroupItem.value.roleId
  newMenuItem.value.parentUid = selectedSubGroupItem.value.uid
  newMenuItem.value.menuLevel = 'item'
  newMenuItem.value.level = 3
  newMenuItem.value.menuTitle = selectedData.prgNm
  newMenuItem.value.menuOrder = menuList.value.length + 1 || 1
  console.log('newMenuItem', newMenuItem.value)
  saveMenuItem()

  // 선택된 데이터를 처리하는 추가 로직을 여기에 작성하세요.
  // 예를 들어, 특정 상태를 업데이트하거나 API 호출을 할 수 있습니다.
}

const dialog = ref(false)
const loading = ref(false)
const loading2 = ref(false)
const loading3 = ref(false)
const loading4 = ref(false)
const confirmDelete = ref(false)
let itemToDelete = null

const selectedItem = ref(null)
const selectedMainMenuItem = ref(null)
const selectedSubGroupItem = ref(null)
const selectedMenuList = ref([])

const mainMenuList = ref([])
const subGroupMenuList = ref([])
const breadcrumbs = ref([])
const menuList = ref([])
const addMainMenuDialog = ref(false)
const addSubGroupMenuDialog = ref(false)
const addMenuDialog = ref(false)
const el = ref()
const mainEl = ref()
const subEl = ref()
const itemEl = ref()

const newMainMenu = ref({
  roleId: '',
  menuLevel: 'main',
  menuOrder: null,
  level: 1,
  menuTitle: '',
})
const newSubGroupMenu = ref({
  roleId: '',
  parentUid: '',
  menuLevel: 'sub',
  menuOrder: null,
  level: 2,
  menuTitle: '',
  icon: '',
})
const newMenuItem = ref({
  roleId: '',
  parentUid: '',
  menuLevel: 'item',
  menuOrder: null,
  level: 3,
  menuTitle: '',
  icon: '',
})

// 조회성 함수들

// 권한 목록을 서버에서 가져오는 함수
const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.post('/role/list', {})
    if (response.status === 'OK') {
      list.value = Array.isArray(response.data) ? response.data : []
      console.log(list.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}
fetchList()

// 대그룹 목록을 서버에서 가져오는 함수
const fetchMainMenuList = async () => {
  try {
    loading2.value = true
    const response = await api.post('/role/menu/list', {
      roleId: selectedItem.value.id,
      menuLevel: 'main',
    })
    if (response.status === 'OK') {
      mainMenuList.value = Array.isArray(response.data) ? response.data : []
      console.log(mainMenuList.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to fetch main menu list')
  } finally {
    loading2.value = false
  }
}
//fetchMainMenuList()

// 소그룹 메뉴 목록을 서버에서 가져오는 함수
const fetchSubGroupMenuList = async () => {
  try {
    loading3.value = true
    const response = await api.post('/role/menu/list', {
      roleId: selectedItem.value.id,
      parentUid: selectedMainMenuItem.value.uid,
      menuLevel: 'sub',
    })
    if (response.status === 'OK') {
      subGroupMenuList.value = Array.isArray(response.data) ? response.data : []
      console.log(subGroupMenuList.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to fetch subgroup menu list')
  } finally {
    loading3.value = false
  }
}

// 소그룹 메뉴 목록을 서버에서 가져오는 함수
const fetchMenuItemList = async () => {
  try {
    loading4.value = true
    const response = await api.post('/role/menu/list', {
      roleId: selectedItem.value.id,
      parentUid: selectedSubGroupItem.value.uid,
      menuLevel: 'item',
    })
    if (response.status === 'OK') {
      menuList.value = Array.isArray(response.data) ? response.data : []
      console.log(menuList.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to fetch subgroup menu list')
  } finally {
    loading4.value = false
  }
}

// 선택된 권한의 데이터를 설정하는 함수
const setFormData = (item) => {
  selectedItem.value = item
  console.log('Selected Item:', selectedItem.value)
  breadcrumbs.value = [item.roleName]
  newMainMenu.value.roleId = item.id

  // 대그룹과 소그룹 메뉴 목록 초기화
  mainMenuList.value = []
  subGroupMenuList.value = []
  menuList.value = []

  fetchMainMenuList() // 대그룹 목록을 가져옵니다.
  // 추가적인 로직이 필요하다면 여기에 작성하세요.
}

// 대그룹 데이터를 설정하는 함수
const setMainMenuData = (item) => {
  selectedMainMenuItem.value = item
  console.log('Selected Main Menu:', item)
  breadcrumbs.value = [breadcrumbs.value[0], item.menuTitle]
  newSubGroupMenu.value.parentUid = item.uid
  newSubGroupMenu.value.roleId = selectedItem.value.id

  subGroupMenuList.value = []
  menuList.value = []

  fetchSubGroupMenuList()
}

// 소그룹 메뉴 데이터를 설정하는 함수
const setSubGroupMenuData = (item) => {
  selectedSubGroupItem.value = item
  console.log('Selected SubGroup Menu:', item)
  breadcrumbs.value = [
    breadcrumbs.value[0],
    breadcrumbs.value[1],
    item.menuTitle,
  ]

  menuList.value = []
  fetchMenuItemList()
}

// 저장성 함수들

// 대그룹을 서버에 저장하는 함수
const saveMainMenu = async () => {
  try {
    const response = await api.post('/role/menu/save', newMainMenu.value)
    if (response.status === 'OK') {
      useToast.success('대그룹이 성공적으로 추가되었습니다.')

      mainMenuList.value = Array.isArray(response.data) ? response.data : []
      console.log(mainMenuList.value)

      addMainMenuDialog.value = false
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to save main menu')
  }
}

// 소그룹 메뉴를 서버에 저장하는 함수
const saveSubGroupMenu = async () => {
  try {
    const response = await api.post('/role/menu/save', newSubGroupMenu.value)
    if (response.status === 'OK') {
      useToast.success('소그룹 메뉴가 성공적으로 추가되었습니다.')

      subGroupMenuList.value = Array.isArray(response.data) ? response.data : []
      console.log(subGroupMenuList.value)

      addSubGroupMenuDialog.value = false
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to save subgroup menu')
  }
}

// 메뉴 아이템 서버에 저장하는 함수
const saveMenuItem = async () => {
  try {
    const response = await api.post('/role/menu/save', newMenuItem.value)
    if (response.status === 'OK') {
      useToast.success('성공적으로 추가되었습니다.')

      menuList.value = Array.isArray(response.data) ? response.data : []
      console.log(menuList.value)

      addMenuDialog.value = false
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to save subgroup menu')
  }
}

// 메뉴의 활성화 상태를 업데이트하는 함수
const updateIsActive = async (item) => {
  console.log(
    'updateIsActive ############## ',
    item.isActive === 1 ? 0 : 1,
    item.isActive === 1
  )
  try {
    appStore.progress = true
    const response = await api.post('/role/menu/sub/act/save', {
      uid: item.uid,
      isActive: item.isActive === 1 ? 0 : 1,
    })
    if (response.status === 'OK') {
      useToast.success('성공적으로 업데이트되었습니다.')
      fetchMainMenuList()
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to update menu active status')
  }
  appStore.progress = false
}

// 메뉴의 순서를 변경하는 함수
const updateMenuOrder = async (item) => {
  console.log(
    'updateIsActive ############## ',
    item.isActive === 1 ? 0 : 1,
    item.isActive === 1
  )
  try {
    appStore.progress = true
    const response = await api.post('/role/menu/sub/act/save', {
      uid: item.uid,
      isActive: item.isActive === 1 ? 0 : 1,
    })
    if (response.status === 'OK') {
      useToast.success('성공적으로 업데이트되었습니다.')
      fetchMainMenuList()
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to update menu active status')
  }
  appStore.progress = false
}

// 대그룹 추가 다이얼로그를 여는 함수
const addMainMenu = () => {
  console.log('addMainMenu')
  addMainMenuDialog.value = true
  newMainMenu.value.menuOrder = mainMenuList.value.length + 1 || 1
}

// 소그룹 메뉴 추가 다이얼로그를 여는 함수
const addSubGroupMenu = () => {
  console.log('addSubGroupMenu')
  addSubGroupMenuDialog.value = true
}

// 메뉴 추가 다이얼로그를 여는 함수
const addMenu = () => {
  console.log('addMenu')
  addMenuDialog.value = true
}

const draggable = useDraggable(el, list, {
  animation: 150,
  onStart() {
    console.log('start')
  },
  onUpdate() {
    console.log('update', list.value)
    for (var index in list.value) {
      console.log(list.value[index])
    }
  },
})

const mainMenuDraggable = useDraggable(mainEl, mainMenuList, {
  animation: 150,
  onStart() {
    console.log('start')
  },
  onUpdate() {
    console.log('update', mainMenuList.value)
    for (var index in mainMenuList.value) {
      console.log(mainMenuList.value[index])
    }
  },
})

const subGroupMenuDraggable = useDraggable(subEl, subGroupMenuList, {
  animation: 150,
  onStart() {
    console.log('start')
  },
  onUpdate() {
    console.log('update', subGroupMenuList.value)
    for (var index in subGroupMenuList.value) {
      console.log(subGroupMenuList.value[index])
    }
  },
})

const itemMenuDraggable = useDraggable(itemEl, menuList, {
  animation: 150,
  onStart() {
    console.log('start')
  },
  onUpdate() {
    console.log('update', menuList.value)
    for (var index in menuList.value) {
      console.log(menuList.value[index])
    }
  },
})
</script>
