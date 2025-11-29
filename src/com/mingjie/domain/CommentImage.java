package com.mingjie.domain;

import java.util.Date;

public class CommentImage {
    private String id;
    private String cid;
    private String imageUrl;
    private Date createTime;

    public CommentImage() {
    }

    public CommentImage(String id, String cid, String imageUrl, Date createTime) {
        this.id = id;
        this.cid = cid;
        this.imageUrl = imageUrl;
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

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}