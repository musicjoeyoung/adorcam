package com.xiaomi.push.service;

import com.xiaomi.push.gh;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.ih;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;

/* JADX INFO: loaded from: classes3.dex */
final class z extends XMPushService.j {
    final /* synthetic */ im a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ip f999a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1000a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z(int i, ip ipVar, im imVar, XMPushService xMPushService) {
        super(i);
        this.f999a = ipVar;
        this.a = imVar;
        this.f1000a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for clear push message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            ih ihVar = new ih();
            ihVar.c(ia.CancelPushMessageACK.f503a);
            ihVar.a(this.f999a.m1035a());
            ihVar.a(this.f999a.a());
            ihVar.b(this.f999a.b());
            ihVar.e(this.f999a.c());
            ihVar.a(0L);
            ihVar.d("success clear push message.");
            ab.a(this.f1000a, ab.b(this.a.b(), this.a.m1021a(), ihVar, hq.Notification));
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.d("clear push message. " + e);
            this.f1000a.a(10, e);
        }
    }
}
