package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class gg implements Runnable {
    final /* synthetic */ gd a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f410a;

    gg(gd gdVar, String str) {
        this.a = gdVar;
        this.f410a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        cw.a().a(this.f410a, true);
    }
}
