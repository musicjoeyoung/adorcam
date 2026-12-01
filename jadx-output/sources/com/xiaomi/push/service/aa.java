package com.xiaomi.push.service;

import com.xiaomi.push.im;

/* JADX INFO: loaded from: classes3.dex */
public class aa {
    private static a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static b f872a;

    public interface a {
        boolean a(im imVar);
    }

    public interface b {
        void a(im imVar);

        void a(String str);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        boolean m1155a(im imVar);
    }

    public static void a(im imVar) {
        b bVar = f872a;
        if (bVar == null || imVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("pepa clearMessage is null");
        } else {
            bVar.a(imVar);
        }
    }

    public static void a(String str) {
        b bVar = f872a;
        if (bVar == null || str == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("pepa clearMessage is null");
        } else {
            bVar.a(str);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1154a(im imVar) {
        a aVar = a;
        if (aVar != null && imVar != null) {
            return aVar.a(imVar);
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("pepa judement listener or container is null");
        return false;
    }

    public static boolean b(im imVar) {
        b bVar = f872a;
        if (bVar != null && imVar != null) {
            return bVar.m1155a(imVar);
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("pepa handleReceiveMessage is null");
        return false;
    }
}
