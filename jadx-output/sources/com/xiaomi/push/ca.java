package com.xiaomi.push;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
class ca extends am.a {
    final /* synthetic */ by a;

    ca(by byVar) {
        this.a = byVar;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "10054";
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.c("exec== DbSizeControlJob");
        ck.a(this.a.f138a).a(new cd(this.a.c(), new WeakReference(this.a.f138a)));
        this.a.b("check_time");
    }
}
