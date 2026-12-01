package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class ap {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f90a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f91a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile b f92a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f93a;
    private final boolean b;

    private class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final LinkedBlockingQueue<b> f94a;

        public a() {
            super("PackageProcessor");
            this.f94a = new LinkedBlockingQueue<>();
        }

        private void a(int i, b bVar) {
            try {
                ap.this.f90a.sendMessage(ap.this.f90a.obtainMessage(i, bVar));
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }

        public void a(b bVar) {
            try {
                this.f94a.add(bVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = ap.this.a > 0 ? ap.this.a : Long.MAX_VALUE;
            while (!ap.this.f93a) {
                try {
                    b bVarPoll = this.f94a.poll(j, TimeUnit.SECONDS);
                    ap.this.f92a = bVarPoll;
                    if (bVarPoll != null) {
                        a(0, bVarPoll);
                        bVarPoll.b();
                        a(1, bVarPoll);
                    } else if (ap.this.a > 0) {
                        ap.this.a();
                    }
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            }
        }
    }

    public static abstract class b {
        public void a() {
        }

        public abstract void b();

        /* JADX INFO: renamed from: c */
        public void mo728c() {
        }
    }

    public ap() {
        this(false);
    }

    public ap(boolean z) {
        this(z, 0);
    }

    public ap(boolean z, int i) {
        this.f90a = null;
        this.f93a = false;
        this.a = 0;
        this.f90a = new aq(this, Looper.getMainLooper());
        this.b = z;
        this.a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        this.f91a = null;
        this.f93a = true;
    }

    public synchronized void a(b bVar) {
        if (this.f91a == null) {
            a aVar = new a();
            this.f91a = aVar;
            aVar.setDaemon(this.b);
            this.f93a = false;
            this.f91a.start();
        }
        this.f91a.a(bVar);
    }

    public void a(b bVar, long j) {
        this.f90a.postDelayed(new ar(this, bVar), j);
    }
}
