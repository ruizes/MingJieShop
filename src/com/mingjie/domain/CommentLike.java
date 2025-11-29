package com.mingjie.domain;

import java.util.Date;

public class CommentLike {
    private String id;
    private String cid;
    private String uid;
    private Date createTime;

    public CommentLike() {
    }

    public CommentLike(String id, String cid, String uid, Date createTime) {
        this.id = id;
        this.cid = cid;
        this.uid = uid;
        this.createTime = createTime;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}