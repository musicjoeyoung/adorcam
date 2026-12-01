package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: loaded from: classes3.dex */
public class bg {
    private static bg a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f928a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f929a;

    private bg(Context context) {
        this.f929a = context.getApplicationContext();
    }

    public static bg a(Context context) {
        if (a == null) {
            a = new bg(context);
        }
        return a;
    }

    public int a() {
        int i = this.f928a;
        if (i != 0) {
            return i;
        }
        try {
            this.f928a = Settings.Global.getInt(this.f929a.getContentResolver(), "device_provisioned", 0);
        } catch (Exception unused) {
        }
        return this.f928a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Uri m1197a() {
        return Settings.Global.getUriFor("device_provisioned");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1198a() {
        return com.xiaomi.push.af.f81a.contains("xmsf") || com.xiaomi.push.af.f81a.contains("xiaomi") || com.xiaomi.push.af.f81a.contains("miui");
    }
}
