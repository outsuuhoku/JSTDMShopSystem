<%--
  Created by IntelliJ IDEA.
  User: wangtongbei
  Date: 2025/9/3
  Time: 9:09
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>商品一覧表</title>
</head>
<body>
<table>
    <tr>
        <th>商品番号</th>
        <th>商品画像</th>
        <th>商品名</th>
        <th>市場価格</th>
        <th>ネットショップ価格</th>
        <th>発売日</th>
        <th>操作</th>
    </tr>
    <core:if test="${empty products}">
        <tr>
            <td colspan="7">商品が見つかりません</td>
        </tr>
    </core:if>

    <core:if test="${not empty products}">
        <core:forEach items="${products}" var="product">
            <tr>
                <td>${product.pid}</td>
                <td><img src="${product.pimage}" alt="${product.pname}"></td>
                <td>${product.pname}</td>
                <td>${product.market_price}</td>
                <td>${product.shop_price}</td>
                <td>${product.pdate}</td>
                <td><a href="${pageContext.request.contextPath}/ProductServlet?methodName=updateProductUI&pid=${product.pid}">編集</a>&nbsp;&nbsp;<a href="${pageContext.request.contextPath}/ProductServlet?methodName=deleteProductByPid&pid=${product.pid}">削除</a></td>
            </tr>
        </core:forEach>
    </core:if>
</table>
</body>
</html>
