package com.xiaomi.push.service;

import com.xiaomi.push.hq;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class b extends com.xiaomi.push.am.a {
    private ip a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private WeakReference<XMPushService> f925a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f926a;

    public b(ip ipVar, WeakReference<XMPushService> weakReference, boolean z) {
        this.a = ipVar;
        this.f925a = weakReference;
        this.f926a = z;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "22";
    }

    @Override // java.lang.Runnable
    public void run() {
        XMPushService xMPushService;
        WeakReference<XMPushService> weakReference = this.f925a;
        if (weakReference == null || this.a == null || (xMPushService = weakReference.get()) == null) {
            return;
        }
        this.a.a(aw.a());
        this.a.a(false);
        com.xiaomi.channel.commonutils.logger.b.c("MoleInfo aw_ping : send aw_Ping msg " + this.a.m1035a());
        try {
            String strC = this.a.c();
            xMPushService.a(strC, ja.a(ab.a(strC, this.a.b(), this.a, hq.Notification)), this.f926a);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("MoleInfo aw_ping : send help app ping error" + e.toString());
        }
    }
}
