<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>物流信息</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>物流信息</h1>
        <table border="1">
            <tr>
                <th>物流ID</th>
                <td>${logistics.lid}</td>
            </tr>
            <tr>
                <th>订单ID</th>
                <td>${logistics.oid}</td>
            </tr>
            <tr>
                <th>物流公司</th>
                <td>${logistics.logisticsCompany}</td>
            </tr>
            <tr>
                <th>物流单号</th>
                <td>${logistics.logisticsNo}</td>
            </tr>
            <tr>
                <th>物流状态</th>
                <td>${logistics.logisticsStatus}</td>
            </tr>
            <tr>
                <th>物流信息</th>
                <td>${logistics.logisticsInfo}</td>
            </tr>
            <tr>
                <th>创建时间</th>
                <td>${logistics.createTime}</td>
            </tr>
            <tr>
                <th>更新时间</th>
                <td>${logistics.updateTime}</td>
            </tr>
        </table>
        <br>
        <a href="${pageContext.request.contextPath}/lwj-order_info.jsp?oid=${logistics.oid}">返回订单详情</a>
        <a href="${pageContext.request.contextPath}/logistics?method=updateLogistics&lid=${logistics.lid}">修改物流信息</a>
    </div>
</body>
</html>