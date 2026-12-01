package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class ad extends bq.a {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ n f874a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ad(String str, long j, XMPushService xMPushService, n nVar) {
        super(str, j);
        this.a = xMPushService;
        this.f874a = nVar;
    }

    @Override // com.xiaomi.push.service.bq.a
    void a(bq bqVar) {
        com.xiaomi.push.bb bbVarA = com.xiaomi.push.bb.a(this.a);
        String strA = bqVar.a("MSAID", "msaid");
        String str = bbVarA.mo620a() + bbVarA.mo622b() + bbVarA.c() + bbVarA.d();
        if (TextUtils.isEmpty(str) || TextUtils.equals(strA, str)) {
            return;
        }
        bqVar.a("MSAID", "msaid", str);
        ip ipVar = new ip();
        ipVar.b(this.f874a.d);
        ipVar.c(ia.ClientInfoUpdate.f503a);
        ipVar.a(aw.a());
        ipVar.a(new HashMap());
        bbVarA.a(ipVar.m1036a());
        byte[] bArrA = ja.a(ab.a(this.a.getPackageName(), this.f874a.d, ipVar, hq.Notification));
        XMPushService xMPushService = this.a;
        xMPushService.a(xMPushService.getPackageName(), bArrA, true);
    }
}
