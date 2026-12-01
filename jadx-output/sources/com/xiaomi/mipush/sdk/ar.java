package com.xiaomi.mipush.sdk;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.bk;
import com.xiaomi.push.service.bg;

/* JADX INFO: loaded from: classes3.dex */
class ar extends ContentObserver {
    final /* synthetic */ ao a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ar(ao aoVar, Handler handler) {
        super(handler);
        this.a = aoVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        ao aoVar = this.a;
        aoVar.f49a = Integer.valueOf(bg.a(aoVar.f45a).a());
        if (this.a.f49a.intValue() != 0) {
            this.a.f45a.getContentResolver().unregisterContentObserver(this);
            if (bk.b(this.a.f45a)) {
                this.a.m576c();
            }
        }
    }
}
