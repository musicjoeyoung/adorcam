package com.xiaomi.push.service;

import com.xiaomi.push.fl;
import com.xiaomi.push.gh;

/* JADX INFO: loaded from: classes3.dex */
class bm extends XMPushService.j {
    private fl a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f934a;

    public bm(XMPushService xMPushService, fl flVar) {
        super(4);
        this.f934a = xMPushService;
        this.a = flVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            fl flVar = this.a;
            if (flVar != null) {
                this.f934a.a(flVar);
            }
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f934a.a(10, e);
        }
    }
}
