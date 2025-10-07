import { ref } from 'vue'

export const useConfirmDialog = () => {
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
    console.log('확인 다이얼로그 닫기')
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
    console.log('확인 다이얼로그 초기화')
  }

  return {
    showConfirm,
    confirmTitle,
    confirmMessage,
    confirmText,
    cancelText,
    handleConfirm,
    handleClose,
    confirmDialog,
    closeConfirm,
    initConfirm,
  }
}
