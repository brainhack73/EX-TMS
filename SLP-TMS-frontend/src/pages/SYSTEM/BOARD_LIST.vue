<template>
  <v-card class="fill-height">
    <v-card-title>
      <PageTitle :title="boardName" />
    </v-card-title>

    <v-row class="ma-3">
      <v-col cols="3" class="pa-0">
        <v-text-field
          v-model="boardSearch"
          :label="$t('board.searchPosts')"
          prepend-inner-icon="mdi-magnify"
          variant="outlined"
          hide-details
          single-line
        ></v-text-field>
      </v-col>
      <v-col cols="9" class="d-flex justify-end pa-0">
        <v-btn color="primary" prepend-icon="mdi-plus" @click="openModal">
          {{ $t('board.addNewPost') }}
        </v-btn>
      </v-col>
    </v-row>

    <v-card-text>
      <v-data-table
        :headers="boardHeaders"
        :items="boards"
        :search="boardSearch"
        hover
        :loading="loading"
        height="calc(72vh - 140px)"
        v-model:page="page"
        v-model:items-per-page="itemsPerPage"
        :items-per-page-options="itemsPerPageOptions"
        :page-text="$t('boardList.pageText')"
        :items-per-page-text="$t('common.itemsPerPageText')"
      >
        <template v-slot:headers="{ columns }">
          <tr>
            <template v-if="boardType === 'BOARD'">
              <template v-for="column in columns" :key="column.key">
                <template v-if="boardNoticeYn === 'Y'">
                  <th class="text-center" :width="column.width">
                    {{ column.title }}
                  </th>
                </template>
                <template v-else>
                  <th
                    v-if="column.key !== 'noticeYn'"
                    class="text-center"
                    :width="column.width"
                  >
                    {{ column.title }}
                  </th>
                </template>
              </template>
            </template>
            <template v-else-if="boardType === 'FAQ'">
              <th class="text-center" width="80">{{ $t('boardList.id') }}</th>
              <th class="text-center">{{ $t('board.question') }}</th>
              <th class="text-center" width="120">
                {{ $t('board.answerStatus') }}
              </th>
              <th class="text-center" width="200">{{ $t('board.author') }}</th>
              <th class="text-center" width="200">
                {{ $t('board.createdDate') }}
              </th>
              <th class="text-center" width="100">{{ $t('common.delete') }}</th>
            </template>
          </tr>
        </template>

        <template v-slot:item="{ item }">
          <tr v-if="boardType === 'BOARD'" @click="openEdit(item)">
            <td class="text-center">{{ item.id }}</td>
            <td v-if="boardNoticeYn === 'Y'" class="text-center">
              <v-icon v-if="item.noticeYn === 'Y'">mdi-bell</v-icon>
            </td>
            <td class="text-center">
              <v-icon
                v-if="item.attachYn === 'Y'"
                style="transform: rotate(55deg)"
                >mdi-paperclip</v-icon
              >
            </td>
            <td class="text-center">{{ item.title }}</td>
            <td class="text-center">{{ item.frstUsrId }}</td>
            <td class="text-center">{{ item.viewCnt }}</td>
            <td class="text-center">{{ item.likeCnt }}</td>
            <td class="text-center">{{ formatDate(item.frstRgstDttm) }}</td>
            <td class="text-center">
              <v-btn
                v-if="item.frstUsrId === appStore.user.userId"
                color="error"
                size="small"
                variant="text"
                icon="mdi-delete"
                @click.stop="confirmDelete(item)"
              ></v-btn>
            </td>
          </tr>
          <tr v-else-if="boardType === 'FAQ'" @click="openEdit(item)">
            <td class="text-center">{{ item.id }}</td>
            <td class="text-center">{{ item.title }}</td>
            <td class="text-center">
              <v-chip
                :color="item.cmtCnt && item.cmtCnt > 0 ? 'success' : 'warning'"
                size="small"
              >
                {{
                  item.cmtCnt && item.cmtCnt > 0
                    ? $t('board.answerCompleted', { count: item.cmtCnt })
                    : $t('board.answerPending')
                }}
              </v-chip>
            </td>
            <td class="text-center">{{ item.frstUsrId }}</td>
            <td class="text-center">{{ formatDate(item.frstRgstDttm) }}</td>
            <td class="text-center">
              <v-btn
                v-if="item.frstUsrId === appStore.user.userId"
                color="error"
                size="small"
                variant="text"
                icon="mdi-delete"
                @click.stop="confirmDelete(item)"
              ></v-btn>
            </td>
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
            <div class="text-grey">{{ $t('common.noData') }}</div>
          </div>
        </template>
      </v-data-table>
    </v-card-text>
  </v-card>

  <BoardDtAdd
    :value="isModalVisible"
    :boardId="Number(boardId)"
    :boardType="boardType"
    :boardNoticeYn="boardNoticeYn"
    :boardCommentYn="boardCommentYn"
    :boardAttachYn="boardAttachYn"
    @close="closeModal"
  />
  <BoardDtEdit
    :value="isEdit"
    :boardId="Number(boardId)"
    :boardType="boardType"
    :boardItemId="boardItemId"
    :boardItemfrstUsrId="boardItemfrstUsrId"
    :boardNoticeYn="boardNoticeYn"
    :boardCommentYn="boardCommentYn"
    :boardAttachYn="boardAttachYn"
    :likeYn="likeYn"
    @close="closeEdit"
  />

  <!-- 삭제 확인 다이얼로그 -->
  <v-dialog v-model="deleteDialog" max-width="400">
    <v-card>
      <v-card-title class="text-h5">{{ $t('board.deleteBoard') }}</v-card-title>
      <v-card-text>{{ $t('messages.confirmDelete') }}</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn
          color="grey-darken-1"
          variant="text"
          @click="deleteDialog = false"
        >
          {{ $t('common.cancel') }}
        </v-btn>
        <v-btn
          color="error"
          variant="text"
          @click="deleteBoard"
          :loading="loading"
        >
          {{ $t('common.delete') }}
        </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, onMounted, watch, computed } from 'vue'
import { useI18n } from 'vue-i18n'
import { formatDate } from '@/utils'
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
import BoardDtAdd from './BOARD_DT_ADD.vue'
import BoardDtEdit from './BOARD_DT_EDIT.vue'
import PageTitle from '@/components/common/PageTitle.vue'

const { t } = useI18n()
const appStore = useAppStore()

const route = useRoute()
const currentBoardId = ref(route.query.boardId)

// boardId가 변경될 때 페이지 리로드
watch(
  () => route.query.boardId,
  (newBoardId) => {
    if (newBoardId !== currentBoardId.value) {
      currentBoardId.value = newBoardId
      // 페이지 리로드
      window.location.reload()
    }
  }
)

const boardType = ref('')
const boardName = ref('')
const boardId = ref(null)
const boardNoticeYn = ref('N')
const boardCommentYn = ref('N')
const boardAttachYn = ref('N')

appStore.board.forEach((board, index) => {
  if (board.id == currentBoardId.value) {
    boardName.value = board.boardName
    boardType.value = board.boardType
    boardId.value = board.id
    boardNoticeYn.value = board.noticeYn
    boardCommentYn.value = board.commentYn
    boardAttachYn.value = board.attachYn
  }
})

const toast = useToast
const loading = ref(false)
const boards = ref([])
const boardSearch = ref('')
const isEdit = ref(false)
const likeYn = ref('N')
const deleteDialog = ref(false)
const selectedBoard = ref(null)
const boardItemId = ref(null)
const boardItemfrstUsrId = ref(null)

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

const boardHeaders = computed(() => [
  { title: t('boardList.id'), key: 'uid', align: 'center', width: '80px' },
  {
    title: t('board.notice'),
    key: 'noticeYn',
    align: 'center',
    width: '120px',
  },
  {
    title: t('board.attachment'),
    key: 'attachYn',
    align: 'center',
    width: '120px',
  },
  { title: t('board.title'), key: 'title', align: 'center' },
  {
    title: t('board.author'),
    key: 'frstUsrId',
    align: 'center',
    width: '200px',
  },
  {
    title: t('board.viewCount'),
    key: 'viewCnt',
    align: 'center',
    width: '200px',
  },
  {
    title: t('board.likeCount'),
    key: 'likeCnt',
    align: 'center',
    width: '200px',
  },
  {
    title: t('board.createdDate'),
    key: 'frstRgstDttm',
    align: 'center',
    width: '200px',
  },
  {
    title: t('common.delete'),
    key: 'actions',
    align: 'center',
    width: '100px',
  },
])

const fetchList = async () => {
  try {
    loading.value = true

    let params = {
      boardId: boardId.value,
      boardType: boardType.value,
    }
    // console.log('params', params)
    const response = await api.post('/board/dt/list', params)

    if (response.status === 'OK') {
      boards.value = Array.isArray(response.data) ? response.data : []
      console.log('boards.value', boards.value)
    } else {
      toast.error(t('board.fetchListFailed'))
    }
  } catch (err) {
    console.error('게시판 목록 조회 실패', err)
    toast.error(t('board.fetchListFailed'))
  } finally {
    loading.value = false
  }
}

const confirmDelete = (item) => {
  console.log(item)
  selectedBoard.value = item
  deleteDialog.value = true
}

const deleteBoard = async () => {
  try {
    loading.value = true
    const response = await api.post('/board/dt/item/del', {
      id: selectedBoard.value.id,
    })

    if (response.status === 'OK') {
      toast.success(t('common.deleted'))
      deleteDialog.value = false
      await fetchList()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('게시판 삭제 실패', err)
    toast.error(t('board.deleteFailed'))
  } finally {
    loading.value = false
  }
}

// 초기 데이터 로드
onMounted(() => {
  fetchList()
})

const isModalVisible = ref(false)
const openModal = () => {
  isModalVisible.value = true
}

const closeModal = (item) => {
  isModalVisible.value = false
  fetchList()
}

const openEdit = (item) => {
  console.log(item)
  isEdit.value = true
  boardItemId.value = item.id
  boardItemfrstUsrId.value = appStore.user.userId
  likeYn.value = item.likeYn
  console.log('dt likeYn', likeYn.value)
}

const closeEdit = () => {
  isEdit.value = false
  fetchList()
}
</script>

<style scoped>
.v-col {
  padding: 6px 12px;
}
</style>
