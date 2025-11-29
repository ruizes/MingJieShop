package com.mingjie.dao;

import com.mingjie.domain.LogisticsPush;

public interface LogisticsPushDao {
    void addLogisticsPush(LogisticsPush logisticsPush);
    void deleteLogisticsPush(String pid);
    void deleteLogisticsPushByLid(String lid);
    void deleteLogisticsPushByUid(String uid);
    void updateLogisticsPush(LogisticsPush logisticsPush);
    LogisticsPush getLogisticsPushById(String pid);
    LogisticsPush getLogisticsPushByLidAndUid(String lid, String uid);
}