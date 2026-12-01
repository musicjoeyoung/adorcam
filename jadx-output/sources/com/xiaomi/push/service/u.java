package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.gh;
import com.xiaomi.push.im;

/* JADX INFO: loaded from: classes3.dex */
final class u extends XMPushService.j {
    final /* synthetic */ im a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f992a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u(int i, XMPushService xMPushService, im imVar) {
        super(i);
        this.f992a = xMPushService;
        this.a = imVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            ab.a(this.f992a, s.a((Context) this.f992a, this.a));
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f992a.a(10, e);
        }
    }
}
