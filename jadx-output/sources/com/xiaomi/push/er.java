package com.xiaomi.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes3.dex */
class er implements eo {
    er() {
    }

    private void a(Service service, Intent intent) {
        String stringExtra = intent.getStringExtra("awake_info");
        if (!TextUtils.isEmpty(stringExtra)) {
            String strB = eg.b(stringExtra);
            if (!TextUtils.isEmpty(strB)) {
                eh.a(service.getApplicationContext(), strB, 1007, "play with service successfully");
                return;
            }
        }
        eh.a(service.getApplicationContext(), NotificationCompat.CATEGORY_SERVICE, 1008, "B get a incorrect message");
    }

    private void b(Context context, ek ekVar) {
        String strM816a = ekVar.m816a();
        String strB = ekVar.b();
        String strD = ekVar.d();
        int iA = ekVar.a();
        if (context == null || TextUtils.isEmpty(strM816a) || TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD)) {
            if (TextUtils.isEmpty(strD)) {
                eh.a(context, NotificationCompat.CATEGORY_SERVICE, 1008, "argument error");
                return;
            } else {
                eh.a(context, strD, 1008, "argument error");
                return;
            }
        }
        if (!com.xiaomi.push.service.h.a(context, strM816a, strB)) {
            eh.a(context, strD, 1003, "B is not ready");
            return;
        }
        eh.a(context, strD, 1002, "B is ready");
        eh.a(context, strD, 1004, "A is ready");
        try {
            Intent intent = new Intent();
            intent.setAction(strB);
            intent.setPackage(strM816a);
            intent.putExtra("awake_info", eg.a(strD));
            if (iA == 1 && !el.m817a(context)) {
                eh.a(context, strD, 1008, "A not in foreground");
            } else if (context.startService(intent) == null) {
                eh.a(context, strD, 1008, "A is fail to help B's service");
            } else {
                eh.a(context, strD, 1005, "A is successful");
                eh.a(context, strD, 1006, "The job is finished");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            eh.a(context, strD, 1008, "A meet a exception when help B's service");
        }
    }

    @Override // com.xiaomi.push.eo
    public void a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Service)) {
            eh.a(context, NotificationCompat.CATEGORY_SERVICE, 1008, "A receive incorrect message");
        } else {
            a((Service) context, intent);
        }
    }

    @Override // com.xiaomi.push.eo
    public void a(Context context, ek ekVar) {
        if (ekVar != null) {
            b(context, ekVar);
        } else {
            eh.a(context, NotificationCompat.CATEGORY_SERVICE, 1008, "A receive incorrect message");
        }
    }
}
