package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.gh;
import com.xiaomi.push.im;

/* JADX INFO: loaded from: classes3.dex */
final class x extends XMPushService.j {
    final /* synthetic */ im a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f995a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f996a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x(int i, XMPushService xMPushService, im imVar, String str) {
        super(i);
        this.f995a = xMPushService;
        this.a = imVar;
        this.f996a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send app absent ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            im imVarA = s.a((Context) this.f995a, this.a);
            imVarA.m1020a().a("absent_target_package", this.f996a);
            ab.a(this.f995a, imVarA);
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f995a.a(10, e);
        }
    }
}
