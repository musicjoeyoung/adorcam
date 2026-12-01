package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.bb;
import com.xiaomi.push.bq;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.id;
import com.xiaomi.push.ip;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class aw implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f56a;

    aw(Context context, boolean z) {
        this.a = context;
        this.f56a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, String> map;
        String strD;
        String str;
        com.xiaomi.channel.commonutils.logger.b.m538a("do sync info");
        ip ipVar = new ip(com.xiaomi.push.service.aw.a(), false);
        b bVarM579a = b.m579a(this.a);
        ipVar.c(ia.SyncInfo.f503a);
        ipVar.b(bVarM579a.m580a());
        ipVar.d(this.a.getPackageName());
        ipVar.f642a = new HashMap();
        Map<String, String> map2 = ipVar.f642a;
        Context context = this.a;
        com.xiaomi.push.o.a(map2, Constants.EXTRA_KEY_APP_VERSION, com.xiaomi.push.g.m874a(context, context.getPackageName()));
        Map<String, String> map3 = ipVar.f642a;
        Context context2 = this.a;
        com.xiaomi.push.o.a(map3, Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(context2, context2.getPackageName())));
        com.xiaomi.push.o.a(ipVar.f642a, "push_sdk_vn", "4_0_2");
        com.xiaomi.push.o.a(ipVar.f642a, "push_sdk_vc", Integer.toString(40002));
        com.xiaomi.push.o.a(ipVar.f642a, "token", bVarM579a.b());
        com.xiaomi.push.j.a(this.a, ipVar.f642a);
        if (!com.xiaomi.push.m.d()) {
            String strA = bq.a(com.xiaomi.push.j.f(this.a));
            String strH = com.xiaomi.push.j.h(this.a);
            if (!TextUtils.isEmpty(strH)) {
                strA = strA + Constants.ACCEPT_TIME_SEPARATOR_SP + strH;
            }
            if (!TextUtils.isEmpty(strA)) {
                com.xiaomi.push.o.a(ipVar.f642a, Constants.EXTRA_KEY_IMEI_MD5, strA);
            }
        }
        bb.a(this.a).a(ipVar.f642a);
        com.xiaomi.push.o.a(ipVar.f642a, Constants.EXTRA_KEY_REG_ID, bVarM579a.m587c());
        com.xiaomi.push.o.a(ipVar.f642a, Constants.EXTRA_KEY_REG_SECRET, bVarM579a.d());
        com.xiaomi.push.o.a(ipVar.f642a, Constants.EXTRA_KEY_ACCEPT_TIME, MiPushClient.getAcceptTime(this.a).replace(Constants.ACCEPT_TIME_SEPARATOR_SP, Constants.ACCEPT_TIME_SEPARATOR_SERVER));
        if (this.f56a) {
            com.xiaomi.push.o.a(ipVar.f642a, Constants.EXTRA_KEY_ALIASES_MD5, av.c(MiPushClient.getAllAlias(this.a)));
            com.xiaomi.push.o.a(ipVar.f642a, Constants.EXTRA_KEY_TOPICS_MD5, av.c(MiPushClient.getAllTopic(this.a)));
            map = ipVar.f642a;
            strD = av.c(MiPushClient.getAllUserAccount(this.a));
            str = Constants.EXTRA_KEY_ACCOUNTS_MD5;
        } else {
            com.xiaomi.push.o.a(ipVar.f642a, Constants.EXTRA_KEY_ALIASES, av.d(MiPushClient.getAllAlias(this.a)));
            com.xiaomi.push.o.a(ipVar.f642a, Constants.EXTRA_KEY_TOPICS, av.d(MiPushClient.getAllTopic(this.a)));
            map = ipVar.f642a;
            strD = av.d(MiPushClient.getAllUserAccount(this.a));
            str = Constants.EXTRA_KEY_ACCOUNTS;
        }
        com.xiaomi.push.o.a(map, str, strD);
        ao.a(this.a).a(ipVar, hq.Notification, false, (id) null);
    }
}
