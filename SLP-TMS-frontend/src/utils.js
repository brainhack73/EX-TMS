// src/utils.js
export const formatDate = (isoString, format = 'YYYY-MM-DD HH:mm:ss') => {
  if (!isoString) return ''

  const date = new Date(isoString)

  // 날짜 부분 포맷
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')

  // 시간 부분 포맷
  const hours = String(date.getHours()).padStart(2, '0')
  const minutes = String(date.getMinutes()).padStart(2, '0')
  const seconds = String(date.getSeconds()).padStart(2, '0')

  // 포맷 문자열을 처리하여 날짜와 시간을 반환
  return format
    .replace('YYYY', year)
    .replace('MM', month)
    .replace('DD', day)
    .replace('HH', hours)
    .replace('mm', minutes)
    .replace('ss', seconds)
}
