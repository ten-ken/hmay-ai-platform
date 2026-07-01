import http from './index'
export function getMenuTree(){
  return http.get('/api/menu/tree')
}
export function createMenu(data:any){
  return http.post('/api/menu',data)
}
export function updateMenu(data:any){
  return http.put('/api/menu',data)
}
export function deleteMenu(id:number){
  return http.delete('/api/menu/'+id)
}
