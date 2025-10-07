# Vuetify (Default)

## 💿 Install

Set up your project using your preferred package manager. Use the corresponding command to install the dependencies:

| Package Manager                             | Command               |
| ------------------------------------------- | --------------------- |
| [yarn](https://yarnpkg.com/getting-started) | `yarn create vuetify` |

```bash
yarn dev
```

(Repeat for npm, pnpm, and bun with respective commands.)

> Add NODE_OPTIONS='--no-warnings' to suppress the JSON import warnings that happen as part of the Vuetify import mapping. If you are on Node [v21.3.0](https://nodejs.org/en/blog/release/v21.3.0) or higher, you can change this to NODE_OPTIONS='--disable-warning=5401'. If you don't mind the warning, you can remove this from your package.json dev script.

### Building for Production

To build your project for production, use:

```bash
yarn build
```

# Gipne

Vue 3 + Vite + Vuetify 기반의 웹 애플리케이션

## 국제화 (i18n) 설정

이 프로젝트는 Vue I18n을 사용하여 한국어와 영어를 지원합니다.

### 설치된 라이브러리

- `vue-i18n@^9.0.0`: Vue 3용 국제화 라이브러리
- `@intlify/unplugin-vue-i18n@^1.0.0`: Vite 플러그인

### 완료된 국제화 작업

#### 1. 기본 설정

- ✅ Vue I18n 플러그인 설치 및 설정
- ✅ Vite 플러그인 설정
- ✅ 한국어/영어 번역 파일 생성
- ✅ 언어 변경 컴포넌트 구현
- ✅ AppBar에 언어 변경 기능 통합

#### 3. 번역 키 구조

```
src/locales/
├── ko.json (한국어)
└── en.json (영어)
```

주요 섹션:

- `common`: 공통 UI 요소 (버튼, 메시지 등)
- `auth`: 인증 관련 (로그인, 회원가입)
- `user`: 사용자 관리
- `board`: 게시판
- `system`: 시스템 관리
- `validation`: 유효성 검사 메시지
- `messages`: 시스템 메시지

### 사용법

#### 1. 템플릿에서 번역 사용

```vue
<template>
  <div>
    <h1>{{ $t('dashboard.welcome') }}</h1>
    <p>{{ $t('messages.loginSuccess') }}</p>
  </div>
</template>
```

#### 2. Script에서 번역 사용

```vue
<script setup>
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const message = t('common.save')
</script>
```

#### 3. 언어 변경

AppBar의 국기 아이콘을 클릭하여 언어를 변경할 수 있습니다.

#### 4. 번역 파일 추가

새로운 번역 키를 추가하려면 `src/locales/ko.json`과 `src/locales/en.json` 파일을 수정하세요.

### 지원 언어

- 🇰🇷 한국어 (ko) - 기본 언어
- 🇺🇸 English (en)

## 개발 서버 실행

```bash
npm run dev
```

## 빌드

```bash
npm run build
```
