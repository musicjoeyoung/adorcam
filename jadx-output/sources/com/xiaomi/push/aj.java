package com.xiaomi.push;

import android.content.Context;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes3.dex */
public class aj {
    static final char[] a = "0123456789ABCDEF".toCharArray();

    public static String a(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder(i2 * 2);
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = bArr[i + i3];
            char[] cArr = a;
            sb.append(cArr[(b & 255) >> 4]);
            sb.append(cArr[b & Ascii.SI]);
        }
        return sb.toString();
    }

    public static boolean a(Context context) {
        return ai.b;
    }
}
