package com.xiaomi.push.service;

import com.lzy.okgo.OkGo;

/* JADX INFO: loaded from: classes3.dex */
class ba implements az.b.a {
    final /* synthetic */ az.b a;

    ba(az.b bVar) {
        this.a = bVar;
    }

    @Override // com.xiaomi.push.service.az.b.a
    public void a(az.c cVar, az.c cVar2, int i) {
        if (cVar2 == az.c.binding) {
            this.a.f912a.a(this.a.f911a, OkGo.DEFAULT_MILLISECONDS);
        } else {
            this.a.f912a.b(this.a.f911a);
        }
    }
}
