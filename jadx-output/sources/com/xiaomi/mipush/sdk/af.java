package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class af {
    private static volatile af a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f37a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<x> f38a = new ArrayList();

    private af(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f37a = applicationContext;
        if (applicationContext == null) {
            this.f37a = context;
        }
    }

    public static af a(Context context) {
        if (a == null) {
            synchronized (af.class) {
                if (a == null) {
                    a = new af(context);
                }
            }
        }
        return a;
    }

    public int a(String str) {
        synchronized (this.f38a) {
            x xVar = new x();
            xVar.f77a = str;
            if (this.f38a.contains(xVar)) {
                for (x xVar2 : this.f38a) {
                    if (xVar2.equals(xVar)) {
                        return xVar2.a;
                    }
                }
            }
            return 0;
        }
    }

    public synchronized String a(au auVar) {
        return this.f37a.getSharedPreferences("mipush_extra", 0).getString(auVar.name(), "");
    }

    public synchronized void a(au auVar, String str) {
        SharedPreferences sharedPreferences = this.f37a.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(auVar.name(), str).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m558a(String str) {
        synchronized (this.f38a) {
            x xVar = new x();
            xVar.a = 0;
            xVar.f77a = str;
            if (this.f38a.contains(xVar)) {
                this.f38a.remove(xVar);
            }
            this.f38a.add(xVar);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m559a(String str) {
        synchronized (this.f38a) {
            x xVar = new x();
            xVar.f77a = str;
            return this.f38a.contains(xVar);
        }
    }

    public void b(String str) {
        synchronized (this.f38a) {
            x xVar = new x();
            xVar.f77a = str;
            if (this.f38a.contains(xVar)) {
                for (x xVar2 : this.f38a) {
                    if (xVar.equals(xVar2)) {
                        xVar = xVar2;
                        break;
                    }
                }
            }
            xVar.a++;
            this.f38a.remove(xVar);
            this.f38a.add(xVar);
        }
    }

    public void c(String str) {
        synchronized (this.f38a) {
            x xVar = new x();
            xVar.f77a = str;
            if (this.f38a.contains(xVar)) {
                this.f38a.remove(xVar);
            }
        }
    }
}
