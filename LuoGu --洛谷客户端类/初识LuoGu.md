## LuoGu类
`LuoGu` 类是相当于一个 `洛谷网页`, `洛谷客户端`之类的东西  
* 构造函数签名
  ```kotlin
  class LuoGu(val client : HttpClient = HttpClients.createDefault())
  ```
  
接受一个 `HttpClient` 对象, 默认会自动创建一个, 这个是相当于 `洛谷` 的客户端核心了  

## LuoGu.Companion 类
`LuoGu` 的伴生类, 算是一个工具类吧  
