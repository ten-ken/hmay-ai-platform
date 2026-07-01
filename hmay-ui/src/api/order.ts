import http from './index'

export function getOrderPage(page:number,size:number,keyword?:string,status?:number){
  return http.get('/biz/order/page',{params:{page,size,keyword,status}})
}
export function createOrder(data:any){
  return http.post('/biz/order',data)
}
export function updateOrder(data:any){
  return http.put('/biz/order',data)
}
export function deleteOrder(id:number){
  return http.delete('/biz/order/'+id)
}
