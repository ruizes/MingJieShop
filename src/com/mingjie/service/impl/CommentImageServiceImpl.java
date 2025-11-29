package com.mingjie.service.impl;

import com.mingjie.dao.CommentImageDao;
import com.mingjie.dao.impl.CommentImageDaoImpl;
import com.mingjie.domain.CommentImage;
import com.mingjie.service.CommentImageService;

import java.util.List;

public class CommentImageServiceImpl implements CommentImageService {

    private CommentImageDao commentImageDao = new CommentImageDaoImpl();

    @Override
    public void addCommentImage(CommentImage commentImage) {
        commentImageDao.addCommentImage(commentImage);
    }

    @Override
    public void deleteCommentImageById(String id) {
        commentImageDao.deleteCommentImageById(id);
    }

    @Override
    public void deleteCommentImagesByCid(String cid) {
        commentImageDao.deleteCommentImagesByCid(cid);
    }

    @Override
    public List<CommentImage> getCommentImagesByCid(String cid) {
        return commentImageDao.getCommentImagesByCid(cid);
    }
}