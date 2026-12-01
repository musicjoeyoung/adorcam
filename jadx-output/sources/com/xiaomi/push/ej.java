package com.xiaomi.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
class ej implements eo {
    ej() {
    }

    private void a(Activity activity, Intent intent) {
        String stringExtra = intent.getStringExtra("awake_info");
        if (!TextUtils.isEmpty(stringExtra)) {
            String strB = eg.b(stringExtra);
            if (!TextUtils.isEmpty(strB)) {
                eh.a(activity.getApplicationContext(), strB, 1007, "play with activity successfully");
                return;
            }
        }
        eh.a(activity.getApplicationContext(), "activity", 1008, "B get incorrect message");
    }

    private void b(Context context, ek ekVar) {
        String strM816a = ekVar.m816a();
        String strB = ekVar.b();
        String strD = ekVar.d();
        int iA = ekVar.a();
        if (context == null || TextUtils.isEmpty(strM816a) || TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD)) {
            if (TextUtils.isEmpty(strD)) {
                eh.a(context, "activity", 1008, "argument error");
                return;
            } else {
                eh.a(context, strD, 1008, "argument error");
                return;
            }
        }
        if (!com.xiaomi.push.service.h.b(context, strM816a, strB)) {
            eh.a(context, strD, 1003, "B is not ready");
            return;
        }
        eh.a(context, strD, 1002, "B is ready");
        eh.a(context, strD, 1004, "A is ready");
        Intent intent = new Intent(strB);
        intent.setPackage(strM816a);
        intent.putExtra("awake_info", eg.a(strD));
        intent.addFlags(276824064);
        intent.setAction(strB);
        if (iA == 1) {
            try {
                if (!el.m817a(context)) {
                    eh.a(context, strD, 1008, "A not in foreground");
                    return;
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                eh.a(context, strD, 1008, "A meet a exception when help B's activity");
                return;
            }
        }
        context.startActivity(intent);
        eh.a(context, strD, 1005, "A is successful");
        eh.a(context, strD, 1006, "The job is finished");
    }

    @Override // com.xiaomi.push.eo
    public void a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Activity) || intent == null) {
            eh.a(context, "activity", 1008, "B receive incorrect message");
        } else {
            a((Activity) context, intent);
        }
    }

    @Override // com.xiaomi.push.eo
    public void a(Context context, ek ekVar) {
        if (ekVar != null) {
            b(context, ekVar);
        } else {
            eh.a(context, "activity", 1008, "A receive incorrect message");
        }
    }
}
