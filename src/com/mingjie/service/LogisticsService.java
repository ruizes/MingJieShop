package com.mingjie.service;

import com.mingjie.domain.Logistics;

public interface LogisticsService {
    void addLogistics(Logistics logistics);
    void deleteLogistics(String lid);
    void deleteLogisticsByOid(String oid);
    void updateLogistics(Logistics logistics);
    Logistics getLogisticsById(String lid);
    Logistics getLogisticsByOid(String oid);
}