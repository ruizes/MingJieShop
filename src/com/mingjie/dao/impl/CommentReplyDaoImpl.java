package com.mingjie.dao.impl;

import com.mingjie.dao.CommentReplyDao;
import com.mingjie.domain.CommentReply;
import com.mingjie.utils.DataSourceUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class CommentReplyDaoImpl implements CommentReplyDao {

    @Override
    public void addCommentReply(CommentReply commentReply) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "INSERT INTO comment_reply (rid, cid, uid, content, create_time, update_time) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            runner.update(sql, commentReply.getRid(), commentReply.getCid(), commentReply.getUid(), commentReply.getContent(), commentReply.getCreateTime(), commentReply.getUpdateTime());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCommentReply(String rid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM comment_reply WHERE rid = ?";
        try {
            runner.update(sql, rid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCommentRepliesByCid(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM comment_reply WHERE cid = ?";
        try {
            runner.update(sql, cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCommentRepliesByUid(String uid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM comment_reply WHERE uid = ?";
        try {
            runner.update(sql, uid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateCommentReply(CommentReply commentReply) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "UPDATE comment_reply SET content = ?, update_time = ? WHERE rid = ?";
        try {
            runner.update(sql, commentReply.getContent(), commentReply.getUpdateTime(), commentReply.getRid());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public CommentReply getCommentReplyById(String rid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM comment_reply WHERE rid = ?";
        try {
            return runner.query(sql, new BeanHandler<>(CommentReply.class), rid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<CommentReply> getCommentRepliesByCid(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM comment_reply WHERE cid = ? ORDER BY create_time DESC";
        try {
            return runner.query(sql, new BeanListHandler<>(CommentReply.class), cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getCommentReplyCountByCid(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT COUNT(*) FROM comment_reply WHERE cid = ?";
        try {
            return runner.query(sql, new org.apache.commons.dbutils.handlers.ScalarHandler<Integer>(), cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}