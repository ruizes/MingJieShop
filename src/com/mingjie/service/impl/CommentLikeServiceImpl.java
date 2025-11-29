package com.mingjie.service.impl;

import com.mingjie.dao.CommentLikeDao;
import com.mingjie.dao.impl.CommentLikeDaoImpl;
import com.mingjie.domain.CommentLike;
import com.mingjie.service.CommentLikeService;

public class CommentLikeServiceImpl implements CommentLikeService {

    private CommentLikeDao commentLikeDao = new CommentLikeDaoImpl();

    @Override
    public void addCommentLike(CommentLike commentLike) {
        commentLikeDao.addCommentLike(commentLike);
    }

    @Override
    public void deleteCommentLike(String id) {
        commentLikeDao.deleteCommentLike(id);
    }

    @Override
    public void deleteCommentLikesByCid(String cid) {
        commentLikeDao.deleteCommentLikesByCid(cid);
    }

    @Override
    public void deleteCommentLikesByUid(String uid) {
        commentLikeDao.deleteCommentLikesByUid(uid);
    }

    @Override
    public CommentLike getCommentLikeByCidAndUid(String cid, String uid) {
        return commentLikeDao.getCommentLikeByCidAndUid(cid, uid);
    }

    @Override
    public int getCommentLikeCountByCid(String cid) {
        return commentLikeDao.getCommentLikeCountByCid(cid);
    }
}