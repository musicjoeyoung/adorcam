package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes3.dex */
public class hh implements fz {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    fw f450a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    XMPushService f451a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Exception f452a;
    private long e;
    private long f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f449a = 0;
    private long b = 0;
    private long c = 0;
    private long d = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f453a = "";

    hh(XMPushService xMPushService) {
        this.e = 0L;
        this.f = 0L;
        this.f451a = xMPushService;
        b();
        int iMyUid = Process.myUid();
        try {
            this.f = TrafficStats.getUidRxBytes(iMyUid);
            this.e = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Failed to obtain traffic data during initialization: " + e);
            this.f = -1L;
            this.e = -1L;
        }
    }

    private void b() {
        this.b = 0L;
        this.d = 0L;
        this.f449a = 0L;
        this.c = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (bk.b(this.f451a)) {
            this.f449a = jElapsedRealtime;
        }
        if (this.f451a.m1152c()) {
            this.c = jElapsedRealtime;
        }
    }

    private synchronized void c() {
        com.xiaomi.channel.commonutils.logger.b.c("stat connpt = " + this.f453a + " netDuration = " + this.b + " ChannelDuration = " + this.d + " channelConnectedTime = " + this.c);
        fi fiVar = new fi();
        fiVar.f337a = (byte) 0;
        fiVar.a(fh.CHANNEL_ONLINE_RATE.a());
        fiVar.a(this.f453a);
        fiVar.d((int) (System.currentTimeMillis() / 1000));
        fiVar.b((int) (this.b / 1000));
        fiVar.c((int) (this.d / 1000));
        hi.m942a().a(fiVar);
        b();
    }

    Exception a() {
        return this.f452a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m941a() {
        XMPushService xMPushService = this.f451a;
        if (xMPushService == null) {
            return;
        }
        String strM644a = bk.m644a((Context) xMPushService);
        boolean zC = bk.c(this.f451a);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f449a;
        if (j > 0) {
            this.b += jElapsedRealtime - j;
            this.f449a = 0L;
        }
        long j2 = this.c;
        if (j2 != 0) {
            this.d += jElapsedRealtime - j2;
            this.c = 0L;
        }
        if (zC) {
            if ((!TextUtils.equals(this.f453a, strM644a) && this.b > 30000) || this.b > 5400000) {
                c();
            }
            this.f453a = strM644a;
            if (this.f449a == 0) {
                this.f449a = jElapsedRealtime;
            }
            if (this.f451a.m1152c()) {
                this.c = jElapsedRealtime;
            }
        }
    }

    @Override // com.xiaomi.push.fz
    public void a(fw fwVar) {
        this.a = 0;
        this.f452a = null;
        this.f450a = fwVar;
        this.f453a = bk.m644a((Context) this.f451a);
        hk.a(0, fh.CONN_SUCCESS.a());
    }

    @Override // com.xiaomi.push.fz
    public void a(fw fwVar, int i, Exception exc) {
        long uidRxBytes;
        long uidTxBytes;
        if (this.a == 0 && this.f452a == null) {
            this.a = i;
            this.f452a = exc;
            hk.b(fwVar.mo863a(), exc);
        }
        if (i == 22 && this.c != 0) {
            long jM861a = fwVar.m861a() - this.c;
            if (jM861a < 0) {
                jM861a = 0;
            }
            this.d += jM861a + ((long) (gc.b() / 2));
            this.c = 0L;
        }
        m941a();
        int iMyUid = Process.myUid();
        try {
            uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
            uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Failed to obtain traffic data: " + e);
            uidRxBytes = -1;
            uidTxBytes = -1L;
        }
        com.xiaomi.channel.commonutils.logger.b.c("Stats rx=" + (uidRxBytes - this.f) + ", tx=" + (uidTxBytes - this.e));
        this.f = uidRxBytes;
        this.e = uidTxBytes;
    }

    @Override // com.xiaomi.push.fz
    public void a(fw fwVar, Exception exc) {
        hk.a(0, fh.CHANNEL_CON_FAIL.a(), 1, fwVar.mo863a(), bk.c(this.f451a) ? 1 : 0);
        m941a();
    }

    @Override // com.xiaomi.push.fz
    public void b(fw fwVar) {
        m941a();
        this.c = SystemClock.elapsedRealtime();
        hk.a(0, fh.CONN_SUCCESS.a(), fwVar.mo863a(), fwVar.a());
    }
}
