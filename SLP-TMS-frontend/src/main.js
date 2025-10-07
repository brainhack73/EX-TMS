/**
 * main.js
 *
 * Bootstraps Vuetify and other plugins then mounts the App`
 */

// Plugins
import { registerPlugins } from '@/plugins'
import 'realgrid/dist/realgrid-sky-blue.css' // 원하는 테마(css)

// Components
import App from './App.vue'
//const api = inject('$api')
// Composables
import { createApp } from 'vue'

const app = createApp(App)
// app.provide('$api', api)

registerPlugins(app)

app.mount('#app')
