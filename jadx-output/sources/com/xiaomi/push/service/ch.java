package com.xiaomi.push.service;

import com.xiaomi.push.ef;
import com.xiaomi.push.fx;
import com.xiaomi.push.ga;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class ch extends fx {
    final /* synthetic */ XMPushService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ch(XMPushService xMPushService, Map map, int i, String str, ga gaVar) {
        super(map, i, str, gaVar);
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.fx
    /* JADX INFO: renamed from: a */
    public byte[] mo871a() {
        try {
            ef.b bVar = new ef.b();
            bVar.a(bo.a().m1204a());
            return bVar.a();
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("getOBBString err: " + e.toString());
            return null;
        }
    }
}
