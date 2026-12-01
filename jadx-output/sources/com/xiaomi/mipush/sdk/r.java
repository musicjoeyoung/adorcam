package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.dt;
import com.xiaomi.push.hq;
import com.xiaomi.push.id;
import com.xiaomi.push.ip;

/* JADX INFO: loaded from: classes3.dex */
public class r implements dt {
    private Context a;

    public r(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.dt
    public String a() {
        return b.m579a(this.a).d();
    }

    @Override // com.xiaomi.push.dt
    public void a(ip ipVar, hq hqVar, id idVar) {
        ao.a(this.a).a(ipVar, hqVar, idVar);
    }
}
