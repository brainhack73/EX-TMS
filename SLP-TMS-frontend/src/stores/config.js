// src/stores/config.js
import { config as devConfig } from './config.dev'
import { config as prodConfig } from './config.prod'

const config = process.env.NODE_ENV === 'production' ? prodConfig : devConfig

export { config }
