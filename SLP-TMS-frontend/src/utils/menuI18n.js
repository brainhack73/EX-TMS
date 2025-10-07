import { useI18n } from 'vue-i18n'

// 메뉴명 매핑 객체
const menuNameMapping = {
  // AS 관련 메뉴
  AS001: {
    ko: 'AS관리',
    en: 'AS Management',
  },
  AS00101: {
    ko: 'AS신청',
    en: 'AS Application',
  },
  AS0010101: {
    ko: 'AS 신청내역 조회',
    en: 'AS Application History',
  },
  AS0010102: {
    ko: 'AS 정책 관리',
    en: 'AS Policy Management',
  },
  AS0010103: {
    ko: 'AS 접수/처리',
    en: 'AS Receipt/Processing',
  },

  // 프로젝트 관련 메뉴
  PRJ001: {
    ko: '프로젝트 관리',
    en: 'Project Management',
  },
  PRJ00101: {
    ko: '프로젝트 관리',
    en: 'Project Management',
  },

  // 용접 관련 메뉴
  WELD001: {
    ko: '용접 관리',
    en: 'Welding Management',
  },
  WELD00101: {
    ko: '용접공 관리',
    en: 'Welder Management',
  },
  WELD00102: {
    ko: '용접 검사',
    en: 'Welding Inspection',
  },
  WELD00103: {
    ko: '용접 결과 관리',
    en: 'Welding Results Management',
  },

  // 시스템 관련 메뉴
  SYS001: {
    ko: '시스템 관리',
    en: 'System Management',
  },
  SYS00101: {
    ko: '게시판 관리',
    en: 'Board Management',
  },
  SYS00102: {
    ko: '사용자 관리',
    en: 'User Management',
  },
  SYS00103: {
    ko: '권한 관리',
    en: 'Role Management',
  },
  SYS00104: {
    ko: '권한별 메뉴 관리',
    en: 'Role Menu Management',
  },
  SYS00105: {
    ko: '공통코드 관리',
    en: 'Common Code Management',
  },
  SYS00106: {
    ko: '회사 관리',
    en: 'Company Management',
  },
  SYS00107: {
    ko: '프로그램 관리',
    en: 'Program Management',
  },
  SYS00108: {
    ko: '시스템 설정 관리',
    en: 'System Configuration Management',
  },

  // 정보 관련 메뉴
  INFO001: {
    ko: '정보 관리',
    en: 'Information Management',
  },
  INFO00101: {
    ko: '고객사 관리',
    en: 'Customer Management',
  },
  INFO00102: {
    ko: '모델 관리',
    en: 'Model Management',
  },
  INFO00103: {
    ko: '매출 관리',
    en: 'Sales Management',
  },

  // 게시판 메뉴
  BOARD: {
    ko: '게시판',
    en: 'Board',
  },
  BRD001: {
    ko: '게시판',
    en: 'Board',
  },
  BRD002: {
    ko: '게시판',
    en: 'Board',
  },
  80000: {
    ko: '게시판',
    en: 'Board',
  },
  80001: {
    ko: '게시판',
    en: 'Board',
  },
}

/**
 * 메뉴명을 현재 언어에 맞게 변환하는 함수
 * @param {string} menuCode - 메뉴 코드
 * @param {string} defaultTitle - 기본 메뉴명 (데이터베이스에서 가져온 값)
 * @param {string} locale - 언어 코드 (ko, en)
 * @returns {string} - 변환된 메뉴명
 */
export function getLocalizedMenuName(menuCode, defaultTitle, locale = 'ko') {
  const mapping = menuNameMapping[menuCode]

  if (mapping && mapping[locale]) {
    return mapping[locale]
  }

  // 매핑이 없는 경우 기본값 반환
  return defaultTitle
}

/**
 * 메뉴 배열의 모든 메뉴명을 현재 언어에 맞게 변환하는 함수
 * @param {Array} menus - 메뉴 배열
 * @param {string} locale - 언어 코드 (ko, en)
 * @returns {Array} - 변환된 메뉴 배열
 */
export function localizeMenuNames(menus, locale = 'ko') {
  return menus.map((menu) => ({
    ...menu,
    title: getLocalizedMenuName(menu.code || menu.menuCode, menu.title, locale),
  }))
}

/**
 * Vue 컴포넌트에서 사용할 수 있는 컴포지션 함수
 */
export function useMenuI18n() {
  const { locale } = useI18n()

  const getMenuName = (menuCode, defaultTitle) => {
    return getLocalizedMenuName(menuCode, defaultTitle, locale.value)
  }

  const localizeMenus = (menus) => {
    return localizeMenuNames(menus, locale.value)
  }

  return {
    getMenuName,
    localizeMenus,
  }
}
