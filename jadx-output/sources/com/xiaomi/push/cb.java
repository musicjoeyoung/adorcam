package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class cb extends am.a {
    final /* synthetic */ by a;

    cb(by byVar) {
        this.a = byVar;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "10053";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.f141a != null) {
            this.a.f141a.b(this.a.f138a);
            this.a.b("delete_time");
        }
    }
}
