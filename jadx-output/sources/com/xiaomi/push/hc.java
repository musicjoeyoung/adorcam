package com.xiaomi.push;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class hc extends ap.b {
    final /* synthetic */ Context a;

    hc(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.ap.b
    public void b() {
        ArrayList arrayList;
        synchronized (hb.f436a) {
            arrayList = new ArrayList(hb.f438a);
            hb.f438a.clear();
        }
        hb.b(this.a, arrayList);
    }
}
