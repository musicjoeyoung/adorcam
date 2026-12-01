package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class s {
    private static volatile s a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Context f74a;

    private s(Context context) {
        this.f74a = context.getApplicationContext();
    }

    private static s a(Context context) {
        if (a == null) {
            synchronized (s.class) {
                if (a == null) {
                    a = new s(context);
                }
            }
        }
        return a;
    }

    public static void a(Context context, im imVar) {
        a(context).a(imVar, 0, true);
    }

    public static void a(Context context, im imVar, boolean z) {
        a(context).a(imVar, 1, z);
    }

    private void a(im imVar, int i, boolean z) {
        if (com.xiaomi.push.m.m1117a(this.f74a) || !com.xiaomi.push.m.m1116a() || imVar == null || imVar.f623a != hq.SendMessage || imVar.m1020a() == null || !z) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("click to start activity result:" + String.valueOf(i));
        ip ipVar = new ip(imVar.m1020a().m986a(), false);
        ipVar.c(ia.SDK_START_ACTIVITY.f503a);
        ipVar.b(imVar.m1021a());
        ipVar.d(imVar.f630b);
        ipVar.f642a = new HashMap();
        ipVar.f642a.put(com.xm.adorcam.common.Constants.JsonKey.JSON_RESULT_KEY, String.valueOf(i));
        ao.a(this.f74a).a(ipVar, hq.Notification, false, false, null, true, imVar.f630b, imVar.f626a, true, false);
    }

    public static void b(Context context, im imVar, boolean z) {
        a(context).a(imVar, 2, z);
    }

    public static void c(Context context, im imVar, boolean z) {
        a(context).a(imVar, 3, z);
    }

    public static void d(Context context, im imVar, boolean z) {
        a(context).a(imVar, 4, z);
    }

    public static void e(Context context, im imVar, boolean z) {
        s sVarA;
        int i;
        b bVarM579a = b.m579a(context);
        if (TextUtils.isEmpty(bVarM579a.m587c()) || TextUtils.isEmpty(bVarM579a.d())) {
            sVarA = a(context);
            i = 6;
        } else {
            boolean zM591f = bVarM579a.m591f();
            sVarA = a(context);
            i = zM591f ? 7 : 5;
        }
        sVarA.a(imVar, i, z);
    }
}
