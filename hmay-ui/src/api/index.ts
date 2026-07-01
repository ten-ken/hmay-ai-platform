import axios from 'axios'
import { useAuthStore } from '../stores/auth'
import router from '../router'

const http = axios.create({baseURL:import.meta.env.VITE_API_BASE||''})
http.interceptors.request.use(c=>{
  const store = useAuthStore()
  if(store.token)c.headers.Authorization='Bearer '+store.token
  return c
})
http.interceptors.response.use(r=>r.data,r=>{
  if(r.response?.status===401){
    const store=useAuthStore()
    // Avoid redirect loop when already on login page (e.g. bad password)
    if(router.currentRoute.value.path!=='/login'){
      store.logout('登录已过期，请重新登录')
      router.push('/login')
    }
  }
  return Promise.reject(r)
})
export default http
