package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class bz extends am.a {
    final /* synthetic */ by a;

    bz(by byVar) {
        this.a = byVar;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "10052";
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.c("exec== mUploadJob");
        if (this.a.f141a != null) {
            this.a.f141a.a(this.a.f138a);
            this.a.b("upload_time");
        }
    }
}
