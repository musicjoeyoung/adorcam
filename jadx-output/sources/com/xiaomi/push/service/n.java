package com.xiaomi.push.service;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xm.adorcam.common.Constants;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class n {
    public final int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f983a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public n(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f983a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.a = i;
    }

    private static String a(Context context) {
        if (!"com.xiaomi.xmsf".equals(context)) {
            return com.xiaomi.push.m.b();
        }
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        String strM1114a = com.xiaomi.push.m.m1114a("ro.miui.region");
        return TextUtils.isEmpty(strM1114a) ? com.xiaomi.push.m.m1114a("ro.product.locale.region") : strM1114a;
    }

    public static boolean a() {
        try {
            return com.xiaomi.push.w.a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1230a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName()) && a();
    }

    private static boolean b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    public az.b a(XMPushService xMPushService) {
        az.b bVar = new az.b(xMPushService);
        a(bVar, xMPushService, xMPushService.m1149b(), Constants.JsonKey.JSON_C_KEY);
        return bVar;
    }

    public az.b a(az.b bVar, Context context, f fVar, String str) {
        bVar.f916a = context.getPackageName();
        bVar.f919b = this.f983a;
        bVar.h = this.c;
        bVar.c = this.b;
        bVar.g = "5";
        bVar.d = "XMPUSH-PASS";
        bVar.f918a = false;
        if (b(context)) {
            com.xiaomi.push.g.b(context);
        }
        com.xiaomi.push.x.a aVar = new com.xiaomi.push.x.a();
        aVar.a("sdk_ver", 46).a("cpvn", "4_0_2").a("cpvc", 40002).a(Constants.COUNTRY_CODE, a.a(context).b()).a(Constants.Intent.REGION_JSON_KEY, a.a(context).a()).a("miui_vn", com.xiaomi.push.m.c()).a("miui_vc", Integer.valueOf(com.xiaomi.push.m.a(context))).a("xmsf_vc", Integer.valueOf(com.xiaomi.push.g.a(context, "com.xiaomi.xmsf"))).a("android_ver", Integer.valueOf(Build.VERSION.SDK_INT));
        String strA = a(context);
        if (!TextUtils.isEmpty(strA)) {
            aVar.a("latest_country_code", strA);
        }
        bVar.e = aVar.toString();
        String str2 = b(context) ? "1000271" : this.d;
        com.xiaomi.push.x.a aVar2 = new com.xiaomi.push.x.a();
        aVar2.a("appid", str2).a("locale", Locale.getDefault().toString()).a(com.xiaomi.mipush.sdk.Constants.EXTRA_KEY_MIID, com.xiaomi.push.w.a(context)).a("sync", 1);
        if (m1230a(context)) {
            aVar2.a("ab", str);
        }
        bVar.f = aVar2.toString();
        bVar.f915a = fVar;
        return bVar;
    }
}
