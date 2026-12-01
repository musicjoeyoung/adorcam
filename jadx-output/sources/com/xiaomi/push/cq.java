package com.xiaomi.push;

import android.system.Os;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class cq {
    public static long a(String str) {
        try {
            if (new File(str).exists()) {
                return Os.stat(str).st_size;
            }
            return 0L;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return 0L;
        }
    }
}
