package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
class ce implements Runnable {
    final /* synthetic */ XMPushService a;

    ce(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.f854a = true;
        try {
            com.xiaomi.channel.commonutils.logger.b.m538a("try to trigger the wifi digest broadcast.");
            Object systemService = this.a.getApplicationContext().getSystemService("MiuiWifiService");
            if (systemService != null) {
                com.xiaomi.push.bl.b(systemService, "sendCurrentWifiDigestInfo", new Object[0]);
            }
        } catch (Throwable unused) {
        }
    }
}
