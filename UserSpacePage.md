[UserSpacePage](https://github.com/HoshinoTented/LuoGuAPI/blob/master/src/main/kotlin/org/hoshino9/luogu/user/UserSpacePage.kt)
是 **你谷** 用户空间的页面对象  
它拥有以下构造器:  
* constructor(val user : User, val client : OkHttpClient = defaultClient)  
    `user`: 目标用户  
    `client`: 访问空间所用的客户端, 默认为 defaultClient  

它拥有以下字段:  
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
* avatar : String  
    返回用户头像网址  