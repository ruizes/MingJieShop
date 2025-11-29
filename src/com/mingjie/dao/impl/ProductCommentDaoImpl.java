package com.mingjie.dao.impl;

import com.mingjie.dao.ProductCommentDao;
import com.mingjie.domain.ProductComment;
import com.mingjie.utils.DataSourceUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class ProductCommentDaoImpl implements ProductCommentDao {

    @Override
    public void addProductComment(ProductComment productComment) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "INSERT INTO product_comment (cid, pid, uid, content, score, create_time, update_time) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            runner.update(sql, productComment.getCid(), productComment.getPid(), productComment.getUid(), productComment.getContent(), productComment.getScore(), productComment.getCreateTime(), productComment.getUpdateTime());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteProductComment(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM product_comment WHERE cid = ?";
        try {
            runner.update(sql, cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateProductComment(ProductComment productComment) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "UPDATE product_comment SET content = ?, score = ?, update_time = ? WHERE cid = ?";
        try {
            runner.update(sql, productComment.getContent(), productComment.getScore(), productComment.getUpdateTime(), productComment.getCid());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductComment getProductCommentById(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM product_comment WHERE cid = ?";
        try {
            return runner.query(sql, new BeanHandler<>(ProductComment.class), cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductComment> getProductCommentsByPid(String pid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM product_comment WHERE pid = ? ORDER BY create_time DESC";
        try {
            return runner.query(sql, new BeanListHandler<>(ProductComment.class), pid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductComment> getProductCommentsByPidAndScore(String pid, int score) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM product_comment WHERE pid = ? AND score = ? ORDER BY create_time DESC";
        try {
            return runner.query(sql, new BeanListHandler<>(ProductComment.class), pid, score);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getProductCommentCountByPid(String pid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT COUNT(*) FROM product_comment WHERE pid = ?";
        try {
            return runner.query(sql, new org.apache.commons.dbutils.handlers.ScalarHandler<Integer>(), pid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getProductCommentCountByPidAndScore(String pid, int score) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT COUNT(*) FROM product_comment WHERE pid = ? AND score = ?";
        try {
            return runner.query(sql, new org.apache.commons.dbutils.handlers.ScalarHandler<Integer>(), pid, score);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}