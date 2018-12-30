# API帮助
对于 `GET` 的API, 需要拥有以下 `Cookie`: 
* __client_id: 客户端的唯一凭证  
* _uid: 新增的不知作用的字段, 一般为 `__client_id` 对应用户的 uid

对于 `POST` 的API, 除了需要 `GET` 所需要的之外, 还需要拥有以下 `Cookie`:    
* referer: 调用API所在的页面
* x-csrf-token: `OAuth` 的 `csrf-token`, 可以在 **你谷** 首页的 `<header>` 获取到  
