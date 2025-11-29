package com.mingjie.web.servlet;

import com.mingjie.domain.CommentImage;
import com.mingjie.service.CommentImageService;
import com.mingjie.service.impl.CommentImageServiceImpl;
import com.mingjie.utils.CommonsUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@WebServlet("/commentImage")
public class CommentImageServlet extends BaseServlet {

    private CommentImageService commentImageService = new CommentImageServiceImpl();

    public void addCommentImage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cid = request.getParameter("cid");
        String imageUrl = request.getParameter("imageUrl");

        CommentImage commentImage = new CommentImage();
        commentImage.setId(CommonsUtils.getUUID());
        commentImage.setCid(cid);
        commentImage.setImageUrl(imageUrl);
        commentImage.setCreateTime(new Date());

        commentImageService.addCommentImage(commentImage);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + request.getParameter("pid"));
    }

    public void deleteCommentImage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = request.getParameter("id");
        String pid = request.getParameter("pid");

        commentImageService.deleteCommentImageById(id);

        response.sendRedirect(request.getContextPath() + "/product?method=findProductById&pid=" + pid);
    }
}