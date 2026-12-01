package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.gz;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class bo {
    private static bo a = new bo();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f935a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.ap.b f936a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ee.a f937a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f938a = new ArrayList();

    public static abstract class a {
        public void a(ee.a aVar) {
        }

        public void a(ef.b bVar) {
        }
    }

    private bo() {
    }

    public static bo a() {
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized String m1201a() {
        if (f935a == null) {
            SharedPreferences sharedPreferences = com.xiaomi.push.w.m1237a().getSharedPreferences("XMPushServiceConfig", 0);
            String string = sharedPreferences.getString("DeviceUUID", null);
            f935a = string;
            if (string == null) {
                String strA = com.xiaomi.push.j.a(com.xiaomi.push.w.m1237a(), false);
                f935a = strA;
                if (strA != null) {
                    sharedPreferences.edit().putString("DeviceUUID", f935a).commit();
                }
            }
        }
        return f935a;
    }

    private void b() throws Throwable {
        if (this.f937a == null) {
            d();
        }
    }

    private void c() {
        if (this.f936a != null) {
            return;
        }
        bp bpVar = new bp(this);
        this.f936a = bpVar;
        gz.a(bpVar);
    }

    private void d() throws Throwable {
        BufferedInputStream bufferedInputStream;
        Exception e;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(com.xiaomi.push.w.m1237a().openFileInput("XMCloudCfg"));
                try {
                    this.f937a = ee.a.b(com.xiaomi.push.b.a(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    com.xiaomi.channel.commonutils.logger.b.m538a("load config failure: " + e.getMessage());
                }
            } catch (Throwable th) {
                th = th;
                bufferedInputStream2 = bufferedInputStream;
                com.xiaomi.push.ac.a(bufferedInputStream2);
                throw th;
            }
        } catch (Exception e3) {
            bufferedInputStream = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            com.xiaomi.push.ac.a(bufferedInputStream2);
            throw th;
        }
        com.xiaomi.push.ac.a(bufferedInputStream);
        if (this.f937a == null) {
            this.f937a = new ee.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            if (this.f937a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(com.xiaomi.push.w.m1237a().openFileOutput("XMCloudCfg", 0));
                com.xiaomi.push.c cVarA = com.xiaomi.push.c.a(bufferedOutputStream);
                this.f937a.a(cVarA);
                cVarA.m666a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("save config failure: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    int m1204a() throws Throwable {
        b();
        ee.a aVar = this.f937a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ee.a m1205a() throws Throwable {
        b();
        return this.f937a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized void m1206a() {
        this.f938a.clear();
    }

    void a(ef.b bVar) {
        a[] aVarArr;
        if (bVar.m763d() && bVar.d() > m1204a()) {
            c();
        }
        synchronized (this) {
            List<a> list = this.f938a;
            aVarArr = (a[]) list.toArray(new a[list.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.a(bVar);
        }
    }

    public synchronized void a(a aVar) {
        this.f938a.add(aVar);
    }
}
