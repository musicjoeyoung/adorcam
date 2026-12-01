package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class bq implements al {
    private static volatile bq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f940a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f941a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f942a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f944a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, a> f943a = new ConcurrentHashMap<>();

    public static abstract class a implements Runnable {
        long a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f945a;

        a(String str, long j) {
            this.f945a = str;
            this.a = j;
        }

        abstract void a(bq bqVar);

        @Override // java.lang.Runnable
        public void run() {
            if (bq.a != null) {
                Context context = bq.a.f941a;
                if (com.xiaomi.push.bk.d(context)) {
                    if (System.currentTimeMillis() - bq.a.f942a.getLong(":ts-" + this.f945a, 0L) > this.a || com.xiaomi.push.aj.a(context)) {
                        com.xiaomi.push.u.a(bq.a.f942a.edit().putLong(":ts-" + this.f945a, System.currentTimeMillis()));
                        a(bq.a);
                    }
                }
            }
        }
    }

    private bq(Context context) {
        this.f941a = context.getApplicationContext();
        this.f942a = context.getSharedPreferences("sync", 0);
    }

    public static bq a(Context context) {
        if (a == null) {
            synchronized (bq.class) {
                if (a == null) {
                    a = new bq(context);
                }
            }
        }
        return a;
    }

    public String a(String str, String str2) {
        return this.f942a.getString(str + Constants.COLON_SEPARATOR + str2, "");
    }

    @Override // com.xiaomi.push.service.al
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo1208a() {
        if (this.f944a) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f940a < 3600000) {
            return;
        }
        this.f940a = jCurrentTimeMillis;
        this.f944a = true;
        com.xiaomi.push.am.a(this.f941a).a(new br(this), (int) (Math.random() * 10.0d));
    }

    public void a(a aVar) {
        if (this.f943a.putIfAbsent(aVar.f945a, aVar) == null) {
            com.xiaomi.push.am.a(this.f941a).a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    public void a(String str, String str2, String str3) {
        com.xiaomi.push.u.a(a.f942a.edit().putString(str + Constants.COLON_SEPARATOR + str2, str3));
    }
}
