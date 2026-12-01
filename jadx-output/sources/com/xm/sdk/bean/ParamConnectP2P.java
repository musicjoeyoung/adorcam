package com.xm.sdk.bean;

/* JADX INFO: loaded from: classes2.dex */
public class ParamConnectP2P {
    private int b;
    private String c;
    private byte a = 126;
    private String d = "";

    public byte getConnectMode() {
        return this.a;
    }

    public String getRegion() {
        return this.d;
    }

    public String getServiceString() {
        return this.c;
    }

    public int getUdpPort() {
        return this.b;
    }

    public void setConnectMode(byte b) {
        this.a = b;
    }

    public void setRegion(String str) {
        this.d = str;
    }

    public void setServiceString(String str) {
        this.c = str;
    }

    public void setUdpPort(int i) {
        this.b = i;
    }

    public String toString() {
        return "ParamConnectP2P{connectMode=" + ((int) this.a) + ", udpPort=" + this.b + ", serviceString='" + this.c + "', region='" + this.d + "'}";
    }
}
