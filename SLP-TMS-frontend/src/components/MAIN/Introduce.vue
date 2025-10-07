<template style="background: #fff">
  <html lang="ko">
    <head>
      <meta charset="UTF-8" />
      <meta name="viewport" content="width=device-width, initial-scale=1.0" />
      <title>광양산단 스마트물류플랫폼</title>
      <!-- <link rel="stylesheet" href="../../assets/styles/style.css" /> -->
      <link
        href="https://fonts.googleapis.com/css2?family=Noto+Sans+KR:wght@400;700&display=swap"
        rel="stylesheet"
      />
    </head>
    <body>
      <div class="container">
        <header>
          <div class="logo">
            <a href="#">
              <img
                src="../../assets/images/logo.jpg"
                alt="스마트산업단지 로고"
              />
              <h1>광양산단 스마트물류플랫폼</h1>
            </a>
          </div>
          <nav>
            <ul>
              <li><a href="#">플랫폼 소개</a></li>
              <li><a href="#">물류 현황</a></li>
              <li><a href="#">예약/신청</a></li>
              <li><a href="#">커뮤니티</a></li>
              <li><a href="#">고객센터</a></li>
            </ul>
          </nav>
          <div class="user-menu">
            <a href="#">로그인</a>
            <a href="#">회원가입</a>
          </div>
        </header>

        <main>
          <section class="hero">
            <div class="hero-text">
              <h2>광양산단 스마트물류플랫폼</h2>
              <p>효율적이고 안전한 스마트 물류의 시작</p>
              <button>서비스를 준비중입니다.</button>
            </div>
          </section>

          <section class="quick-menu">
            <div class="menu-item">
              <div class="icon" style="background-color: #f39c12">🚚</div>
              <h3>운송 예약</h3>
              <p>간편하게 운송을 예약하고 관리하세요.</p>
            </div>
            <div class="menu-item">
              <div class="icon" style="background-color: #2ecc71">📦</div>
              <h3>창고 조회</h3>
              <p>실시간으로 이용 가능한 창고를 확인합니다.</p>
            </div>
            <div class="menu-item">
              <div class="icon" style="background-color: #e74c3c">📊</div>
              <h3>실시간 관제</h3>
              <p>화물의 위치와 상태를 추적합니다.</p>
            </div>
            <div class="menu-item">
              <div class="icon" style="background-color: #3498db">📈</div>
              <h3>데이터 분석</h3>
              <p>물류 데이터를 기반으로 인사이트를 얻으세요.</p>
            </div>
          </section>

          <section class="notice-board">
            <div class="notice">
              <h3>공지사항</h3>
              <ul>
                <li>
                  <a href="#"
                    ><span>[공지] 서비스를 준비중입니다.</span>
                    <span>2025-07-22</span></a
                  >
                </li>
              </ul>
              <a href="#" class="more-btn">더보기</a>
            </div>
          </section>
        </main>
      </div>
    </body>
  </html>
</template>

<script setup></script>

<style scoped>
/* 기본 스타일 초기화 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'Noto Sans KR', sans-serif;
  color: #333;
  line-height: 1.6;
}

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

a {
  text-decoration: none;
  color: inherit;
}

ul {
  list-style: none;
}

/* 헤더 */
header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 0;
  border-bottom: 1px solid #eee;
}

header .logo a {
  display: flex;
  align-items: center;
}

header .logo img {
  height: 40px;
  margin-right: 15px;
}

header .logo h1 {
  font-size: 22px;
  font-weight: 700;
  color: #005aab; /* 로고의 메인 파란색 */
}

header nav ul {
  display: flex;
  gap: 40px;
}

header nav ul li a {
  font-size: 18px;
  font-weight: 700;
  color: #333;
  padding: 10px;
  transition: color 0.3s;
}

header nav ul li a:hover {
  color: #007bff;
}

header .user-menu a {
  margin-left: 20px;
  font-size: 14px;
  color: #555;
  padding: 8px 15px;
  border: 1px solid #ddd;
  border-radius: 5px;
  transition: all 0.3s;
}

header .user-menu a:hover {
  background-color: #f5f5f5;
}

/* 메인 콘텐츠 */
main {
  padding: 40px 0;
}

/* 히어로 섹션 */
.hero {
  background: url('https://images.unsplash.com/photo-1578575437130-5278ce68f69b?q=80&w=2070&auto=format&fit=crop')
    no-repeat center center/cover;
  height: 400px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  text-align: center;
  position: relative;
}

.hero::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  border-radius: 10px;
}

.hero-text {
  position: relative;
  z-index: 1;
}

.hero h2 {
  font-size: 42px;
  font-weight: 700;
  margin-bottom: 20px;
}

.hero p {
  font-size: 20px;
  margin-bottom: 30px;
}

.hero button {
  background-color: #007bff;
  color: white;
  border: none;
  padding: 15px 30px;
  font-size: 18px;
  font-weight: 700;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.hero button:hover {
  background-color: #0056b3;
}

/* 퀵메뉴 섹션 */
.quick-menu {
  display: flex;
  justify-content: space-between;
  gap: 20px;
  margin-top: 50px;
  text-align: center;
}

.menu-item {
  background-color: #f9f9f9;
  padding: 30px;
  border-radius: 10px;
  width: 24%;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
}

.menu-item:hover {
  transform: translateY(-10px);
  box-shadow: 0 8px 12px rgba(0, 0, 0, 0.15);
}

.menu-item .icon {
  font-size: 40px;
  width: 80px;
  height: 80px;
  line-height: 80px;
  border-radius: 50%;
  color: white;
  margin: 0 auto 20px;
}

.menu-item h3 {
  font-size: 20px;
  margin-bottom: 10px;
  color: #333;
}

.menu-item p {
  font-size: 15px;
  color: #666;
}

/* 공지사항/뉴스 섹션 */
.notice-board {
  display: flex;
  justify-content: space-between;
  gap: 40px;
  margin-top: 60px;
}

.notice,
.news {
  width: 50%;
  position: relative;
}

.notice h3,
.news h3 {
  font-size: 22px;
  padding-bottom: 15px;
  border-bottom: 2px solid #333;
  margin-bottom: 15px;
}

.notice ul li,
.news ul li {
  padding: 10px 0;
  border-bottom: 1px solid #eee;
}

.notice ul li a,
.news ul li a {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 16px;
  transition: color 0.3s;
}

.notice ul li a:hover span:first-child,
.news ul li a:hover span:first-child {
  color: #007bff;
  text-decoration: underline;
}

.notice ul li a span:last-child,
.news ul li a span:last-child {
  font-size: 14px;
  color: #888;
}

.more-btn {
  position: absolute;
  top: 5px;
  right: 5px;
  font-size: 14px;
  color: #666;
}

/* 푸터 */
footer {
  background-color: #f8f9fa;
  padding: 30px 0;
  margin-top: 60px;
  border-top: 1px solid #e9ecef;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.footer-logo img {
  height: 30px;
  opacity: 0.7;
  margin-right: 20px;
}

.footer-info p {
  font-size: 14px;
  color: #6c757d;
  margin: 5px 0;
}

/* 반응형 웹 */
@media (max-width: 992px) {
  header {
    flex-direction: column;
  }
  header nav {
    margin: 20px 0;
  }
  .quick-menu {
    flex-wrap: wrap;
    justify-content: center;
  }
  .menu-item {
    width: 48%;
    margin-bottom: 20px;
  }
  .notice-board {
    flex-direction: column;
  }
  .notice,
  .news {
    width: 100%;
  }
}

@media (max-width: 768px) {
  header nav ul {
    flex-direction: column;
    align-items: center;
    gap: 15px;
  }
  .hero h2 {
    font-size: 32px;
  }
  .hero p {
    font-size: 18px;
  }
  .menu-item {
    width: 100%;
  }
  footer {
    flex-direction: column;
  }
  .footer-logo {
    margin-bottom: 15px;
  }
}
</style>
