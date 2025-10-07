/**
 * plugins/vuetify.js
 *
 * Framework documentation: https://vuetifyjs.com`
 */

// Styles
import '@mdi/font/css/materialdesignicons.css'
import 'vuetify/styles'

// Composables
import { createVuetify } from 'vuetify'
import { ko } from 'vuetify/locale'

// 한국어 로케일 커스터마이징
const koLocale = {
  ...ko,
  dataTable: {
    itemsPerPageText: '페이지당 항목수',
    itemsPerPageAllText: '모든 항목',
    pageText: '페이지',
    ofText: '/',
    showingText: '표시 중',
    toText: '~',
    ofItemsText: '개 항목 중',
  },
}

const myCustomLightTheme = {
  dark: false,
  colors: {
    background: '#ededed',
    surface: '#ffffff',
    'surface-bright': '#f6f6f6',
    'surface-light': '#f6f6f6',
    'surface-variant': '#f6f6f6',
    'on-surface-variant': '#f6f6f6',
    'primary-darken-1': '#f6f6f6',
    'secondary-darken-1': '#f6f6f6',
    primary: '#3c5b82',
    secondary: '#424242',
    accent: '#FF4081',
    error: '#FF5252',
    info: '#2196F3',
    success: '#4CAF50',
    warning: '#FB8C00',
  },
  variables: {
    'border-color': '#000000',
    'border-opacity': 0.12,
    'high-emphasis-opacity': 0.87,
    'medium-emphasis-opacity': 0.6,
    'disabled-opacity': 0.38,
    'idle-opacity': 0.04,
    'hover-opacity': 0.04,
    'focus-opacity': 0.12,
    'selected-opacity': 0.08,
    'activated-opacity': 0.12,
    'pressed-opacity': 0.12,
    'dragged-opacity': 0.08,
    'theme-kbd': '#212529',
    'theme-on-kbd': '#FFFFFF',
    'theme-code': '#F5F5F5',
    'theme-on-code': '#000000',
  },
}

// https://vuetifyjs.com/en/introduction/why-vuetify/#feature-guides
export default createVuetify({
  locale: {
    locale: 'ko', // 기본 언어를 한글로 설정
    messages: { ko: koLocale }, // 한글 로케일 메시지 등록
  },
  theme: {
    defaultTheme: 'myCustomLightTheme',
    //defaultTheme: 'light',
    themes: {
      myCustomLightTheme,
    },
  },
})
