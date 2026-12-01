package com.xm.adorcam.entity.resp;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class RespDevVerInfo implements Serializable {
    private long build_date;
    private String compile;
    private boolean latest;
    private String model;
    private String ota_type;
    private int sub_Type;
    private String version;

    public String getModel() {
        return this.model;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public String getCompile() {
        return this.compile;
    }

    public void setCompile(String str) {
        this.compile = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getOta_type() {
        return this.ota_type;
    }

    public void setOta_type(String str) {
        this.ota_type = str;
    }

    public int getSub_Type() {
        return this.sub_Type;
    }

    public void setSub_Type(int i) {
        this.sub_Type = i;
    }

    public long getBuild_date() {
        return this.build_date;
    }

    public void setBuild_date(long j) {
        this.build_date = j;
    }

    public boolean isLatest() {
        return this.latest;
    }

    public void setLatest(boolean z) {
        this.latest = z;
    }
}
