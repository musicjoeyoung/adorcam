package com.xmitech.sdk.frame;

/* JADX INFO: loaded from: classes2.dex */
public class FrameAV {
    private byte[] a;
    private int b;
    private int c;
    private long d;
    private int e;
    private int f;

    public byte[] getFrameData() {
        return this.a;
    }

    public int getFrameModel() {
        return this.b;
    }

    public int getFrameRate() {
        return this.c;
    }

    public long getFrameTimeStamp() {
        return this.d;
    }

    public int getFrameType() {
        return this.e;
    }

    public int getSampleRate() {
        return this.f;
    }

    public void setFrameData(byte[] bArr) {
        this.a = bArr;
    }

    public void setFrameModel(int i) {
        this.b = i;
    }

    public void setFrameRate(int i) {
        this.c = i;
    }

    public void setFrameTimeStamp(long j) {
        this.d = j;
    }

    public void setFrameType(int i) {
        this.e = i;
    }

    public void setSampleRate(int i) {
        this.f = i;
    }
}
