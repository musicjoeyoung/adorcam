package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
class bb extends XMPushService.j {
    final /* synthetic */ az.b.c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bb(az.b.c cVar, int i) {
        super(i);
        this.a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "clear peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        if (this.a.a == this.a.f923a.f910a) {
            com.xiaomi.channel.commonutils.logger.b.b("clean peer, chid = " + this.a.f923a.g);
            this.a.f923a.f910a = null;
        }
    }
}
