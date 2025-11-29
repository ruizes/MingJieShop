package com.mingjie.service;

import com.mingjie.domain.ProductComment;

import java.util.List;

public interface ProductCommentService {
    void addProductComment(ProductComment productComment);
    void deleteProductComment(String cid);
    void updateProductComment(ProductComment productComment);
    ProductComment getProductCommentById(String cid);
    List<ProductComment> getProductCommentsByPid(String pid);
    List<ProductComment> getProductCommentsByPidAndScore(String pid, int score);
    int getProductCommentCountByPid(String pid);
    int getProductCommentCountByPidAndScore(String pid, int score);
}