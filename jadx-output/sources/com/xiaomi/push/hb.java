package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.gsls.gt.GT;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class hb {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ap f434a = new ap(true);
    private static volatile int a = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static long f433a = System.currentTimeMillis();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Object f436a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static List<a> f438a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f437a = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static com.xiaomi.push.providers.a f435a = null;

    static class a {
        public int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public long f439a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f440a;
        public int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public long f441b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f442b;

        public a(String str, long j, int i, int i2, String str2, long j2) {
            this.f440a = str;
            this.f439a = j;
            this.a = i;
            this.b = i2;
            this.f442b = str2;
            this.f441b = j2;
        }

        public boolean a(a aVar) {
            return TextUtils.equals(aVar.f440a, this.f440a) && TextUtils.equals(aVar.f442b, this.f442b) && aVar.a == this.a && aVar.b == this.b && Math.abs(aVar.f439a - this.f439a) <= 5000;
        }
    }

    public static int a(Context context) {
        if (a == -1) {
            a = b(context);
        }
        return a;
    }

    public static int a(String str) {
        try {
            return str.getBytes(Key.STRING_CHARSET_NAME).length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    private static long a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f433a;
            f433a = j2;
            if (j2 - j3 > 30000 && j > 1024) {
                return j * 2;
            }
        }
        return (j * ((long) (i == 0 ? 13 : 11))) / 10;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static com.xiaomi.push.providers.a m935a(Context context) {
        com.xiaomi.push.providers.a aVar = f435a;
        if (aVar != null) {
            return aVar;
        }
        com.xiaomi.push.providers.a aVar2 = new com.xiaomi.push.providers.a(context);
        f435a = aVar2;
        return aVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static synchronized String m936a(Context context) {
        if (TextUtils.isEmpty(f437a)) {
            return "";
        }
        return f437a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m938a(Context context) {
        a = b(context);
    }

    private static void a(Context context, String str, long j, boolean z, long j2) {
        int iA;
        boolean zIsEmpty;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (iA = a(context))) {
            return;
        }
        synchronized (f436a) {
            zIsEmpty = f438a.isEmpty();
            a(new a(str, j2, iA, z ? 1 : 0, iA == 0 ? m936a(context) : "", j));
        }
        if (zIsEmpty) {
            f434a.a(new hc(context), 5000L);
        }
    }

    public static void a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        a(context, str, a(a(context), j, z, j2, z2), z, j2);
    }

    private static void a(a aVar) {
        for (a aVar2 : f438a) {
            if (aVar2.a(aVar)) {
                aVar2.f441b += aVar.f441b;
                return;
            }
        }
        f438a.add(aVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized void m939a(String str) {
        if (!m.d() && !TextUtils.isEmpty(str)) {
            f437a = str;
        }
    }

    private static int b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return -1;
            }
            return activeNetworkInfo.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, List<a> list) {
        try {
            synchronized (com.xiaomi.push.providers.a.f817a) {
                SQLiteDatabase writableDatabase = m935a(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    for (a aVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(Constants.PACKAGE_NAME, aVar.f440a);
                        contentValues.put("message_ts", Long.valueOf(aVar.f439a));
                        contentValues.put("network_type", Integer.valueOf(aVar.a));
                        contentValues.put(GT.Annotations.GT_Object.TYPE.BYTES, Long.valueOf(aVar.f441b));
                        contentValues.put("rcv", Integer.valueOf(aVar.b));
                        contentValues.put("imsi", aVar.f442b);
                        writableDatabase.insert("traffic", null, contentValues);
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.xiaomi.channel.commonutils.logger.b.a(th2);
        }
    }
}
