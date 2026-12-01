package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hu;

/* JADX INFO: loaded from: classes3.dex */
class aa implements Runnable {
    final /* synthetic */ MiTinyDataClient.a.C0044a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ hu f36a;

    aa(MiTinyDataClient.a.C0044a c0044a, hu huVar) {
        this.a = c0044a;
        this.f36a = huVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.f31a.add(this.f36a);
        this.a.a();
    }
}
