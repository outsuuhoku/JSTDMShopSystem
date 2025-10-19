<%--
  Created by IntelliJ IDEA.
  User: wangtongbei
  Date: 2025/9/3
  Time: 9:08
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>商品を新規登録する</title>
</head>
<body>
<h1>商品を新規登録する</h1>
<form action="${pageContext.request.contextPath}/ProductServlet" method="post">
    <input type="hidden" name="methodName" value="insertProduct">
    商品名:<input type="text" name="pname" value=""><br>
    市場価格:<input type="text" name="market_price" value=""><br>
    ネットショップ価格:<input type="text" name="shop_price" value=""><br>
    発売日:<input type="date" name="pdate" value=""><br>
    <input type="submit" value="追加を確定">
</form>
</body>
</html>
