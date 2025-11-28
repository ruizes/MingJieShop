<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>商品列表</title>
    <link rel="stylesheet" href="css/bootstrap.min.css" type="text/css"/>
    <script src="js/jquery-1.11.3.min.js" type="text/javascript"></script>
    <script src="js/bootstrap.min.js" type="text/javascript"></script>
    <!-- 引入自定义css文件 style.css -->
    <link rel="stylesheet" href="css/style.css" type="text/css"/>

    <style>
        body {
            margin-top: 20px;
            margin: 0 auto;
            width: 100%;
        }

        .carousel-inner .item img {
            width: 100%;
            height: 300px;
        }
    </style>
</head>

<body>


<!-- 引入header.jsp -->
<jsp:include page="/lwj-header.jsp"></jsp:include>


<div class="row" style="width: 1210px; margin: 0 auto;">
    <!-- 搜索表单 -->
    <div class="col-md-12" style="margin-bottom: 20px;">
        <form action="${pageContext.request.contextPath}/product?method=searchProducts" method="get" class="form-inline">
            <div class="form-group">
                <label for="keyword">关键词:</label>
                <input type="text" class="form-control" id="keyword" name="keyword" value="${keyword}" placeholder="请输入商品名称">
            </div>
            <div class="form-group">
                <label for="cid">分类:</label>
                <select class="form-control" id="cid" name="cid">
                    <option value="">所有分类</option>
                    <option value="1" ${cid == '1' ? 'selected' : ''}>分类1</option>
                    <option value="2" ${cid == '2' ? 'selected' : ''}>分类2</option>
                    <option value="3" ${cid == '3' ? 'selected' : ''}>分类3</option>
                </select>
            </div>
            <div class="form-group">
                <label for="minPrice">价格区间:</label>
                <input type="number" class="form-control" id="minPrice" name="minPrice" value="${minPrice}" placeholder="最低价">
                <span>-</span>
                <input type="number" class="form-control" id="maxPrice" name="maxPrice" value="${maxPrice}" placeholder="最高价">
            </div>
            <button type="submit" class="btn btn-primary">搜索</button>
        </form>
    </div>

    <c:forEach items="${pageBean.list}" var="pro">
        <div class="col-md-2" style="height: 250px;">
            <a href="${pageContext.request.contextPath}/product?method=productInfo&pid=${pro.pid}&cid=${cid}&currentPage=${pageBean.currentPage}">
                <img src="${pageContext.request.contextPath}/${pro.pimage}" width="170" height="170" style="display: inline-block;">
            </a>
            <p>
                <a href="${pageContext.request.contextPath}/product?method=productInfo&pid=${pro.pid}&cid=${cid}&currentPage=${pageBean.currentPage}" style='color: green'>${pro.pname}</a>
            </p>
            <p>
                <font color="#FF0000">商城价：&yen;${pro.shop_price}</font>
            </p>
        </div>
    </c:forEach>


</div>

<!--分页 -->
<div style="width: 380px; margin: 0 auto; margin-top: 50px;">
    <ul class="pagination" style="text-align: center; margin-top: 10px;">

      <%-- <c:forEach begin="1" end="${pageBean.totalPage}" var="page">
            <c:if test="${page == pageBean.currentPage}">
                <li class="active"><a href="javascript:void(0);">${page }</a></li>
            </c:if>
            <c:if test="${page != pageBean.currentPage}">
                <li><a href="${pageContext.request.contextPath}/productByCid?cid =${cid}&currentPage=${page}">${page}</a></li>
            </c:if>
        </c:forEach>--%>

        <%--显示前一页--%>
          <c:if test="${pageBean.currentPage == 1}">
                <li class="disabled"><a href="javascript:void(0);" aria-label="Previous"><span aria-hidden="true">&laquo;</span></a></li>
          </c:if>
          <c:if test="${pageBean.currentPage != 1}">
              <li>
                  <a href="${pageContext.request.contextPath}/product?method=searchProducts&keyword=${keyword}&cid=${cid}&minPrice=${minPrice}&maxPrice=${maxPrice}&currentPage=${pageBean.currentPage-1 }" aria-label="Previous">
                    <span aria-hidden="true">&laquo;</span>
                  </a>
              </li>
          </c:if>


       <!-- 显示每一页 -->
        <c:forEach begin="1" end="${pageBean.totalPage }" var="page">
            <!-- 判断是否是当前页 -->
            <c:if test="${page==pageBean.currentPage }">
                <li class="active"><a href="javascript:void(0);">${page }</a></li>
            </c:if>
            <c:if test="${page!=pageBean.currentPage }">
                <li><a href="${pageContext.request.contextPath}/product?method=searchProducts&keyword=${keyword}&cid=${cid}&minPrice=${minPrice}&maxPrice=${maxPrice}&currentPage=${page }">${page }</a></li>
            </c:if>
        </c:forEach>

          <%--显示后一页--%>
          <c:if test="${pageBean.currentPage == pageBean.totalPage}">
              <li class="disabled"><a href="javascript:void(0);" aria-label="Next"> <span aria-hidden="true">&raquo;</span></a></li>
          </c:if>
          <c:if test="${pageBean.currentPage != pageBean.totalPage}">
              <li>
                  <a href="${pageContext.request.contextPath}/product?method=searchProducts&keyword=${keyword}&cid=${cid}&minPrice=${minPrice}&maxPrice=${maxPrice}&currentPage=${pageBean.currentPage+1 }" aria-label="Next">
                      <span aria-hidden="true">&raquo;</span>
                  </a>
              </li>
          </c:if>

    </ul>
</div>
<!-- 分页结束 -->

<!--商品浏览记录-->
<div style="width: 1210px; margin: 0 auto; padding: 0 9px; border: 1px solid #ddd; border-top: 2px solid #999; height: 246px;">
    <h4 style="width: 50%; float: left; font: 14px/30px 微软雅黑">浏览记录</h4>
    <div style="width: 50%; float: right; text-align: right;">
        <a href="">more</a>
    </div>
    <div style="clear: both;"></div>

    <div style="overflow: hidden;">
        <c:forEach items="${historyProductList}" var="product">
            <ul style="list-style: none;">
                <a href="${pageContext.request.contextPath}/product?method=productInfo&pid=${product.pid}&cid=${product.category.cid}">
                    <li style="width: 150px; height: 216px; float: left; margin: 0 8px 0 0; padding: 0 18px 15px; text-align: center;">
                        <img src="${product.pimage}" width="130px" height="130px"/></li>
                </a>
            </ul>
        </c:forEach>
    </div>
</div>


<!-- 引入footer.jsp -->
<jsp:include page="/lwj-footer.jsp"></jsp:include>

</body>

</html>