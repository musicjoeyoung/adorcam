package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class ft extends Thread {
    final /* synthetic */ fs a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ft(fs fsVar, String str) {
        super(str);
        this.a = fsVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.a.a.m850a();
        } catch (Exception e) {
            this.a.c(9, e);
        }
    }
}
