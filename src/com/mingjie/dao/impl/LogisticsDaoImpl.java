package com.mingjie.dao.impl;

import com.mingjie.dao.LogisticsDao;
import com.mingjie.domain.Logistics;
import com.mingjie.utils.DataSourceUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class LogisticsDaoImpl implements LogisticsDao {

    @Override
    public void addLogistics(Logistics logistics) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "INSERT INTO logistics (lid, oid, logistics_company, logistics_no, logistics_status, logistics_info, create_time, update_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            runner.update(sql, logistics.getLid(), logistics.getOid(), logistics.getLogisticsCompany(), logistics.getLogisticsNo(), logistics.getLogisticsStatus(), logistics.getLogisticsInfo(), logistics.getCreateTime(), logistics.getUpdateTime());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteLogistics(String lid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM logistics WHERE lid = ?";
        try {
            runner.update(sql, lid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteLogisticsByOid(String oid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "DELETE FROM logistics WHERE oid = ?";
        try {
            runner.update(sql, oid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateLogistics(Logistics logistics) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "UPDATE logistics SET logistics_company = ?, logistics_no = ?, logistics_status = ?, logistics_info = ?, update_time = ? WHERE lid = ?";
        try {
            runner.update(sql, logistics.getLogisticsCompany(), logistics.getLogisticsNo(), logistics.getLogisticsStatus(), logistics.getLogisticsInfo(), logistics.getUpdateTime(), logistics.getLid());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Logistics getLogisticsById(String lid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM logistics WHERE lid = ?";
        try {
            return runner.query(sql, new BeanHandler<>(Logistics.class), lid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Logistics getLogisticsByOid(String oid) {
        QueryRunner runner = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "SELECT * FROM logistics WHERE oid = ?";
        try {
            return runner.query(sql, new BeanHandler<>(Logistics.class), oid);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}