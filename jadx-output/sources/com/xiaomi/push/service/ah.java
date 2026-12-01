package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class ah extends com.xiaomi.push.am.a {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Notification f885a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Context f886a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f887a;
    final /* synthetic */ String b;

    ah(int i, String str, Context context, String str2, Notification notification) {
        this.a = i;
        this.f887a = str;
        this.f886a = context;
        this.b = str2;
        this.f885a = notification;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return af.b(this.a, this.f887a);
    }

    @Override // java.lang.Runnable
    public void run() {
        af.b(this.f886a, this.b, this.a, this.f887a, this.f885a);
    }
}
