import { createI18n } from 'vue-i18n'
import ko from '../locales/ko.json'
import en from '../locales/en.json'

const messages = {
  ko,
  en,
}

// 브라우저 언어 감지 함수
function getDefaultLocale() {
  const savedLocale = localStorage.getItem('locale')
  if (savedLocale && messages[savedLocale]) {
    return savedLocale
  }

  const browserLocale = navigator.language.split('-')[0]
  return messages[browserLocale] ? browserLocale : 'ko'
}

// i18n 인스턴스 생성
const i18n = createI18n({
  legacy: false, // Vue 3 Composition API 사용
  locale: getDefaultLocale(),
  fallbackLocale: 'ko',
  messages,
  globalInjection: true, // 전역으로 $t 함수 주입
  silentTranslationWarn: process.env.NODE_ENV === 'production',
  silentFallbackWarn: process.env.NODE_ENV === 'production',
})

// 언어 변경 함수 (페이지 새로고침 없이)
export function setLocale(locale) {
  if (messages[locale] && i18n.global.locale.value !== locale) {
    localStorage.setItem('locale', locale)
    i18n.global.locale.value = locale
  }
}

// 현재 언어 가져오기
export function getCurrentLocale() {
  return localStorage.getItem('locale') || getDefaultLocale()
}

// 지원하는 언어 목록
export const supportedLocales = [
  { code: 'ko', name: '한국어', flag: '🇰🇷' },
  { code: 'en', name: 'English', flag: '🇺🇸' },
]

export default i18n
