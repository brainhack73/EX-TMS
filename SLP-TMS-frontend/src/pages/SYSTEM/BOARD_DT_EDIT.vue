<template>
  <v-dialog
    v-model="isVisible"
    max-width="1400"
    @update:modelValue="handleDialogClose"
  >
    <v-card
      class="rounded-lg"
      style="height: 1080px; display: flex; flex-direction: column"
    >
      <v-card-title
        class="d-flex justify-space-between align-center pa-2 bg-primary"
        style="min-height: 48px"
      >
        <span class="text-subtitle-1 font-weight-bold text-white">{{
          t('board.detail')
        }}</span>
        <v-btn
          icon="mdi-close"
          variant="text"
          color="white"
          size="small"
          @click="close"
        ></v-btn>
      </v-card-title>

      <v-card-text class="pa-4" style="overflow-y: auto">
        <component
          :is="getBoardComponent"
          :boardItem="boardItem"
          :title="title"
          :content="content"
          :noticeYn="noticeYn"
          :boardNoticeYn="boardNoticeYn"
          :boardAttachYn="boardAttachYn"
          :isEditMode="isEditMode"
          :newAttachedFile="uploadFiles"
          :attachedFiles="attachedFiles"
          :comment="comment"
          :comments="comments"
          :loading="loading"
          :currentUserId="currentUserId"
          :likeYn="likeYn"
          :isAdmin="isAdmin"
          @update:comment="updateComment"
          @update:content="(val) => (content = val)"
          @update:title="(val) => (title = val)"
          @update:noticeYn="updateNoticeYn"
          @like="handleLike"
          @saveComment="handleSaveComment"
          @deleteComment="handleDeleteComment"
        />
      </v-card-text>

      <v-card-actions class="pa-4 bg-grey-lighten-4">
        <v-spacer />
        <v-btn
          v-if="isEditMode"
          variant="flat"
          color="primary"
          @click="save()"
          class="px-6"
          :loading="appStore.progress"
          >{{ t('common.save') }}</v-btn
        >
        <v-btn
          variant="outlined"
          color="grey-darken-1"
          @click="close"
          class="px-6 ml-2"
          >{{ t('common.close') }}</v-btn
        >
      </v-card-actions>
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
import { ref, reactive, watch, computed, onMounted } from 'vue'
import { useAppStore } from '@/stores/app'
import { useToastStore } from '@/stores/useToastStore'
import { useConfirmDialog } from '@/composables/useConfirmDialog'
import BoardNormal from '@/components/board/BoardNormal.vue'
import BoardQna from '@/components/board/BoardQna.vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const useToast = useToastStore()
const api = inject('$api')

const appStore = useAppStore()
const props = defineProps({
  value: {
    type: Boolean,
    default: false,
  },
  boardId: {
    type: Number,
    default: null,
  },
  boardType: {
    type: String,
    default: '',
  },
  boardItemId: {
    type: Number,
    default: 0,
  },
  boardItemfrstUsrId: {
    type: String,
    default: '',
  },
  boardNoticeYn: {
    type: String,
    default: 'N',
  },
  boardCommentYn: {
    type: String,
    default: 'N',
  },
  boardAttachYn: {
    type: String,
    default: 'N',
  },
  likeYn: {
    type: String,
    default: 'N',
  },
})

const {
  showConfirm,
  confirmTitle,
  confirmMessage,
  confirmText,
  cancelText,
  handleConfirm,
  handleClose,
  confirmDialog,
  closeConfirm,
} = useConfirmDialog()

const likeYn = ref(props.likeYn)

const isVisible = ref(props.value)
const emit = defineEmits(['close', 'update:noticeYn'])
const title = ref('')
const content = ref('')
const noticeYn = ref('N')
const closeType = ref('')
const uploadFiles = ref(null)
const attachedFiles = ref([])

const loading = ref(false)
const boardItem = ref({})
const isEditMode = ref(false)

const currentUserId = computed(() => appStore.user.userId)
const isAdmin = computed(() => appStore.role?.includes('ADMIN') || false)

const initData = () => {
  title.value = ''
  content.value = ''
  noticeYn.value = 'N'
  uploadFiles.value = null
  attachedFiles.value = []
  boardItem.value = {}
  isEditMode.value = false
  comment.value = ''
  comments.value = []
  closeType.value = ''
}

const fetchList = async () => {
  try {
    loading.value = true

    let params = {
      id: props.boardItemId,
    }

    const response = await api.post('/board/dt/item', params)

    if (response.status === 'OK') {
      console.log(response.data)
      boardItem.value = response.data
      title.value = response.data.title
      content.value = response.data.cont
      noticeYn.value = response.data.noticeYn
      isEditMode.value = response.data.frstUsrId === appStore.user.userId

      if (props.boardCommentYn === 'Y' || props.boardType === 'FAQ') {
        fetchCommentList()
      }

      if (props.boardAttachYn === 'Y') {
        console.log(t('board.attachedFileData'), response.files)
        console.log(t('board.attachedFileDataType'), typeof response.files)
        console.log(t('board.attachedFileDataLength'), response.files?.length)
        attachedFiles.value = response.files || []
        boardItem.value.attachFileKey = response.data.attachFileKey
      }
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.error(t('board.error.fetchListFailed'), err)
    useToast.error(t('board.error.fetchListFailed'))
  } finally {
    loading.value = false
  }
}

const save = async () => {
  try {
    appStore.setProgress(true)

    const formData = new FormData()

    // 기본 데이터 추가
    formData.append('siteId', appStore.siteId)
    formData.append('id', boardItem.value.id)
    formData.append('upId', appStore.user.userId)
    formData.append('frstUsrId', appStore.user.userId)
    formData.append('boardId', String(boardItem.value.boardId))
    if (boardItem.value.attachFileKey) {
      formData.append('attachFileKey', boardItem.value.attachFileKey)
    }

    formData.append('boardType', boardItem.value.boardType)
    formData.append('title', title.value)
    formData.append('cont', content.value)
    formData.append('noticeYn', noticeYn.value)
    formData.append('delYn', 'N')

    const response = await api.post('/board/dt/item/save', formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    })

    if (response.status === 'OK') {
      useToast.success(t('board.success.saved'))
      closeType.value = 'SUCCESS'
    } else {
      useToast.error(response.message)
      closeType.value = 'FAIL'
    }
  } catch (err) {
    console.error(t('board.error.saveFailed'), err)
    useToast.error(t('board.error.saveFailed'))
  } finally {
    appStore.setProgress(false)
    emit('close', { closeType: closeType.value })
  }
}

const saveViewCnt = async () => {
  try {
    appStore.setProgress(true)
    let params = {
      id: props.boardItemId,
    }
    console.log(params)
    const response = await api.post('/board/dt/item/viewCnt', params)
    if (response.status === 'OK') {
    } else {
    }
  } catch (err) {
    console.log(err)
    console.log('Failed to create post')
  } finally {
    appStore.setProgress(false)
  }
}

const handleLike = async (isLiked) => {
  try {
    appStore.setProgress(true)
    const endpoint = isLiked ? '/board/dt/likeDel' : '/board/dt/item/like/add'
    const response = await api.post(endpoint, {
      userId: appStore.user.userId,
      boardId: boardItem.value.boardId,
      boardDtId: boardItem.value.id,
    })

    if (response.status === 'OK') {
      await fetchList()
      useToast.success(
        isLiked ? t('board.success.likeCanceled') : t('board.success.likeAdded')
      )
    } else {
      useToast.error(response.message || t('board.error.likeFailed'))
    }
  } catch (err) {
    console.error(t('board.error.likeFailed'), err)
    useToast.error(t('board.error.likeFailed'))
  } finally {
    appStore.setProgress(false)
  }
}

const fetchCommentList = async () => {
  try {
    if (boardItem.value.boardId && boardItem.value.id) {
      loading.value = true
      let params = {
        boardId: boardItem.value.boardId,
        boardDtId: boardItem.value.id,
      }
      console.log(t('board.commentListParams'), params)
      const response = await api.post('/board/dt/comment/list', params)

      if (response.status === 'OK') {
        comments.value = response.data === null ? [] : response.data
        console.log(t('board.commentList'), comments.value)
        if (comments.value.length > 0) {
          console.log(t('board.firstCommentData'), comments.value[0])
        }
      } else {
        useToast.error(
          response.message || t('board.error.fetchCommentListFailed')
        )
      }
    }
  } catch (err) {
    console.error(t('board.error.fetchCommentListFailed'), err)
    useToast.error(t('board.error.fetchCommentListFailed'))
  } finally {
    loading.value = false
  }
}

const comment = ref('')
const comments = ref([])

const formatDate = (date) => {
  return new Date(date).toLocaleString()
}

const updateComment = (value) => {
  comment.value = value
}

const handleSaveComment = async () => {
  if (!comment.value) {
    useToast.error(t('board.error.enterComment'))
    return
  }
  try {
    appStore.setProgress(true)
    let params = {
      userId: appStore.user.userId,
      boardId: boardItem.value.boardId,
      boardDtId: boardItem.value.id,
      comment: comment.value,
    }
    console.log(t('board.commentSaveParams'), params)
    const response = await api.post('/board/dt/item/comment/add', params)
    if (response.status === 'OK') {
      useToast.success(t('board.success.commentRegistered'))
      comment.value = ''
      await fetchCommentList()
    } else {
      useToast.error(
        response.message || t('board.error.commentRegistrationFailed')
      )
    }
  } catch (err) {
    console.error(t('board.error.commentRegistrationFailed'), err)
    useToast.error(t('board.error.commentRegistrationFailed'))
  } finally {
    appStore.setProgress(false)
  }
}

const handleDeleteComment = async (id) => {
  //Validate 함수영
  // 삭제 확인 모달 생성
  showConfirm.value = true
  confirmDialog(
    showConfirm.value,
    t('board.deleteCommentConfirm'),
    t('board.deleteCommentMessage'),
    t('common.delete'),
    t('common.cancel'),
    () => {
      commentDel(id)
      closeConfirm()
    },
    () => closeConfirm()
  )
}

const commentDel = async (id) => {
  try {
    appStore.setProgress(true)
    let params = {
      id: id,
    }
    // console.log(params)
    const response = await api.post('/board/dt/item/comment/del', params)
    if (response.status === 'OK') {
      fetchCommentList()
      useToast.success(t('board.success.deleted'))
    } else {
    }
  } catch (err) {
    console.log(err)
    console.log('Failed to create post')
  } finally {
    appStore.setProgress(false)
  }
}

const close = () => {
  initData() // 데이터 초기화 함수 호출
  isVisible.value = false
  emit('close', { isVisible: false, closeType: closeType.value })
}

const handleDialogClose = (value) => {
  if (!value) {
    emit('close', { isVisible: false, closeType: closeType.value })
  }
}

const getBoardComponent = computed(() => {
  console.log('Current boardType:', props.boardType)
  switch (props.boardType) {
    case 'FAQ':
      return BoardQna
    case 'BOARD':
    default:
      return BoardNormal
  }
})

watch(
  () => props.boardItemId,
  (newValue) => {
    if (newValue && isVisible.value) {
      initData()
      saveViewCnt()
    }
  }
)

watch(
  () => props.value,
  (newValue) => {
    isVisible.value = newValue
    if (newValue) {
      initData()
      likeYn.value = props.likeYn
      if (props.boardItemId) {
        saveViewCnt()
        fetchList()
      } else {
        fetchList()
      }
    }
  },
  { immediate: true }
)

// boardItem이 변경될 때 title과 content 업데이트
watch(
  () => boardItem.value,
  (newValue) => {
    if (newValue) {
      title.value = newValue.title
      content.value = newValue.cont
      noticeYn.value = newValue.noticeYn
    }
  },
  { deep: true }
)

const updateNoticeYn = (value) => {
  noticeYn.value = value
}
</script>
