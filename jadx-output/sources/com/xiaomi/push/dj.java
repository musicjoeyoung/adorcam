package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class dj {
    private Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f199a;

    public dj(Context context) {
        this.a = context.getApplicationContext();
        String str = "mipush_scr_file";
        try {
            String strA = g.a(context);
            if (strA != null) {
                str = "mipush_scr_file_" + strA.hashCode();
            }
        } catch (Throwable unused) {
        }
        this.f199a = context.getSharedPreferences(str, 0);
    }

    private JSONArray a(boolean z) {
        String string = this.f199a.getString("k_e", "");
        JSONArray jSONArray = null;
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray2 = new JSONArray(string);
                if (z) {
                    try {
                        String strB = dk.b(this.a);
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            jSONArray2.getJSONObject(i).put(de.e, strB);
                        }
                    } catch (Throwable unused) {
                    }
                }
                jSONArray = jSONArray2;
            } catch (Throwable unused2) {
            }
        }
        return jSONArray == null ? new JSONArray() : jSONArray;
    }

    public long a() {
        return this.f199a.getLong("k_t", 0L);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public JSONArray m718a() {
        return a(true);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m719a() {
        try {
            com.xiaomi.channel.commonutils.logger.b.b("scr delete");
            this.f199a.edit().remove("k_e").putLong("k_t", System.currentTimeMillis()).commit();
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m538a("scr delete error " + th);
        }
    }

    public void a(String str, int i) {
        JSONObject jSONObject;
        try {
            JSONArray jSONArrayA = a(false);
            if (jSONArrayA.length() >= 20) {
                com.xiaomi.channel.commonutils.logger.b.m538a("scr too max count, ignore this ex");
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArrayA.length()) {
                    jSONObject = null;
                    break;
                }
                jSONObject = jSONArrayA.getJSONObject(i2);
                if (str.equalsIgnoreCase(jSONObject.optString(de.h, ""))) {
                    jSONObject.put(de.i, jSONObject.optInt(de.i, 1) + 1);
                    jSONObject.put(de.l, System.currentTimeMillis());
                    com.xiaomi.channel.commonutils.logger.b.b("scr update");
                    break;
                }
                i2++;
            }
            if (jSONObject == null) {
                com.xiaomi.channel.commonutils.logger.b.b("scr insert");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(de.a, 40002);
                jSONObject2.put(de.b, dk.a(this.a));
                jSONObject2.put(de.c, dk.a());
                jSONObject2.put(de.d, dk.m720a());
                jSONObject2.put(de.f, 0);
                jSONObject2.put(de.g, i);
                jSONObject2.put(de.h, str);
                jSONObject2.put(de.i, 1);
                jSONObject2.put(de.j, dk.a(str));
                jSONObject2.put(de.k, System.currentTimeMillis());
                jSONObject2.put(de.l, System.currentTimeMillis());
                jSONArrayA.put(jSONObject2);
            }
            this.f199a.edit().putString("k_e", jSONArrayA.toString()).commit();
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m538a("scr insert error " + th);
        }
    }
}
