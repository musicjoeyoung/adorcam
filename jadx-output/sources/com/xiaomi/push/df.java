package com.xiaomi.push;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class df {
    private static volatile df a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ThreadPoolExecutor f191a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f192a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private dj f193a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Object f194a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread.UncaughtExceptionHandler f195a = Thread.getDefaultUncaughtExceptionHandler();

    private df(Context context) {
        this.f192a = context.getApplicationContext();
        this.f193a = new dj(context);
        Thread.setDefaultUncaughtExceptionHandler(new dg(this));
    }

    private static df a(Context context) {
        if (a == null) {
            synchronized (df.class) {
                if (a == null) {
                    a = new df(context);
                }
            }
        }
        return a;
    }

    private String a() {
        if (ai.f83a && w.m1241a(this.f192a)) {
            String strA = v.a("log.tag.debug.sdk.cr", "");
            if (!TextUtils.isEmpty(strA)) {
                com.xiaomi.channel.commonutils.logger.b.m538a("[debug] scr rep url：" + strA);
                return strA;
            }
        }
        if (dk.m721a()) {
            return "https://api.xmpush.xiaomi.com/v1/trace/report/sdk";
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m713a() {
        com.xiaomi.channel.commonutils.logger.b.m538a("scr init in " + Process.myPid());
        f191a.execute(new di(this));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m714a(Context context) {
        if (context == null || m.m1117a(context)) {
            com.xiaomi.channel.commonutils.logger.b.b("scr the conditions are not met");
            return;
        }
        try {
            a(context).m713a();
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m538a("scr init error " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Thread thread, Throwable th) {
        if (this.f195a != null) {
            com.xiaomi.channel.commonutils.logger.b.b("scr dispatch to " + this.f195a);
            this.f195a.uncaughtException(thread, th);
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("scr kill process " + Process.myPid());
        Process.killProcess(Process.myPid());
        System.exit(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Thread thread, Throwable th, int i) {
        try {
            try {
                if (!m716a()) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("scr not enabled, dispatch this ex");
                    a(thread, th);
                    return;
                }
                String stackTraceString = Log.getStackTraceString(th);
                if (dk.m723a(stackTraceString)) {
                    this.f193a.a(dk.b(stackTraceString), i);
                    b();
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m538a("scr not found, dispatch this ex");
                    a(thread, th);
                }
            } catch (Throwable unused) {
                com.xiaomi.channel.commonutils.logger.b.m538a("scr handle error " + th);
            }
        } finally {
            a(thread, th);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m716a() {
        return dk.m722a(this.f192a) && dk.m721a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            if (m717b()) {
                JSONArray jSONArrayM718a = this.f193a.m718a();
                if (jSONArrayM718a != null && jSONArrayM718a.length() > 0) {
                    HashMap map = new HashMap();
                    map.put("report", jSONArrayM718a.toString());
                    bi biVarB = bk.b(this.f192a, a(), map);
                    int i = biVarB != null ? biVarB.a : -1;
                    com.xiaomi.channel.commonutils.logger.b.b("scr response code " + i);
                    if (i == 200) {
                        int i2 = new JSONObject(biVarB.a()).getInt("code");
                        if (i2 == 0) {
                            this.f193a.m719a();
                            return;
                        }
                        com.xiaomi.channel.commonutils.logger.b.b("scr error code " + i2);
                        return;
                    }
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.b("scr no data to rep");
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m538a("scr rep error " + th);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private boolean m717b() {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f193a.a();
        if (jCurrentTimeMillis < 180000) {
            str = "scr not rep because time " + jCurrentTimeMillis;
        } else {
            if (bk.e(this.f192a)) {
                return true;
            }
            str = "scr not rep because net is other";
        }
        com.xiaomi.channel.commonutils.logger.b.b(str);
        return false;
    }
}
