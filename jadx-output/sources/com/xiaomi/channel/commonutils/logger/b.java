package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.push.m;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    private static int a = 2;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Context f0a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f6a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f3a = "XMPush-" + Process.myPid();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static LoggerInterface f1a = new a();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final HashMap<Integer, Long> f4a = new HashMap<>();
    private static final HashMap<Integer, String> b = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Integer f2a = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static AtomicInteger f5a = new AtomicInteger(1);

    static class a implements LoggerInterface {
        private String a = b.f3a;

        a() {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str) {
            Log.v(this.a, str);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str, Throwable th) {
            Log.v(this.a, str, th);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void setTag(String str) {
            this.a = str;
        }
    }

    public static int a() {
        return a;
    }

    public static Integer a(String str) {
        if (a > 1) {
            return f2a;
        }
        Integer numValueOf = Integer.valueOf(f5a.incrementAndGet());
        f4a.put(numValueOf, Long.valueOf(System.currentTimeMillis()));
        b.put(numValueOf, str);
        f1a.log(str + " starts");
        return numValueOf;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m537a(String str) {
        return b() + str;
    }

    public static String a(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    public static void a(int i) {
        if (i < 0 || i > 5) {
            a(2, "set log level as " + i);
        }
        a = i;
    }

    public static void a(int i, String str) {
        if (i >= a) {
            f1a.log(str);
        }
    }

    public static void a(int i, String str, Throwable th) {
        if (i >= a) {
            f1a.log(str, th);
        }
    }

    public static void a(int i, Throwable th) {
        if (i >= a) {
            f1a.log("", th);
        }
    }

    public static void a(Context context) {
        f0a = context;
        if (m.m1117a(context)) {
            f6a = true;
        }
    }

    public static void a(LoggerInterface loggerInterface) {
        f1a = loggerInterface;
    }

    public static void a(Integer num) {
        if (a <= 1) {
            HashMap<Integer, Long> map = f4a;
            if (map.containsKey(num)) {
                long jLongValue = map.remove(num).longValue();
                String strRemove = b.remove(num);
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                f1a.log(strRemove + " ends in " + jCurrentTimeMillis + " ms");
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m538a(String str) {
        a(2, m537a(str));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m539a(String str, String str2) {
        a(2, b(str, str2));
    }

    public static void a(String str, Throwable th) {
        a(4, m537a(str), th);
    }

    public static void a(Throwable th) {
        a(4, th);
    }

    private static String b() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    private static String b(String str, String str2) {
        return b() + a(str, str2);
    }

    public static void b(String str) {
        a(0, m537a(str));
    }

    public static void c(String str) {
        a(1, m537a(str));
    }

    public static void d(String str) {
        a(4, m537a(str));
    }

    public static void e(String str) {
        if (f6a) {
            m538a(str);
        } else {
            Log.i(f3a, m537a(str));
        }
    }
}
