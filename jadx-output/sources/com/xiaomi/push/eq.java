package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes3.dex */
class eq implements eo {
    eq() {
    }

    private void a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context != null) {
                String[] strArrSplit = str.split("/");
                if (strArrSplit.length > 0 && !TextUtils.isEmpty(strArrSplit[strArrSplit.length - 1])) {
                    String str2 = strArrSplit[strArrSplit.length - 1];
                    if (TextUtils.isEmpty(str2)) {
                        eh.a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String strDecode = Uri.decode(str2);
                    if (TextUtils.isEmpty(strDecode)) {
                        eh.a(context, "provider", 1008, "B get a incorrect message");
                        return;
                    }
                    String strB = eg.b(strDecode);
                    if (!TextUtils.isEmpty(strB)) {
                        eh.a(context, strB, 1007, "play with provider successfully");
                        return;
                    }
                }
            }
            eh.a(context, "provider", 1008, "B get a incorrect message");
        } catch (Exception e) {
            eh.a(context, "provider", 1008, "B meet a exception" + e.getMessage());
        }
    }

    private void b(Context context, ek ekVar) {
        String strB = ekVar.b();
        String strD = ekVar.d();
        int iA = ekVar.a();
        if (context == null || TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD)) {
            if (TextUtils.isEmpty(strD)) {
                eh.a(context, "provider", 1008, "argument error");
                return;
            } else {
                eh.a(context, strD, 1008, "argument error");
                return;
            }
        }
        if (!com.xiaomi.push.service.h.b(context, strB)) {
            eh.a(context, strD, 1003, "B is not ready");
            return;
        }
        eh.a(context, strD, 1002, "B is ready");
        eh.a(context, strD, 1004, "A is ready");
        String strA = eg.a(strD);
        try {
            if (TextUtils.isEmpty(strA)) {
                eh.a(context, strD, 1008, "info is empty");
                return;
            }
            if (iA == 1 && !el.m817a(context)) {
                eh.a(context, strD, 1008, "A not in foreground");
                return;
            }
            String type = context.getContentResolver().getType(eg.a(strB, strA));
            if (TextUtils.isEmpty(type) || !FirebaseAnalytics.Param.SUCCESS.equals(type)) {
                eh.a(context, strD, 1008, "A is fail to help B's provider");
            } else {
                eh.a(context, strD, 1005, "A is successful");
                eh.a(context, strD, 1006, "The job is finished");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            eh.a(context, strD, 1008, "A meet a exception when help B's provider");
        }
    }

    @Override // com.xiaomi.push.eo
    public void a(Context context, Intent intent, String str) {
        a(context, str);
    }

    @Override // com.xiaomi.push.eo
    public void a(Context context, ek ekVar) {
        if (ekVar != null) {
            b(context, ekVar);
        } else {
            eh.a(context, "provider", 1008, "A receive incorrect message");
        }
    }
}
