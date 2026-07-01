import http from './index'
export function getRolePage(page:number,size:number,keyword?:string){
  return http.get('/api/role/page',{params:{page,size,keyword}})
}
export function createRole(data:any){
  return http.post('/api/role',data)
}
export function updateRole(data:any){
  return http.put('/api/role',data)
}
export function deleteRole(id:number){
  return http.delete('/api/role/'+id)
}
export function getRoleUsers(id:number){
  return http.get('/api/role/'+id+'/users')
}
export function assignRoleUsers(id:number, userIds:number[]){
  return http.put('/api/role/'+id+'/users', userIds)
}
