package com.xm.sdk.a;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static String a(int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + String.valueOf((int) (Math.random() * 10.0d));
        }
        return str;
    }
}
