package com.xiaomi.push;

import android.os.SystemClock;
import com.xiaomi.push.service.XMPushService;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes3.dex */
public class hk {
    private static final int a = fh.PING_RTT.a();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static long f459a = 0;

    static class a {
        static Hashtable<Integer, Long> a = new Hashtable<>();
    }

    public static void a() {
        if (f459a == 0 || SystemClock.elapsedRealtime() - f459a > 7200000) {
            f459a = SystemClock.elapsedRealtime();
            a(0, a);
        }
    }

    public static void a(int i) {
        fi fiVarM944a = hi.m942a().m944a();
        fiVarM944a.a(fh.CHANNEL_STATS_COUNTER.a());
        fiVarM944a.c(i);
        hi.m942a().a(fiVarM944a);
    }

    public static synchronized void a(int i, int i2) {
        try {
            if (i2 < 16777215) {
                a.a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
            } else {
                com.xiaomi.channel.commonutils.logger.b.d("stats key should less than 16777215");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void a(int i, int i2, int i3, String str, int i4) {
        fi fiVarM944a = hi.m942a().m944a();
        fiVarM944a.a((byte) i);
        fiVarM944a.a(i2);
        fiVarM944a.b(i3);
        fiVarM944a.b(str);
        fiVarM944a.c(i4);
        hi.m942a().a(fiVarM944a);
    }

    public static synchronized void a(int i, int i2, String str, int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i4 = (i << 24) | i2;
        if (a.a.containsKey(Integer.valueOf(i4))) {
            fi fiVarM944a = hi.m942a().m944a();
            fiVarM944a.a(i2);
            fiVarM944a.b((int) (jCurrentTimeMillis - a.a.get(Integer.valueOf(i4)).longValue()));
            fiVarM944a.b(str);
            if (i3 > -1) {
                fiVarM944a.c(i3);
            }
            hi.m942a().a(fiVarM944a);
            a.a.remove(Integer.valueOf(i2));
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("stats key not found");
        }
    }

    public static void a(XMPushService xMPushService, com.xiaomi.push.service.az.b bVar) {
        new hd(xMPushService, bVar).a();
    }

    public static void a(String str, int i, Exception exc) {
        fi fiVarM944a = hi.m942a().m944a();
        if (hi.a() != null && hi.a().f451a != null) {
            fiVarM944a.c(bk.c(hi.a().f451a) ? 1 : 0);
        }
        if (i > 0) {
            fiVarM944a.a(fh.GSLB_REQUEST_SUCCESS.a());
            fiVarM944a.b(str);
            fiVarM944a.b(i);
            hi.m942a().a(fiVarM944a);
            return;
        }
        try {
            hg.a aVarA = hg.a(exc);
            fiVarM944a.a(aVarA.a.a());
            fiVarM944a.c(aVarA.f448a);
            fiVarM944a.b(str);
            hi.m942a().a(fiVarM944a);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(String str, Exception exc) {
        try {
            hg.a aVarB = hg.b(exc);
            fi fiVarM944a = hi.m942a().m944a();
            fiVarM944a.a(aVarB.a.a());
            fiVarM944a.c(aVarB.f448a);
            fiVarM944a.b(str);
            if (hi.a() != null && hi.a().f451a != null) {
                fiVarM944a.c(bk.c(hi.a().f451a) ? 1 : 0);
            }
            hi.m942a().a(fiVarM944a);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte[] m948a() {
        fj fjVarM945a = hi.m942a().m945a();
        if (fjVarM945a != null) {
            return ja.a(fjVarM945a);
        }
        return null;
    }

    public static void b() {
        a(0, a, null, -1);
    }

    public static void b(String str, Exception exc) {
        try {
            hg.a aVarD = hg.d(exc);
            fi fiVarM944a = hi.m942a().m944a();
            fiVarM944a.a(aVarD.a.a());
            fiVarM944a.c(aVarD.f448a);
            fiVarM944a.b(str);
            if (hi.a() != null && hi.a().f451a != null) {
                fiVarM944a.c(bk.c(hi.a().f451a) ? 1 : 0);
            }
            hi.m942a().a(fiVarM944a);
        } catch (NullPointerException unused) {
        }
    }
}
