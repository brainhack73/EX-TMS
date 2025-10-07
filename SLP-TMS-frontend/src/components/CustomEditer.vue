<template>
  <div class="bg-white">
    <QuillEditor
      ref="quillEditor"
      :content="content"
      contentType="html"
      class="bg-white"
      :options="editorOptions"
      :style="{ height: editorHeight + 'px', width: editorWidth + 'px' }"
      :readOnly="readOnly"
      @update:content="updateContent"
    />
  </div>
</template>

<script>
import { QuillEditor } from '@vueup/vue-quill'
import '@vueup/vue-quill/dist/vue-quill.snow.css'
import '@vueup/vue-quill/dist/vue-quill.core.css'

export default {
  components: {
    QuillEditor,
  },
  props: {
    editorHeight: {
      type: String,
      default: '300',
    },
    editorWidth: {
      type: String,
      default: '1118',
    },
    modelValue: {
      // 부모에서 전달된 값
      type: String,
      default: '',
    },
    readOnly: {
      type: Boolean,
      default: false,
    },
  },
  data() {
    return {
      content: '', // 초기값을 빈 문자열로 설정
      editorOptions: {
        placeholder: this.readOnly ? '' : this.$t('customEditor.placeholder'),
        modules: {
          toolbar: this.readOnly
            ? false
            : [
                ['bold', 'italic', 'underline', 'strike'],
                ['blockquote', 'code-block'],
                [{ header: 1 }, { header: 2 }],
                [{ list: 'ordered' }, { list: 'bullet' }],
                [{ script: 'sub' }, { script: 'super' }],
                [{ indent: '-1' }, { indent: '+1' }],
                [{ direction: 'rtl' }],
                [{ size: ['small', false, 'large', 'huge'] }],
                [{ header: [1, 2, 3, 4, 5, 6, false] }],
                [{ font: [] }],
                [{ color: [] }, { background: [] }],
                [{ align: [] }],
                ['clean'],
                ['link', 'image'],
              ],
        },
      },
    }
  },
  watch: {
    modelValue(newValue) {
      this.content = newValue === null || newValue === '' ? '' : newValue // 부모에서 받은 값으로 content 갱신
      if (this.content === '') {
        this.$refs.quillEditor.setContents([]) // QuillEditor의 내용을 빈 배열로 설정
      }
    },
    content(newValue) {
      this.$emit('update:modelValue', newValue) // 부모에게 값 전달
    },
    // 언어 변경 시 placeholder 업데이트
    '$i18n.locale'() {
      this.updateEditorOptions()
    },
  },
  methods: {
    updateContent(content) {
      this.content = content === null ? '' : content // content가 null일 때 빈 문자열로 설정
      this.$emit('update:modelValue', this.content)

      // QuillEditor 초기화
      if (this.content === '') {
        this.$refs.quillEditor.setContents([]) // QuillEditor의 내용을 빈 배열로 설정
      }

      // 이미지 저장 로직 추가
      const imageRegex = /<img[^>]+src="([^">]+)"/g
      let match
      while ((match = imageRegex.exec(content)) !== null) {
        const imageUrl = match[1]
        // 이미지 URL을 저장하는 로직을 여기에 추가
      }
    },
    updateEditorOptions() {
      this.editorOptions = {
        placeholder: this.readOnly ? '' : this.$t('customEditor.placeholder'),
        modules: {
          toolbar: this.readOnly
            ? false
            : [
                ['bold', 'italic', 'underline', 'strike'],
                ['blockquote', 'code-block'],
                [{ header: 1 }, { header: 2 }],
                [{ list: 'ordered' }, { list: 'bullet' }],
                [{ script: 'sub' }, { script: 'super' }],
                [{ indent: '-1' }, { indent: '+1' }],
                [{ direction: 'rtl' }],
                [{ size: ['small', false, 'large', 'huge'] }],
                [{ header: [1, 2, 3, 4, 5, 6, false] }],
                [{ font: [] }],
                [{ color: [] }, { background: [] }],
                [{ align: [] }],
                ['clean'],
                ['link', 'image'],
              ],
        },
      }
    },
  },
  mounted() {
    this.content = this.modelValue === null ? '' : this.modelValue // 초기값 설정
  },
}
</script>
