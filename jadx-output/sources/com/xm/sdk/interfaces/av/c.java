package com.xm.sdk.interfaces.av;

import com.xm.sdk.log.XMLog;
import com.xm.sdk.struct.stream.AVStreamHeader;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    int[] a;
    int[] b;
    int[] c;
    long[] d;
    AVStreamListener f;
    com.xm.sdk.bean.c g;
    com.xm.sdk.bean.c h;
    AVDataFilter i;
    int k;
    int l;
    long m;
    int n;
    int o;
    boolean p;
    int e = 1;
    private String j = "Filter_AV";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.xm.sdk.bean.p2p.b f1131q = new com.xm.sdk.bean.p2p.b();

    public c(AVStreamListener aVStreamListener) {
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

    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    private void a(AVStreamHeader aVStreamHeader, int i) {
        int i2;
        int i3;
        if (this.i == null) {
            return;
        }
        if (!this.p && aVStreamHeader.m_FrameType == 1) {
            this.p = true;
            this.f1131q.b(System.currentTimeMillis());
        }
        long j = this.m;
        if (j != 0) {
            long j2 = aVStreamHeader.m_TimeStamp / 1000;
            if (j != j2) {
                this.m = j2;
                this.f1131q.a(this.k / 1024);
                this.f1131q.a(this.l);
                this.f1131q.d(this.o);
                if (this.f1131q.c() == 0) {
                    com.xm.sdk.bean.p2p.b bVar = this.f1131q;
                    bVar.c(bVar.a());
                } else {
                    if (this.f1131q.a() < this.f1131q.c()) {
                        com.xm.sdk.bean.p2p.b bVar2 = this.f1131q;
                        bVar2.c(bVar2.a());
                    }
                    if (this.f1131q.a() > this.f1131q.b()) {
                    }
                    this.k = i;
                    this.l = 1;
                }
                com.xm.sdk.bean.p2p.b bVar3 = this.f1131q;
                bVar3.b(bVar3.a());
                this.k = i;
                this.l = 1;
            }
            i2 = this.n;
            i3 = aVStreamHeader.m_FrameNum;
            if (i2 == 0) {
                this.n = i3 + 1;
            } else if (i2 != i3) {
                this.n = i2 + 1;
            } else {
                this.n = i3 + 1;
                this.o++;
            }
        }
        this.m = aVStreamHeader.m_TimeStamp / 1000;
        this.k += i;
        this.l++;
        i2 = this.n;
        i3 = aVStreamHeader.m_FrameNum;
        if (i2 == 0) {
            this.n = i3 + 1;
        } else if (i2 != i3) {
            this.n = i2 + 1;
        } else {
            this.n = i3 + 1;
            this.o++;
        }
    }

    private byte[] a(byte[] bArr, int i, int i2) {
        if (com.xm.sdk.struct.b.a == 8) {
            int length = bArr.length - 64;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return com.xm.sdk.bean.d.a().a(bArr2, i2);
        }
        if (i2 == 1) {
            for (int i3 = 0; i3 < bArr.length - 6; i3++) {
                if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 0 && bArr[i3 + 3] == 1 && bArr[i3 + 4] == 109) {
                    return com.xm.sdk.bean.d.a().a(bArr, i2);
                }
            }
        }
        return com.xm.sdk.bean.d.a().a(bArr, i2);
    }

    public int a(int i) {
        this.a[i] = 0;
        this.b[i] = 0;
        this.c[i] = 0;
        this.d[i] = -1;
        this.g.a();
        this.h.a();
        this.o = 0;
        this.p = false;
        return 0;
    }

    public int a(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j, int i10, AVStreamHeader aVStreamHeader) {
        try {
            long[] jArr = this.d;
            long j2 = jArr[i];
            if (j2 == -1) {
                if (i9 != 1) {
                    XMLog.log(this.j, "wait first pack, channel= " + i + ",headCurpack=" + i9 + ",headTolpack=" + i8 + "frame_num=" + aVStreamHeader.m_FrameNum);
                    return -1;
                }
                jArr[i] = j;
                this.c[i] = i8;
                this.b[i] = i9;
                if (this.g == null) {
                    this.g = new com.xm.sdk.bean.c(1048576);
                    this.h = new com.xm.sdk.bean.c(1048576);
                }
                this.g.a(bArr);
                int[] iArr = this.a;
                int i11 = iArr[i] + i10;
                iArr[i] = i11;
                if (this.b[i] == this.c[i]) {
                    byte[] bArrA = this.g.a(i11);
                    this.d[i] = -1;
                    byte[] bArrA2 = a(bArrA, aVStreamHeader.m_VideoType, i4);
                    this.f.onVideoData(bArrA2, this.a[i], i4, i5, i6, i7, i, j);
                    AVStreamHeader aVStreamHeaderA = a(aVStreamHeader);
                    this.f.onVideoDataAVStreamHeader(bArrA2, this.a[i], aVStreamHeaderA);
                    a(aVStreamHeaderA, this.a[i]);
                    this.c[i] = 0;
                    this.b[i] = 0;
                    this.a[i] = 0;
                    return 0;
                }
            } else {
                if (j != j2) {
                    XMLog.log(this.j, "Frame lost, S[" + this.d[i] + "], C[" + j + "|" + i9 + "|" + i8 + "]frame_num=" + aVStreamHeader.m_FrameNum);
                    if (i9 != 1) {
                        this.d[i] = -1;
                        this.c[i] = 0;
                        this.b[i] = 0;
                        this.a[i] = 0;
                    } else {
                        this.d[i] = j;
                        this.c[i] = i8;
                        this.b[i] = i9;
                        this.a[i] = 0;
                        this.g.a();
                        this.g.a(bArr);
                        int[] iArr2 = this.a;
                        int i12 = iArr2[i] + i10;
                        iArr2[i] = i12;
                        if (this.b[i] == this.c[i]) {
                            byte[] bArrA3 = this.g.a(i12);
                            this.d[i] = -1;
                            byte[] bArrA4 = a(bArrA3, aVStreamHeader.m_VideoType, i4);
                            this.f.onVideoData(bArrA4, this.a[i], i4, i5, i6, i7, i, j);
                            AVStreamHeader aVStreamHeaderA2 = a(aVStreamHeader);
                            this.f.onVideoDataAVStreamHeader(bArrA4, this.a[i], aVStreamHeaderA2);
                            a(aVStreamHeaderA2, this.a[i]);
                            this.c[i] = 0;
                            this.b[i] = 0;
                            this.a[i] = 0;
                        }
                    }
                    return 0;
                }
                if (i9 != this.b[i] + 1) {
                    XMLog.log(this.j, "Package lost, S[" + this.d[i] + "|" + this.b[i] + "], C[" + j + "|" + i9 + "]frame_num=" + aVStreamHeader.m_FrameNum);
                    this.d[i] = -1;
                    this.c[i] = 0;
                    this.b[i] = 0;
                    this.a[i] = 0;
                    return 0;
                }
                this.g.a(bArr);
                int[] iArr3 = this.a;
                iArr3[i] = iArr3[i] + i10;
                this.b[i] = i9;
                if (i9 == this.c[i]) {
                    byte[] bArrA5 = this.g.a(iArr3[i]);
                    this.d[i] = -1;
                    byte[] bArrA6 = a(bArrA5, aVStreamHeader.m_VideoType, i4);
                    this.f.onVideoData(bArrA6, this.a[i], i4, i5, i6, i7, i, j);
                    AVStreamHeader aVStreamHeaderA3 = a(aVStreamHeader);
                    this.f.onVideoDataAVStreamHeader(bArrA6, this.a[i], aVStreamHeaderA3);
                    a(aVStreamHeaderA3, this.a[i]);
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
            this.g = new com.xm.sdk.bean.c(1048576);
            this.h = new com.xm.sdk.bean.c(1048576);
            return 0;
        }
        cVar.a();
        this.h.a();
        return 0;
    }
}
