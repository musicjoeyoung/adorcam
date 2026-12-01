package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class el {
    private static volatile el a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f302a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f303a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ep f304a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f305a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<en, eo> f306a;
    private String b;

    private el(Context context) {
        HashMap<en, eo> map = new HashMap<>();
        this.f306a = map;
        this.f303a = context;
        map.put(en.SERVICE_ACTION, new er());
        this.f306a.put(en.SERVICE_COMPONENT, new es());
        this.f306a.put(en.ACTIVITY, new ej());
        this.f306a.put(en.PROVIDER, new eq());
    }

    public static el a(Context context) {
        if (a == null) {
            synchronized (el.class) {
                if (a == null) {
                    a = new el(context);
                }
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(en enVar, Context context, ek ekVar) {
        this.f306a.get(enVar).a(context, ekVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m817a(Context context) {
        return com.xiaomi.push.service.af.m1160a(context, context.getPackageName());
    }

    public int a() {
        return this.f302a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ep m818a() {
        return this.f304a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m819a() {
        return this.f305a;
    }

    public void a(int i) {
        this.f302a = i;
    }

    public void a(Context context, String str, int i, String str2, String str3) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            a(i);
            am.a(this.f303a).a(new em(this, str, context, str2, str3));
        } else {
            eh.a(context, "" + str, 1008, "A receive a incorrect message");
        }
    }

    public void a(en enVar, Context context, Intent intent, String str) {
        if (enVar != null) {
            this.f306a.get(enVar).a(context, intent, str);
        } else {
            eh.a(context, "null", 1008, "A receive a incorrect message with empty type");
        }
    }

    public void a(ep epVar) {
        this.f304a = epVar;
    }

    public void a(String str) {
        this.f305a = str;
    }

    public void a(String str, String str2, int i, ep epVar) {
        a(str);
        b(str2);
        a(i);
        a(epVar);
    }

    public String b() {
        return this.b;
    }

    public void b(String str) {
        this.b = str;
    }
}
