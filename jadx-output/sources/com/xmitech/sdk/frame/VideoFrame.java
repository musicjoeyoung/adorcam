package com.xmitech.sdk.frame;

/* JADX INFO: loaded from: classes2.dex */
public class VideoFrame {
    private byte[] a;
    private int b;
    private int c;
    private long d;
    private int e;

    public byte[] getBuff() {
        return this.a;
    }

    public int getFrameModel() {
        return this.e;
    }

    public int getFrameRate() {
        return this.c;
    }

    public long getFrameTimeStamp() {
        return this.d;
    }

    public int getFrameType() {
        return this.b;
    }

    public void setBuff(byte[] bArr) {
        this.a = bArr;
    }

    public void setFrameModel(int i) {
        this.e = i;
    }

    public void setFrameRate(int i) {
        this.c = i;
    }

    public void setFrameTimeStamp(long j) {
        this.d = j;
    }

    public void setFrameType(int i) {
        this.b = i;
    }
}
