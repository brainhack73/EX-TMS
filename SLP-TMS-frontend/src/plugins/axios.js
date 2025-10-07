// src/plugins/axios.js
import axios from 'axios'
import { config } from '@/stores/config'
import { useAppStore } from '@/stores/app'

export default {
  install: (app) => {
    const api = axios.create({
      baseURL: config.apiUrl,
      withCredentials: true, // ✅ 쿠키 포함 설정
    })

    let isRefreshing = false // ✅ 토큰 갱신 중인지 확인하는 플래그

    // 요청 인터셉터
    api.interceptors.request.use(
      (config) => {
        const token = localStorage.getItem('token')
        const siteId = localStorage.getItem('siteId')
        const appStore = useAppStore()

        if (token) {
          config.headers.Authorization = `Bearer ${token}`
        }
        if (siteId) {
          config.headers['site-id'] = siteId
        }

        // 파라미터에 하우스코드와 컴코드 추가
        if (appStore.houseCd && appStore.comCd) {
          // GET 요청의 경우 params에 추가
          if (config.method === 'get') {
            config.params = {
              ...config.params,
              houseCd: appStore.houseCd,
              comCd: appStore.comCd,
            }
          }
          // POST 요청의 경우 data에 추가
          else if (config.method === 'post') {
            if (config.data) {
              // FormData인 경우
              if (config.data instanceof FormData) {
                config.data.append('houseCd', appStore.houseCd)
                config.data.append('comCd', appStore.comCd)
              }
              // 데이터가 배열인 경우
              else if (Array.isArray(config.data)) {
                config.data = config.data.map((item) => ({
                  ...item,
                  houseCd: appStore.houseCd,
                  comCd: appStore.comCd,
                }))
              }
              // 데이터가 객체인 경우
              else {
                config.data = {
                  ...config.data,
                  houseCd: appStore.houseCd,
                  comCd: appStore.comCd,
                }
              }
            } else {
              config.data = {
                houseCd: appStore.houseCd,
                comCd: appStore.comCd,
              }
            }
          }
        }

        return config
      },
      (error) => {
        return Promise.reject(error)
      }
    )

    // 응답 인터셉터
    api.interceptors.response.use(
      (response) => {
        return response.data
      },
      async (error) => {
        const appStore = useAppStore()
        const originalRequest = error.config

        // ✅ 401 에러 발생 시 토큰 갱신 시도 (무한 루프 방지)
        if (
          error.response &&
          error.response.status === 401 &&
          !originalRequest._retry
        ) {
          if (isRefreshing) {
            console.log('🔄 이미 토큰 갱신 중이므로 대기')
            return Promise.reject(error) // 이미 갱신 중이면 추가 요청 방지
          }

          console.log('📌 401 발생, 토큰 갱신 시도')
          isRefreshing = true // 🔥 토큰 갱신 시작

          try {
            const refreshResponse = await axios.post(
              `${config.apiUrl}/refresh`,
              {},
              { withCredentials: true }
            )

            if (refreshResponse.status === 200) {
              const newToken = refreshResponse.data.data.token
              console.log('🔑 새로운 토큰:', refreshResponse.data)
              localStorage.setItem('token', newToken)

              // ✅ 원래 요청을 새로운 토큰으로 재시도
              originalRequest._retry = true // 🔥 무한 요청 방지 플래그
              originalRequest.headers.Authorization = `Bearer ${newToken}`
              isRefreshing = false // ✅ 토큰 갱신 완료

              return api(originalRequest)
            }
          } catch (refreshError) {
            console.error('📌 토큰 갱신 실패', refreshError)
            localStorage.clear()
            isRefreshing = false
            appStore.resetStore()

            // 모든 대기 중인 요청을 취소
            const pendingRequests = axios.CancelToken.source()

            pendingRequests.cancel('토큰 갱신 실패로 인한 요청 취소')

            alert('로그인 시간이 만료되었습니다. 다시 로그인 해주세요.')
            window.location.href = '/'
            return Promise.reject(new Error('토큰 갱신 실패'))
          }
        }

        return Promise.reject(error)
      }
    )

    app.provide('$api', api) // ✅ 전역 제공
  },
}
