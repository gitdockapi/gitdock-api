import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import router from './router' 

const app = createApp(App)

app.use(router)   // d'abord on ajoute le router
app.mount('#app') // puis on monte l'app
