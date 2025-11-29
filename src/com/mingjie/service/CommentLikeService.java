package com.mingjie.service;

import com.mingjie.domain.CommentLike;

public interface CommentLikeService {
    void addCommentLike(CommentLike commentLike);
    void deleteCommentLike(String id);
    void deleteCommentLikesByCid(String cid);
    void deleteCommentLikesByUid(String uid);
    CommentLike getCommentLikeByCidAndUid(String cid, String uid);
    int getCommentLikeCountByCid(String cid);
}