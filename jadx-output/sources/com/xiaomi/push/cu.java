package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes3.dex */
public final class cu {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f174a;

    public cu(String str, int i) {
        this.f174a = str;
        this.a = i;
    }

    public static cu a(String str, int i) {
        int iLastIndexOf = str.lastIndexOf(Constants.COLON_SEPARATOR);
        if (iLastIndexOf != -1) {
            String strSubstring = str.substring(0, iLastIndexOf);
            try {
                int i2 = Integer.parseInt(str.substring(iLastIndexOf + 1));
                if (i2 > 0) {
                    i = i2;
                }
            } catch (NumberFormatException unused) {
            }
            str = strSubstring;
        }
        return new cu(str, i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static InetSocketAddress m699a(String str, int i) {
        cu cuVarA = a(str, i);
        return new InetSocketAddress(cuVarA.m700a(), cuVarA.a());
    }

    public int a() {
        return this.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m700a() {
        return this.f174a;
    }

    public String toString() {
        if (this.a <= 0) {
            return this.f174a;
        }
        return this.f174a + Constants.COLON_SEPARATOR + this.a;
    }
}
