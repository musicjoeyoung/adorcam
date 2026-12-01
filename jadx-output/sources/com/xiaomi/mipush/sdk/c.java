package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.eg;
import com.xiaomi.push.el;
import com.xiaomi.push.ep;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.id;
import com.xiaomi.push.ip;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class c implements ep {
    @Override // com.xiaomi.push.ep
    public void a(Context context, HashMap<String, String> map) {
        ip ipVar = new ip();
        ipVar.b(el.a(context).m819a());
        ipVar.d(el.a(context).b());
        ipVar.c(ia.AwakeAppResponse.f503a);
        ipVar.a(com.xiaomi.push.service.aw.a());
        ipVar.f642a = map;
        ao.a(context).a(ipVar, hq.Notification, true, (id) null, true);
        com.xiaomi.channel.commonutils.logger.b.m538a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.ep
    public void b(Context context, HashMap<String, String> map) {
        MiTinyDataClient.upload("category_awake_app", "wake_up_app", 1L, eg.a(map));
        com.xiaomi.channel.commonutils.logger.b.m538a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.ep
    public void c(Context context, HashMap<String, String> map) {
        com.xiaomi.channel.commonutils.logger.b.m538a("MoleInfo：\u3000" + eg.b(map));
        String str = map.get("event_type");
        String str2 = map.get("awake_info");
        if (String.valueOf(1007).equals(str)) {
            o.a(context, str2);
        }
    }
}
