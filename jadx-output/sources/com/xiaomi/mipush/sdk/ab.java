package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes3.dex */
class ab implements Runnable {
    final /* synthetic */ MiTinyDataClient.a.C0044a a;

    ab(MiTinyDataClient.a.C0044a c0044a) {
        this.a = c0044a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.f31a.size() != 0) {
            this.a.b();
        } else if (this.a.f32a != null) {
            this.a.f32a.cancel(false);
            this.a.f32a = null;
        }
    }
}
