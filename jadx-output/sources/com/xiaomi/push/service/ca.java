package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.fx;

/* JADX INFO: loaded from: classes3.dex */
class ca extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f952a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f953a;
    final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ca(XMPushService xMPushService, int i, int i2, byte[] bArr, String str) {
        super(i);
        this.a = xMPushService;
        this.b = i2;
        this.f953a = bArr;
        this.f952a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "clear account cache.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        o.m1232a((Context) this.a);
        az.a().m1193a("5");
        com.xiaomi.push.af.a(this.b);
        this.a.f839a.c(fx.a());
        this.a.a(this.f953a, this.f952a);
    }
}
