package com.mingjie.dao.impl;

import com.mingjie.dao.CommentLikeDao;
import com.mingjie.domain.CommentLike;
import com.mingjie.utils.DataSourceUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class CommentLikeDaoImpl implements CommentLikeDao {

    @Override
    public void addCommentLike(CommentLike commentLike) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "INSERT INTO comment_like (id, cid, uid, create_time) VALUES (?, ?, ?, ?)";
        try {
            runner.update(sql, commentLike.getId(), commentLike.getCid(), commentLike.getUid(), commentLike.getCreateTime());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCommentLike(String id) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM comment_like WHERE id = ?";
        try {
            runner.update(sql, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCommentLikesByCid(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM comment_like WHERE cid = ?";
        try {
            runner.update(sql, cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCommentLikesByUid(String uid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM comment_like WHERE uid = ?";
        try {
            runner.update(sql, uid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public CommentLike getCommentLikeByCidAndUid(String cid, String uid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM comment_like WHERE cid = ? AND uid = ?";
        try {
            return runner.query(sql, new BeanHandler<>(CommentLike.class), cid, uid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getCommentLikeCountByCid(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT COUNT(*) FROM comment_like WHERE cid = ?";
        try {
            return runner.query(sql, new org.apache.commons.dbutils.handlers.ScalarHandler<Integer>(), cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}