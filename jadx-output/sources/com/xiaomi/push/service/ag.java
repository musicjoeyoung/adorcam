package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
final class ag extends com.xiaomi.push.am.a {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ar f883a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f884a;

    ag(String str, ar arVar, int i) {
        this.f884a = str;
        this.f883a = arVar;
        this.a = i;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return this.f884a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f883a.a(this.a);
    }
}
