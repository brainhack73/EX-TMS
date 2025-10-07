// Composables
import { createRouter, createWebHistory } from 'vue-router/auto'
import { setupLayouts } from 'virtual:generated-layouts'
import { routes } from 'vue-router/auto-routes'
import { useAppStore } from '../stores/app'

// TMS 라우트는 시스템 메뉴 관리에서 동적으로 관리됩니다.
// 하드코딩된 라우트는 제거되었습니다.

// 라우터 대문자 소문자로 변경
const lowercaseRoutes = (routes) => {
  return routes.map((route) => {
    if (route.path) {
      route.path = route.path.toLowerCase()
    }
    if (route.children) {
      route.children = lowercaseRoutes(route.children)
    }
    return route
  })
}

// TMS 관련 라우트 추가
const tmsRoutes = [
  {
    path: '/tms/carrier-management',
    name: 'CarrierManagement',
    component: () => import('../pages/TMS/CarrierManagement.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/tms/client-management',
    name: 'ClientManagement',
    component: () => import('../pages/TMS/ClientManagement.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/tms/vehicle-management',
    name: 'VehicleManagement',
    component: () => import('../pages/TMS/VehicleManagement.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/tms/order-management',
    name: 'OrderManagement',
    component: () => import('../pages/TMS/OrderManagement.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/tms/dispatch-management',
    name: 'DispatchManagement',
    component: () => import('../pages/TMS/DispatchManagement.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/tms/emergency-management',
    name: 'EmergencyManagement',
    component: () => import('../pages/TMS/EmergencyManagement.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/tms/transportation-statistics',
    name: 'TransportationStatistics',
    component: () => import('../pages/TMS/TransportationStatistics.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/tms/order-dispatch-detail/:orderId',
    name: 'OrderDispatchDetail',
    component: () => import('../pages/TMS/OrderDispatchDetail.vue'),
    meta: { requiresAuth: true }
  }
]

// 경로를 소문자로 변환하여 설정
const modifiedRoutes = setupLayouts(lowercaseRoutes([...routes, ...tmsRoutes]))

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: modifiedRoutes,
})

// ✅ 🚀 로그인 여부 확인하는 함수
const isAuthenticated = async () => {
  const appStore = useAppStore()
  console.log('isAuthenticated', appStore.isLoggedIn)
  return appStore.isLoggedIn
}

router.beforeEach(async (to, from, next) => {
  console.log('to', to.path)
  if (!(await isAuthenticated()) && to.path !== '/') {
    console.log('로그인 필요! 리디렉션')
    const appStore = useAppStore()
    appStore.setIsLoggedIn(false)
    console.log('isLoggedIn ##########  ', appStore.isLoggedIn)
    next('/')
  } else {
    next() // ✅ 정상적인 라우팅 허용
  }
})

router.onError((err, to) => {
  if (err?.message?.includes?.('Failed to fetch dynamically imported module')) {
    if (!localStorage.getItem('vuetify:dynamic-reload')) {
      console.log('Reloading page to fix dynamic import error')
      localStorage.setItem('vuetify:dynamic-reload', 'true')
      location.assign(to.fullPath)
    } else {
      console.error('Dynamic import error, reloading page did not fix it', err)
    }
  } else {
    console.error(err)
  }
})

router.isReady().then(() => {
  localStorage.removeItem('vuetify:dynamic-reload')
})

export default router
