package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.push.dc;
import com.xiaomi.push.ew;
import com.xiaomi.push.fl;
import com.xiaomi.push.gh;
import com.xiaomi.push.gk;
import com.xiaomi.push.gm;
import com.xiaomi.push.gn;
import com.xiaomi.push.hb;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.id;
import com.xiaomi.push.ig;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import com.xiaomi.push.jb;
import com.xiaomi.push.jg;
import com.xm.sdk.struct.APPToDevS;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class s {
    public static Intent a(byte[] bArr, long j) {
        im imVarA = a(bArr);
        if (imVarA == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(imVarA.f630b);
        return intent;
    }

    public static im a(Context context, im imVar) {
        ig igVar = new ig();
        igVar.b(imVar.m1021a());
        id idVarM1020a = imVar.m1020a();
        if (idVarM1020a != null) {
            igVar.a(idVarM1020a.m986a());
            igVar.a(idVarM1020a.m984a());
            if (!TextUtils.isEmpty(idVarM1020a.m991b())) {
                igVar.c(idVarM1020a.m991b());
            }
        }
        igVar.a(ja.a(context, imVar));
        im imVarA = ab.a(imVar.b(), imVar.m1021a(), igVar, hq.AckMessage);
        id idVarM1020a2 = imVar.m1020a();
        if (idVarM1020a2 != null) {
            idVarM1020a2 = bk.a(idVarM1020a2.m985a());
        }
        idVarM1020a2.a("mat", Long.toString(System.currentTimeMillis()));
        imVarA.a(idVarM1020a2);
        return imVarA;
    }

    public static im a(byte[] bArr) {
        im imVar = new im();
        try {
            ja.a(imVar, bArr);
            return imVar;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    public static void a(Context context, im imVar, byte[] bArr) {
        try {
            af.a(imVar);
            imVar.m1020a();
            af.c cVarM1157a = af.m1157a(context, imVar, bArr);
            if (cVarM1157a.a > 0 && !TextUtils.isEmpty(cVarM1157a.f881a)) {
                hb.a(context, cVarM1157a.f881a, cVarM1157a.a, true, false, System.currentTimeMillis());
            }
            if (com.xiaomi.push.m.m1117a(context) && cVarM1157a.f882a && aa.m1154a(imVar)) {
                com.xiaomi.channel.commonutils.logger.b.m538a("consume this broadcast by tts");
            } else {
                b(context, imVar, bArr);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("notify push msg error " + e);
        }
    }

    private static void a(XMPushService xMPushService, im imVar) {
        xMPushService.a(new t(4, xMPushService, imVar));
    }

    private static void a(XMPushService xMPushService, im imVar, ip ipVar) {
        xMPushService.a(new z(4, ipVar, imVar, xMPushService));
    }

    private static void a(XMPushService xMPushService, im imVar, String str) {
        xMPushService.a(new x(4, xMPushService, imVar, str));
    }

    private static void a(XMPushService xMPushService, im imVar, String str, String str2) {
        xMPushService.a(new y(4, xMPushService, imVar, str, str2));
    }

    /* JADX WARN: Code duplicated, block: B:144:0x03ef  */
    public static void a(XMPushService xMPushService, String str, byte[] bArr, Intent intent) {
        ew ewVarA;
        String strB;
        String strM986a;
        int i;
        String str2;
        String strB2;
        ew ewVarA2;
        String strB3;
        String strB4;
        String strM986a2;
        String str3;
        String str4;
        im imVarA = a(bArr);
        id idVarM1020a = imVarA.m1020a();
        jb jbVarA = null;
        String strM986a3 = null;
        if (bArr != null) {
            dc.a(imVarA.b(), xMPushService.getApplicationContext(), null, imVarA.a(), bArr.length);
        }
        if (c(imVarA) && a(xMPushService, str)) {
            if (af.e(imVarA)) {
                ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), "5");
            }
            c(xMPushService, imVarA);
            return;
        }
        if (a(imVarA) && !a(xMPushService, str) && !b(imVarA)) {
            if (af.e(imVarA)) {
                ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), "6");
            }
            d(xMPushService, imVarA);
            return;
        }
        if ((!af.m1161a(imVarA) || !com.xiaomi.push.g.m878b((Context) xMPushService, imVarA.f630b)) && !a(xMPushService, intent)) {
            if (!com.xiaomi.push.g.m878b((Context) xMPushService, imVarA.f630b)) {
                if (af.e(imVarA)) {
                    ew.a(xMPushService.getApplicationContext()).b(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), ExifInterface.GPS_MEASUREMENT_2D);
                }
                a(xMPushService, imVarA);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m538a("receive a mipush message, we can see the app, but we can't see the receiver.");
                if (af.e(imVarA)) {
                    ew.a(xMPushService.getApplicationContext()).b(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), ExifInterface.GPS_MEASUREMENT_3D);
                    return;
                }
                return;
            }
        }
        boolean zA = false;
        if (hq.Registration == imVarA.a()) {
            String strB5 = imVarA.b();
            SharedPreferences.Editor editorEdit = xMPushService.getSharedPreferences("pref_registered_pkg_names", 0).edit();
            editorEdit.putString(strB5, imVarA.f626a);
            editorEdit.commit();
            p.a(xMPushService).e(strB5);
            p.a(xMPushService).f(strB5);
            ew.a(xMPushService.getApplicationContext()).a(strB5, "E100003", idVarM1020a.m986a(), 6003, null);
            if (!TextUtils.isEmpty(idVarM1020a.m986a())) {
                intent.putExtra("messageId", idVarM1020a.m986a());
                intent.putExtra("eventMessageType", 6000);
            }
        }
        if (af.c(imVarA)) {
            ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), 1001, System.currentTimeMillis(), null);
            if (!TextUtils.isEmpty(idVarM1020a.m986a())) {
                intent.putExtra("messageId", idVarM1020a.m986a());
                intent.putExtra("eventMessageType", 1000);
            }
        }
        if (af.m1165b(imVarA)) {
            ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), APPToDevS.xMP2P_CMD_HEART_BEATS, System.currentTimeMillis(), null);
            if (!TextUtils.isEmpty(idVarM1020a.m986a())) {
                intent.putExtra("messageId", idVarM1020a.m986a());
                intent.putExtra("eventMessageType", 2000);
            }
        }
        if (af.m1161a(imVarA)) {
            ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), 3001, System.currentTimeMillis(), null);
            if (!TextUtils.isEmpty(idVarM1020a.m986a())) {
                intent.putExtra("messageId", idVarM1020a.m986a());
                intent.putExtra("eventMessageType", 3000);
            }
        }
        if (idVarM1020a != null && !TextUtils.isEmpty(idVarM1020a.m994c()) && !TextUtils.isEmpty(idVarM1020a.d()) && idVarM1020a.f540b != 1 && (af.m1162a(idVarM1020a.m987a()) || !af.m1160a((Context) xMPushService, imVarA.f630b))) {
            if (idVarM1020a != null) {
                strM986a3 = idVarM1020a.f538a != null ? idVarM1020a.f538a.get("jobkey") : null;
                if (TextUtils.isEmpty(strM986a3)) {
                    strM986a3 = idVarM1020a.m986a();
                }
                zA = ai.a(xMPushService, imVarA.f630b, strM986a3);
            }
            if (zA) {
                ew.a(xMPushService.getApplicationContext()).c(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), "1:" + strM986a3);
                str4 = "drop a duplicate message, key=" + strM986a3;
            } else {
                if (com.xiaomi.push.m.m1117a((Context) xMPushService) && aa.b(imVarA)) {
                    str4 = "receive pull down message";
                } else {
                    a(xMPushService, imVarA, bArr);
                }
                b(xMPushService, imVarA);
            }
            com.xiaomi.channel.commonutils.logger.b.m538a(str4);
            b(xMPushService, imVarA);
        } else if ("com.xiaomi.xmsf".contains(imVarA.f630b) && !imVarA.m1028b() && idVarM1020a != null && idVarM1020a.m987a() != null && idVarM1020a.m987a().containsKey("ab")) {
            b(xMPushService, imVarA);
            com.xiaomi.channel.commonutils.logger.b.c("receive abtest message. ack it." + idVarM1020a.m986a());
        } else if (a(xMPushService, str, imVarA, idVarM1020a)) {
            if (idVarM1020a != null && !TextUtils.isEmpty(idVarM1020a.m986a())) {
                if (af.m1165b(imVarA)) {
                    ewVarA = ew.a(xMPushService.getApplicationContext());
                    strB = imVarA.b();
                    strB2 = af.b(imVarA);
                    strM986a = idVarM1020a.m986a();
                    i = APPToDevS.xMP2P_CMD_DEVICE_DEBUG;
                    str2 = null;
                } else {
                    if (af.m1161a(imVarA)) {
                        ewVarA2 = ew.a(xMPushService.getApplicationContext());
                        strB3 = imVarA.b();
                        strB4 = af.b(imVarA);
                        strM986a2 = idVarM1020a.m986a();
                        str3 = "7";
                    } else if (af.c(imVarA)) {
                        ewVarA2 = ew.a(xMPushService.getApplicationContext());
                        strB3 = imVarA.b();
                        strB4 = af.b(imVarA);
                        strM986a2 = idVarM1020a.m986a();
                        str3 = "8";
                    } else if (af.d(imVarA)) {
                        ewVarA = ew.a(xMPushService.getApplicationContext());
                        strB = imVarA.b();
                        strM986a = idVarM1020a.m986a();
                        i = 6004;
                        str2 = null;
                        strB2 = "E100003";
                    }
                    ewVarA2.a(strB3, strB4, strM986a2, str3);
                }
                ewVarA.a(strB, strB2, strM986a, i, str2);
            }
            if (hq.Notification == imVarA.f623a) {
                try {
                    jbVarA = bv.a(xMPushService, imVarA);
                    if (jbVarA == null) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized notification message. " + imVarA.f623a);
                    } else {
                        zA = true;
                    }
                } catch (jg e) {
                    com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. " + e);
                }
                if (zA && (jbVarA instanceof ip)) {
                    ip ipVar = (ip) jbVarA;
                    if (!ia.CancelPushMessage.f503a.equals(ipVar.f647d) || ipVar.m1036a() == null) {
                        com.xiaomi.channel.commonutils.logger.b.m538a("broadcast passthrough message.");
                        xMPushService.sendBroadcast(intent, ab.a(imVarA.f630b));
                    } else {
                        String str5 = ipVar.m1036a().get(bd.L);
                        int i2 = -2;
                        if (!TextUtils.isEmpty(str5)) {
                            try {
                                i2 = Integer.parseInt(str5);
                            } catch (NumberFormatException e2) {
                                com.xiaomi.channel.commonutils.logger.b.m538a("parse notifyId from STRING to INT failed: " + e2);
                            }
                        }
                        if (i2 >= -1) {
                            com.xiaomi.channel.commonutils.logger.b.m538a("try to retract a message by notifyId=" + i2);
                            af.a(xMPushService, imVarA.f630b, i2);
                        } else {
                            String str6 = ipVar.m1036a().get(bd.J);
                            String str7 = ipVar.m1036a().get(bd.K);
                            com.xiaomi.channel.commonutils.logger.b.m538a("try to retract a message by title&description.");
                            af.a(xMPushService, imVarA.f630b, str6, str7);
                        }
                        if (idVarM1020a != null && idVarM1020a.m987a() != null && com.xiaomi.push.m.m1117a((Context) xMPushService) && "pulldown".equals(as.a((Object) idVarM1020a.m987a()))) {
                            aa.a(imVarA);
                        }
                        a(xMPushService, imVarA, ipVar);
                    }
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m538a("broadcast passthrough message.");
                    xMPushService.sendBroadcast(intent, ab.a(imVarA.f630b));
                }
            } else {
                com.xiaomi.channel.commonutils.logger.b.m538a("broadcast passthrough message.");
                xMPushService.sendBroadcast(intent, ab.a(imVarA.f630b));
            }
        } else {
            ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), "9");
        }
        if (imVarA.a() != hq.UnRegistration || "com.xiaomi.xmsf".equals(xMPushService.getPackageName())) {
            return;
        }
        xMPushService.stopSelf();
    }

    private static void a(XMPushService xMPushService, byte[] bArr, long j) {
        Map<String, String> mapM987a;
        im imVarA = a(bArr);
        if (imVarA == null) {
            return;
        }
        if (TextUtils.isEmpty(imVarA.f630b)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("receive a mipush message without package name");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        lValueOf.getClass();
        Intent intentA = a(bArr, jCurrentTimeMillis);
        String strA = af.a(imVarA);
        hb.a(xMPushService, strA, j, true, true, System.currentTimeMillis());
        id idVarM1020a = imVarA.m1020a();
        if (idVarM1020a != null && idVarM1020a.m986a() != null) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", imVarA.m1021a(), idVarM1020a.m986a(), imVarA.a()));
        }
        if (idVarM1020a != null) {
            lValueOf.getClass();
            idVarM1020a.a("mrt", Long.toString(jCurrentTimeMillis));
        }
        String strM986a = "";
        if (hq.SendMessage == imVarA.a() && p.a(xMPushService).m1234a(imVarA.f630b) && !af.m1161a(imVarA)) {
            if (idVarM1020a != null) {
                strM986a = idVarM1020a.m986a();
                if (af.e(imVarA)) {
                    ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), strM986a, "1");
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("Drop a message for unregistered, msgid=" + strM986a);
            a(xMPushService, imVarA, imVarA.f630b);
            return;
        }
        if (hq.SendMessage == imVarA.a() && p.a(xMPushService).m1236c(imVarA.f630b) && !af.m1161a(imVarA)) {
            if (idVarM1020a != null) {
                strM986a = idVarM1020a.m986a();
                if (af.e(imVarA)) {
                    ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), strM986a, ExifInterface.GPS_MEASUREMENT_2D);
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("Drop a message for push closed, msgid=" + strM986a);
            a(xMPushService, imVarA, imVarA.f630b);
            return;
        }
        if (hq.SendMessage == imVarA.a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), imVarA.f630b)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + imVarA.f630b);
            a(xMPushService, imVarA, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + imVarA.f630b);
            if (idVarM1020a == null || !af.e(imVarA)) {
                return;
            }
            ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), ExifInterface.GPS_MEASUREMENT_3D);
            return;
        }
        if (idVarM1020a != null && (mapM987a = idVarM1020a.m987a()) != null && mapM987a.containsKey("hide") && "true".equalsIgnoreCase(mapM987a.get("hide"))) {
            b(xMPushService, imVarA);
            return;
        }
        if (idVarM1020a != null && idVarM1020a.m987a() != null && idVarM1020a.m987a().containsKey("__miid")) {
            String str = idVarM1020a.m987a().get("__miid");
            String strA2 = com.xiaomi.push.w.a(xMPushService.getApplicationContext());
            if (TextUtils.isEmpty(strA2) || !TextUtils.equals(str, strA2)) {
                if (af.e(imVarA)) {
                    ew.a(xMPushService.getApplicationContext()).a(imVarA.b(), af.b(imVarA), idVarM1020a.m986a(), "4");
                }
                com.xiaomi.channel.commonutils.logger.b.m538a(str + " should be login, but got " + strA2);
                a(xMPushService, imVarA, "miid already logout or anther already login", str + " should be login, but got " + strA2);
                return;
            }
        }
        a(xMPushService, strA, bArr, intentA);
    }

    private static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            return (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) ? false : true;
        } catch (Exception unused) {
            return true;
        }
    }

    private static boolean a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            return (packageManager.queryBroadcastReceivers(intent2, 32).isEmpty() && packageManager.queryIntentServices(intent, 32).isEmpty()) ? false : true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    private static boolean a(im imVar) {
        return "com.xiaomi.xmsf".equals(imVar.f630b) && imVar.m1020a() != null && imVar.m1020a().m987a() != null && imVar.m1020a().m987a().containsKey("miui_package_name");
    }

    private static boolean a(XMPushService xMPushService, String str, im imVar, id idVar) {
        boolean z = true;
        if (idVar != null && idVar.m987a() != null && idVar.m987a().containsKey("__check_alive") && idVar.m987a().containsKey("__awake")) {
            ip ipVar = new ip();
            ipVar.b(imVar.m1021a());
            ipVar.d(str);
            ipVar.c(ia.AwakeSystemApp.f503a);
            ipVar.a(idVar.m986a());
            ipVar.f642a = new HashMap();
            boolean zM876a = com.xiaomi.push.g.m876a(xMPushService.getApplicationContext(), str);
            ipVar.f642a.put("app_running", Boolean.toString(zM876a));
            if (!zM876a) {
                boolean z2 = Boolean.parseBoolean(idVar.m987a().get("__awake"));
                ipVar.f642a.put("awaked", Boolean.toString(z2));
                if (!z2) {
                    z = false;
                }
            }
            try {
                ab.a(xMPushService, ab.a(imVar.b(), imVar.m1021a(), ipVar, hq.Notification));
            } catch (gh e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        return z;
    }

    public static void b(Context context, im imVar, byte[] bArr) {
        if (af.m1161a(imVar) || !com.xiaomi.push.g.m876a(context.getApplicationContext(), af.a(imVar))) {
            return;
        }
        Intent intent = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
        intent.putExtra("mipush_payload", bArr);
        intent.setPackage(imVar.f630b);
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("broadcast message arrived.");
            context.sendBroadcast(intent, ab.a(imVar.f630b));
        } catch (Exception unused) {
            ew.a(context.getApplicationContext()).b(imVar.b(), af.b(imVar), imVar.m1020a().m986a(), "1");
        }
    }

    private static void b(XMPushService xMPushService, im imVar) {
        xMPushService.a(new u(4, xMPushService, imVar));
    }

    private static boolean b(im imVar) {
        Map<String, String> mapM987a = imVar.m1020a().m987a();
        return mapM987a != null && mapM987a.containsKey("notify_effect");
    }

    private static void c(XMPushService xMPushService, im imVar) {
        xMPushService.a(new v(4, xMPushService, imVar));
    }

    private static boolean c(im imVar) {
        if (imVar.m1020a() == null || imVar.m1020a().m987a() == null) {
            return false;
        }
        return "1".equals(imVar.m1020a().m987a().get("obslete_ads_message"));
    }

    private static void d(XMPushService xMPushService, im imVar) {
        xMPushService.a(new w(4, xMPushService, imVar));
    }

    public void a(Context context, az.b bVar, boolean z, int i, String str) {
        n nVarM1231a;
        if (z || (nVarM1231a = o.m1231a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        o.a(context, nVarM1231a.f, nVarM1231a.d, nVarM1231a.e);
    }

    public void a(XMPushService xMPushService, fl flVar, az.b bVar) {
        try {
            a(xMPushService, flVar.m846a(bVar.h), flVar.c());
        } catch (IllegalArgumentException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public void a(XMPushService xMPushService, gn gnVar, az.b bVar) {
        if (!(gnVar instanceof gm)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("not a mipush message");
            return;
        }
        gm gmVar = (gm) gnVar;
        gk gkVarA = gmVar.a("s");
        if (gkVarA != null) {
            try {
                a(xMPushService, bi.a(bi.a(bVar.h, gmVar.j()), gkVarA.c()), hb.a(gnVar.mo922a()));
            } catch (IllegalArgumentException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
    }
}
