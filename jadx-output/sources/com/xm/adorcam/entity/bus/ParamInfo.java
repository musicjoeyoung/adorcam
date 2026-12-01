package com.xm.adorcam.entity.bus;

/* JADX INFO: loaded from: classes2.dex */
public class ParamInfo {
    private String cameraSn;
    private int channel;
    private String deviceDid;
    private String deviceSn;

    public String getDeviceDid() {
        return this.deviceDid;
    }

    public void setDeviceDid(String str) {
        this.deviceDid = str;
    }

    public String getCameraSn() {
        return this.cameraSn;
    }

    public void setCameraSn(String str) {
        this.cameraSn = str;
    }

    public int getChannel() {
        return this.channel;
    }

    public void setChannel(int i) {
        this.channel = i;
    }

    public String getDeviceSn() {
        return this.deviceSn;
    }

    public void setDeviceSn(String str) {
        this.deviceSn = str;
    }
}
