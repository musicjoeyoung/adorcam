package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
final class ha extends ap.b {
    final /* synthetic */ Runnable a;

    ha(Runnable runnable) {
        this.a = runnable;
    }

    @Override // com.xiaomi.push.ap.b
    public void b() {
        this.a.run();
    }
}
