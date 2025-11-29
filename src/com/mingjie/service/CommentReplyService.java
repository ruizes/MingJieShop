package com.mingjie.service;

import com.mingjie.domain.CommentReply;

import java.util.List;

public interface CommentReplyService {
    void addCommentReply(CommentReply commentReply);
    void deleteCommentReply(String rid);
    void updateCommentReply(CommentReply commentReply);
    CommentReply getCommentReplyById(String rid);
    List<CommentReply> getCommentRepliesByCid(String cid);
    int getCommentReplyCountByCid(String cid);
}