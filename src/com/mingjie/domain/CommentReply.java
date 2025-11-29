package com.mingjie.domain;

import java.util.Date;

public class CommentReply {
    private String rid;
    private String cid;
    private String uid;
    private String content;
    private Date createTime;
    private Date updateTime;

    public CommentReply() {
    }

    public CommentReply(String rid, String cid, String uid, String content, Date createTime, Date updateTime) {
        this.rid = rid;
        this.cid = cid;
        this.uid = uid;
        this.content = content;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public String getRid() {
        return rid;
    }

    public void setRid(String rid) {
        this.rid = rid;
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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