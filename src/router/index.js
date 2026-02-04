import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import About from '../views/About.vue'
import Login from '../views/login.vue'
import Register from '../views/Register.vue'
import Dashboard from "../views/Dashboard.vue";
import ForgotPassword from "../views/ForgotPassword.vue";

import ChangeMdp from "../views/ChangeMdp.vue";
const routes = [
  { path: '/', name: 'Home', component: Home },
  { path: '/about', name: 'About', component: About },
  { path: '/login', name: 'Login', component: Login }, 
  { path: '/register', name: 'Register', component: Register},
  { path: "/dashboard", name: "Dashboard", component: Dashboard },
  { path: '/forgotpassword', name: 'ForgotPassword', component: ForgotPassword},

  { path: "/changemdp", name: "ChangeMdp", component: ChangeMdp },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

export default router
