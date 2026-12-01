package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bb implements av {
    private static volatile bb a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f117a = ba.a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private av f118a;

    private bb(Context context) {
        this.f118a = ba.a(context);
        com.xiaomi.channel.commonutils.logger.b.m538a("create id manager is: " + this.f117a);
    }

    public static bb a(Context context) {
        if (a == null) {
            synchronized (bb.class) {
                if (a == null) {
                    a = new bb(context.getApplicationContext());
                }
            }
        }
        return a;
    }

    private String a(String str) {
        return str == null ? "" : str;
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: a */
    public String mo620a() {
        return a(this.f118a.mo620a());
    }

    public void a() {
    }

    public void a(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String strMo620a = mo620a();
        if (!TextUtils.isEmpty(strMo620a)) {
            map.put("udid", strMo620a);
        }
        String strMo622b = mo622b();
        if (!TextUtils.isEmpty(strMo622b)) {
            map.put("oaid", strMo622b);
        }
        String strC = c();
        if (!TextUtils.isEmpty(strC)) {
            map.put("vaid", strC);
        }
        String strD = d();
        if (!TextUtils.isEmpty(strD)) {
            map.put("aaid", strD);
        }
        map.put("oaid_type", String.valueOf(this.f117a));
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: a */
    public boolean mo621a() {
        return this.f118a.mo621a();
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: b */
    public String mo622b() {
        return a(this.f118a.mo622b());
    }

    @Override // com.xiaomi.push.av
    public String c() {
        return a(this.f118a.c());
    }

    @Override // com.xiaomi.push.av
    public String d() {
        return a(this.f118a.d());
    }
}
