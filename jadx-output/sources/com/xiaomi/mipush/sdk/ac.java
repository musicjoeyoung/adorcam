package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes3.dex */
class ac implements Runnable {
    final /* synthetic */ NotificationClickedActivity a;

    ac(NotificationClickedActivity notificationClickedActivity) {
        this.a = notificationClickedActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.m538a("clicked activity finish by timeout.");
        this.a.finish();
    }
}
