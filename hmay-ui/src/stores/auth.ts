import { defineStore } from 'pinia'
import { login as loginApi } from '../api/auth'
import { getUserInfo } from '../api/auth'
import { ref,computed } from 'vue'

export const useAuthStore = defineStore('auth',()=>{
  const token=ref(localStorage.getItem('token')||'')
  const user=ref<any>(null)
  const permissions=ref<string[]>([])
  const logoutReason=ref('')
  const isLoggedIn=computed(()=>!!token.value)
  async function login(username:string,password:string){
    const r:any=await loginApi({username,password})
    if(r.code===200){
      token.value=r.data
      localStorage.setItem('token',r.data)
      await loadUserInfo()
    }
    return r
  }
  async function loadUserInfo(){
    try{
      const r:any=await getUserInfo()
      if(r.code===200){
        user.value=r.data.user
        permissions.value=r.data.permissions||[]
      }
    }catch(e){
      console.warn('[auth] loadUserInfo failed:', e)
    }
  }
  function logout(reason?:string){
    token.value='';user.value=null;permissions.value=[];localStorage.removeItem('token')
    if(reason)logoutReason.value=reason
  }
  function clearLogoutReason(){logoutReason.value=''}
  return {token,user,permissions,isLoggedIn,login,logout,logoutReason,clearLogoutReason,loadUserInfo}
})
