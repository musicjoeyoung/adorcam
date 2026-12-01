package com.xiaomi.push.service;

import com.xiaomi.push.ip;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    private static a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static b f960a;

    public interface a {
        boolean a(ip ipVar);
    }

    public interface b {
    }

    public static void a(b bVar) {
        f960a = bVar;
    }

    public static boolean a(ip ipVar) {
        String str;
        if (a == null || ipVar == null) {
            str = "rc params is null, not cpra";
        } else {
            if (com.xiaomi.push.m.m1117a(com.xiaomi.push.w.m1237a())) {
                return a.a(ipVar);
            }
            str = "rc app not permission to cpra";
        }
        com.xiaomi.channel.commonutils.logger.b.m538a(str);
        return false;
    }
}
