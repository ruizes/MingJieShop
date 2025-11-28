<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>编辑收货地址</title>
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
        <div class="col-md-6 col-md-offset-3">
            <h3>编辑收货地址</h3>
            <form action="${pageContext.request.contextPath}/user?method=updateAddress" method="post" class="form-horizontal">
                <input type="hidden" name="aid" value="${address.aid}">
                <div class="form-group">
                    <label for="name" class="col-sm-2 control-label">收货人</label>
                    <div class="col-sm-10">
                        <input type="text" class="form-control" id="name" name="name" value="${address.name}" placeholder="请输入收货人姓名">
                    </div>
                </div>
                <div class="form-group">
                    <label for="telephone" class="col-sm-2 control-label">电话</label>
                    <div class="col-sm-10">
                        <input type="text" class="form-control" id="telephone" name="telephone" value="${address.telephone}" placeholder="请输入联系电话">
                    </div>
                </div>
                <div class="form-group">
                    <label for="address" class="col-sm-2 control-label">地址</label>
                    <div class="col-sm-10">
                        <textarea class="form-control" id="address" name="address" rows="3" placeholder="请输入详细地址">${address.address}</textarea>
                    </div>
                </div>
                <div class="form-group">
                    <div class="col-sm-offset-2 col-sm-10">
                        <button type="submit" class="btn btn-primary">保存修改</button>
                        <a href="${pageContext.request.contextPath}/user?method=showAddressList" class="btn btn-default">取消</a>
                    </div>
                </div>
            </form>
        </div>
    </div>
</div>

</body>
</html>