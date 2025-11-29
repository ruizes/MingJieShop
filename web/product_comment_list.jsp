<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>商品评价列表</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>商品评价列表</h1>
        <table border="1">
            <tr>
                <th>评价ID</th>
                <th>商品ID</th>
                <th>用户ID</th>
                <th>评价内容</th>
                <th>评分</th>
                <th>创建时间</th>
                <th>更新时间</th>
                <th>操作</th>
            </tr>
            <c:forEach items="${productComments}" var="comment">
                <tr>
                    <td>${comment.cid}</td>
                    <td>${comment.pid}</td>
                    <td>${comment.uid}</td>
                    <td>${comment.content}</td>
                    <td>${comment.score}</td>
                    <td>${comment.createTime}</td>
                    <td>${comment.updateTime}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/productComment?method=getProductCommentById&cid=${comment.cid}">查看详情</a>
                        <a href="${pageContext.request.contextPath}/productComment?method=deleteProductComment&cid=${comment.cid}&pid=${comment.pid}">删除</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
        <br>
        <a href="${pageContext.request.contextPath}/lwj-product_info.jsp?pid=${param.pid}">返回商品详情</a>
    </div>
</body>
</html>