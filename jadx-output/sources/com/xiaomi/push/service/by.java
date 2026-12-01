package com.xiaomi.push.service;

import com.xiaomi.push.hq;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;

/* JADX INFO: loaded from: classes3.dex */
final class by implements Runnable {
    final /* synthetic */ ip a;

    by(ip ipVar) {
        this.a = ipVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArrA = ja.a(ab.a(this.a.c(), this.a.b(), this.a, hq.Notification));
        if (bx.a instanceof XMPushService) {
            ((XMPushService) bx.a).a(this.a.c(), bArrA, true);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m538a("UNDatas UploadNotificationDatas failed because not xmsf");
        }
    }
}
