package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes3.dex */
class gf extends XMPushService.j {
    final /* synthetic */ gd a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Exception f409a;
    final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    gf(gd gdVar, int i, int i2, Exception exc) {
        super(i);
        this.a = gdVar;
        this.b = i2;
        this.f409a = exc;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "shutdown the connection. " + this.b + ", " + this.f409a;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        this.a.b.a(this.b, this.f409a);
    }
}
