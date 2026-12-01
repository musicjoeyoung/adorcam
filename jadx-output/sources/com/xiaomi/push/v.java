package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class v {
    public static String a(String str, String str2) {
        try {
            return (String) w.a(null, "android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("SystemProperties.get: " + e);
            return str2;
        }
    }
}
