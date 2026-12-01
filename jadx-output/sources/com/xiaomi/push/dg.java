package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class dg extends h {
    final /* synthetic */ df a;

    dg(df dfVar) {
        this.a = dfVar;
    }

    @Override // com.xiaomi.push.h
    public void a(Thread thread, Throwable th, int i) {
        com.xiaomi.channel.commonutils.logger.b.a("scr receive ex t:" + thread + " p:" + i, th);
        try {
            df.f191a.execute(new dh(this, thread, th, i));
            synchronized (this.a.f194a) {
                try {
                    try {
                        this.a.f194a.wait(500L);
                    } catch (Exception unused) {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused2) {
            this.a.a(thread, th);
        }
    }
}
