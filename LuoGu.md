# LuoGu
[**LuoGu**](https://github.com/HoshinoTented/LuoGuAPI/blob/master/src/main/kotlin/org/hoshino9/luogu/LuoGu.kt)
是一个**你谷**的客户端类  
它包含以下构造器:  
* constructor(val client : HttpClient = HttpClients.createDefault())  
    接收一个 `HttpClient` 对象, 用于进行 HTTP 请求

它拥有以下字段:  
* homePage : HttpEntity  
    返回一个**你谷**主页的 `HttpEntity` 对象
* csrfToken : String  
    返回一个 `csrf-token`, 在很多地方都要用到这个 token  
* sliderPhotos : List\<Pair\<String, String\>\>  
    返回一个**你谷**主页的滚动图片列表, 其中  
    `Pair.first` 是 *网址*  
    `Pair.second` 是 *图片链接*
* practiceList : List\<PracticeBlock\>  
    返回一个 `试炼块` 列表  
* loggedUser : LuoGuLoggedUser  
    返回一个**当前客户端**的 `LuoGuLoggedUser` 对象  
    即已经登录的用户  
    如果没有登录的用户, 则会抛出 `LuoGuException`
    
它拥有以下方法:  
* verifyCode(out : OutputStream) : Unit  
    将以当前客户端获取一个验证码, 并输出到 `out`
* login(account : String, password : String, verifyCode : String) : LoggedUser  
    登录当前客户端  
    `account` 为账号  
    `password` 为密码  
    `verifyCode` 为验证码, 可以通过 `verifyCode(out : OutputStream) : Unit` 得到  
    返回一个 `LuoGuLoggedUser`, 即在本客户端登录的用户对象  
* publicBenben(page : Int = 1) : List\<LuoGuComment\>  
    返回第 page 页的公开犇犇列表  
* problemList(page : Int = 1, filter : ProblemSearchConfig = ProblemSearchConfig()) : List\<Problem\>  
    返回第 page 页, 符合 filter 条件的题目列表
    
以下是示例代码
```java
/* import ... */

class Example {
    public void example() {
    	LuoGu luogu = new LuoGu();
    	
    	//获取验证码
    	luogu.verifyCode(new FileOutputStream(new File("...")));
    	System.out.print("Please input verify code: ");
    	String verifyCode = new Scanner(System.in).nextLine();
    	
    	//登录
    	LuoGuLoggedUser user = luogu.login("123456", "abcdef", "vrfc");
    }
}
```