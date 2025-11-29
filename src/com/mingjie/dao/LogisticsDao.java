package com.mingjie.dao;

import com.mingjie.domain.Logistics;

public interface LogisticsDao {
    void addLogistics(Logistics logistics);
    void deleteLogistics(String lid);
    void deleteLogisticsByOid(String oid);
    void updateLogistics(Logistics logistics);
    Logistics getLogisticsById(String lid);
    Logistics getLogisticsByOid(String oid);
}