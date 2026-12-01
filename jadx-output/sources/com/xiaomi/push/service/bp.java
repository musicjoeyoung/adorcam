package com.xiaomi.push.service;

import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.push.da;
import com.xiaomi.push.ee;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class bp extends com.xiaomi.push.ap.b {
    final /* synthetic */ bo a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    boolean f939a = false;

    bp(bo boVar) {
        this.a = boVar;
    }

    @Override // com.xiaomi.push.ap.b
    public void b() {
        try {
            String strA = a.a(com.xiaomi.push.w.m1237a()).a();
            ee.a aVarA = ee.a.a(Base64.decode(da.a(com.xiaomi.push.w.m1237a(), (TextUtils.isEmpty(strA) || com.xiaomi.push.r.China.name().equals(strA)) ? "https://resolver.msg.xiaomi.net/psc/?t=a" : "https://resolver.msg.global.xiaomi.net/psc/?t=a", (List<com.xiaomi.push.bj>) null), 10));
            if (aVarA != null) {
                this.a.f937a = aVarA;
                this.f939a = true;
                this.a.e();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("fetch config failure: " + e.getMessage());
        }
    }

    @Override // com.xiaomi.push.ap.b
    /* JADX INFO: renamed from: c */
    public void mo728c() {
        bo.a[] aVarArr;
        this.a.f936a = null;
        if (this.f939a) {
            synchronized (this.a) {
                aVarArr = (bo.a[]) this.a.f938a.toArray(new bo.a[this.a.f938a.size()]);
            }
            for (bo.a aVar : aVarArr) {
                aVar.a(this.a.f937a);
            }
        }
    }
}
