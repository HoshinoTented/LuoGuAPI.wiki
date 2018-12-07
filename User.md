[User](https://github.com/HoshinoTented/LuoGuAPI/blob/master/src/main/kotlin/org/hoshino9/luogu/user/User.kt)
是一个 **你谷** 的通用用户类  
它拥有以下构造器:  
* constructor(val uid : String)  
    接收一个用户 id 

它拥有以下字段:  
* spacePage : UserSpacePage  
    返回用户空间页面对象
    
它重写了以下方法:  
* equals
* hashCode
* toString