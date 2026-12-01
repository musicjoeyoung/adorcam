package com.xm.adorcam.entity.resp;

/* JADX INFO: loaded from: classes2.dex */
public class RespLayoutInfo {
    private long index;
    private String sn;

    public String getSn() {
        return this.sn;
    }

    public void setSn(String str) {
        this.sn = str;
    }

    public long getIndex() {
        return this.index;
    }

    public void setIndex(long j) {
        this.index = j;
    }

    public String toString() {
        return "RespLayoutInfo[sn = " + this.sn + ", index = " + this.index + "]";
    }
}
