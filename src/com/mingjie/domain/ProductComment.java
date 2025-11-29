package com.mingjie.domain;

import java.util.Date;

public class ProductComment {
    private String cid;
    private String pid;
    private String uid;
    private String content;
    private int score;
    private Date createTime;
    private Date updateTime;

    public ProductComment() {
    }

    public ProductComment(String cid, String pid, String uid, String content, int score, Date createTime, Date updateTime) {
        this.cid = cid;
        this.pid = pid;
        this.uid = uid;
        this.content = content;
        this.score = score;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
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