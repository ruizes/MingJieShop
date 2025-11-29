<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>更新物流信息</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>更新物流信息</h1>
        <form action="${pageContext.request.contextPath}/logistics?method=updateLogistics" method="post">
            <input type="hidden" name="lid" value="${logistics.lid}">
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
                    <td><input type="text" name="logisticsCompany" value="${logistics.logisticsCompany}"></td>
                </tr>
                <tr>
                    <th>物流单号</th>
                    <td><input type="text" name="logisticsNo" value="${logistics.logisticsNo}"></td>
                </tr>
                <tr>
                    <th>物流状态</th>
                    <td>
                        <select name="logisticsStatus">
                            <option value="待发货" ${logistics.logisticsStatus == '待发货' ? 'selected' : ''}>待发货</option>
                            <option value="已发货" ${logistics.logisticsStatus == '已发货' ? 'selected' : ''}>已发货</option>
                            <option value="运输中" ${logistics.logisticsStatus == '运输中' ? 'selected' : ''}>运输中</option>
                            <option value="已签收" ${logistics.logisticsStatus == '已签收' ? 'selected' : ''}>已签收</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <th>物流信息</th>
                    <td><textarea name="logisticsInfo">${logistics.logisticsInfo}</textarea></td>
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
            <input type="submit" value="更新物流信息">
            <a href="${pageContext.request.contextPath}/logistics_info.jsp?lid=${logistics.lid}">返回物流详情</a>
        </form>
    </div>
</body>
</html>