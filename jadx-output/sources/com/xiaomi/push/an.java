package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class an extends am.b {
    final /* synthetic */ am a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f88a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f89a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    an(am amVar, am.a aVar, boolean z, String str) {
        super(aVar);
        this.a = amVar;
        this.f89a = z;
        this.f88a = str;
    }

    @Override // com.xiaomi.push.am.b
    void a() {
        super.a();
    }

    @Override // com.xiaomi.push.am.b
    void b() {
        if (this.f89a) {
            return;
        }
        this.a.f84a.edit().putLong(this.f88a, System.currentTimeMillis()).commit();
    }
}
