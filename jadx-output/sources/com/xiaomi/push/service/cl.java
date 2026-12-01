package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
class cl extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cl(XMPushService xMPushService, int i) {
        super(i);
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "prepare the mi push account.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        ab.a(this.a);
        if (com.xiaomi.push.bk.b(this.a)) {
            this.a.a(true);
        }
    }
}
