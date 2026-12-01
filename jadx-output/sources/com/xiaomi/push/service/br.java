package com.xiaomi.push.service;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
class br implements Runnable {
    final /* synthetic */ bq a;

    br(bq bqVar) {
        this.a = bqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Iterator it = this.a.f943a.values().iterator();
            while (it.hasNext()) {
                ((bq.a) it.next()).run();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Sync job exception :" + e.getMessage());
        }
        this.a.f944a = false;
    }
}
