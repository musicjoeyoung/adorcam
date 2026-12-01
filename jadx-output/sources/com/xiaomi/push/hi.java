package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.service.XMPushService;
import com.xm.sdk.struct.APPToDevS;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class hi {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f454a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private hh f456a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f457a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f458a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bm f455a = bm.a();

    static class a {
        static final hi a = new hi();
    }

    private fi a(bm.a aVar) {
        if (aVar.f131a == 0) {
            if (aVar.f132a instanceof fi) {
                return (fi) aVar.f132a;
            }
            return null;
        }
        fi fiVarM944a = m944a();
        fiVarM944a.a(fh.CHANNEL_STATS_COUNTER.a());
        fiVarM944a.c(aVar.f131a);
        fiVarM944a.c(aVar.f133a);
        return fiVarM944a;
    }

    private fj a(int i) {
        ArrayList arrayList = new ArrayList();
        fj fjVar = new fj(this.f457a, arrayList);
        if (!bk.e(this.f456a.f451a)) {
            fjVar.a(j.m(this.f456a.f451a));
        }
        ju juVar = new ju(i);
        jm jmVarA = new js.a().a(juVar);
        try {
            fjVar.b(jmVarA);
        } catch (jg unused) {
        }
        LinkedList<bm.a> linkedListM651a = this.f455a.m651a();
        while (linkedListM651a.size() > 0) {
            try {
                fi fiVarA = a(linkedListM651a.getLast());
                if (fiVarA != null) {
                    fiVarA.b(jmVarA);
                }
                if (juVar.a_() > i) {
                    break;
                }
                if (fiVarA != null) {
                    arrayList.add(fiVarA);
                }
                linkedListM651a.removeLast();
            } catch (jg | NoSuchElementException unused2) {
            }
        }
        return fjVar;
    }

    public static hh a() {
        hh hhVar;
        synchronized (a.a) {
            hhVar = a.a.f456a;
        }
        return hhVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static hi m942a() {
        return a.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m943a() {
        if (!this.f458a || System.currentTimeMillis() - this.f454a <= this.a) {
            return;
        }
        this.f458a = false;
        this.f454a = 0L;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized fi m944a() {
        fi fiVar;
        fiVar = new fi();
        fiVar.a(bk.m644a((Context) this.f456a.f451a));
        fiVar.f337a = (byte) 0;
        fiVar.f341b = 1;
        fiVar.d((int) (System.currentTimeMillis() / 1000));
        return fiVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized fj m945a() {
        fj fjVarA;
        if (b()) {
            fjVarA = a(!bk.e(this.f456a.f451a) ? APPToDevS.xMP2P_CMD_SET_CONNECT_WIFI_STATUS : 750);
        } else {
            fjVarA = null;
        }
        return fjVarA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m946a(int i) {
        if (i > 0) {
            int i2 = i * 1000;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.a == i2 && this.f458a) {
                return;
            }
            this.f458a = true;
            this.f454a = System.currentTimeMillis();
            this.a = i2;
            com.xiaomi.channel.commonutils.logger.b.c("enable dot duration = " + i2 + " start = " + this.f454a);
        }
    }

    synchronized void a(fi fiVar) {
        this.f455a.a(fiVar);
    }

    public synchronized void a(XMPushService xMPushService) {
        this.f456a = new hh(xMPushService);
        this.f457a = "";
        com.xiaomi.push.service.bo.a().a(new hj(this));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m947a() {
        return this.f458a;
    }

    boolean b() {
        m943a();
        return this.f458a && this.f455a.m650a() > 0;
    }
}
