package com.xiaomi.push;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
class t implements Runnable {
    final /* synthetic */ s a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f1001a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    t(s sVar, String str, String str2, String str3) {
        this.a = sVar;
        this.f1001a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        SharedPreferences.Editor editorEdit = this.a.f821a.getSharedPreferences(this.f1001a, 4).edit();
        editorEdit.putString(this.b, this.c);
        editorEdit.commit();
    }
}
