package com.mingjie.dao;

import com.mingjie.domain.CommentImage;

import java.util.List;

public interface CommentImageDao {
    void addCommentImage(CommentImage commentImage);
    void deleteCommentImageById(String id);
    void deleteCommentImagesByCid(String cid);
    List<CommentImage> getCommentImagesByCid(String cid);
}