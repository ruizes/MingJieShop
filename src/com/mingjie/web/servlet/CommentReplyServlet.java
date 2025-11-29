package com.mingjie.web.servlet;

import com.mingjie.domain.CommentReply;
import com.mingjie.service.CommentReplyService;
import com.mingjie.service.impl.CommentReplyServiceImpl;
import com.mingjie.utils.CommonsUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@WebServlet("/commentReply")
public class CommentReplyServlet extends BaseServlet {

    private CommentReplyService commentReplyService = new CommentReplyServiceImpl();

    public void addCommentReply(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cid = request.getParameter("cid");
        String uid = request.getParameter("uid");
        String content = request.getParameter("content");

        CommentReply commentReply = new CommentReply();
        commentReply.setRid(CommonsUtils.getUUID());
        commentReply.setCid(cid);
        commentReply.setUid(uid);
        commentReply.setContent(content);
        commentReply.setCreateTime(new Date());
        commentReply.setUpdateTime(new Date());

        commentReplyService.addCommentReply(commentReply);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + request.getParameter("pid"));
    }

    public void deleteCommentReply(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String rid = request.getParameter("rid");
        String pid = request.getParameter("pid");

        commentReplyService.deleteCommentReply(rid);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + pid);
    }

    public void updateCommentReply(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String rid = request.getParameter("rid");
        String content = request.getParameter("content");

        CommentReply commentReply = commentReplyService.getCommentReplyById(rid);
        commentReply.setContent(content);
        commentReply.setUpdateTime(new Date());

        commentReplyService.updateCommentReply(commentReply);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + request.getParameter("pid"));
    }
}