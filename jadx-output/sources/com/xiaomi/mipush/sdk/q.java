package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.el;
import com.xiaomi.push.hv;

/* JADX INFO: loaded from: classes3.dex */
final class q extends com.xiaomi.push.service.at.a {
    final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q(int i, String str, Context context) {
        super(i, str);
        this.a = context;
    }

    @Override // com.xiaomi.push.service.at.a
    protected void onCallback() {
        el.a(this.a).a(com.xiaomi.push.service.at.a(this.a).a(hv.AwakeInfoUploadWaySwitch.a(), 0));
    }
}
