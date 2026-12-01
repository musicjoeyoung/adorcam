package com.xiaomi.push.service;

import com.xiaomi.mipush.sdk.ErrorCode;

/* JADX INFO: loaded from: classes3.dex */
final class ae implements az.b.a {
    final /* synthetic */ XMPushService a;

    ae(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.service.az.b.a
    public void a(az.c cVar, az.c cVar2, int i) {
        if (cVar2 == az.c.binded) {
            r.a(this.a);
            r.b(this.a);
        } else if (cVar2 == az.c.unbind) {
            r.a(this.a, ErrorCode.ERROR_SERVICE_UNAVAILABLE, " the push is not connected.");
        }
    }
}
