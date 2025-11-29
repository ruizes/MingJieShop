package com.mingjie.service;

import com.mingjie.domain.LogisticsPush;

public interface LogisticsPushService {
    void addLogisticsPush(LogisticsPush logisticsPush);
    void deleteLogisticsPush(String pid);
    void deleteLogisticsPushesByLid(String lid);
    void deleteLogisticsPushesByUid(String uid);
    void updateLogisticsPush(LogisticsPush logisticsPush);
    LogisticsPush getLogisticsPushById(String pid);
    LogisticsPush getLogisticsPushByLidAndUid(String lid, String uid);
}