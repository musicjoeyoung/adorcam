package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class dh implements Runnable {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ dg f196a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Thread f197a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Throwable f198a;

    dh(dg dgVar, Thread thread, Throwable th, int i) {
        this.f196a = dgVar;
        this.f197a = thread;
        this.f198a = th;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f196a.a.a(this.f197a, this.f198a, this.a);
    }
}
