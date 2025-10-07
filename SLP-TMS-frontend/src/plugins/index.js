/**
 * plugins/index.js
 *
 * Automatically included in `./src/main.js`
 */

// Plugins
import vuetify from './vuetify'
import pinia from '@/stores'
import router from '@/router'
import Toast from 'vue-toastification'
import axiosPlugin from '@/plugins/axios'
import i18n from '@/plugins/i18n'
import RealGrid from 'realgrid'
import { RealGridVue } from 'realgrid-vue' // 이 줄도 반드시 필요

import 'vue-toastification/dist/index.css' // 스타일 추가
//import 'realgrid/dist/realgrid-style.css' // ✅ 여기서 RealGrid 스타일 등록

RealGrid.setLicenseKey(
  'upVcPE+wPOmtLjqyBIh9RkM/nBOseBrflwxYpzGZyYm9cY8amGDkiMnVeQKUHJDjW2y71jtk+wvkKXzUfGSuNXkQKj0009p2Es8RYISmGsYvWr/YRDWJnjT7SeztsjX7U5z5RcGFisfklqzKryX+o6dzySJYZoggnwRukoaJjco='
)

// 기본 옵션 설정
const toastOptions = {
  position: 'bottom-right',
  timeout: 2000,
  closeOnClick: true,
  pauseOnHover: false,
  draggable: false,
  hideProgressBar: true,
}

export function registerPlugins(app) {
  app
    .use(vuetify)
    .use(router)
    .use(pinia)
    .use(Toast, toastOptions)
    .use(axiosPlugin)
    .use(i18n)
    .component('RealGridVue', RealGridVue)
}
