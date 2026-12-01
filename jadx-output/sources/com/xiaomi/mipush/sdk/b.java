package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    private static volatile b a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f57a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f58a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f59a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, a> f60a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Context f61a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f62a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f63a = true;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public boolean f64b = false;
        public int a = 1;

        public a(Context context) {
            this.f61a = context;
        }

        public static a a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(context);
                aVar.f62a = jSONObject.getString("appId");
                aVar.b = jSONObject.getString("appToken");
                aVar.c = jSONObject.getString("regId");
                aVar.d = jSONObject.getString("regSec");
                aVar.f = jSONObject.getString("devId");
                aVar.e = jSONObject.getString("vName");
                aVar.f63a = jSONObject.getBoolean("valid");
                aVar.f64b = jSONObject.getBoolean("paused");
                aVar.a = jSONObject.getInt("envType");
                aVar.g = jSONObject.getString("regResource");
                return aVar;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        private String a() {
            Context context = this.f61a;
            return com.xiaomi.push.g.m874a(context, context.getPackageName());
        }

        public static String a(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", aVar.f62a);
                jSONObject.put("appToken", aVar.b);
                jSONObject.put("regId", aVar.c);
                jSONObject.put("regSec", aVar.d);
                jSONObject.put("devId", aVar.f);
                jSONObject.put("vName", aVar.e);
                jSONObject.put("valid", aVar.f63a);
                jSONObject.put("paused", aVar.f64b);
                jSONObject.put("envType", aVar.a);
                jSONObject.put("regResource", aVar.g);
                return jSONObject.toString();
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public void m592a() {
            b.a(this.f61a).edit().clear().commit();
            this.f62a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.f = null;
            this.e = null;
            this.f63a = false;
            this.f64b = false;
            this.h = null;
            this.a = 1;
        }

        public void a(int i) {
            this.a = i;
        }

        public void a(String str, String str2) {
            this.c = str;
            this.d = str2;
            this.f = com.xiaomi.push.j.l(this.f61a);
            this.e = a();
            this.f63a = true;
        }

        public void a(String str, String str2, String str3) {
            this.f62a = str;
            this.b = str2;
            this.g = str3;
            SharedPreferences.Editor editorEdit = b.a(this.f61a).edit();
            editorEdit.putString("appId", this.f62a);
            editorEdit.putString("appToken", str2);
            editorEdit.putString("regResource", str3);
            editorEdit.commit();
        }

        public void a(boolean z) {
            this.f64b = z;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m593a() {
            return m594a(this.f62a, this.b);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m594a(String str, String str2) {
            boolean zEquals = TextUtils.equals(this.f62a, str);
            boolean zEquals2 = TextUtils.equals(this.b, str2);
            boolean z = !TextUtils.isEmpty(this.c);
            boolean z2 = !TextUtils.isEmpty(this.d);
            boolean z3 = TextUtils.equals(this.f, com.xiaomi.push.j.l(this.f61a)) || TextUtils.equals(this.f, com.xiaomi.push.j.k(this.f61a));
            boolean z4 = zEquals && zEquals2 && z && z2 && z3;
            if (!z4) {
                com.xiaomi.channel.commonutils.logger.b.e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)));
            }
            return z4;
        }

        public void b() {
            this.f63a = false;
            b.a(this.f61a).edit().putBoolean("valid", this.f63a).commit();
        }

        public void b(String str, String str2, String str3) {
            this.c = str;
            this.d = str2;
            this.f = com.xiaomi.push.j.l(this.f61a);
            this.e = a();
            this.f63a = true;
            this.h = str3;
            SharedPreferences.Editor editorEdit = b.a(this.f61a).edit();
            editorEdit.putString("regId", str);
            editorEdit.putString("regSec", str2);
            editorEdit.putString("devId", this.f);
            editorEdit.putString("vName", a());
            editorEdit.putBoolean("valid", true);
            editorEdit.putString("appRegion", str3);
            editorEdit.commit();
        }

        public void c(String str, String str2, String str3) {
            this.f62a = str;
            this.b = str2;
            this.g = str3;
        }
    }

    private b(Context context) {
        this.f57a = context;
        c();
    }

    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static b m579a(Context context) {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b(context);
                }
            }
        }
        return a;
    }

    private void c() {
        this.f58a = new a(this.f57a);
        this.f60a = new HashMap();
        SharedPreferences sharedPreferencesA = a(this.f57a);
        this.f58a.f62a = sharedPreferencesA.getString("appId", null);
        this.f58a.b = sharedPreferencesA.getString("appToken", null);
        this.f58a.c = sharedPreferencesA.getString("regId", null);
        this.f58a.d = sharedPreferencesA.getString("regSec", null);
        this.f58a.f = sharedPreferencesA.getString("devId", null);
        if (!TextUtils.isEmpty(this.f58a.f) && com.xiaomi.push.j.m1088a(this.f58a.f)) {
            this.f58a.f = com.xiaomi.push.j.l(this.f57a);
            sharedPreferencesA.edit().putString("devId", this.f58a.f).commit();
        }
        this.f58a.e = sharedPreferencesA.getString("vName", null);
        this.f58a.f63a = sharedPreferencesA.getBoolean("valid", true);
        this.f58a.f64b = sharedPreferencesA.getBoolean("paused", false);
        this.f58a.a = sharedPreferencesA.getInt("envType", 1);
        this.f58a.g = sharedPreferencesA.getString("regResource", null);
        this.f58a.h = sharedPreferencesA.getString("appRegion", null);
    }

    public int a() {
        return this.f58a.a;
    }

    public a a(String str) {
        if (this.f60a.containsKey(str)) {
            return this.f60a.get(str);
        }
        String str2 = "hybrid_app_info_" + str;
        SharedPreferences sharedPreferencesA = a(this.f57a);
        if (!sharedPreferencesA.contains(str2)) {
            return null;
        }
        a aVarA = a.a(this.f57a, sharedPreferencesA.getString(str2, ""));
        this.f60a.put(str2, aVarA);
        return aVarA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m580a() {
        return this.f58a.f62a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m581a() {
        this.f58a.m592a();
    }

    public void a(int i) {
        this.f58a.a(i);
        a(this.f57a).edit().putInt("envType", i).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m582a(String str) {
        SharedPreferences.Editor editorEdit = a(this.f57a).edit();
        editorEdit.putString("vName", str);
        editorEdit.commit();
        this.f58a.e = str;
    }

    public void a(String str, a aVar) {
        this.f60a.put(str, aVar);
        a(this.f57a).edit().putString("hybrid_app_info_" + str, a.a(aVar)).commit();
    }

    public void a(String str, String str2, String str3) {
        this.f58a.a(str, str2, str3);
    }

    public void a(boolean z) {
        this.f58a.a(z);
        a(this.f57a).edit().putBoolean("paused", z).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m583a() {
        Context context = this.f57a;
        return !TextUtils.equals(com.xiaomi.push.g.m874a(context, context.getPackageName()), this.f58a.e);
    }

    public boolean a(String str, String str2) {
        return this.f58a.m594a(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m584a(String str, String str2, String str3) {
        a aVarA = a(str3);
        return aVarA != null && TextUtils.equals(str, aVarA.f62a) && TextUtils.equals(str2, aVarA.b);
    }

    public String b() {
        return this.f58a.b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m585b() {
        this.f58a.b();
    }

    public void b(String str) {
        this.f60a.remove(str);
        a(this.f57a).edit().remove("hybrid_app_info_" + str).commit();
    }

    public void b(String str, String str2, String str3) {
        this.f58a.b(str, str2, str3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m586b() {
        if (this.f58a.m593a()) {
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("Don't send message before initialization succeeded!");
        return false;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m587c() {
        return this.f58a.c;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m588c() {
        return this.f58a.m593a();
    }

    public String d() {
        return this.f58a.d;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m589d() {
        return (TextUtils.isEmpty(this.f58a.f62a) || TextUtils.isEmpty(this.f58a.b) || TextUtils.isEmpty(this.f58a.c) || TextUtils.isEmpty(this.f58a.d)) ? false : true;
    }

    public String e() {
        return this.f58a.g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m590e() {
        return this.f58a.f64b;
    }

    public String f() {
        return this.f58a.h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m591f() {
        return !this.f58a.f63a;
    }
}
