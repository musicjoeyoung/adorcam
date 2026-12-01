package com.xiaomi.clientreport.manager;

import com.xiaomi.push.br;

/* JADX INFO: loaded from: classes3.dex */
class h implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ br f17a;

    h(a aVar, br brVar) {
        this.a = aVar;
        this.f17a = brVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17a.run();
    }
}
