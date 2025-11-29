package com.mingjie.dao.impl;

import com.mingjie.dao.LogisticsPushDao;
import com.mingjie.domain.LogisticsPush;
import com.mingjie.utils.DataSourceUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class LogisticsPushDaoImpl implements LogisticsPushDao {

    @Override
    public void addLogisticsPush(LogisticsPush logisticsPush) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "INSERT INTO logistics_push (pid, lid, uid, push_status, push_time) VALUES (?, ?, ?, ?, ?)";
        try {
            runner.update(sql, logisticsPush.getPid(), logisticsPush.getLid(), logisticsPush.getUid(), logisticsPush.getPushStatus(), logisticsPush.getPushTime());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteLogisticsPush(String pid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM logistics_push WHERE pid = ?";
        try {
            runner.update(sql, pid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteLogisticsPushByLid(String lid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM logistics_push WHERE lid = ?";
        try {
            runner.update(sql, lid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteLogisticsPushByUid(String uid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM logistics_push WHERE uid = ?";
        try {
            runner.update(sql, uid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateLogisticsPush(LogisticsPush logisticsPush) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "UPDATE logistics_push SET push_status = ?, push_time = ? WHERE pid = ?";
        try {
            runner.update(sql, logisticsPush.getPushStatus(), logisticsPush.getPushTime(), logisticsPush.getPid());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public LogisticsPush getLogisticsPushById(String pid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM logistics_push WHERE pid = ?";
        try {
            return runner.query(sql, new BeanHandler<>(LogisticsPush.class), pid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public LogisticsPush getLogisticsPushByLidAndUid(String lid, String uid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM logistics_push WHERE lid = ? AND uid = ?";
        try {
            return runner.query(sql, new BeanHandler<>(LogisticsPush.class), lid, uid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}