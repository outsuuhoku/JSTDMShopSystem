<%--
  Created by IntelliJ IDEA.
  User: wangtongbei
  Date: 2025/9/3
  Time: 8:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>商品システム</title>
  </head>
  <body>
  <a href="${pageContext.request.contextPath}/ProductServlet?methodName=queryAllProducts">全商品を検索する</a><br>
  <a href="${pageContext.request.contextPath}/ProductServlet?methodName=insertProductUI">商品を新規登録する</a><br>
  </body>
</html>
