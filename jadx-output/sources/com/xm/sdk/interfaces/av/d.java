package com.xm.sdk.interfaces.av;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private int a;
    private int b;
    private byte[] c = new byte[1048576];
    private int d;

    public byte[] a(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        if (i5 == -1 || i5 != i2) {
            this.a = i2;
            this.b = 0;
            this.d = 0;
        }
        int i6 = this.b + 1;
        this.b = i6;
        if (i6 != i4) {
            return null;
        }
        if (i4 != i3) {
            if (i4 >= i3) {
                this.d = 0;
                return null;
            }
            System.arraycopy(bArr, 0, this.c, this.d, bArr.length);
            this.d += bArr.length;
            return null;
        }
        System.arraycopy(bArr, 0, this.c, this.d, bArr.length);
        int length = this.d + bArr.length;
        this.d = length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(this.c, 0, bArr2, 0, length);
        this.a = -1;
        return bArr2;
    }
}
