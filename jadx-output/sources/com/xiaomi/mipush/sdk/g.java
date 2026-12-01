package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hv;

/* JADX INFO: loaded from: classes3.dex */
class g extends com.xiaomi.push.service.at.a {
    final /* synthetic */ f a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(f fVar, int i, String str) {
        super(i, str);
        this.a = fVar;
    }

    @Override // com.xiaomi.push.service.at.a
    protected void onCallback() {
        boolean zA = com.xiaomi.push.service.at.a(this.a.f67a).a(hv.AggregatePushSwitch.a(), true);
        if (this.a.f70a != zA) {
            this.a.f70a = zA;
            i.b(this.a.f67a);
        }
    }
}
