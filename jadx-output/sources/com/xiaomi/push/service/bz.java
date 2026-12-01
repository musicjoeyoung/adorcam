package com.xiaomi.push.service;

import com.xiaomi.push.fl;
import com.xiaomi.push.gb;
import com.xiaomi.push.gn;
import com.xiaomi.push.service.XMPushService.d;
import com.xiaomi.push.service.XMPushService.m;

/* JADX INFO: loaded from: classes3.dex */
class bz implements gb {
    final /* synthetic */ XMPushService a;

    bz(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.gb
    public void a(fl flVar) {
        XMPushService xMPushService = this.a;
        xMPushService.a(xMPushService.new d(flVar));
    }

    @Override // com.xiaomi.push.gb
    public void a(gn gnVar) {
        XMPushService xMPushService = this.a;
        xMPushService.a(xMPushService.new m(gnVar));
    }
}
