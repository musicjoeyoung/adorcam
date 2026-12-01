package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class ac extends bq.a {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ n f873a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ac(String str, long j, XMPushService xMPushService, n nVar) {
        super(str, j);
        this.a = xMPushService;
        this.f873a = nVar;
    }

    @Override // com.xiaomi.push.service.bq.a
    void a(bq bqVar) {
        String strA = bqVar.a("GAID", "gaid");
        String strA2 = com.xiaomi.push.j.a((Context) this.a);
        if (TextUtils.isEmpty(strA2) || TextUtils.equals(strA, strA2)) {
            return;
        }
        bqVar.a("GAID", "gaid", strA2);
        ip ipVar = new ip();
        ipVar.b(this.f873a.d);
        ipVar.c(ia.ClientInfoUpdate.f503a);
        ipVar.a(aw.a());
        ipVar.a(new HashMap());
        ipVar.m1036a().put("gaid", strA2);
        byte[] bArrA = ja.a(ab.a(this.a.getPackageName(), this.f873a.d, ipVar, hq.Notification));
        XMPushService xMPushService = this.a;
        xMPushService.a(xMPushService.getPackageName(), bArrA, true);
    }
}
