import { createSSRApp } from 'vue'
import App from './App.vue'
import pinia from './src/store'

export function createApp() {
  const app = createSSRApp(App)
  app.use(pinia)
  return { app }
}