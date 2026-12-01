package com.xiaomi.push;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class cd implements Runnable {
    private String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private WeakReference<Context> f149a;

    public cd(String str, WeakReference<Context> weakReference) {
        this.a = str;
        this.f149a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f149a;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        if (cq.a(this.a) <= cc.f147a) {
            com.xiaomi.channel.commonutils.logger.b.b("=====> do not need clean db");
            return;
        }
        cg cgVarA = cg.a(this.a);
        cf cfVarA = cf.a(this.a);
        cgVarA.a(cfVarA);
        cfVarA.a(ce.a(context, this.a, 1000));
        ck.a(context).a((ck.a) cgVarA);
    }
}
