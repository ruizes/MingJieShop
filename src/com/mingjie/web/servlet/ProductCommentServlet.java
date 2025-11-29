package com.mingjie.web.servlet;

import com.mingjie.domain.ProductComment;
import com.mingjie.service.ProductCommentService;
import com.mingjie.service.impl.ProductCommentServiceImpl;
import com.mingjie.utils.CommonsUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet("/productComment")
public class ProductCommentServlet extends BaseServlet {

    private ProductCommentService productCommentService = new ProductCommentServiceImpl();

    public void addProductComment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pid = request.getParameter("pid");
        String uid = request.getParameter("uid");
        String content = request.getParameter("content");
        int score = Integer.parseInt(request.getParameter("score"));

        ProductComment productComment = new ProductComment();
        productComment.setCid(CommonsUtils.getUUID());
        productComment.setPid(pid);
        productComment.setUid(uid);
        productComment.setContent(content);
        productComment.setScore(score);
        productComment.setCreateTime(new Date());
        productComment.setUpdateTime(new Date());

        productCommentService.addProductComment(productComment);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + pid);
    }

    public void deleteProductComment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cid = request.getParameter("cid");
        String pid = request.getParameter("pid");

        productCommentService.deleteProductComment(cid);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + pid);
    }

    public void updateProductComment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cid = request.getParameter("cid");
        String content = request.getParameter("content");
        int score = Integer.parseInt(request.getParameter("score"));

        ProductComment productComment = productCommentService.getProductCommentById(cid);
        productComment.setContent(content);
        productComment.setScore(score);
        productComment.setUpdateTime(new Date());

        productCommentService.updateProductComment(productComment);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + productComment.getPid());
    }

    public void getProductCommentById(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cid = request.getParameter("cid");

        ProductComment productComment = productCommentService.getProductCommentById(cid);

        request.setAttribute("productComment", productComment);
        request.getRequestDispatcher("/product_comment_info.jsp").forward(request, response);
    }

    public void getProductCommentsByPid(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pid = request.getParameter("pid");

        List<ProductComment> productComments = productCommentService.getProductCommentsByPid(pid);

        request.setAttribute("productComments", productComments);
        request.getRequestDispatcher("/product_comment_list.jsp").forward(request, response);
    }
}