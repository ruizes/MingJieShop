package com.mingjie.service.impl;

import com.mingjie.dao.LogisticsDao;
import com.mingjie.dao.impl.LogisticsDaoImpl;
import com.mingjie.domain.Logistics;
import com.mingjie.service.LogisticsService;

public class LogisticsServiceImpl implements LogisticsService {

    private LogisticsDao logisticsDao = new LogisticsDaoImpl();

    @Override
    public void addLogistics(Logistics logistics) {
        logisticsDao.addLogistics(logistics);
    }

    @Override
    public void deleteLogistics(String lid) {
        logisticsDao.deleteLogistics(lid);
    }

    @Override
    public void deleteLogisticsByOid(String oid) {
        logisticsDao.deleteLogisticsByOid(oid);
    }

    @Override
    public void updateLogistics(Logistics logistics) {
        logisticsDao.updateLogistics(logistics);
    }

    @Override
    public Logistics getLogisticsById(String lid) {
        return logisticsDao.getLogisticsById(lid);
    }

    @Override
    public Logistics getLogisticsByOid(String oid) {
        return logisticsDao.getLogisticsByOid(oid);
    }
}