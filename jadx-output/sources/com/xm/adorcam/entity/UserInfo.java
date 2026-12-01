package com.xm.adorcam.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class UserInfo implements Serializable {
    private long avatarTime;
    private String region;
    private String userId;
    private String userName;
    private long uuid;

    public String getRegion() {
        return this.region;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public long getUuid() {
        return this.uuid;
    }

    public void setUuid(long j) {
        this.uuid = j;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public long getAvatarTime() {
        return this.avatarTime;
    }

    public void setAvatarTime(long j) {
        this.avatarTime = j;
    }

    public String toString() {
        return "UserInfo{userId='" + this.userId + "', userName='" + this.userName + "', avatarTime=" + this.avatarTime + '}';
    }
}
