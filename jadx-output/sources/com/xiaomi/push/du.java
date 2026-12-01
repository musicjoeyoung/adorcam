package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class du {
    private static volatile du a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private dt f228a;

    public static du a() {
        if (a == null) {
            synchronized (du.class) {
                if (a == null) {
                    a = new du();
                }
            }
        }
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public dt m732a() {
        return this.f228a;
    }

    public void a(dt dtVar) {
        this.f228a = dtVar;
    }
}
