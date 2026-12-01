package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes3.dex */
class ge extends XMPushService.j {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ gd f408a;
    final /* synthetic */ long b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ge(gd gdVar, int i, long j, long j2) {
        super(i);
        this.f408a = gdVar;
        this.a = j;
        this.b = j2;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "check the ping-pong." + this.b;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo917a() {
        Thread.yield();
        if (!this.f408a.c() || this.f408a.a(this.a)) {
            return;
        }
        com.xiaomi.push.service.i.a(this.f408a.b).m1217b();
        this.f408a.b.a(22, (Exception) null);
    }
}
