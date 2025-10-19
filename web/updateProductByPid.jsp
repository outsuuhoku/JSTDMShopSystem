<%--
  Created by IntelliJ IDEA.
  User: wangtongbei
  Date: 2025/9/3
  Time: 9:10
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>商品情報を編集</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/ProductServlet" method="post">
    <input type="hidden" name="methodName" value="updateProductByPid">
    <input type="hidden" name="pid" value="${product.pid}">
    商品名:<input type="text" name="pname" value="${product.pname}"><br>
    市場価格:<input type="text" name="market_price" value="${product.market_price}"><br>
    ネットショップ価格:<input type="text" name="shop_price" value="${product.shop_price}"><br>
    発売日:<input type="date" name="pdate" value="${product.pdate}"><br>
    <input type="submit" value="編集を確定">
</form>
</body>
</html>
