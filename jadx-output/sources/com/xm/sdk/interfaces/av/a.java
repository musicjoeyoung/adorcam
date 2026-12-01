package com.xm.sdk.interfaces.av;

import com.xm.sdk.log.XMLog;
import com.xm.sdk.struct.stream.AVStreamHeader;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    int[] a;
    int[] b;
    int[] c;
    long[] d;
    int e = 1;
    AVStreamListener f;
    com.xm.sdk.bean.c g;
    com.xm.sdk.bean.c h;
    AVDataFilter i;

    public a(AVStreamListener aVStreamListener) {
        a(aVStreamListener);
    }

    private int a(AVStreamListener aVStreamListener) {
        this.f = aVStreamListener;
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

    private AVStreamHeader a(AVStreamHeader aVStreamHeader) {
        aVStreamHeader.m_Cmd = 0;
        aVStreamHeader.m_Sign = 0;
        return aVStreamHeader;
    }

    public int a(int i) {
        this.a[i] = 0;
        this.b[i] = 0;
        this.c[i] = 0;
        this.d[i] = -1;
        this.g.a();
        this.h.a();
        return 0;
    }

    public int a(byte[] bArr, int i, int i2, int i3, long j, int i4, AVStreamHeader aVStreamHeader) {
        try {
            long[] jArr = this.d;
            long j2 = jArr[i];
            if (j2 == -1) {
                if (i3 != 1) {
                    XMLog.log("AVAudioFilter", "wait first pack, channel= " + i + ",headCurpack=" + i3 + ",headTolpack=" + i2 + "frame_num=" + aVStreamHeader.m_FrameNum);
                    return -1;
                }
                jArr[i] = j;
                this.c[i] = i2;
                this.b[i] = i3;
                if (this.g == null) {
                    this.g = new com.xm.sdk.bean.c(8192);
                    this.h = new com.xm.sdk.bean.c(8192);
                }
                this.g.a(bArr);
                int[] iArr = this.a;
                int i5 = iArr[i] + i4;
                iArr[i] = i5;
                if (this.b[i] == this.c[i]) {
                    byte[] bArrA = this.g.a(i5);
                    this.d[i] = -1;
                    this.f.onAudioData(bArrA, this.a[i], aVStreamHeader.m_TimeStamp);
                    this.f.onAudioDataAVStreamHeader(bArrA, this.a[i], a(aVStreamHeader));
                    this.c[i] = 0;
                    this.b[i] = 0;
                    this.a[i] = 0;
                    return 0;
                }
            } else {
                if (j != j2) {
                    XMLog.log("AVAudioFilter", "Frame lost, S[" + this.d[i] + "], C[" + j + "|" + i3 + "|" + i2 + "]frame_num=" + aVStreamHeader.m_FrameNum);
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
                        this.g.a();
                        this.g.a(bArr);
                        int[] iArr2 = this.a;
                        int i6 = iArr2[i] + i4;
                        iArr2[i] = i6;
                        if (this.b[i] == this.c[i]) {
                            byte[] bArrA2 = this.g.a(i6);
                            this.d[i] = -1;
                            this.f.onAudioData(bArrA2, this.a[i], aVStreamHeader.m_TimeStamp);
                            this.f.onAudioDataAVStreamHeader(bArrA2, this.a[i], a(aVStreamHeader));
                            this.c[i] = 0;
                            this.b[i] = 0;
                            this.a[i] = 0;
                        }
                    }
                    return 0;
                }
                if (i3 != this.b[i] + 1) {
                    XMLog.log("AVAudioFilter", "Package lost, S[" + this.d[i] + "|" + this.b[i] + "], C[" + j + "|" + i3 + "]frame_num=" + aVStreamHeader.m_FrameNum);
                    this.d[i] = -1;
                    this.c[i] = 0;
                    this.b[i] = 0;
                    this.a[i] = 0;
                    return 0;
                }
                this.g.a(bArr);
                int[] iArr3 = this.a;
                iArr3[i] = iArr3[i] + i4;
                this.b[i] = i3;
                if (i3 == this.c[i]) {
                    byte[] bArrA3 = this.g.a(iArr3[i]);
                    this.d[i] = -1;
                    this.f.onAudioData(bArrA3, this.a[i], aVStreamHeader.m_TimeStamp);
                    this.f.onAudioDataAVStreamHeader(bArrA3, this.a[i], a(aVStreamHeader));
                    this.c[i] = 0;
                    this.b[i] = 0;
                    this.a[i] = 0;
                }
            }
            return 0;
        } catch (Exception e) {
            XMLog.log(e);
            return -999;
        }
    }

    public void a(AVDataFilter aVDataFilter) {
        this.i = aVDataFilter;
    }

    public int b(int i) {
        com.xm.sdk.bean.c cVar = this.g;
        if (cVar == null) {
            this.g = new com.xm.sdk.bean.c(8192);
            this.h = new com.xm.sdk.bean.c(8192);
            return 0;
        }
        cVar.a();
        this.h.a();
        return 0;
    }
}
