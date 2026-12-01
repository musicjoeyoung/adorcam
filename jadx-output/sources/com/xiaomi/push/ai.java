package com.xiaomi.push;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ai {
    public static String a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f83a = false;
    public static boolean b;

    static {
        try {
            String strA = v.a("log.tag.debug.xmsf", "false");
            if (!TextUtils.isEmpty(strA)) {
                f83a = Boolean.parseBoolean(strA);
            }
        } catch (Throwable unused) {
        }
        b = false;
        a = "10.237.14.141";
    }
}
