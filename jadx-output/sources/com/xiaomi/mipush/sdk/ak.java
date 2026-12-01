package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.bl;

/* JADX INFO: loaded from: classes3.dex */
public class ak {
    public static AbstractPushManager a(Context context, e eVar) {
        return b(context, eVar);
    }

    private static AbstractPushManager b(Context context, e eVar) {
        l.a aVarM603a = l.m603a(eVar);
        if (aVarM603a == null || TextUtils.isEmpty(aVarM603a.a) || TextUtils.isEmpty(aVarM603a.b)) {
            return null;
        }
        return (AbstractPushManager) bl.a(aVarM603a.a, aVarM603a.b, context);
    }
}
