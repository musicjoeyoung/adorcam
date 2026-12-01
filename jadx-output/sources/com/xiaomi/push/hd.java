package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes3.dex */
class hd implements com.xiaomi.push.service.az.b.a {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fw f443a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f444a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.az.b f445a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f447a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.az.c f446a = com.xiaomi.push.service.az.c.binding;

    hd(XMPushService xMPushService, com.xiaomi.push.service.az.b bVar) {
        this.f444a = xMPushService;
        this.f445a = bVar;
    }

    private void b() {
        this.f445a.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        fh fhVar;
        b();
        if (this.f447a && this.a != 11) {
            fi fiVarM944a = hi.m942a().m944a();
            int i = hf.a[this.f446a.ordinal()];
            if (i == 1) {
                int i2 = this.a;
                if (i2 == 17) {
                    fhVar = fh.BIND_TCP_READ_TIMEOUT;
                } else if (i2 == 21) {
                    fhVar = fh.BIND_TIMEOUT;
                } else {
                    try {
                        hg.a aVarC = hg.c(hi.a().a());
                        fiVarM944a.f338a = aVarC.a.a();
                        fiVarM944a.c(aVarC.f448a);
                    } catch (NullPointerException unused) {
                        fiVarM944a = null;
                    }
                }
                fiVarM944a.f338a = fhVar.a();
            } else if (i == 3) {
                fhVar = fh.BIND_SUCCESS;
                fiVarM944a.f338a = fhVar.a();
            }
            if (fiVarM944a != null) {
                fiVarM944a.b(this.f443a.mo863a());
                fiVarM944a.d(this.f445a.f919b);
                fiVarM944a.f341b = 1;
                try {
                    fiVarM944a.a((byte) Integer.parseInt(this.f445a.g));
                } catch (NumberFormatException unused2) {
                }
                hi.m942a().a(fiVarM944a);
            }
        }
    }

    void a() {
        this.f445a.a(this);
        this.f443a = this.f444a.m1144a();
    }

    @Override // com.xiaomi.push.service.az.b.a
    public void a(com.xiaomi.push.service.az.c cVar, com.xiaomi.push.service.az.c cVar2, int i) {
        if (!this.f447a && cVar == com.xiaomi.push.service.az.c.binding) {
            this.f446a = cVar2;
            this.a = i;
            this.f447a = true;
        }
        this.f444a.a(new he(this, 4));
    }
}
