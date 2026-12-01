package com.xiaomi.push;

import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class ji extends jm {
    private static final jr a = new jr();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f797a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected boolean f798a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f799a;
    protected boolean b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f800b;
    protected boolean c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private byte[] f801c;
    private byte[] d;
    private byte[] e;
    private byte[] f;
    private byte[] g;
    private byte[] h;

    public static class a implements jo {
        protected int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected boolean f802a;
        protected boolean b;

        public a() {
            this(false, true);
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f802a = z;
            this.b = z2;
            this.a = i;
        }

        @Override // com.xiaomi.push.jo
        public jm a(jw jwVar) {
            ji jiVar = new ji(jwVar, this.f802a, this.b);
            int i = this.a;
            if (i != 0) {
                jiVar.b(i);
            }
            return jiVar;
        }
    }

    public ji(jw jwVar, boolean z, boolean z2) {
        super(jwVar);
        this.c = false;
        this.f799a = new byte[1];
        this.f800b = new byte[2];
        this.f801c = new byte[4];
        this.d = new byte[8];
        this.e = new byte[1];
        this.f = new byte[2];
        this.g = new byte[4];
        this.h = new byte[8];
        this.f798a = z;
        this.b = z2;
    }

    private int a(byte[] bArr, int i, int i2) throws jg {
        c(i2);
        return this.a.b(bArr, i, i2);
    }

    @Override // com.xiaomi.push.jm
    public byte a() throws jg {
        if (this.a.b() < 1) {
            a(this.e, 0, 1);
            return this.e[0];
        }
        byte b = this.a.mo1112a()[this.a.a()];
        this.a.a(1);
        return b;
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public double mo1097a() {
        return Double.longBitsToDouble(mo1099a());
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int mo1098a() throws jg {
        int iA;
        byte[] bArrMo1112a = this.g;
        if (this.a.b() >= 4) {
            bArrMo1112a = this.a.mo1112a();
            iA = this.a.a();
            this.a.a(4);
        } else {
            a(this.g, 0, 4);
            iA = 0;
        }
        return (bArrMo1112a[iA + 3] & 255) | ((bArrMo1112a[iA] & 255) << 24) | ((bArrMo1112a[iA + 1] & 255) << 16) | ((bArrMo1112a[iA + 2] & 255) << 8);
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long mo1099a() throws jg {
        int iA;
        byte[] bArrMo1112a = this.h;
        if (this.a.b() >= 8) {
            bArrMo1112a = this.a.mo1112a();
            iA = this.a.a();
            this.a.a(8);
        } else {
            a(this.h, 0, 8);
            iA = 0;
        }
        return ((long) (bArrMo1112a[iA + 7] & 255)) | (((long) (bArrMo1112a[iA] & 255)) << 56) | (((long) (bArrMo1112a[iA + 1] & 255)) << 48) | (((long) (bArrMo1112a[iA + 2] & 255)) << 40) | (((long) (bArrMo1112a[iA + 3] & 255)) << 32) | (((long) (bArrMo1112a[iA + 4] & 255)) << 24) | (((long) (bArrMo1112a[iA + 5] & 255)) << 16) | (((long) (bArrMo1112a[iA + 6] & 255)) << 8);
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jj mo1100a() throws jg {
        byte bA = a();
        return new jj("", bA, bA == 0 ? (short) 0 : mo1107a());
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jk mo1101a() {
        return new jk(a(), mo1098a());
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jl mo1102a() {
        return new jl(a(), a(), mo1098a());
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jq mo1103a() {
        return new jq(a(), mo1098a());
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jr mo1104a() {
        return a;
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo1105a() throws jg {
        int iMo1098a = mo1098a();
        if (this.a.b() < iMo1098a) {
            return a(iMo1098a);
        }
        try {
            String str = new String(this.a.mo1112a(), this.a.a(), iMo1098a, Key.STRING_CHARSET_NAME);
            this.a.a(iMo1098a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new jg("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public String a(int i) throws jg {
        try {
            c(i);
            byte[] bArr = new byte[i];
            this.a.b(bArr, 0, i);
            return new String(bArr, Key.STRING_CHARSET_NAME);
        } catch (UnsupportedEncodingException unused) {
            throw new jg("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo1106a() throws jg {
        int iMo1098a = mo1098a();
        c(iMo1098a);
        if (this.a.b() >= iMo1098a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.a.mo1112a(), this.a.a(), iMo1098a);
            this.a.a(iMo1098a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo1098a];
        this.a.b(bArr, 0, iMo1098a);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short mo1107a() throws jg {
        int iA;
        byte[] bArrMo1112a = this.f;
        if (this.a.b() >= 2) {
            bArrMo1112a = this.a.mo1112a();
            iA = this.a.a();
            this.a.a(2);
        } else {
            a(this.f, 0, 2);
            iA = 0;
        }
        return (short) ((bArrMo1112a[iA + 1] & 255) | ((bArrMo1112a[iA] & 255) << 8));
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo1108a() {
    }

    @Override // com.xiaomi.push.jm
    public void a(byte b) {
        this.f799a[0] = b;
        this.a.mo1111a(this.f799a, 0, 1);
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo1109a(int i) {
        byte[] bArr = this.f801c;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.a.mo1111a(this.f801c, 0, 4);
    }

    @Override // com.xiaomi.push.jm
    public void a(long j) {
        byte[] bArr = this.d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.a.mo1111a(this.d, 0, 8);
    }

    @Override // com.xiaomi.push.jm
    public void a(jj jjVar) {
        a(jjVar.a);
        a(jjVar.f804a);
    }

    @Override // com.xiaomi.push.jm
    public void a(jk jkVar) {
        a(jkVar.a);
        mo1109a(jkVar.f805a);
    }

    @Override // com.xiaomi.push.jm
    public void a(jl jlVar) {
        a(jlVar.a);
        a(jlVar.b);
        mo1109a(jlVar.f806a);
    }

    @Override // com.xiaomi.push.jm
    public void a(jr jrVar) {
    }

    @Override // com.xiaomi.push.jm
    public void a(String str) throws jg {
        try {
            byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
            mo1109a(bytes.length);
            this.a.mo1111a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new jg("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.jm
    public void a(ByteBuffer byteBuffer) {
        int iLimit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo1109a(iLimit);
        this.a.mo1111a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    @Override // com.xiaomi.push.jm
    public void a(short s) {
        byte[] bArr = this.f800b;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.a.mo1111a(this.f800b, 0, 2);
    }

    @Override // com.xiaomi.push.jm
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo1110a() {
        return a() == 1;
    }

    @Override // com.xiaomi.push.jm
    public void b() {
    }

    public void b(int i) {
        this.f797a = i;
        this.c = true;
    }

    @Override // com.xiaomi.push.jm
    public void c() {
        a((byte) 0);
    }

    protected void c(int i) throws jg {
        if (i < 0) {
            throw new jg("Negative length: " + i);
        }
        if (this.c) {
            int i2 = this.f797a - i;
            this.f797a = i2;
            if (i2 >= 0) {
                return;
            }
            throw new jg("Message length exceeded: " + i);
        }
    }

    @Override // com.xiaomi.push.jm
    public void d() {
    }

    @Override // com.xiaomi.push.jm
    public void e() {
    }

    @Override // com.xiaomi.push.jm
    public void f() {
    }

    @Override // com.xiaomi.push.jm
    public void g() {
    }

    @Override // com.xiaomi.push.jm
    public void h() {
    }

    @Override // com.xiaomi.push.jm
    public void i() {
    }

    @Override // com.xiaomi.push.jm
    public void j() {
    }
}
