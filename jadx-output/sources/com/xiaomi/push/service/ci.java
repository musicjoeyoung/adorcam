package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService.g;

/* JADX INFO: loaded from: classes3.dex */
class ci implements az.a {
    final /* synthetic */ XMPushService a;

    ci(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.service.az.a
    public void a() {
        this.a.e();
        if (az.a().m1188a() <= 0) {
            XMPushService xMPushService = this.a;
            xMPushService.a(xMPushService.new g(12, null));
        }
    }
}
