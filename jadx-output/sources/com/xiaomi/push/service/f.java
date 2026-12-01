package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.fl;
import com.xiaomi.push.gl;
import com.xiaomi.push.gm;
import com.xiaomi.push.gn;
import com.xiaomi.push.gp;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class f {
    private s a = new s();

    public static String a(az.b bVar) {
        StringBuilder sb;
        String str;
        if ("9".equals(bVar.g)) {
            sb = new StringBuilder();
            sb.append(bVar.f916a);
            str = ".permission.MIMC_RECEIVE";
        } else {
            sb = new StringBuilder();
            sb.append(bVar.f916a);
            str = ".permission.MIPUSH_RECEIVE";
        }
        sb.append(str);
        return sb.toString();
    }

    private static void a(Context context, Intent intent, az.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, a(bVar));
        }
    }

    az.b a(fl flVar) {
        Collection<az.b> collectionM1190a = az.a().m1190a(Integer.toString(flVar.a()));
        if (collectionM1190a.isEmpty()) {
            return null;
        }
        Iterator<az.b> it = collectionM1190a.iterator();
        if (collectionM1190a.size() == 1) {
            return it.next();
        }
        String strG = flVar.g();
        while (it.hasNext()) {
            az.b next = it.next();
            if (TextUtils.equals(strG, next.f919b)) {
                return next;
            }
        }
        return null;
    }

    az.b a(gn gnVar) {
        Collection<az.b> collectionM1190a = az.a().m1190a(gnVar.k());
        if (collectionM1190a.isEmpty()) {
            return null;
        }
        Iterator<az.b> it = collectionM1190a.iterator();
        if (collectionM1190a.size() == 1) {
            return it.next();
        }
        String strM = gnVar.m();
        String strL = gnVar.l();
        while (it.hasNext()) {
            az.b next = it.next();
            if (TextUtils.equals(strM, next.f919b) || TextUtils.equals(strL, next.f919b)) {
                return next;
            }
        }
        return null;
    }

    public void a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.service_started");
        if (com.xiaomi.push.m.m1121c()) {
            intent.addFlags(16777216);
        }
        context.sendBroadcast(intent);
    }

    public void a(Context context, az.b bVar, int i) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_closed");
        intent.setPackage(bVar.f916a);
        intent.putExtra(bd.s, bVar.g);
        intent.putExtra("ext_reason", i);
        intent.putExtra(bd.p, bVar.f919b);
        intent.putExtra(bd.E, bVar.i);
        if (bVar.f910a == null || !"9".equals(bVar.g)) {
            a(context, intent, bVar);
            return;
        }
        try {
            bVar.f910a.send(Message.obtain(null, 17, intent));
        } catch (RemoteException unused) {
            bVar.f910a = null;
            com.xiaomi.channel.commonutils.logger.b.m538a("peer may died: " + bVar.f919b.substring(bVar.f919b.lastIndexOf(64)));
        }
    }

    public void a(Context context, az.b bVar, String str, String str2) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f916a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(bd.p, bVar.f919b);
        intent.putExtra(bd.E, bVar.i);
        a(context, intent, bVar);
    }

    public void a(Context context, az.b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            this.a.a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f916a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(bd.p, bVar.f919b);
        intent.putExtra(bd.E, bVar.i);
        a(context, intent, bVar);
    }

    public void a(XMPushService xMPushService, String str, fl flVar) {
        az.b bVarA = a(flVar);
        if (bVarA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.a.a(xMPushService, flVar, bVarA);
            return;
        }
        String str2 = bVarA.f916a;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.new_msg");
        intent.setPackage(str2);
        intent.putExtra("ext_rcv_timestamp", System.currentTimeMillis());
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_raw_packet", flVar.m846a(bVarA.h));
        intent.putExtra(bd.E, bVarA.i);
        intent.putExtra(bd.w, bVarA.h);
        if (bVarA.f910a != null) {
            try {
                bVarA.f910a.send(Message.obtain(null, 17, intent));
                com.xiaomi.channel.commonutils.logger.b.m538a("message was sent by messenger for chid=" + str);
                return;
            } catch (RemoteException unused) {
                bVarA.f910a = null;
                com.xiaomi.channel.commonutils.logger.b.m538a("peer may died: " + bVarA.f919b.substring(bVarA.f919b.lastIndexOf(64)));
            }
        }
        if ("com.xiaomi.xmsf".equals(str2)) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("broadcast message to " + str2 + ", chid=" + str);
        a(xMPushService, intent, bVarA);
    }

    public void a(XMPushService xMPushService, String str, gn gnVar) {
        String str2;
        String str3;
        az.b bVarA = a(gnVar);
        if (bVarA != null) {
            if ("5".equalsIgnoreCase(str)) {
                this.a.a(xMPushService, gnVar, bVarA);
                return;
            }
            String str4 = bVarA.f916a;
            if (gnVar instanceof gm) {
                str3 = "com.xiaomi.push.new_msg";
            } else if (gnVar instanceof gl) {
                str3 = "com.xiaomi.push.new_iq";
            } else if (gnVar instanceof gp) {
                str3 = "com.xiaomi.push.new_pres";
            } else {
                str2 = "unknown packet type, drop it";
            }
            Intent intent = new Intent();
            intent.setAction(str3);
            intent.setPackage(str4);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_packet", gnVar.a());
            intent.putExtra(bd.E, bVarA.i);
            intent.putExtra(bd.w, bVarA.h);
            a(xMPushService, intent, bVarA);
            return;
        }
        str2 = "error while notify channel closed! channel " + str + " not registered";
        com.xiaomi.channel.commonutils.logger.b.d(str2);
    }
}
