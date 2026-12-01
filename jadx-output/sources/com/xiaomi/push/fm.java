package com.xiaomi.push;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
class fm {
    private static final boolean a = Log.isLoggable("BCompressed", 3);

    static byte[] a(fl flVar, byte[] bArr) {
        try {
            byte[] bArrA = fp.a.a(bArr);
            if (a) {
                com.xiaomi.channel.commonutils.logger.b.m539a("BCompressed", "decompress " + bArr.length + " to " + bArrA.length + " for " + flVar);
                if (flVar.f353a == 1) {
                    com.xiaomi.channel.commonutils.logger.b.m539a("BCompressed", "decompress not support upStream");
                }
            }
            return bArrA;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m539a("BCompressed", "decompress error " + e);
            return bArr;
        }
    }
}
