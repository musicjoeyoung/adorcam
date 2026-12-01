package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class z implements Runnable {
    final /* synthetic */ Context a;

    z(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageHandleService.c(this.a);
    }
}
