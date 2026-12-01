package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class ar implements Runnable {
    final /* synthetic */ ap.b a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ap f95a;

    ar(ap apVar, ap.b bVar) {
        this.f95a = apVar;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95a.a(this.a);
    }
}
