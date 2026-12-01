package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class y implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Intent f78a;

    y(Context context, Intent intent) {
        this.a = context;
        this.f78a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.startService(this.f78a);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a(e.getMessage());
        }
    }
}
