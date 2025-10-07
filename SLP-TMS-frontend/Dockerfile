# Step 1: Vue 빌드 단계
FROM node:18 AS build

# 작업 디렉토리 설정
WORKDIR /app

# 패키지 설치 (캐시 최적화)
COPY package.json yarn.lock ./
RUN yarn install --frozen-lockfile

# 환경 변수 설정 (최적화)
ENV NODE_ENV=production

# 애플리케이션 소스 복사
COPY . .

# Vue 앱 빌드
RUN yarn build

# Step 2: Nginx로 배포
FROM nginx:alpine

# Nginx 설정 복사 (전체 설정이 아닌 개별 conf 파일 적용)
COPY nginx.conf /etc/nginx/conf.d/default.conf

# 빌드된 파일을 Nginx 기본 HTML 디렉토리에 복사
COPY --from=build /app/dist /usr/share/nginx/html

# 웹 서버 실행
CMD ["nginx", "-g", "daemon off;"]
