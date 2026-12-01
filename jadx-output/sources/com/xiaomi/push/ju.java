package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class ju extends jw {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private je f809a;

    public ju(int i) {
        this.f809a = new je(i);
    }

    @Override // com.xiaomi.push.jw
    public int a(byte[] bArr, int i, int i2) {
        byte[] bArrM1096a = this.f809a.m1096a();
        if (i2 > this.f809a.a() - this.a) {
            i2 = this.f809a.a() - this.a;
        }
        if (i2 > 0) {
            System.arraycopy(bArrM1096a, this.a, bArr, i, i2);
            this.a += i2;
        }
        return i2;
    }

    @Override // com.xiaomi.push.jw
    /* JADX INFO: renamed from: a */
    public void mo1111a(byte[] bArr, int i, int i2) {
        this.f809a.write(bArr, i, i2);
    }

    public int a_() {
        return this.f809a.size();
    }
}
