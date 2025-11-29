<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>商品详情</title>
<link rel="stylesheet" href="css/bootstrap.min.css" type="text/css" />
<script src="js/jquery-1.11.3.min.js" type="text/javascript"></script>
<script src="js/bootstrap.min.js" type="text/javascript"></script>
<!-- 引入自定义css文件 style.css -->
<link rel="stylesheet" href="css/style.css" type="text/css" />

<style>
body {
	margin-top: 20px;
	margin: 0 auto;
}

.carousel-inner .item img {
	width: 100%;
	height: 300px;
}
</style>

    <script type="text/javascript">
        function addCart() {
            var buyNum = $("#quantity").val();
            location.href = "${pageContext.request.contextPath}/product?method=addProductToCart&pid=${product.pid}&buyNum="+ buyNum;
        }
    </script>
</head>

<body>
	<!-- 引入header.jsp -->
	<jsp:include page="/lwj-header.jsp"></jsp:include>

	<div class="container">
		<div class="row">
			<div
				style="border: 1px solid #e4e4e4; width: 930px; margin-bottom: 10px; margin: 0 auto; padding: 10px; margin-bottom: 10px;">
				<a href="/product?method=index">首页&nbsp;&nbsp;&gt;</a></a>
			</div>

			<div style="margin: 0 auto; width: 950px;">
				<div class="col-md-6">
					<img style="opacity: 1; width: 400px; height: 350px;" title="" class="medium" src="${pageContext.request.contextPath}/${product.pimage}">
				</div>

				<div class="col-md-6">
					<div>
						<strong>${product.pname}</strong>
					</div>
					<div
						style="border-bottom: 1px dotted #dddddd; width: 350px; margin: 10px 0 10px 0;">
						<div>编号：${product.pid}</div>
					</div>

					<div style="margin: 10px 0 10px 0;">
						优惠价: <strong style="color: #ef0101;">￥：${product.shop_price}</strong> 参 考 价：
						<del>￥${product.market_price}</del>
					</div>

					<div style="margin: 10px 0 10px 0;">
						促销: <a target="_blank" title="限时抢购 (2018-07-30 ~ 2019-01-01)"
							style="background-color: #f07373;">限时抢购</a>
					</div>

					<div style="padding: 10px; border: 1px solid #e7dbb1; width: 330px; margin: 15px 0 10px 0;; background-color: #fffee6;">
						<div style="margin: 5px 0 10px 0;">白色</div>

						<div style="border-bottom: 1px solid #faeac7; margin-top: 20px; padding-left: 10px;">
							购买数量: <input id="quantity" name="quantity" value="1" maxlength="4" size="10" type="text">
						</div>

						<div style="margin: 20px 0 10px 0;; text-align: center;">
							<a href="javascript:void (0);" onclick="addCart()"> <input style="background: url('./images/product.gif') no-repeat scroll 0 -600px rgba(0, 0, 0, 0); height: 36px; width: 127px;" value="加入购物车" type="button"></a> &nbsp;收藏商品
						</div>
					</div>
                    <div><a href="${pageContext.request.contextPath}/product?method=productByCid&cid=${cid}&currentPage=${currentPage}">返回商品列表</a> </div>
				</div>
			</div>
			<div class="clear"></div>
			<div style="width: 950px; margin: 0 auto;">
			<div
				style="background-color: #d3d3d3; width: 930px; padding: 10px 10px; margin: 10px 0 10px 0;">
				<strong>商品介绍</strong>
			</div>

			<div>
				<img
					src="${pageContext.request.contextPath}/${product.pimage}">
				<br>
				<h4>${product.pdesc}</h4>
			</div>

		</div>

		<div style="width: 950px; margin: 0 auto;">
			<div
				style="background-color: #d3d3d3; width: 930px; padding: 10px 10px; margin: 10px 0 10px 0;">
				<strong>商品评价</strong>
			</div>

			<div>
				<!-- 添加评价表单 -->
				<form action="${pageContext.request.contextPath}/productComment?method=addProductComment" method="post">
					<input type="hidden" name="pid" value="${product.pid}">
					<input type="hidden" name="uid" value="${sessionScope.user.uid}">
					<div class="form-group">
						<label for="content">评价内容：</label>
						<textarea name="content" id="content" rows="5" cols="50" required></textarea>
					</div>
					<div class="form-group">
						<label for="score">评分：</label>
						<input type="number" name="score" id="score" min="1" max="5" required>
					</div>
					<button type="submit" class="btn btn-primary">提交评价</button>
				</form>
				<br>

				<!-- 评价列表 -->
				<c:forEach items="${productComments}" var="comment">
					<div class="comment">
						<div class="comment-header">
							<span class="user">${comment.uid}</span>
							<span class="score">评分：${comment.score}</span>
							<span class="time">${comment.createTime}</span>
						</div>
						<div class="comment-content">
							${comment.content}
						</div>
						<div class="comment-actions">
							<a href="${pageContext.request.contextPath}/commentLike?method=addCommentLike&cid=${comment.cid}&uid=${sessionScope.user.uid}&pid=${product.pid}">点赞</a>
							<a href="${pageContext.request.contextPath}/commentReply?method=addCommentReply&cid=${comment.cid}&uid=${sessionScope.user.uid}&pid=${product.pid}">回复</a>
						</div>
						<!-- 回复列表 -->
						<c:forEach items="${commentReplies}" var="reply">
							<div class="reply">
								<div class="reply-header">
									<span class="user">${reply.uid}</span>
									<span class="time">${reply.createTime}</span>
								</div>
								<div class="reply-content">
									${reply.content}
								</div>
							</div>
						</c:forEach>
					</div>
				</c:forEach>
			</div>

		</div>

		</div>
	</div>


	<!-- 引入footer.jsp -->
	<jsp:include page="/lwj-footer.jsp"></jsp:include>

</body>

</html>