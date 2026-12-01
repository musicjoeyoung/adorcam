package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes3.dex */
class aq extends Handler {
    final /* synthetic */ ap a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aq(ap apVar, Looper looper) {
        super(looper);
        this.a = apVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        ap.b bVar = (ap.b) message.obj;
        if (message.what == 0) {
            bVar.a();
        } else if (message.what == 1) {
            bVar.mo728c();
        }
        super.handleMessage(message);
    }
}
