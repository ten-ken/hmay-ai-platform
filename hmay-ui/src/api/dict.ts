import http from './index'
export function getDictTypePage(page:number,size:number,keyword?:string){
  return http.get('/api/dict/type/page',{params:{page,size,keyword}})
}
export function getDictData(dictType:string){
  return http.get('/api/dict/data/'+dictType)
}
export function createDictType(data:any){
  return http.post('/api/dict/type',data)
}
export function createDictData(data:any){
  return http.post('/api/dict/data',data)
}
