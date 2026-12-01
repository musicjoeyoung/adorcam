package com.xiaomi.clientreport.manager;

import com.xiaomi.clientreport.data.EventClientReport;

/* JADX INFO: loaded from: classes3.dex */
class b implements Runnable {
    final /* synthetic */ EventClientReport a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ a f15a;

    b(a aVar, EventClientReport eventClientReport) {
        this.f15a = aVar;
        this.a = eventClientReport;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f15a.b(this.a);
    }
}
