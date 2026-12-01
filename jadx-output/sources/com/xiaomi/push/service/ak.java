package com.xiaomi.push.service;

import com.xiaomi.push.hk;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class ak implements Runnable {
    final /* synthetic */ List a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f891a;

    ak(List list, boolean z) {
        this.a = list;
        this.f891a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zB = aj.b("www.baidu.com:80");
        Iterator it = this.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zB = zB || aj.b((String) it.next());
            if (zB && !this.f891a) {
                break;
            }
        }
        hk.a(zB ? 1 : 2);
    }
}
