package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class ei implements Runnable {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Context f299a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f300a;
    final /* synthetic */ String b;

    ei(Context context, String str, int i, String str2) {
        this.f299a = context;
        this.f300a = str;
        this.a = i;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        eh.c(this.f299a, this.f300a, this.a, this.b);
    }
}
