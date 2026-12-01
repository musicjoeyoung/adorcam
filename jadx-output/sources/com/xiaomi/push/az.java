package com.xiaomi.push;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
class az implements av {
    private Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Class<?> f112a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Object f113a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Method f114a = null;
    private Method b = null;
    private Method c = null;
    private Method d = null;

    public az(Context context) {
        this.a = context;
        a(context);
    }

    private String a(Context context, Method method) {
        Object obj = this.f113a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui invoke error", e);
            return null;
        }
    }

    private void a(Context context) {
        try {
            Class<?> clsA = w.a(context, "com.android.id.impl.IdProviderImpl");
            this.f112a = clsA;
            this.f113a = clsA.newInstance();
            this.f114a = this.f112a.getMethod("getUDID", Context.class);
            this.b = this.f112a.getMethod("getOAID", Context.class);
            this.c = this.f112a.getMethod("getVAID", Context.class);
            this.d = this.f112a.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui load class error", e);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m624a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName());
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: a */
    public String mo620a() {
        return null;
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: a */
    public boolean mo621a() {
        return (this.f112a == null || this.f113a == null) ? false : true;
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: b */
    public String mo622b() {
        return a(this.a, this.b);
    }

    @Override // com.xiaomi.push.av
    public String c() {
        return a(this.a, this.c);
    }

    @Override // com.xiaomi.push.av
    public String d() {
        return a(this.a, this.d);
    }
}
