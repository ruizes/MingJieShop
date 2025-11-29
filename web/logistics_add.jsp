<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>添加物流信息</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>添加物流信息</h1>
        <form action="${pageContext.request.contextPath}/logistics?method=addLogistics" method="post">
            <input type="hidden" name="oid" value="${param.oid}">
            <table border="1">
                <tr>
                    <th>订单ID</th>
                    <td>${param.oid}</td>
                </tr>
                <tr>
                    <th>物流公司</th>
                    <td><input type="text" name="logisticsCompany" required></td>
                </tr>
                <tr>
                    <th>物流单号</th>
                    <td><input type="text" name="logisticsNo" required></td>
                </tr>
                <tr>
                    <th>物流状态</th>
                    <td>
                        <select name="logisticsStatus" required>
                            <option value="待发货">待发货</option>
                            <option value="已发货">已发货</option>
                            <option value="运输中">运输中</option>
                            <option value="已签收">已签收</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <th>物流信息</th>
                    <td><textarea name="logisticsInfo" required></textarea></td>
                </tr>
            </table>
            <br>
            <input type="submit" value="添加物流信息">
            <a href="${pageContext.request.contextPath}/admin/order/list.jsp">返回订单列表</a>
        </form>
    </div>
</body>
</html>