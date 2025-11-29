package com.mingjie.dao;

import com.mingjie.domain.CommentReply;

import java.util.List;

public interface CommentReplyDao {
    void addCommentReply(CommentReply commentReply);
    void deleteCommentReply(String rid);
    void deleteCommentRepliesByCid(String cid);
    void deleteCommentRepliesByUid(String uid);
    void updateCommentReply(CommentReply commentReply);
    CommentReply getCommentReplyById(String rid);
    List<CommentReply> getCommentRepliesByCid(String cid);
    int getCommentReplyCountByCid(String cid);
}