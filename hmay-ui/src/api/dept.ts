import http from './index'
export function getDeptTree(){
  return http.get('/api/dept/tree')
}
export function createDept(data:any){
  return http.post('/api/dept',data)
}
export function updateDept(data:any){
  return http.put('/api/dept',data)
}
export function deleteDept(id:number){
  return http.delete('/api/dept/'+id)
}
