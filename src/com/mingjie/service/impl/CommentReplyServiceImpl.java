package com.mingjie.service.impl;

import com.mingjie.dao.CommentReplyDao;
import com.mingjie.dao.impl.CommentReplyDaoImpl;
import com.mingjie.domain.CommentReply;
import com.mingjie.service.CommentReplyService;

import java.util.List;

public class CommentReplyServiceImpl implements CommentReplyService {

    private CommentReplyDao commentReplyDao = new CommentReplyDaoImpl();

    @Override
    public void addCommentReply(CommentReply commentReply) {
        commentReplyDao.addCommentReply(commentReply);
    }

    @Override
    public void deleteCommentReply(String rid) {
        commentReplyDao.deleteCommentReply(rid);
    }

    @Override
    public void updateCommentReply(CommentReply commentReply) {
        commentReplyDao.updateCommentReply(commentReply);
    }

    @Override
    public CommentReply getCommentReplyById(String rid) {
        return commentReplyDao.getCommentReplyById(rid);
    }

    @Override
    public List<CommentReply> getCommentRepliesByCid(String cid) {
        return commentReplyDao.getCommentRepliesByCid(cid);
    }

    @Override
    public int getCommentReplyCountByCid(String cid) {
        return commentReplyDao.getCommentReplyCountByCid(cid);
    }
}