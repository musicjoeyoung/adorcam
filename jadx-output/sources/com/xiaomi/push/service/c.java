package com.xiaomi.push.service;

import com.xiaomi.push.fl;
import com.xiaomi.push.gh;

/* JADX INFO: loaded from: classes3.dex */
class c extends XMPushService.j {
    private XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fl[] f951a;

    public c(XMPushService xMPushService, fl[] flVarArr) {
        super(4);
        this.a = xMPushService;
        this.f951a = flVarArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        try {
            fl[] flVarArr = this.f951a;
            if (flVarArr != null) {
                this.a.a(flVarArr);
            }
        } catch (gh e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.a.a(10, e);
        }
    }
}
