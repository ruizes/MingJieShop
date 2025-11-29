package com.mingjie.domain;

import java.util.Date;

public class LogisticsPush {
    private String pid;
    private String lid;
    private String uid;
    private int pushStatus;
    private Date pushTime;

    public LogisticsPush() {
    }

    public LogisticsPush(String pid, String lid, String uid, int pushStatus, Date pushTime) {
        this.pid = pid;
        this.lid = lid;
        this.uid = uid;
        this.pushStatus = pushStatus;
        this.pushTime = pushTime;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getLid() {
        return lid;
    }

    public void setLid(String lid) {
        this.lid = lid;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public int getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(int pushStatus) {
        this.pushStatus = pushStatus;
    }

    public Date getPushTime() {
        return pushTime;
    }

    public void setPushTime(Date pushTime) {
        this.pushTime = pushTime;
    }
}