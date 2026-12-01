package com.xiaomi.push.service.receivers;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
class a implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ NetworkStatusReceiver f990a;

    a(NetworkStatusReceiver networkStatusReceiver, Context context) {
        this.f990a = networkStatusReceiver;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f990a.a(this.a);
    }
}
