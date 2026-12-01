package com.xiaomi.push;

import android.os.SystemClock;
import android.util.Pair;
import androidx.core.os.EnvironmentCompat;
import com.xiaomi.push.service.XMPushService;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fw {
    private static final AtomicInteger a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f384a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected fx f387a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected XMPushService f389a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f385a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected long f386a = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected volatile long f394b = 0;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    protected volatile long f397c = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private LinkedList<Pair<Integer, Long>> f392a = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Collection<fz> f391a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected final Map<gb, a> f393a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected final Map<gb, a> f396b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected gi f388a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected String f390a = "";

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected String f395b = "";
    private int c = 2;
    protected final int b = a.getAndIncrement();
    private long e = 0;
    protected long d = 0;

    public static class a {
        private gb a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private gj f398a;

        public a(gb gbVar, gj gjVar) {
            this.a = gbVar;
            this.f398a = gjVar;
        }

        public void a(fl flVar) {
            this.a.a(flVar);
        }

        public void a(gn gnVar) {
            gj gjVar = this.f398a;
            if (gjVar == null || gjVar.mo859a(gnVar)) {
                this.a.a(gnVar);
            }
        }
    }

    static {
        f384a = false;
        try {
            f384a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        gc.m914a();
    }

    protected fw(XMPushService xMPushService, fx fxVar) {
        this.f387a = fxVar;
        this.f389a = xMPushService;
        m866b();
    }

    private String a(int i) {
        if (i == 1) {
            return "connected";
        }
        if (i == 0) {
            return "connecting";
        }
        return i == 2 ? "disconnected" : EnvironmentCompat.MEDIA_UNKNOWN;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m860a(int i) {
        synchronized (this.f392a) {
            try {
                if (i == 1) {
                    this.f392a.clear();
                } else {
                    this.f392a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                    if (this.f392a.size() > 6) {
                        this.f392a.remove(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a() {
        return this.f385a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m861a() {
        return this.f397c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public fx m862a() {
        return this.f387a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo863a() {
        return this.f387a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected Map<gb, a> m864a() {
        return this.f393a;
    }

    public void a(int i, int i2, Exception exc) {
        int i3 = this.c;
        if (i != i3) {
            com.xiaomi.channel.commonutils.logger.b.m538a(String.format("update the connection status. %1$s -> %2$s : %3$s ", a(i3), a(i), com.xiaomi.push.service.bd.a(i2)));
        }
        if (bk.b(this.f389a)) {
            m860a(i);
        }
        if (i == 1) {
            this.f389a.a(10);
            if (this.c != 0) {
                com.xiaomi.channel.commonutils.logger.b.m538a("try set connected while not connecting.");
            }
            this.c = i;
            Iterator<fz> it = this.f391a.iterator();
            while (it.hasNext()) {
                it.next().b(this);
            }
            return;
        }
        if (i == 0) {
            if (this.c != 2) {
                com.xiaomi.channel.commonutils.logger.b.m538a("try set connecting while not disconnected.");
            }
            this.c = i;
            Iterator<fz> it2 = this.f391a.iterator();
            while (it2.hasNext()) {
                it2.next().a(this);
            }
            return;
        }
        if (i == 2) {
            this.f389a.a(10);
            int i4 = this.c;
            if (i4 == 0) {
                Iterator<fz> it3 = this.f391a.iterator();
                while (it3.hasNext()) {
                    it3.next().a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                Iterator<fz> it4 = this.f391a.iterator();
                while (it4.hasNext()) {
                    it4.next().a(this, i2, exc);
                }
            }
            this.c = i;
        }
    }

    public void a(fz fzVar) {
        if (fzVar == null || this.f391a.contains(fzVar)) {
            return;
        }
        this.f391a.add(fzVar);
    }

    public void a(gb gbVar, gj gjVar) {
        if (gbVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f393a.put(gbVar, new a(gbVar, gjVar));
    }

    public abstract void a(gn gnVar);

    public abstract void a(com.xiaomi.push.service.az.b bVar);

    public synchronized void a(String str) {
        if (this.c == 0) {
            com.xiaomi.channel.commonutils.logger.b.m538a("setChallenge hash = " + bp.a(str).substring(0, 8));
            this.f390a = str;
            a(1, 0, null);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m538a("ignore setChallenge because connection was disconnected");
        }
    }

    public abstract void a(String str, String str2);

    public abstract void a(fl[] flVarArr);

    /* JADX INFO: renamed from: a */
    public boolean mo855a() {
        return false;
    }

    public synchronized boolean a(long j) {
        return this.e >= j;
    }

    public int b() {
        return this.c;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m865b() {
        return this.f387a.b();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m866b() {
        String property;
        if (this.f387a.m870a() && this.f388a == null) {
            Class<?> cls = null;
            try {
                property = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                property = null;
            }
            if (property != null) {
                try {
                    cls = Class.forName(property);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (cls == null) {
                this.f388a = new fu(this);
                return;
            }
            try {
                this.f388a = (gi) cls.getConstructor(fw.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e2) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e2);
            }
        }
    }

    public abstract void b(int i, Exception exc);

    public abstract void b(fl flVar);

    public void b(fz fzVar) {
        this.f391a.remove(fzVar);
    }

    public void b(gb gbVar, gj gjVar) {
        if (gbVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f396b.put(gbVar, new a(gbVar, gjVar));
    }

    public abstract void b(boolean z);

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m867b() {
        return this.c == 0;
    }

    public synchronized void c() {
        this.e = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m868c() {
        return this.c == 1;
    }

    public void d() {
        synchronized (this.f392a) {
            this.f392a.clear();
        }
    }
}
