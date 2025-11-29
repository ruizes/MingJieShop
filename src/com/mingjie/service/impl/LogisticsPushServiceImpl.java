package com.mingjie.service.impl;

import com.mingjie.dao.LogisticsPushDao;
import com.mingjie.dao.impl.LogisticsPushDaoImpl;
import com.mingjie.domain.LogisticsPush;
import com.mingjie.service.LogisticsPushService;

public class LogisticsPushServiceImpl implements LogisticsPushService {

    private LogisticsPushDao logisticsPushDao = new LogisticsPushDaoImpl();

    @Override
    public void addLogisticsPush(LogisticsPush logisticsPush) {
        logisticsPushDao.addLogisticsPush(logisticsPush);
    }

    @Override
    public void deleteLogisticsPush(String pid) {
        logisticsPushDao.deleteLogisticsPush(pid);
    }

    @Override
    public void deleteLogisticsPushesByLid(String lid) {
        logisticsPushDao.deleteLogisticsPushesByLid(lid);
    }

    @Override
    public void deleteLogisticsPushesByUid(String uid) {
        logisticsPushDao.deleteLogisticsPushesByUid(uid);
    }

    @Override
    public void updateLogisticsPush(LogisticsPush logisticsPush) {
        logisticsPushDao.updateLogisticsPush(logisticsPush);
    }

    @Override
    public LogisticsPush getLogisticsPushById(String pid) {
        return logisticsPushDao.getLogisticsPushById(pid);
    }

    @Override
    public LogisticsPush getLogisticsPushByLidAndUid(String lid, String uid) {
        return logisticsPushDao.getLogisticsPushByLidAndUid(lid, uid);
    }
}