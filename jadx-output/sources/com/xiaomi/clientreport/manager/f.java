package com.xiaomi.clientreport.manager;

import com.xiaomi.push.am;

/* JADX INFO: loaded from: classes3.dex */
class f extends am.a {
    final /* synthetic */ a a;

    f(a aVar) {
        this.a = aVar;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "100889";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.b() > 0) {
            this.a.f14a.execute(new g(this));
        }
    }
}
