<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>商品查詢</title>
</head>
<body>
    <h2>商品查詢</h2>
    <form method="post" action="search">
        商品名稱：<input type="text" name="keyword" value="${keyword}">
        <input type="submit" value="搜尋">
    </form>

    <hr>

    <c:if test="${not empty products}">
        <table border="1" cellpadding="5">
            <tr>
                <th>ID</th>
                <th>商品名稱</th>
                <th>價格</th>
                <th>庫存</th>
            </tr>
            <c:forEach var="p" items="${products}">
                <tr>
                    <td>${p.id}</td>
                    <td>${p.name}</td>
                    <td>${p.price}</td>
                    <td>${p.stock}</td>
                </tr>
            </c:forEach>
        </table>
    </c:if>
</body>
</html>
