package com.xm.sdk.bean.p2p;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private long a;
    private long b;
    private int c;
    private int d;
    private int e;
    private long f;
    private int g;

    public int a() {
        return this.c;
    }

    public void a(int i) {
        this.c = i;
    }

    public void a(long j) {
        this.f = j;
    }

    public int b() {
        return this.d;
    }

    public void b(int i) {
        this.d = i;
    }

    public void b(long j) {
        this.a = j;
    }

    public int c() {
        return this.e;
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(int i) {
        this.g = i;
    }

    public String toString() {
        return "VideoRateInfo{firstTime=" + this.a + ", lastTime=" + this.b + ", avgFrameRate=" + this.c + ", maxFrameRate=" + this.d + ", mixFrameRate=" + this.e + ", avgVideoSpeed=" + this.f + ", videoPacketLoss=" + this.g + '}';
    }
}
