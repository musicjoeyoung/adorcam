package com.xiaomi.push.service;

import android.os.SystemClock;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static long a;
    private static long b;
    private static long c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final a f971a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final c f972a;

    private static final class a {
        private final c a;

        a(c cVar) {
            this.a = cVar;
        }

        protected void finalize() throws Throwable {
            try {
                synchronized (this.a) {
                    this.a.c = true;
                    this.a.notify();
                }
                super.finalize();
            } catch (Throwable th) {
                super.finalize();
                throw th;
            }
        }
    }

    public static abstract class b implements Runnable {
        protected int a;

        public b(int i) {
            this.a = i;
        }
    }

    private static final class c extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f975b;
        private boolean c;
        private volatile long a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private volatile boolean f974a = false;
        private long b = 50;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private a f973a = new a();

        private static final class a {
            private int a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private d[] f976a;
            private int b;
            private int c;

            private a() {
                this.a = 256;
                this.f976a = new d[256];
                this.b = 0;
                this.c = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int a(d dVar) {
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f976a;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }

            private void c() {
                int i = this.b;
                int i2 = i - 1;
                for (int i3 = (i - 2) / 2; this.f976a[i2].f977a < this.f976a[i3].f977a; i3 = (i3 - 1) / 2) {
                    d[] dVarArr = this.f976a;
                    d dVar = dVarArr[i2];
                    dVarArr[i2] = dVarArr[i3];
                    dVarArr[i3] = dVar;
                    i2 = i3;
                }
            }

            private void c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.b;
                    if (i2 >= i3 || i3 <= 0) {
                        return;
                    }
                    int i4 = i2 + 1;
                    if (i4 < i3 && this.f976a[i4].f977a < this.f976a[i2].f977a) {
                        i2 = i4;
                    }
                    if (this.f976a[i].f977a < this.f976a[i2].f977a) {
                        return;
                    }
                    d[] dVarArr = this.f976a;
                    d dVar = dVarArr[i];
                    dVarArr[i] = dVarArr[i2];
                    dVarArr[i2] = dVar;
                    int i5 = i2;
                    i2 = (i2 * 2) + 1;
                    i = i5;
                }
            }

            public d a() {
                return this.f976a[0];
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m1226a() {
                this.f976a = new d[this.a];
                this.b = 0;
            }

            public void a(int i) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    if (this.f976a[i2].a == i) {
                        this.f976a[i2].a();
                    }
                }
                b();
            }

            public void a(int i, b bVar) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    if (this.f976a[i2].f978a == bVar) {
                        this.f976a[i2].a();
                    }
                }
                b();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m1227a(d dVar) {
                d[] dVarArr = this.f976a;
                int length = dVarArr.length;
                int i = this.b;
                if (length == i) {
                    d[] dVarArr2 = new d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f976a = dVarArr2;
                }
                d[] dVarArr3 = this.f976a;
                int i2 = this.b;
                this.b = i2 + 1;
                dVarArr3[i2] = dVar;
                c();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m1228a() {
                return this.b == 0;
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m1229a(int i) {
                for (int i2 = 0; i2 < this.b; i2++) {
                    if (this.f976a[i2].a == i) {
                        return true;
                    }
                }
                return false;
            }

            public void b() {
                int i = 0;
                while (i < this.b) {
                    if (this.f976a[i].f980a) {
                        this.c++;
                        b(i);
                        i--;
                    }
                    i++;
                }
            }

            public void b(int i) {
                int i2;
                if (i < 0 || i >= (i2 = this.b)) {
                    return;
                }
                d[] dVarArr = this.f976a;
                int i3 = i2 - 1;
                this.b = i3;
                dVarArr[i] = dVarArr[i3];
                dVarArr[i3] = null;
                c(i);
            }
        }

        c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(d dVar) {
            this.f973a.m1227a(dVar);
            notify();
        }

        public synchronized void a() {
            this.f975b = true;
            this.f973a.m1226a();
            notify();
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m1225a() {
            return this.f974a && SystemClock.uptimeMillis() - this.a > 600000;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x008e, code lost:
        
            r10.a = android.os.SystemClock.uptimeMillis();
            r10.f974a = true;
            r2.f978a.run();
            r10.f974a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x009f, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00a0, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00a1, code lost:
        
            r10.f975b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a4, code lost:
        
            throw r1;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r10 = this;
            L0:
                monitor-enter(r10)
                boolean r0 = r10.f975b     // Catch: java.lang.Throwable -> Lae
                if (r0 == 0) goto L7
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lae
                return
            L7:
                com.xiaomi.push.service.j$c$a r0 = r10.f973a     // Catch: java.lang.Throwable -> Lae
                boolean r0 = r0.m1228a()     // Catch: java.lang.Throwable -> Lae
                if (r0 == 0) goto L1a
                boolean r0 = r10.c     // Catch: java.lang.Throwable -> Lae
                if (r0 == 0) goto L15
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lae
                return
            L15:
                r10.wait()     // Catch: java.lang.InterruptedException -> L18 java.lang.Throwable -> Lae
            L18:
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lae
                goto L0
            L1a:
                long r0 = com.xiaomi.push.service.j.a()     // Catch: java.lang.Throwable -> Lae
                com.xiaomi.push.service.j$c$a r2 = r10.f973a     // Catch: java.lang.Throwable -> Lae
                com.xiaomi.push.service.j$d r2 = r2.a()     // Catch: java.lang.Throwable -> Lae
                java.lang.Object r3 = r2.f979a     // Catch: java.lang.Throwable -> Lae
                monitor-enter(r3)     // Catch: java.lang.Throwable -> Lae
                boolean r4 = r2.f980a     // Catch: java.lang.Throwable -> Lab
                r5 = 0
                if (r4 == 0) goto L33
                com.xiaomi.push.service.j$c$a r0 = r10.f973a     // Catch: java.lang.Throwable -> Lab
                r0.b(r5)     // Catch: java.lang.Throwable -> Lab
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lab
                goto L18
            L33:
                long r6 = r2.f977a     // Catch: java.lang.Throwable -> Lab
                long r6 = r6 - r0
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lab
                r0 = 50
                r3 = 0
                int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r8 <= 0) goto L55
                long r2 = r10.b     // Catch: java.lang.Throwable -> Lae
                int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r4 <= 0) goto L46
                r6 = r2
            L46:
                long r2 = r2 + r0
                r10.b = r2     // Catch: java.lang.Throwable -> Lae
                r0 = 500(0x1f4, double:2.47E-321)
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 <= 0) goto L51
                r10.b = r0     // Catch: java.lang.Throwable -> Lae
            L51:
                r10.wait(r6)     // Catch: java.lang.InterruptedException -> L18 java.lang.Throwable -> Lae
                goto L18
            L55:
                r10.b = r0     // Catch: java.lang.Throwable -> Lae
                java.lang.Object r0 = r2.f979a     // Catch: java.lang.Throwable -> Lae
                monitor-enter(r0)     // Catch: java.lang.Throwable -> Lae
                com.xiaomi.push.service.j$c$a r1 = r10.f973a     // Catch: java.lang.Throwable -> La8
                com.xiaomi.push.service.j$d r1 = r1.a()     // Catch: java.lang.Throwable -> La8
                long r6 = r1.f977a     // Catch: java.lang.Throwable -> La8
                long r8 = r2.f977a     // Catch: java.lang.Throwable -> La8
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 == 0) goto L6f
                com.xiaomi.push.service.j$c$a r1 = r10.f973a     // Catch: java.lang.Throwable -> La8
                int r1 = com.xiaomi.push.service.j.c.a.a(r1, r2)     // Catch: java.lang.Throwable -> La8
                goto L70
            L6f:
                r1 = 0
            L70:
                boolean r6 = r2.f980a     // Catch: java.lang.Throwable -> La8
                if (r6 == 0) goto L7f
                com.xiaomi.push.service.j$c$a r1 = r10.f973a     // Catch: java.lang.Throwable -> La8
                int r2 = com.xiaomi.push.service.j.c.a.a(r1, r2)     // Catch: java.lang.Throwable -> La8
                r1.b(r2)     // Catch: java.lang.Throwable -> La8
                monitor-exit(r0)     // Catch: java.lang.Throwable -> La8
                goto L18
            L7f:
                long r6 = r2.f977a     // Catch: java.lang.Throwable -> La8
                r2.a(r6)     // Catch: java.lang.Throwable -> La8
                com.xiaomi.push.service.j$c$a r6 = r10.f973a     // Catch: java.lang.Throwable -> La8
                r6.b(r1)     // Catch: java.lang.Throwable -> La8
                r2.f977a = r3     // Catch: java.lang.Throwable -> La8
                monitor-exit(r0)     // Catch: java.lang.Throwable -> La8
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lae
                r0 = 1
                long r3 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L9f
                r10.a = r3     // Catch: java.lang.Throwable -> L9f
                r10.f974a = r0     // Catch: java.lang.Throwable -> L9f
                com.xiaomi.push.service.j$b r1 = r2.f978a     // Catch: java.lang.Throwable -> L9f
                r1.run()     // Catch: java.lang.Throwable -> L9f
                r10.f974a = r5     // Catch: java.lang.Throwable -> L9f
                goto L0
            L9f:
                r1 = move-exception
                monitor-enter(r10)
                r10.f975b = r0     // Catch: java.lang.Throwable -> La5
                monitor-exit(r10)     // Catch: java.lang.Throwable -> La5
                throw r1
            La5:
                r0 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> La5
                throw r0
            La8:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> La8
                throw r1     // Catch: java.lang.Throwable -> Lae
            Lab:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lab
                throw r0     // Catch: java.lang.Throwable -> Lae
            Lae:
                r0 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lae
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.j.c.run():void");
        }
    }

    static class d {
        int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        long f977a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        b f978a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final Object f979a = new Object();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f980a;
        private long b;

        d() {
        }

        void a(long j) {
            synchronized (this.f979a) {
                this.b = j;
            }
        }

        public boolean a() {
            boolean z;
            synchronized (this.f979a) {
                z = !this.f980a && this.f977a > 0;
                this.f980a = true;
            }
            return z;
        }
    }

    static {
        long jElapsedRealtime = SystemClock.elapsedRealtime() > 0 ? SystemClock.elapsedRealtime() : 0L;
        a = jElapsedRealtime;
        b = jElapsedRealtime;
    }

    public j() {
        this(false);
    }

    public j(String str) {
        this(str, false);
    }

    public j(String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        c cVar = new c(str, z);
        this.f972a = cVar;
        this.f971a = new a(cVar);
    }

    public j(boolean z) {
        this("Timer-" + b(), z);
    }

    static synchronized long a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = b;
        if (jElapsedRealtime > j) {
            a += jElapsedRealtime - j;
        }
        b = jElapsedRealtime;
        return a;
    }

    private static synchronized long b() {
        long j;
        j = c;
        c = 1 + j;
        return j;
    }

    private void b(b bVar, long j) {
        synchronized (this.f972a) {
            if (this.f972a.f975b) {
                throw new IllegalStateException("Timer was canceled");
            }
            long jA = j + a();
            if (jA < 0) {
                throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + jA);
            }
            d dVar = new d();
            dVar.a = bVar.a;
            dVar.f978a = bVar;
            dVar.f977a = jA;
            this.f972a.a(dVar);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1220a() {
        com.xiaomi.channel.commonutils.logger.b.m538a("quit. finalizer:" + this.f971a);
        this.f972a.a();
    }

    public void a(int i) {
        synchronized (this.f972a) {
            this.f972a.f973a.a(i);
        }
    }

    public void a(int i, b bVar) {
        synchronized (this.f972a) {
            this.f972a.f973a.a(i, bVar);
        }
    }

    public void a(b bVar) {
        if (com.xiaomi.channel.commonutils.logger.b.a() >= 1 || Thread.currentThread() == this.f972a) {
            bVar.run();
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
    }

    public void a(b bVar, long j) {
        if (j >= 0) {
            b(bVar, j);
        } else {
            throw new IllegalArgumentException("delay < 0: " + j);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1221a() {
        return this.f972a.m1225a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1222a(int i) {
        boolean zM1229a;
        synchronized (this.f972a) {
            zM1229a = this.f972a.f973a.m1229a(i);
        }
        return zM1229a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m1223b() {
        synchronized (this.f972a) {
            this.f972a.f973a.m1226a();
        }
    }
}
