package com.xiaomi.push.service;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import com.xiaomi.push.gh;
import com.xiaomi.push.im;

/* JADX INFO: loaded from: classes3.dex */
final class y extends XMPushService.j {
    final /* synthetic */ im a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f997a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f998a;
    final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    y(int i, XMPushService xMPushService, im imVar, String str, String str2) {
        super(i);
        this.f997a = xMPushService;
        this.a = imVar;
        this.f998a = str;
        this.b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send wrong message ack for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            im imVarA = s.a((Context) this.f997a, this.a);
            imVarA.f624a.a(Constants.IPC_BUNDLE_KEY_SEND_ERROR, this.f998a);
            imVarA.f624a.a("reason", this.b);
            ab.a(this.f997a, imVarA);
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f997a.a(10, e);
        }
    }
}
