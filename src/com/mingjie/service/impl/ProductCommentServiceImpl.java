package com.mingjie.service.impl;

import com.mingjie.dao.ProductCommentDao;
import com.mingjie.dao.impl.ProductCommentDaoImpl;
import com.mingjie.domain.ProductComment;
import com.mingjie.service.ProductCommentService;

import java.util.List;

public class ProductCommentServiceImpl implements ProductCommentService {

    private ProductCommentDao productCommentDao = new ProductCommentDaoImpl();

    @Override
    public void addProductComment(ProductComment productComment) {
        productCommentDao.addProductComment(productComment);
    }

    @Override
    public void deleteProductComment(String cid) {
        productCommentDao.deleteProductComment(cid);
    }

    @Override
    public void updateProductComment(ProductComment productComment) {
        productCommentDao.updateProductComment(productComment);
    }

    @Override
    public ProductComment getProductCommentById(String cid) {
        return productCommentDao.getProductCommentById(cid);
    }

    @Override
    public List<ProductComment> getProductCommentsByPid(String pid) {
        return productCommentDao.getProductCommentsByPid(pid);
    }

    @Override
    public List<ProductComment> getProductCommentsByPidAndScore(String pid, int score) {
        return productCommentDao.getProductCommentsByPidAndScore(pid, score);
    }

    @Override
    public int getProductCommentCountByPid(String pid) {
        return productCommentDao.getProductCommentCountByPid(pid);
    }

    @Override
    public int getProductCommentCountByPidAndScore(String pid, int score) {
        return productCommentDao.getProductCommentCountByPidAndScore(pid, score);
    }
}