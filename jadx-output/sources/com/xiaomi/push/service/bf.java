package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.eg;
import com.xiaomi.push.el;
import com.xiaomi.push.ep;
import com.xiaomi.push.ho;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class bf implements ep {
    @Override // com.xiaomi.push.ep
    public void a(Context context, HashMap<String, String> map) {
        ip ipVar = new ip();
        ipVar.b(el.a(context).m819a());
        ipVar.d(el.a(context).b());
        ipVar.c(ia.AwakeAppResponse.f503a);
        ipVar.a(aw.a());
        ipVar.f642a = map;
        byte[] bArrA = ja.a(ab.a(ipVar.c(), ipVar.b(), ipVar, hq.Notification));
        if (!(context instanceof XMPushService)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("MoleInfo : context is not correct in pushLayer " + ipVar.m1035a());
        } else {
            com.xiaomi.channel.commonutils.logger.b.m538a("MoleInfo : send data directly in pushLayer " + ipVar.m1035a());
            ((XMPushService) context).a(context.getPackageName(), bArrA, true);
        }
    }

    @Override // com.xiaomi.push.ep
    public void b(Context context, HashMap<String, String> map) {
        ho hoVarA = ho.a(context);
        if (hoVarA != null) {
            hoVarA.a("category_awake_app", "wake_up_app", 1L, eg.a(map));
        }
    }

    @Override // com.xiaomi.push.ep
    public void c(Context context, HashMap<String, String> map) {
        com.xiaomi.channel.commonutils.logger.b.m538a("MoleInfo：\u3000" + eg.b(map));
    }
}
