package com.xiaomi.push;

import android.util.Log;
import android.util.Pair;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
class dr implements Runnable {
    final /* synthetic */ dq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f225a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Throwable f226a;

    dr(dq dqVar, String str, Throwable th) {
        this.a = dqVar;
        this.f225a = str;
        this.f226a = th;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        dq.f222a.add(new Pair(String.format("%1$s %2$s %3$s ", dq.f221a.format(new Date()), this.a.b, this.f225a), this.f226a));
        if (dq.f222a.size() > 20000) {
            int size = dq.f222a.size() - 19950;
            for (int i = 0; i < size; i++) {
                try {
                    if (dq.f222a.size() > 0) {
                        dq.f222a.remove(0);
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            dq.f222a.add(new Pair(String.format("%1$s %2$s %3$s ", dq.f221a.format(new Date()), this.a.b, "flush " + size + " lines logs."), null));
        }
        try {
            if (ae.d()) {
                this.a.m730a();
            } else {
                Log.w(this.a.b, "SDCard is unavailable.");
            }
        } catch (Exception e) {
            Log.e(this.a.b, "", e);
        }
    }
}
