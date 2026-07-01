import http from './index'
export function getUserPage(page:number,size:number,keyword?:string,deptId?:number){
  return http.get('/api/user/page',{params:{page,size,keyword,deptId}})
}
export function createUser(data:any){
  return http.post('/api/user',data)
}
export function updateUser(data:any){
  return http.put('/api/user',data)
}
export function deleteUser(id:number){
  return http.delete('/api/user/'+id)
}
export function toggleUserStatus(id:number){
  return http.put('/api/user/status/'+id)
}
