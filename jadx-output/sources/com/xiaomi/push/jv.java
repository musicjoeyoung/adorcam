package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public final class jv extends jw {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f810a;
    private int b;

    @Override // com.xiaomi.push.jw
    public int a() {
        return this.a;
    }

    @Override // com.xiaomi.push.jw
    public int a(byte[] bArr, int i, int i2) {
        int iB = b();
        if (i2 > iB) {
            i2 = iB;
        }
        if (i2 > 0) {
            System.arraycopy(this.f810a, this.a, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.jw
    public void a(int i) {
        this.a += i;
    }

    public void a(byte[] bArr) {
        b(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.jw
    /* JADX INFO: renamed from: a */
    public void mo1111a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.jw
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo1112a() {
        return this.f810a;
    }

    @Override // com.xiaomi.push.jw
    public int b() {
        return this.b - this.a;
    }

    public void b(byte[] bArr, int i, int i2) {
        this.f810a = bArr;
        this.a = i;
        this.b = i + i2;
    }
}
