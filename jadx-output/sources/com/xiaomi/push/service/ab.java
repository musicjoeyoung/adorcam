package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.Cif;
import com.xiaomi.push.dc;
import com.xiaomi.push.fl;
import com.xiaomi.push.fw;
import com.xiaomi.push.gh;
import com.xiaomi.push.gn;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import com.xiaomi.push.jb;
import com.xiaomi.push.jg;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class ab {
    static fl a(XMPushService xMPushService, byte[] bArr) {
        im imVar = new im();
        try {
            ja.a(imVar, bArr);
            return a(o.m1231a((Context) xMPushService), xMPushService, imVar);
        } catch (jg e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    static fl a(n nVar, Context context, im imVar) {
        try {
            fl flVar = new fl();
            flVar.a(5);
            flVar.c(nVar.f983a);
            flVar.b(a(imVar));
            flVar.a("SECMSG", "message");
            String str = nVar.f983a;
            imVar.f625a.f552a = str.substring(0, str.indexOf("@"));
            imVar.f625a.f556c = str.substring(str.indexOf("/") + 1);
            flVar.a(ja.a(imVar), nVar.c);
            flVar.a((short) 1);
            com.xiaomi.channel.commonutils.logger.b.m538a("try send mi push message. packagename:" + imVar.f630b + " action:" + imVar.f623a);
            return flVar;
        } catch (NullPointerException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    static im a(String str, String str2) {
        ip ipVar = new ip();
        ipVar.b(str2);
        ipVar.c("package uninstalled");
        ipVar.a(gn.i());
        ipVar.a(false);
        return a(str, str2, ipVar, hq.Notification);
    }

    static <T extends jb<T, ?>> im a(String str, String str2, T t, hq hqVar) {
        return a(str, str2, t, hqVar, true);
    }

    private static <T extends jb<T, ?>> im a(String str, String str2, T t, hq hqVar, boolean z) {
        byte[] bArrA = ja.a(t);
        im imVar = new im();
        Cif cif = new Cif();
        cif.f551a = 5L;
        cif.f552a = "fakeid";
        imVar.a(cif);
        imVar.a(ByteBuffer.wrap(bArrA));
        imVar.a(hqVar);
        imVar.b(z);
        imVar.b(str);
        imVar.a(false);
        imVar.a(str2);
        return imVar;
    }

    private static String a(im imVar) {
        if (imVar.f624a != null && imVar.f624a.f542b != null) {
            String str = imVar.f624a.f542b.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return imVar.f630b;
    }

    static String a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }

    static void a(XMPushService xMPushService) {
        n nVarM1231a = o.m1231a(xMPushService.getApplicationContext());
        if (nVarM1231a != null) {
            az.b bVarA = o.m1231a(xMPushService.getApplicationContext()).a(xMPushService);
            a(xMPushService, bVarA);
            az.a().a(bVarA);
            bq.a(xMPushService).a(new ac("GAID", 172800L, xMPushService, nVarM1231a));
            a(xMPushService, nVarM1231a, 172800);
        }
    }

    static void a(XMPushService xMPushService, im imVar) {
        dc.a(imVar.b(), xMPushService.getApplicationContext(), imVar, -1);
        fw fwVarM1144a = xMPushService.m1144a();
        if (fwVarM1144a == null) {
            throw new gh("try send msg while connection is null.");
        }
        if (!fwVarM1144a.mo855a()) {
            throw new gh("Don't support XMPP connection.");
        }
        fl flVarA = a(o.m1231a((Context) xMPushService), xMPushService, imVar);
        if (flVarA != null) {
            fwVarM1144a.b(flVarA);
        }
    }

    static void a(XMPushService xMPushService, az.b bVar) {
        bVar.a((Messenger) null);
        bVar.a(new ae(xMPushService));
    }

    private static void a(XMPushService xMPushService, n nVar, int i) {
        bq.a(xMPushService).a(new ad("MSAID", i, xMPushService, nVar));
    }

    static void a(XMPushService xMPushService, String str, byte[] bArr) throws gh {
        dc.a(str, xMPushService.getApplicationContext(), bArr);
        fw fwVarM1144a = xMPushService.m1144a();
        if (fwVarM1144a == null) {
            throw new gh("try send msg while connection is null.");
        }
        if (!fwVarM1144a.mo855a()) {
            throw new gh("Don't support XMPP connection.");
        }
        fl flVarA = a(xMPushService, bArr);
        if (flVarA != null) {
            fwVarM1144a.b(flVarA);
        } else {
            r.a(xMPushService, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "not a valid message");
        }
    }

    static im b(String str, String str2) {
        ip ipVar = new ip();
        ipVar.b(str2);
        ipVar.c(ia.AppDataCleared.f503a);
        ipVar.a(aw.a());
        ipVar.a(false);
        return a(str, str2, ipVar, hq.Notification);
    }

    static <T extends jb<T, ?>> im b(String str, String str2, T t, hq hqVar) {
        return a(str, str2, t, hqVar, false);
    }
}
