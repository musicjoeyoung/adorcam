package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.push.el;
import com.xiaomi.push.en;
import com.xiaomi.push.hv;
import com.xiaomi.push.ia;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import com.xiaomi.push.jb;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class o {
    public static void a(Context context, Intent intent, Uri uri) {
        el elVarA;
        en enVar;
        if (context == null) {
            return;
        }
        ao.a(context).m570a();
        if (el.a(context.getApplicationContext()).m818a() == null) {
            el.a(context.getApplicationContext()).a(b.m579a(context.getApplicationContext()).m580a(), context.getPackageName(), com.xiaomi.push.service.at.a(context.getApplicationContext()).a(hv.AwakeInfoUploadWaySwitch.a(), 0), new c());
            com.xiaomi.push.service.at.a(context).a(new q(102, "awake online config", context));
        }
        if ((context instanceof Activity) && intent != null) {
            elVarA = el.a(context.getApplicationContext());
            enVar = en.ACTIVITY;
        } else {
            if (!(context instanceof Service) || intent == null) {
                if (uri == null || TextUtils.isEmpty(uri.toString())) {
                    return;
                }
                el.a(context.getApplicationContext()).a(en.PROVIDER, context, (Intent) null, uri.toString());
                return;
            }
            if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                elVarA = el.a(context.getApplicationContext());
                enVar = en.SERVICE_COMPONENT;
            } else {
                elVarA = el.a(context.getApplicationContext());
                enVar = en.SERVICE_ACTION;
            }
        }
        elVarA.a(enVar, context, intent, (String) null);
    }

    private static void a(Context context, ip ipVar) {
        boolean zA = com.xiaomi.push.service.at.a(context).a(hv.AwakeAppPingSwitch.a(), false);
        int iA = com.xiaomi.push.service.at.a(context).a(hv.AwakeAppPingFrequency.a(), 0);
        if (iA >= 0 && iA < 30) {
            com.xiaomi.channel.commonutils.logger.b.c("aw_ping: frquency need > 30s.");
            iA = 30;
        }
        boolean z = iA >= 0 ? zA : false;
        if (!com.xiaomi.push.m.m1116a()) {
            a(context, ipVar, z, iA);
        } else if (z) {
            com.xiaomi.push.am.a(context.getApplicationContext()).a((com.xiaomi.push.am.a) new p(ipVar, context), iA);
        }
    }

    public static final <T extends jb<T, ?>> void a(Context context, T t, boolean z, int i) {
        byte[] bArrA = ja.a(t);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_help_ping");
        intent.putExtra("extra_help_ping_switch", z);
        intent.putExtra("extra_help_ping_frequency", i);
        intent.putExtra("mipush_payload", bArrA);
        intent.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        ao.a(context).m571a(intent);
    }

    public static void a(Context context, String str) {
        com.xiaomi.channel.commonutils.logger.b.m538a("aw_ping : send aw_ping cmd and content to push service from 3rd app");
        HashMap map = new HashMap();
        map.put("awake_info", str);
        map.put("event_type", String.valueOf(9999));
        map.put("description", "ping message");
        ip ipVar = new ip();
        ipVar.b(b.m579a(context).m580a());
        ipVar.d(context.getPackageName());
        ipVar.c(ia.AwakeAppResponse.f503a);
        ipVar.a(com.xiaomi.push.service.aw.a());
        ipVar.f642a = map;
        a(context, ipVar);
    }

    public static void a(Context context, String str, int i, String str2) {
        ip ipVar = new ip();
        ipVar.b(str);
        ipVar.a(new HashMap());
        ipVar.m1036a().put("extra_aw_app_online_cmd", String.valueOf(i));
        ipVar.m1036a().put("extra_help_aw_info", str2);
        ipVar.a(com.xiaomi.push.service.aw.a());
        byte[] bArrA = ja.a(ipVar);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_aw_app_logic");
        intent.putExtra("mipush_payload", bArrA);
        ao.a(context).m571a(intent);
    }
}
