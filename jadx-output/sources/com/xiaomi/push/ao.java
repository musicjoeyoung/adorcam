package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class ao extends am.b {
    final /* synthetic */ am a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ao(am amVar, am.a aVar) {
        super(aVar);
        this.a = amVar;
    }

    @Override // com.xiaomi.push.am.b
    void b() {
        synchronized (this.a.f85a) {
            this.a.f86a.remove(this.a.mo657a());
        }
    }
}
