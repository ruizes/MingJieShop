<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>收货地址管理</title>
    <link rel="stylesheet" href="css/bootstrap.min.css" type="text/css"/>
    <script src="js/jquery-1.11.3.min.js" type="text/javascript"></script>
    <script src="js/bootstrap.min.js" type="text/javascript"></script>
    <!-- 引入自定义css文件 style.css -->
    <link rel="stylesheet" href="css/style.css" type="text/css"/>
</head>

<body>
<!-- 引入header.jsp -->
<jsp:include page="/lwj-header.jsp"></jsp:include>

<div class="container" style="width: 1210px; margin: 0 auto; margin-top: 20px;">
    <div class="row">
        <div class="col-md-12">
            <h3>收货地址管理</h3>
            <a href="${pageContext.request.contextPath}/user?method=addAddress" class="btn btn-success">添加新地址</a>
            <table class="table table-striped table-bordered" style="margin-top: 20px;">
                <thead>
                    <tr>
                        <th>收货人</th>
                        <th>电话</th>
                        <th>地址</th>
                        <th>是否默认</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${addressList}" var="address">
                        <tr>
                            <td>${address.name}</td>
                            <td>${address.telephone}</td>
                            <td>${address.address}</td>
                            <td>
                                <c:if test="${address.isDefault == 1}">
                                    <span class="label label-success">是</span>
                                </c:if>
                                <c:if test="${address.isDefault == 0}">
                                    <span class="label label-default">否</span>
                                </c:if>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/user?method=editAddress&aid=${address.aid}" class="btn btn-primary btn-sm">编辑</a>
                                <a href="${pageContext.request.contextPath}/user?method=deleteAddress&aid=${address.aid}" class="btn btn-danger btn-sm" onclick="return confirm('确定要删除该地址吗？')">删除</a>
                                <c:if test="${address.isDefault == 0}">
                                    <a href="${pageContext.request.contextPath}/user?method=setDefaultAddress&aid=${address.aid}" class="btn btn-info btn-sm">设为默认</a>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>