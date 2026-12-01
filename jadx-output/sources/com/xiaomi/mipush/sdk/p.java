package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.hq;
import com.xiaomi.push.id;
import com.xiaomi.push.ip;

/* JADX INFO: loaded from: classes3.dex */
final class p extends com.xiaomi.push.am.a {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ip f73a;

    p(ip ipVar, Context context) {
        this.f73a = ipVar;
        this.a = context;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "22";
    }

    @Override // java.lang.Runnable
    public void run() {
        ip ipVar = this.f73a;
        if (ipVar != null) {
            ipVar.a(com.xiaomi.push.service.aw.a());
            ao.a(this.a.getApplicationContext()).a(this.f73a, hq.Notification, true, (id) null, true);
        }
    }
}
