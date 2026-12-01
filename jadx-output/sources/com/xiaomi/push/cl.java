package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class cl extends am.a {
    final /* synthetic */ ck a;

    cl(ck ckVar) {
        this.a = ckVar;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "100957";
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.a.f153a) {
            if (this.a.f153a.size() > 0) {
                if (this.a.f153a.size() > 1) {
                    ck ckVar = this.a;
                    ckVar.a(ckVar.f153a);
                } else {
                    ck ckVar2 = this.a;
                    ckVar2.b((ck.a) ckVar2.f153a.get(0));
                }
                this.a.f153a.clear();
                System.gc();
            }
        }
    }
}
