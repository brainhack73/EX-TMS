module.exports = {
  root: true,
  env: {
    node: true,
  },
  extends: [
    'plugin:vue/vue3-essential',
    'eslint:recommended',
    'plugin:prettier/recommended', // Prettier 설정 추가
  ],
  rules: {
    'no-console': process.env.NODE_ENV === 'production' ? 'warn' : 'off',
    'no-debugger': process.env.NODE_ENV === 'production' ? 'warn' : 'off',
    'prettier/prettier': [
      'error',
      {
        singleQuote: true, // 예시: 작은 따옴표 사용
        semi: false, // 예시: 세미콜론 사용 안 함
      },
    ],
  },
  parserOptions: {
    parser: 'babel-eslint',
  },
};
