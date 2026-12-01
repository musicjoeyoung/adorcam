package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.do, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
class Cdo extends ap.b {
    ap.b a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ dm f219a;

    Cdo(dm dmVar) {
        this.f219a = dmVar;
    }

    @Override // com.xiaomi.push.ap.b
    public void b() {
        dm.b bVar = (dm.b) this.f219a.f207a.peek();
        if (bVar == null || !bVar.a()) {
            return;
        }
        if (this.f219a.f207a.remove(bVar)) {
            this.a = bVar;
        }
        ap.b bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.b();
        }
    }

    @Override // com.xiaomi.push.ap.b
    /* JADX INFO: renamed from: c */
    public void mo728c() {
        ap.b bVar = this.a;
        if (bVar != null) {
            bVar.mo728c();
        }
    }
}
