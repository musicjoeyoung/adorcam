package com.xiaomi.clientreport.manager;

import com.xiaomi.clientreport.data.PerfClientReport;

/* JADX INFO: loaded from: classes3.dex */
class c implements Runnable {
    final /* synthetic */ PerfClientReport a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ a f16a;

    c(a aVar, PerfClientReport perfClientReport) {
        this.f16a = aVar;
        this.a = perfClientReport;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f16a.b(this.a);
    }
}
