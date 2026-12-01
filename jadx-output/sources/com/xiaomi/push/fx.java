package com.xiaomi.push;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class fx implements Cloneable {
    public static String a = "wcc-ml-test10.bj";
    public static final String b = ai.a;
    public static String c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f399a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ga f400a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f401a = fw.f384a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f402b = true;
    private String d;
    private String e;
    private String f;

    public fx(Map<String, Integer> map, int i, String str, ga gaVar) {
        a(map, i, str, gaVar);
    }

    public static final String a() {
        String str = c;
        if (str != null) {
            return str;
        }
        if (af.m610a()) {
            return "sandbox.xmpush.xiaomi.com";
        }
        return af.b() ? b : "app.chat.xiaomi.net";
    }

    public static final void a(String str) {
        c = str;
    }

    private void a(Map<String, Integer> map, int i, String str, ga gaVar) {
        this.f399a = i;
        this.d = str;
        this.f400a = gaVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int m869a() {
        return this.f399a;
    }

    public void a(boolean z) {
        this.f401a = z;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m870a() {
        return this.f401a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo871a() {
        return null;
    }

    public String b() {
        return this.f;
    }

    public void b(String str) {
        this.f = str;
    }

    public String c() {
        if (this.e == null) {
            this.e = a();
        }
        return this.e;
    }

    public void c(String str) {
        this.e = str;
    }
}
