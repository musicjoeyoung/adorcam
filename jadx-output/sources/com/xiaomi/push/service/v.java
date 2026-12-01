package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.gh;
import com.xiaomi.push.im;

/* JADX INFO: loaded from: classes3.dex */
final class v extends XMPushService.j {
    final /* synthetic */ im a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f993a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v(int i, XMPushService xMPushService, im imVar) {
        super(i);
        this.f993a = xMPushService;
        this.a = imVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for obsleted message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            im imVarA = s.a((Context) this.f993a, this.a);
            imVarA.m1020a().a("message_obsleted", "1");
            ab.a(this.f993a, imVarA);
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f993a.a(10, e);
        }
    }
}
