package com.xmitech.sdk.utlis;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private int c = 0;
    private int d = 0;
    private boolean e = true;
    private int b = 4096;
    private short[] a = new short[4096];

    private void b() {
        short[] sArrA = a(c(), false);
        this.b *= 2;
        a();
        this.a = new short[this.b];
        a(sArrA);
    }

    public void a() {
        this.c = 0;
        this.d = 0;
        this.e = true;
    }

    public void a(short[] sArr) {
        if (sArr != null) {
            a(sArr, sArr.length);
        }
    }

    public void a(short[] sArr, int i) {
        int i2;
        if (sArr == null || sArr.length == 0) {
            return;
        }
        if (i <= 0 || i > sArr.length) {
            throw new IllegalArgumentException("参数错误：参数limit值为" + i + "，超出数组长度范围" + sArr.length);
        }
        while (i > d()) {
            b();
        }
        int i3 = this.c;
        if (i3 < this.d || i <= (i2 = this.b - i3)) {
            System.arraycopy(sArr, 0, this.a, i3, i);
        } else {
            System.arraycopy(sArr, 0, this.a, i3, i2);
            int i4 = this.c + i2;
            this.c = i4;
            int i5 = i4 % this.b;
            this.c = i5;
            i -= i2;
            System.arraycopy(sArr, i2, this.a, i5, i);
        }
        int i6 = this.c + i;
        this.c = i6;
        this.c = i6 % this.b;
        this.e = false;
    }

    public short[] a(int i) {
        return a(i, false);
    }

    public short[] a(int i, boolean z) {
        int i2;
        int iC = c();
        if (iC == 0) {
            return null;
        }
        if (i >= iC) {
            i = iC;
        }
        short[] sArr = new short[i];
        int i3 = this.d;
        if (this.c <= i3 && i > (i2 = this.b - i3)) {
            i -= i2;
            System.arraycopy(this.a, i3, sArr, 0, i2);
            int i4 = this.d + i2;
            this.d = i4;
            int i5 = i4 % this.b;
            this.d = i5;
            System.arraycopy(this.a, i5, sArr, i2, i);
        } else {
            System.arraycopy(this.a, i3, sArr, 0, i);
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
        return sArr;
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
