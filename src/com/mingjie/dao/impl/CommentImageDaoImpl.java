package com.mingjie.dao.impl;

import com.mingjie.dao.CommentImageDao;
import com.mingjie.domain.CommentImage;
import com.mingjie.utils.DataSourceUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class CommentImageDaoImpl implements CommentImageDao {

    @Override
    public void addCommentImage(CommentImage commentImage) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "INSERT INTO comment_image (id, cid, image_url, create_time) VALUES (?, ?, ?, ?)";
        try {
            runner.update(sql, commentImage.getId(), commentImage.getCid(), commentImage.getImageUrl(), commentImage.getCreateTime());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCommentImageById(String id) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM comment_image WHERE id = ?";
        try {
            runner.update(sql, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteCommentImagesByCid(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM comment_image WHERE cid = ?";
        try {
            runner.update(sql, cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<CommentImage> getCommentImagesByCid(String cid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM comment_image WHERE cid = ?";
        try {
            return runner.query(sql, new BeanListHandler<>(CommentImage.class), cid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}