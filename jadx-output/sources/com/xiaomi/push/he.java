package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes3.dex */
class he extends XMPushService.j {
    final /* synthetic */ hd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    he(hd hdVar, int i) {
        super(i);
        this.a = hdVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "Handling bind stats";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        this.a.c();
    }
}
