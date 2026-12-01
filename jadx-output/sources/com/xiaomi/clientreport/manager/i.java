package com.xiaomi.clientreport.manager;

import com.xiaomi.push.bs;

/* JADX INFO: loaded from: classes3.dex */
class i implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ bs f18a;

    i(a aVar, bs bsVar) {
        this.a = aVar;
        this.f18a = bsVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f18a.run();
    }
}
