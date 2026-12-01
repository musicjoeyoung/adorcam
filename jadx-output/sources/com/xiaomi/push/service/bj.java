package com.xiaomi.push.service;

import com.xiaomi.push.hi;
import com.xiaomi.push.service.XMPushService.e;

/* JADX INFO: loaded from: classes3.dex */
class bj {
    private static int d = 300000;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f932a;
    private int b = 0;
    private int c = 0;
    private int a = 500;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f931a = 0;

    public bj(XMPushService xMPushService) {
        this.f932a = xMPushService;
    }

    private int a() {
        double d2;
        if (this.b > 8) {
            return 300000;
        }
        double dRandom = (Math.random() * 2.0d) + 1.0d;
        int i = this.b;
        if (i > 4) {
            d2 = 60000.0d;
        } else {
            if (i <= 1) {
                if (this.f931a == 0) {
                    return 0;
                }
                if (System.currentTimeMillis() - this.f931a >= 310000) {
                    this.a = 1000;
                    this.c = 0;
                    return 0;
                }
                int i2 = this.a;
                int i3 = d;
                if (i2 >= i3) {
                    return i2;
                }
                int i4 = this.c + 1;
                this.c = i4;
                if (i4 >= 4) {
                    return i3;
                }
                this.a = (int) (((double) i2) * 1.5d);
                return i2;
            }
            d2 = 10000.0d;
        }
        return (int) (dRandom * d2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1200a() {
        this.f931a = System.currentTimeMillis();
        this.f932a.a(1);
        this.b = 0;
    }

    public void a(boolean z) {
        if (!this.f932a.m1147a()) {
            com.xiaomi.channel.commonutils.logger.b.c("should not reconnect as no client or network.");
            return;
        }
        if (z) {
            if (!this.f932a.m1148a(1)) {
                this.b++;
            }
            this.f932a.a(1);
            XMPushService xMPushService = this.f932a;
            xMPushService.getClass();
            xMPushService.a(xMPushService.new e());
            return;
        }
        if (this.f932a.m1148a(1)) {
            return;
        }
        int iA = a();
        this.b++;
        com.xiaomi.channel.commonutils.logger.b.m538a("schedule reconnect in " + iA + "ms");
        XMPushService xMPushService2 = this.f932a;
        xMPushService2.getClass();
        xMPushService2.a(xMPushService2.new e(), (long) iA);
        if (this.b == 2 && hi.m942a().m947a()) {
            aj.b();
        }
        if (this.b == 3) {
            aj.a();
        }
    }
}
