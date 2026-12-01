package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
class bc extends XMPushService.j {
    final /* synthetic */ az.b.c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bc(az.b.c cVar, int i) {
        super(i);
        this.a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "check peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        if (az.a().a(this.a.f923a.g, this.a.f923a.f919b).f910a == null) {
            az.b.this.f912a.a(this.a.f923a.g, this.a.f923a.f919b, 2, null, null);
        }
    }
}
