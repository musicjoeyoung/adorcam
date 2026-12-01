package com.xiaomi.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes3.dex */
class es implements eo {
    es() {
    }

    private void a(Service service, Intent intent) {
        if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra("waker_pkgname");
            String stringExtra2 = intent.getStringExtra("awake_info");
            if (TextUtils.isEmpty(stringExtra)) {
                eh.a(service.getApplicationContext(), NotificationCompat.CATEGORY_SERVICE, 1007, "old version message");
                return;
            }
            if (TextUtils.isEmpty(stringExtra2)) {
                eh.a(service.getApplicationContext(), stringExtra, 1007, "play with service ");
                return;
            }
            String strB = eg.b(stringExtra2);
            boolean zIsEmpty = TextUtils.isEmpty(strB);
            Context applicationContext = service.getApplicationContext();
            if (zIsEmpty) {
                eh.a(applicationContext, NotificationCompat.CATEGORY_SERVICE, 1008, "B get a incorrect message");
            } else {
                eh.a(applicationContext, strB, 1007, "old version message ");
            }
        }
    }

    private void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3)) {
                eh.a(context, NotificationCompat.CATEGORY_SERVICE, 1008, "argument error");
                return;
            } else {
                eh.a(context, str3, 1008, "argument error");
                return;
            }
        }
        if (!com.xiaomi.push.service.h.a(context, str)) {
            eh.a(context, str3, 1003, "B is not ready");
            return;
        }
        eh.a(context, str3, 1002, "B is ready");
        eh.a(context, str3, 1004, "A is ready");
        try {
            Intent intent = new Intent();
            intent.setClassName(str, str2);
            intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
            intent.putExtra("waker_pkgname", context.getPackageName());
            intent.putExtra("awake_info", eg.a(str3));
            if (context.startService(intent) == null) {
                eh.a(context, str3, 1008, "A is fail to help B's service");
            } else {
                eh.a(context, str3, 1005, "A is successful");
                eh.a(context, str3, 1006, "The job is finished");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            eh.a(context, str3, 1008, "A meet a exception when help B's service");
        }
    }

    @Override // com.xiaomi.push.eo
    public void a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Service)) {
            return;
        }
        a((Service) context, intent);
    }

    @Override // com.xiaomi.push.eo
    public void a(Context context, ek ekVar) {
        if (ekVar != null) {
            a(context, ekVar.m816a(), ekVar.c(), ekVar.d());
        }
    }
}
