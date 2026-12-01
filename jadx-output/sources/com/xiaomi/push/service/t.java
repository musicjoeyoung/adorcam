package com.xiaomi.push.service;

import com.xiaomi.push.gh;
import com.xiaomi.push.im;

/* JADX INFO: loaded from: classes3.dex */
final class t extends XMPushService.j {
    final /* synthetic */ im a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f991a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t(int i, XMPushService xMPushService, im imVar) {
        super(i);
        this.f991a = xMPushService;
        this.a = imVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send app absent message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            ab.a(this.f991a, ab.a(this.a.b(), this.a.m1021a()));
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f991a.a(10, e);
        }
    }
}
