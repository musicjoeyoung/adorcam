package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes3.dex */
public final class fc {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f326a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String f327a = XMJobService.class.getCanonicalName();
    private static int a = 0;

    interface a {
        void a();

        void a(boolean z);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        boolean mo836a();
    }

    public static synchronized void a() {
        if (f326a == null) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("[Alarm] stop alarm.");
        f326a.a();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    public static void a(Context context) {
        fd fdVar;
        Context applicationContext = context.getApplicationContext();
        if ("com.xiaomi.xmsf".equals(applicationContext.getPackageName())) {
            fdVar = new fd(applicationContext);
        } else {
            int i = 0;
            try {
                PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 4);
                if (packageInfo.services != null) {
                    ServiceInfo[] serviceInfoArr = packageInfo.services;
                    int length = serviceInfoArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i < length) {
                            try {
                                ServiceInfo serviceInfo = serviceInfoArr[i];
                                if ("android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                                    String str = f327a;
                                    if (str.equals(serviceInfo.name)) {
                                        i2 = 1;
                                    } else {
                                        try {
                                            if (str.equals(w.a(applicationContext, serviceInfo.name).getSuperclass().getCanonicalName())) {
                                                i2 = 1;
                                            }
                                        } catch (Exception unused) {
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                if (f327a.equals(serviceInfo.name) && "android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                                    i = 1;
                                    break;
                                }
                                i++;
                            } catch (Exception e) {
                                e = e;
                                i = i2;
                                com.xiaomi.channel.commonutils.logger.b.m538a("check service err : " + e.getMessage());
                            }
                        }
                        i = i2;
                        break;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
            if (i == 0 && w.m1241a(applicationContext)) {
                throw new RuntimeException("Should export service: " + f327a + " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file");
            }
            fdVar = new fd(applicationContext);
        }
        f326a = fdVar;
    }

    public static synchronized void a(Context context, int i) {
        int i2 = a;
        if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
            if (i == 2) {
                a = 2;
            } else {
                a = 0;
            }
        }
        int i3 = a;
        if (i2 != i3 && i3 == 2) {
            a();
            f326a = new ff(context);
        }
    }

    public static synchronized void a(boolean z) {
        if (f326a == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("timer is not initialized");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("[Alarm] register alarm. (" + z + ")");
        f326a.a(z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized boolean m835a() {
        a aVar = f326a;
        if (aVar == null) {
            return false;
        }
        return aVar.mo836a();
    }
}
