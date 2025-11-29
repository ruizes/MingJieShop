<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>商品评价详情</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>商品评价详情</h1>
        <table border="1">
            <tr>
                <th>评价ID</th>
                <td>${productComment.cid}</td>
            </tr>
            <tr>
                <th>商品ID</th>
                <td>${productComment.pid}</td>
            </tr>
            <tr>
                <th>用户ID</th>
                <td>${productComment.uid}</td>
            </tr>
            <tr>
                <th>评价内容</th>
                <td>${productComment.content}</td>
            </tr>
            <tr>
                <th>评分</th>
                <td>${productComment.score}</td>
            </tr>
            <tr>
                <th>创建时间</th>
                <td>${productComment.createTime}</td>
            </tr>
            <tr>
                <th>更新时间</th>
                <td>${productComment.updateTime}</td>
            </tr>
        </table>
        <br>
        <a href="${pageContext.request.contextPath}/productComment?method=getProductCommentsByPid&pid=${productComment.pid}">返回评价列表</a>
        <a href="${pageContext.request.contextPath}/productComment?method=updateProductComment&cid=${productComment.cid}">修改评价</a>
    </div>
</body>
</html>