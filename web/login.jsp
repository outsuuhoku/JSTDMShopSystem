<%--
  Created by IntelliJ IDEA.
  User: wangtongbei
  Date: 2025/9/4
  Time: 8:51
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ユーザーログイン</title>
</head>
<body>
<h2>ユーザーログイン</h2>

<form action="UserServlet?methodName=login" method="post">
    ユーザーネーム：<input type="text" name="username"><br>
    パスワード：<input type="password" name="password"><br>
    <input type="submit" value="ログイン">
</form>

<c:if test="${not empty msg}">
    <p style="color:red">${msg}</p>
</c:if>

</body>
</html>
