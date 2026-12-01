package com.xm.sdk.interfaces.av;

import com.xm.sdk.log.XMLog;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    int[] a;
    int[] b;
    int[] c;
    long[] d;
    int e = 1;
    com.xm.sdk.bean.c f;
    com.xm.sdk.bean.c g;

    public e() {
        a();
    }

    private int a() {
        int i = this.e;
        this.a = new int[i];
        this.b = new int[i];
        this.c = new int[i];
        this.d = new long[i];
        for (int i2 = 0; i2 < this.e; i2++) {
            this.a[i2] = 0;
            this.b[i2] = 0;
            this.c[i2] = 0;
            this.d[i2] = -1;
        }
        b(0);
        return 0;
    }

    public int a(int i) {
        this.a[i] = 0;
        this.b[i] = 0;
        this.c[i] = 0;
        this.d[i] = -1;
        this.f.a();
        this.g.a();
        return 0;
    }

    public byte[] a(byte[] bArr, int i, int i2, int i3, long j, int i4) {
        try {
            long[] jArr = this.d;
            long j2 = jArr[i];
            if (j2 == -1) {
                if (i3 != 1) {
                    XMLog.log("AVAudioFilter", "wait first pack, channel= " + i + ",headCurpack=" + i3 + ",headTolpack=" + i2);
                    return null;
                }
                jArr[i] = j;
                this.c[i] = i2;
                this.b[i] = i3;
                if (this.f == null) {
                    this.f = new com.xm.sdk.bean.c(8192);
                    this.g = new com.xm.sdk.bean.c(8192);
                }
                this.f.a(bArr);
                int[] iArr = this.a;
                int i5 = iArr[i] + i4;
                iArr[i] = i5;
                if (this.b[i] == this.c[i]) {
                    byte[] bArrA = this.f.a(i5);
                    this.d[i] = -1;
                    this.c[i] = 0;
                    this.b[i] = 0;
                    this.a[i] = 0;
                    return bArrA;
                }
            } else {
                if (j != j2) {
                    XMLog.log("AVAudioFilter", "Frame lost, S[" + this.d[i] + "], C[" + j + "|" + i3 + "|" + i2 + "]");
                    if (i3 != 1) {
                        this.d[i] = -1;
                        this.c[i] = 0;
                        this.b[i] = 0;
                        this.a[i] = 0;
                    } else {
                        this.d[i] = j;
                        this.c[i] = i2;
                        this.b[i] = i3;
                        this.a[i] = 0;
                        this.f.a();
                        this.f.a(bArr);
                        int[] iArr2 = this.a;
                        int i6 = iArr2[i] + i4;
                        iArr2[i] = i6;
                        if (this.b[i] == this.c[i]) {
                            byte[] bArrA2 = this.f.a(i6);
                            this.d[i] = -1;
                            this.c[i] = 0;
                            this.b[i] = 0;
                            this.a[i] = 0;
                            return bArrA2;
                        }
                    }
                    return null;
                }
                if (i3 != this.b[i] + 1) {
                    XMLog.log("AVAudioFilter", "Package lost, S[" + this.d[i] + "|" + this.b[i] + "], C[" + j + "|" + i3 + "]frame_num=");
                    this.d[i] = -1;
                    this.c[i] = 0;
                    this.b[i] = 0;
                    this.a[i] = 0;
                    return null;
                }
                this.f.a(bArr);
                int[] iArr3 = this.a;
                iArr3[i] = iArr3[i] + i4;
                this.b[i] = i3;
                if (i3 == this.c[i]) {
                    byte[] bArrA3 = this.f.a(iArr3[i]);
                    this.d[i] = -1;
                    this.c[i] = 0;
                    this.b[i] = 0;
                    this.a[i] = 0;
                    return bArrA3;
                }
            }
            return null;
        } catch (Exception e) {
            XMLog.log(e);
            return null;
        }
    }

    public int b(int i) {
        com.xm.sdk.bean.c cVar = this.f;
        if (cVar == null) {
            this.f = new com.xm.sdk.bean.c(10240);
            this.g = new com.xm.sdk.bean.c(10240);
            return 0;
        }
        cVar.a();
        this.g.a();
        return 0;
    }
}
