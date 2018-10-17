## LuoGu::csrfToken
洛谷不知道干什么用的 `token`, 似乎很多操作都需要这个

## LuoGu::verifyCode
获取验证码, 并输出到指定流  
```Kotlin
fun verifyCode(output : OutputStream)
```

## LuoGu::login
登录当前客户端, 并返回一个 `LuoGuUser` 对象
```Kotlin
fun login(account : String, password : String, verifyCode : String) : LuoGuLoginResult
```
`account` 和 `password` 自然是账号和密码  
`verifyCode` 是验证码  
返回一个 LuoGuLoginResult  
其实就是一个登录结果  
在 `LuoGu` 里也提供了另一个函数, 可以直接构造一个 `LuoGuUser`  
```Kotlin
fun login(account : String, password : String, verifyCode : String, action : (LuoGuLoginResult) -> Boolean) : LuoGuUser?
```
`action` 接受一个 `LuoGuLoginResult`, 判断是否可以实例化一个 `LuoGuUser`
