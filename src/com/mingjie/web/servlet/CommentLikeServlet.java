package com.mingjie.web.servlet;

import com.mingjie.domain.CommentLike;
import com.mingjie.service.CommentLikeService;
import com.mingjie.service.impl.CommentLikeServiceImpl;
import com.mingjie.utils.CommonsUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@WebServlet("/commentLike")
public class CommentLikeServlet extends BaseServlet {

    private CommentLikeService commentLikeService = new CommentLikeServiceImpl();

    public void addCommentLike(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cid = request.getParameter("cid");
        String uid = request.getParameter("uid");

        CommentLike commentLike = new CommentLike();
        commentLike.setId(CommonsUtils.getUUID());
        commentLike.setCid(cid);
        commentLike.setUid(uid);
        commentLike.setCreateTime(new Date());

        commentLikeService.addCommentLike(commentLike);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + request.getParameter("pid"));
    }

    public void deleteCommentLike(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = request.getParameter("id");
        String pid = request.getParameter("pid");

        commentLikeService.deleteCommentLike(id);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + pid);
    }
}