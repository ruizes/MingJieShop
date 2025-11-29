package com.mingjie.domain;

import java.util.Date;

public class Logistics {
    private String lid;
    private String oid;
    private String logisticsCompany;
    private String logisticsNo;
    private String logisticsStatus;
    private String logisticsInfo;
    private Date createTime;
    private Date updateTime;

    public Logistics() {
    }

    public Logistics(String lid, String oid, String logisticsCompany, String logisticsNo, String logisticsStatus, String logisticsInfo, Date createTime, Date updateTime) {
        this.lid = lid;
        this.oid = oid;
        this.logisticsCompany = logisticsCompany;
        this.logisticsNo = logisticsNo;
        this.logisticsStatus = logisticsStatus;
        this.logisticsInfo = logisticsInfo;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public String getLid() {
        return lid;
    }

    public void setLid(String lid) {
        this.lid = lid;
    }

    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
    }

    public String getLogisticsCompany() {
        return logisticsCompany;
    }

    public void setLogisticsCompany(String logisticsCompany) {
        this.logisticsCompany = logisticsCompany;
    }

    public String getLogisticsNo() {
        return logisticsNo;
    }

    public void setLogisticsNo(String logisticsNo) {
        this.logisticsNo = logisticsNo;
    }

    public String getLogisticsStatus() {
        return logisticsStatus;
    }

    public void setLogisticsStatus(String logisticsStatus) {
        this.logisticsStatus = logisticsStatus;
    }

    public String getLogisticsInfo() {
        return logisticsInfo;
    }

    public void setLogisticsInfo(String logisticsInfo) {
        this.logisticsInfo = logisticsInfo;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}