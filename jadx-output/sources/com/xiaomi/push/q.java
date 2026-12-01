package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes3.dex */
final class q implements Runnable {
    final /* synthetic */ ComponentName a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Context f819a;

    q(Context context, ComponentName componentName) {
        this.f819a = context;
        this.a = componentName;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            PackageManager packageManager = this.f819a.getPackageManager();
            if (packageManager.getComponentEnabledSetting(this.a) != 2) {
                packageManager.setComponentEnabledSetting(this.a, 2, 1);
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m538a("close static register of network status receiver failed:" + th);
        }
    }
}
