package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.gh;
import com.xiaomi.push.im;

/* JADX INFO: loaded from: classes3.dex */
final class w extends XMPushService.j {
    final /* synthetic */ im a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f994a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w(int i, XMPushService xMPushService, im imVar) {
        super(i);
        this.f994a = xMPushService;
        this.a = imVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for unrecognized new miui message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            im imVarA = s.a((Context) this.f994a, this.a);
            imVarA.m1020a().a("miui_message_unrecognized", "1");
            ab.a(this.f994a, imVarA);
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f994a.a(10, e);
        }
    }
}
