package com.xm.sdk.a;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static byte a(byte b, int i) {
        byte b2;
        switch (i) {
            case 0:
                b2 = 0;
                break;
            case 1:
                b2 = 1;
                break;
            case 2:
                b2 = 2;
                break;
            case 3:
                b2 = 3;
                break;
            case 4:
                b2 = 4;
                break;
            case 5:
                b2 = 5;
                break;
            case 6:
                b2 = 6;
                break;
            case 7:
                b2 = 7;
                break;
            default:
                return (byte) -1;
        }
        return (byte) ((b >> b2) & 1);
    }

    public static int a(byte b) {
        return (b & 240) >> 4;
    }

    public static int a(byte[] bArr) {
        return ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16) + ((bArr[1] & 255) << 8) + (bArr[0] & 255);
    }

    public static byte[] a(int i) {
        byte[] bArr = new byte[4];
        int i2 = 0;
        for (int i3 = 3; i3 >= 0; i3--) {
            bArr[i2] = (byte) (i >> (24 - (i3 * 8)));
            i2++;
        }
        return bArr;
    }

    public static byte[] a(short s) {
        byte[] bArr = new byte[2];
        int i = 0;
        for (int i2 = 1; i2 >= 0; i2--) {
            bArr[i] = (byte) ((s >>> ((1 - i2) * 8)) & 255);
            i++;
        }
        return bArr;
    }

    public static int b(byte b) {
        return b & Ascii.SI;
    }

    public static long b(byte[] bArr) {
        long j = 0;
        for (int i = 0; i < 8; i++) {
            j |= (((long) bArr[i]) & 255) << (i << 3);
        }
        return j;
    }

    public static int c(byte b) {
        return b & Ascii.US;
    }

    public static short c(byte[] bArr) {
        return (short) (((short) ((bArr[1] & 255) << 8)) + ((short) (bArr[0] & 255)));
    }
}
