package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class dm {
    private static volatile dm a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f206a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ConcurrentLinkedQueue<b> f207a;

    class a extends b {
        a() {
            super();
        }

        @Override // com.xiaomi.push.dm.b, com.xiaomi.push.ap.b
        public void b() {
            dm.this.b();
        }
    }

    class b extends ap.b {
        long a = System.currentTimeMillis();

        b() {
        }

        public boolean a() {
            return true;
        }

        @Override // com.xiaomi.push.ap.b
        public void b() {
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        final boolean m727b() {
            return System.currentTimeMillis() - this.a > 172800000;
        }
    }

    class c extends b {
        int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        File f209a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f210a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f211a;
        String b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        boolean f212b;

        c(String str, String str2, File file, boolean z) {
            super();
            this.f210a = str;
            this.b = str2;
            this.f209a = file;
            this.f212b = z;
        }

        private boolean c() {
            int i;
            int i2 = 0;
            SharedPreferences sharedPreferences = dm.this.f206a.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                jCurrentTimeMillis = jSONObject.getLong("time");
                i = jSONObject.getInt("times");
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis >= 86400000) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (i > 10) {
                    return false;
                }
                i2 = i;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", jCurrentTimeMillis);
                jSONObject2.put("times", i2 + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.c("JSONException on put " + e.getMessage());
            }
            return true;
        }

        @Override // com.xiaomi.push.dm.b
        public boolean a() {
            return bk.e(dm.this.f206a) || (this.f212b && bk.b(dm.this.f206a));
        }

        @Override // com.xiaomi.push.dm.b, com.xiaomi.push.ap.b
        public void b() {
            try {
                if (c()) {
                    HashMap map = new HashMap();
                    map.put("uid", com.xiaomi.push.service.bo.m1201a());
                    map.put("token", this.b);
                    map.put("net", bk.m644a(dm.this.f206a));
                    bk.a(this.f210a, map, this.f209a, "file");
                }
                this.f211a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.ap.b
        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public void mo728c() {
            if (!this.f211a) {
                int i = this.a + 1;
                this.a = i;
                if (i < 3) {
                    dm.this.f207a.add(this);
                }
            }
            if (this.f211a || this.a >= 3) {
                this.f209a.delete();
            }
            dm.this.a((1 << this.a) * 1000);
        }
    }

    private dm(Context context) {
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f207a = concurrentLinkedQueue;
        this.f206a = context;
        concurrentLinkedQueue.add(new a());
        b(0L);
    }

    public static dm a(Context context) {
        if (a == null) {
            synchronized (dm.class) {
                if (a == null) {
                    a = new dm(context);
                }
            }
        }
        a.f206a = context;
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        b bVarPeek = this.f207a.peek();
        if (bVarPeek == null || !bVarPeek.a()) {
            return;
        }
        b(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (ae.b() || ae.m609a()) {
            return;
        }
        try {
            File file = new File(this.f206a.getExternalFilesDir(null) + "/.logcache");
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (NullPointerException unused) {
        }
    }

    private void b(long j) {
        if (this.f207a.isEmpty()) {
            return;
        }
        gz.a(new Cdo(this), j);
    }

    private void c() {
        while (!this.f207a.isEmpty()) {
            b bVarPeek = this.f207a.peek();
            if (bVarPeek != null) {
                if (!bVarPeek.m727b() && this.f207a.size() <= 6) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.c("remove Expired task");
                this.f207a.remove(bVarPeek);
            }
        }
    }

    public void a() {
        c();
        a(0L);
    }

    public void a(String str, String str2, Date date, Date date2, int i, boolean z) {
        this.f207a.add(new dn(this, i, date, date2, str, str2, z));
        b(0L);
    }
}
