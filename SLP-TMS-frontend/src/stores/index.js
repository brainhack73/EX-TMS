// Utilities
import { createPinia } from 'pinia'
import piniaPersist from 'pinia-plugin-persistedstate'

export default createPinia().use(piniaPersist)
