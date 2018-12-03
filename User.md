# User
[User](https://github.com/HoshinoTented/LuoGuAPI/blob/master/src/main/kotlin/org/hoshino9/luogu/user/User.kt)
是一个 **你谷** 的通用用户类  
它包含以下构造器:  
* constructor(val uid : String)  
    接收一个用户 id 

它包含以下字段:  
* spacePage : UserSpacePage  
    返回用户空间页面对象

//TODO 以下字段转移到 `UserSpacePage`
* username : String  
    返回用户名
* introduction : Element  
    返回个性签名的 `Element` 对象, 需要自行处理  
* passedProblems : List\<Problem\>  
    返回通过的题目列表  
* triedProblems : List\<Problem\>  
    返回尝试过的题目列表  
* gugugu : Int  
    返回咕值
    
它重写了以下方法:  
* equals
* hashCode
* toString