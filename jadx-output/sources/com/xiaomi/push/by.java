package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class by {
    private static volatile by a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f138a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cn f140a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private co f141a;
    private String e;
    private String f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f142a = "push_stat_sp";

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final String f143b = "upload_time";

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private final String f144c = "delete_time";
    private final String d = "check_time";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private am.a f139a = new bz(this);
    private am.a b = new ca(this);
    private am.a c = new cb(this);

    private by(Context context) {
        this.f138a = context;
    }

    public static by a(Context context) {
        if (a == null) {
            synchronized (by.class) {
                if (a == null) {
                    a = new by(context);
                }
            }
        }
        return a;
    }

    private boolean a() {
        return com.xiaomi.push.service.at.a(this.f138a).a(hv.StatDataSwitch.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        SharedPreferences.Editor editorEdit = this.f138a.getSharedPreferences("push_stat_sp", 0).edit();
        editorEdit.putLong(str, System.currentTimeMillis());
        u.a(editorEdit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return this.f138a.getDatabasePath(cc.f148a).getAbsolutePath();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m665a() {
        return this.e;
    }

    public void a(ck.a aVar) {
        ck.a(this.f138a).a(aVar);
    }

    public void a(hu huVar) {
        if (a() && com.xiaomi.push.service.bs.a(huVar.e())) {
            a(ch.a(this.f138a, c(), huVar));
        }
    }

    public void a(String str) {
        if (a() && !TextUtils.isEmpty(str)) {
            a(cp.a(this.f138a, str));
        }
    }

    public void a(String str, String str2, Boolean bool) {
        if (this.f140a != null) {
            if (bool.booleanValue()) {
                this.f140a.a(this.f138a, str2, str);
            } else {
                this.f140a.b(this.f138a, str2, str);
            }
        }
    }

    public String b() {
        return this.f;
    }
}
