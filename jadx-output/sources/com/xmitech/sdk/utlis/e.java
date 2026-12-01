package com.xmitech.sdk.utlis;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private byte[] a;
    private int b;
    private int c;
    private int d;
    private boolean e;

    public e() {
        this.c = 0;
        this.d = 0;
        this.e = true;
        this.b = 4096;
        this.a = new byte[4096];
    }

    public e(int i) {
        this.a = null;
        this.c = 0;
        this.d = 0;
        this.e = true;
        this.b = i;
        this.a = new byte[i];
    }

    private void b() {
        byte[] bArrA = a(c(), false);
        this.b *= 2;
        a();
        this.a = new byte[this.b];
        a(bArrA);
    }

    public void a() {
        this.c = 0;
        this.d = 0;
        this.e = true;
    }

    public void a(byte[] bArr) {
        if (bArr != null) {
            a(bArr, bArr.length);
        }
    }

    public void a(byte[] bArr, int i) {
        int i2;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (i <= 0 || i > bArr.length) {
            throw new IllegalArgumentException("参数错误：参数limit值为" + i + "，超出数组长度范围" + bArr.length);
        }
        while (i > d()) {
            b();
        }
        int i3 = this.c;
        if (i3 < this.d || i <= (i2 = this.b - i3)) {
            System.arraycopy(bArr, 0, this.a, i3, i);
        } else {
            System.arraycopy(bArr, 0, this.a, i3, i2);
            int i4 = this.c + i2;
            this.c = i4;
            int i5 = i4 % this.b;
            this.c = i5;
            i -= i2;
            System.arraycopy(bArr, i2, this.a, i5, i);
        }
        int i6 = this.c + i;
        this.c = i6;
        this.c = i6 % this.b;
        this.e = false;
    }

    public byte[] a(int i) {
        return a(i, false);
    }

    public byte[] a(int i, boolean z) {
        int i2;
        int iC = c();
        if (iC == 0) {
            return null;
        }
        if (i >= iC) {
            i = iC;
        }
        byte[] bArr = new byte[i];
        int i3 = this.d;
        if (this.c <= i3 && i > (i2 = this.b - i3)) {
            i -= i2;
            System.arraycopy(this.a, i3, bArr, 0, i2);
            int i4 = this.d + i2;
            this.d = i4;
            int i5 = i4 % this.b;
            this.d = i5;
            System.arraycopy(this.a, i5, bArr, i2, i);
        } else {
            System.arraycopy(this.a, i3, bArr, 0, i);
        }
        int i6 = this.d + i;
        this.d = i6;
        this.d = i6 % this.b;
        if (z) {
            this.d = i3;
        }
        if (this.d == this.c) {
            this.e = true;
        }
        return bArr;
    }

    public int c() {
        int i = this.c;
        int i2 = this.d;
        if (i != i2) {
            return i > i2 ? i - i2 : i + (this.b - i2);
        }
        if (this.e) {
            return 0;
        }
        return this.b;
    }

    public int d() {
        int i = this.c;
        int i2 = this.d;
        if (i != i2) {
            return i > i2 ? (this.b - i) + i2 : i2 - i;
        }
        if (this.e) {
            return this.b;
        }
        return 0;
    }

    public String toString() {
        if (this.a == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(this.b + 100);
        sb.append("CodecByteBuffer [\n\tbuf=");
        sb.append(Arrays.toString(this.a));
        sb.append("\n\twritePointer:\t" + this.c);
        sb.append("\n\treadPointer:\t" + this.d);
        sb.append("\n\twriteableBytes:\t" + d());
        sb.append("\n\treadableBytes:\t" + c());
        sb.append("\n\tcapacity:\t" + this.b);
        sb.append("\n\tempty:\t" + this.e);
        sb.append("\n]");
        return sb.toString();
    }
}
