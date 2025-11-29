package com.mingjie.service;

import com.mingjie.domain.CommentImage;

import java.util.List;

public interface CommentImageService {
    void addCommentImage(CommentImage commentImage);
    void deleteCommentImageById(String id);
    void deleteCommentImagesByCid(String cid);
    List<CommentImage> getCommentImagesByCid(String cid);
}