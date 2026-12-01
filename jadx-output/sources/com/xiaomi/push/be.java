package com.xiaomi.push;

import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
class be implements Runnable {
    final /* synthetic */ IBinder a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ bc.b f125a;

    be(bc.b bVar, IBinder iBinder) {
        this.f125a = bVar;
        this.a = iBinder;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String packageName = bc.this.f120a.getPackageName();
            String strE = bc.this.e();
            bc.a aVar = new bc.a();
            aVar.f124a = bc.c.a(this.a, packageName, strE, "GUID");
            aVar.b = bc.c.a(this.a, packageName, strE, "OUID");
            aVar.c = bc.c.a(this.a, packageName, strE, "DUID");
            aVar.d = bc.c.a(this.a, packageName, strE, "AUID");
            bc.this.f122a = aVar;
            bc.this.b();
            bc.this.f119a = 2;
            synchronized (bc.this.f123a) {
                try {
                    bc.this.f123a.notifyAll();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            bc.this.b();
            bc.this.f119a = 2;
            synchronized (bc.this.f123a) {
                try {
                    bc.this.f123a.notifyAll();
                } catch (Exception unused3) {
                }
            }
        } catch (Throwable th) {
            bc.this.b();
            bc.this.f119a = 2;
            synchronized (bc.this.f123a) {
                try {
                    bc.this.f123a.notifyAll();
                } catch (Exception unused4) {
                }
                throw th;
            }
        }
    }
}
