package com.xiaomi.push;

import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class js extends ji {
    private static int b = 10000;
    private static int c = 10000;
    private static int d = 10000;
    private static int e = 10485760;
    private static int f = 104857600;

    public static class a extends ji.a {
        public a() {
            super(false, true);
        }

        public a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }

        @Override // com.xiaomi.push.ji.a, com.xiaomi.push.jo
        public jm a(jw jwVar) {
            js jsVar = new js(jwVar, this.f802a, this.b);
            if (this.a != 0) {
                jsVar.b(this.a);
            }
            return jsVar;
        }
    }

    public js(jw jwVar, boolean z, boolean z2) {
        super(jwVar, z, z2);
    }

    @Override // com.xiaomi.push.ji, com.xiaomi.push.jm
    /* JADX INFO: renamed from: a */
    public jk mo1101a() throws jn {
        byte bA = mo1101a();
        int iA = mo1101a();
        if (iA <= c) {
            return new jk(bA, iA);
        }
        throw new jn(3, "Thrift list size " + iA + " out of range!");
    }

    @Override // com.xiaomi.push.ji, com.xiaomi.push.jm
    /* JADX INFO: renamed from: a */
    public jl mo1102a() throws jn {
        byte bA = mo1101a();
        byte bA2 = mo1101a();
        int iA = mo1101a();
        if (iA <= b) {
            return new jl(bA, bA2, iA);
        }
        throw new jn(3, "Thrift map size " + iA + " out of range!");
    }

    @Override // com.xiaomi.push.ji, com.xiaomi.push.jm
    /* JADX INFO: renamed from: a */
    public jq mo1103a() throws jn {
        byte bA = mo1101a();
        int iA = mo1101a();
        if (iA <= d) {
            return new jq(bA, iA);
        }
        throw new jn(3, "Thrift set size " + iA + " out of range!");
    }

    @Override // com.xiaomi.push.ji, com.xiaomi.push.jm
    /* JADX INFO: renamed from: a */
    public String mo1105a() throws jg {
        int iA = mo1101a();
        if (iA > e) {
            throw new jn(3, "Thrift string size " + iA + " out of range!");
        }
        if (this.a.b() < iA) {
            return a(iA);
        }
        try {
            String str = new String(this.a.mo1112a(), this.a.a(), iA, Key.STRING_CHARSET_NAME);
            this.a.a(iA);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new jg("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.ji, com.xiaomi.push.jm
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo1106a() throws jx, jn {
        int iA = mo1101a();
        if (iA > f) {
            throw new jn(3, "Thrift binary size " + iA + " out of range!");
        }
        c(iA);
        if (this.a.b() >= iA) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.a.mo1112a(), this.a.a(), iA);
            this.a.a(iA);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iA];
        this.a.b(bArr, 0, iA);
        return ByteBuffer.wrap(bArr);
    }
}
