package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.push.bq;
import com.xiaomi.push.by;
import com.xiaomi.push.dc;
import com.xiaomi.push.ev;
import com.xiaomi.push.ew;
import com.xiaomi.push.fg;
import com.xiaomi.push.hq;
import com.xiaomi.push.hv;
import com.xiaomi.push.ia;
import com.xiaomi.push.ic;
import com.xiaomi.push.id;
import com.xiaomi.push.ie;
import com.xiaomi.push.ig;
import com.xiaomi.push.ih;
import com.xiaomi.push.il;
import com.xiaomi.push.im;
import com.xiaomi.push.in;
import com.xiaomi.push.io;
import com.xiaomi.push.ip;
import com.xiaomi.push.ir;
import com.xiaomi.push.it;
import com.xiaomi.push.iv;
import com.xiaomi.push.ix;
import com.xiaomi.push.iz;
import com.xiaomi.push.ja;
import com.xiaomi.push.jb;
import com.xiaomi.push.jg;
import com.xiaomi.push.service.bd;
import com.xiaomi.push.service.bk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public class am {
    private static am a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f41a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Queue<String> f42a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f43a;

    private am(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f43a = applicationContext;
        if (applicationContext == null) {
            this.f43a = context;
        }
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        return com.xiaomi.push.service.af.b(context, str, map, i);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0163  */
    private PushMessageHandler.a a(im imVar, boolean z, byte[] bArr, String str, int i, Intent intent) {
        ew ewVarA;
        String packageName;
        String strM821a;
        String str2;
        String strM978a;
        String str3;
        MiPushMessage miPushMessage;
        ew ewVarA2;
        String packageName2;
        String strM821a2;
        int i2;
        String str4;
        ArrayList arrayList = null;
        try {
            jb jbVarA = ai.a(this.f43a, imVar);
            if (jbVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized message. " + imVar.f623a);
                ew.a(this.f43a).b(this.f43a.getPackageName(), ev.m821a(i), str, "18");
                s.c(this.f43a, imVar, z);
                return null;
            }
            hq hqVarA = imVar.a();
            com.xiaomi.channel.commonutils.logger.b.m538a("processing a message, action=" + hqVarA);
            switch (an.a[hqVarA.ordinal()]) {
                case 1:
                    if (!imVar.m1028b()) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    }
                    if (b.m579a(this.f43a).m590e() && !z) {
                        com.xiaomi.channel.commonutils.logger.b.m538a("receive a message in pause state. drop it");
                        ew.a(this.f43a).a(this.f43a.getPackageName(), ev.m821a(i), str, "12");
                        return null;
                    }
                    it itVar = (it) jbVarA;
                    ic icVarA = itVar.a();
                    if (icVarA == null) {
                        com.xiaomi.channel.commonutils.logger.b.d("receive an empty message without push content, drop it");
                        ew.a(this.f43a).b(this.f43a.getPackageName(), ev.m821a(i), str, "22");
                        s.d(this.f43a, imVar, z);
                        return null;
                    }
                    int intExtra = intent.getIntExtra("notification_click_button", 0);
                    if (z) {
                        if (com.xiaomi.push.service.af.m1161a(imVar)) {
                            MiPushClient.reportIgnoreRegMessageClicked(this.f43a, icVarA.m978a(), imVar.m1020a(), imVar.f630b, icVarA.b());
                        } else {
                            id idVar = imVar.m1020a() != null ? new id(imVar.m1020a()) : new id();
                            if (idVar.m987a() == null) {
                                idVar.a(new HashMap());
                            }
                            idVar.m987a().put("notification_click_button", String.valueOf(intExtra));
                            MiPushClient.reportMessageClicked(this.f43a, icVarA.m978a(), idVar, icVarA.b());
                        }
                    }
                    if (!z) {
                        if (!TextUtils.isEmpty(itVar.d()) && MiPushClient.aliasSetTime(this.f43a, itVar.d()) < 0) {
                            MiPushClient.addAlias(this.f43a, itVar.d());
                        } else if (!TextUtils.isEmpty(itVar.c()) && MiPushClient.topicSubscribedTime(this.f43a, itVar.c()) < 0) {
                            MiPushClient.addTopic(this.f43a, itVar.c());
                        }
                    }
                    if (imVar.f624a == null || imVar.f624a.m987a() == null) {
                        strM978a = null;
                        str3 = null;
                    } else {
                        strM978a = imVar.f624a.f538a.get("jobkey");
                        str3 = strM978a;
                    }
                    if (TextUtils.isEmpty(strM978a)) {
                        strM978a = icVarA.m978a();
                    }
                    if (z || !m560a(this.f43a, strM978a)) {
                        MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(itVar, imVar.m1020a(), z);
                        if (miPushMessageGenerateMessage.getPassThrough() == 0 && !z && com.xiaomi.push.service.af.m1162a(miPushMessageGenerateMessage.getExtra())) {
                            com.xiaomi.push.service.af.m1157a(this.f43a, imVar, bArr);
                            return null;
                        }
                        com.xiaomi.channel.commonutils.logger.b.m538a("receive a message, msgid=" + icVarA.m978a() + ", jobkey=" + strM978a + ", btn=" + intExtra);
                        String strA = com.xiaomi.push.service.af.a(miPushMessageGenerateMessage.getExtra(), intExtra);
                        if (z && miPushMessageGenerateMessage.getExtra() != null && !TextUtils.isEmpty(strA)) {
                            Map<String, String> extra = miPushMessageGenerateMessage.getExtra();
                            if (intExtra != 0 && imVar.m1020a() != null) {
                                ao.a(this.f43a).a(imVar.m1020a().c(), intExtra);
                            }
                            if (com.xiaomi.push.service.af.m1161a(imVar)) {
                                Intent intentA = a(this.f43a, imVar.f630b, extra, intExtra);
                                intentA.putExtra("eventMessageType", i);
                                intentA.putExtra("messageId", str);
                                intentA.putExtra("jobkey", str3);
                                if (intentA == null) {
                                    com.xiaomi.channel.commonutils.logger.b.m538a("Getting Intent fail from ignore reg message. ");
                                    ew.a(this.f43a).b(this.f43a.getPackageName(), ev.m821a(i), str, "23");
                                    return null;
                                }
                                String strC = icVarA.c();
                                if (!TextUtils.isEmpty(strC)) {
                                    intentA.putExtra(com.xm.adorcam.common.Constants.JsonKey.JSON_PAYLOAD_KEY, strC);
                                }
                                this.f43a.startActivity(intentA);
                                s.a(this.f43a, imVar);
                                ew.a(this.f43a).a(this.f43a.getPackageName(), ev.m821a(i), str, 3006, strA);
                                return null;
                            }
                            Context context = this.f43a;
                            Intent intentA2 = a(context, context.getPackageName(), extra, intExtra);
                            if (intentA2 == null) {
                                return null;
                            }
                            if (!strA.equals(bd.c)) {
                                intentA2.putExtra(PushMessageHelper.KEY_MESSAGE, miPushMessageGenerateMessage);
                                intentA2.putExtra("eventMessageType", i);
                                intentA2.putExtra("messageId", str);
                                intentA2.putExtra("jobkey", str3);
                            }
                            this.f43a.startActivity(intentA2);
                            s.a(this.f43a, imVar);
                            com.xiaomi.channel.commonutils.logger.b.m538a("start activity succ");
                            ew.a(this.f43a).a(this.f43a.getPackageName(), ev.m821a(i), str, 1006, strA);
                            if (!strA.equals(bd.c)) {
                                return null;
                            }
                            ew.a(this.f43a).a(this.f43a.getPackageName(), ev.m821a(i), str, "13");
                            return null;
                        }
                        miPushMessage = miPushMessageGenerateMessage;
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m538a("drop a duplicate message, key=" + strM978a);
                        ew.a(this.f43a).c(this.f43a.getPackageName(), ev.m821a(i), str, "2:" + strM978a);
                        miPushMessage = null;
                    }
                    if (imVar.m1020a() == null && !z) {
                        a(itVar, imVar);
                    }
                    return miPushMessage;
                case 2:
                    ir irVar = (ir) jbVarA;
                    String str5 = b.m579a(this.f43a).f59a;
                    if (TextUtils.isEmpty(str5) || !TextUtils.equals(str5, irVar.m1049a())) {
                        com.xiaomi.channel.commonutils.logger.b.m538a("bad Registration result:");
                        ew.a(this.f43a).b(this.f43a.getPackageName(), ev.m821a(i), str, "21");
                        return null;
                    }
                    b.m579a(this.f43a).f59a = null;
                    long j = irVar.f686a;
                    Context context2 = this.f43a;
                    if (j == 0) {
                        b.m579a(context2).b(irVar.f696e, irVar.f697f, irVar.f703l);
                        ewVarA2 = ew.a(this.f43a);
                        packageName2 = this.f43a.getPackageName();
                        strM821a2 = ev.m821a(i);
                        i2 = 6006;
                        str4 = "1";
                    } else {
                        ewVarA2 = ew.a(context2);
                        packageName2 = this.f43a.getPackageName();
                        strM821a2 = ev.m821a(i);
                        i2 = 6006;
                        str4 = ExifInterface.GPS_MEASUREMENT_2D;
                    }
                    ewVarA2.a(packageName2, strM821a2, str, i2, str4);
                    if (!TextUtils.isEmpty(irVar.f696e)) {
                        arrayList = new ArrayList();
                        arrayList.add(irVar.f696e);
                    }
                    MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(fg.COMMAND_REGISTER.f333a, arrayList, irVar.f686a, irVar.f695d, null);
                    ao.a(this.f43a).m577d();
                    return miPushCommandMessageGenerateCommandMessage;
                case 3:
                    if (((ix) jbVarA).f762a == 0) {
                        b.m579a(this.f43a).m581a();
                        MiPushClient.clearExtras(this.f43a);
                    }
                    PushMessageHandler.a();
                    break;
                case 4:
                    iv ivVar = (iv) jbVarA;
                    if (ivVar.f737a == 0) {
                        MiPushClient.addTopic(this.f43a, ivVar.b());
                    }
                    if (!TextUtils.isEmpty(ivVar.b())) {
                        arrayList = new ArrayList();
                        arrayList.add(ivVar.b());
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + fg.COMMAND_SUBSCRIBE_TOPIC + ", " + ivVar.a());
                    return PushMessageHelper.generateCommandMessage(fg.COMMAND_SUBSCRIBE_TOPIC.f333a, arrayList, ivVar.f737a, ivVar.f743d, ivVar.c());
                case 5:
                    iz izVar = (iz) jbVarA;
                    if (izVar.f782a == 0) {
                        MiPushClient.removeTopic(this.f43a, izVar.b());
                    }
                    if (!TextUtils.isEmpty(izVar.b())) {
                        arrayList = new ArrayList();
                        arrayList.add(izVar.b());
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + fg.COMMAND_UNSUBSCRIBE_TOPIC + ", " + izVar.a());
                    return PushMessageHelper.generateCommandMessage(fg.COMMAND_UNSUBSCRIBE_TOPIC.f333a, arrayList, izVar.f782a, izVar.f788d, izVar.c());
                case 6:
                    dc.a(this.f43a.getPackageName(), this.f43a, jbVarA, hq.Command, bArr.length);
                    il ilVar = (il) jbVarA;
                    String strB = ilVar.b();
                    List<String> listM1014a = ilVar.m1014a();
                    if (ilVar.f611a == 0) {
                        if (TextUtils.equals(strB, fg.COMMAND_SET_ACCEPT_TIME.f333a) && listM1014a != null && listM1014a.size() > 1) {
                            MiPushClient.addAcceptTime(this.f43a, listM1014a.get(0), listM1014a.get(1));
                            if ("00:00".equals(listM1014a.get(0)) && "00:00".equals(listM1014a.get(1))) {
                                b.m579a(this.f43a).a(true);
                            } else {
                                b.m579a(this.f43a).a(false);
                            }
                            listM1014a = a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), listM1014a);
                        } else if (TextUtils.equals(strB, fg.COMMAND_SET_ALIAS.f333a) && listM1014a != null && listM1014a.size() > 0) {
                            MiPushClient.addAlias(this.f43a, listM1014a.get(0));
                        } else if (TextUtils.equals(strB, fg.COMMAND_UNSET_ALIAS.f333a) && listM1014a != null && listM1014a.size() > 0) {
                            MiPushClient.removeAlias(this.f43a, listM1014a.get(0));
                        } else if (TextUtils.equals(strB, fg.COMMAND_SET_ACCOUNT.f333a) && listM1014a != null && listM1014a.size() > 0) {
                            MiPushClient.addAccount(this.f43a, listM1014a.get(0));
                        } else if (TextUtils.equals(strB, fg.COMMAND_UNSET_ACCOUNT.f333a) && listM1014a != null && listM1014a.size() > 0) {
                            MiPushClient.removeAccount(this.f43a, listM1014a.get(0));
                        } else if (TextUtils.equals(strB, fg.COMMAND_CHK_VDEVID.f333a)) {
                            if (listM1014a != null && listM1014a.size() > 0) {
                                com.xiaomi.push.j.a(this.f43a, listM1014a.get(0));
                            }
                            return null;
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + strB + ", " + ilVar.a());
                    return PushMessageHelper.generateCommandMessage(strB, listM1014a, ilVar.f611a, ilVar.f619d, ilVar.c());
                case 7:
                    dc.a(this.f43a.getPackageName(), this.f43a, jbVarA, hq.Notification, bArr.length);
                    if (jbVarA instanceof ih) {
                        ih ihVar = (ih) jbVarA;
                        String strA2 = ihVar.a();
                        com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + ihVar.b() + ", code:" + ihVar.f581a + ", " + strA2);
                        if (ia.DisablePushMessage.f503a.equalsIgnoreCase(ihVar.f588d)) {
                            if (ihVar.f581a == 0) {
                                synchronized (af.class) {
                                    if (af.a(this.f43a).m559a(strA2)) {
                                        af.a(this.f43a).c(strA2);
                                        if ("syncing".equals(af.a(this.f43a).a(au.DISABLE_PUSH))) {
                                            af.a(this.f43a).a(au.DISABLE_PUSH, "synced");
                                            MiPushClient.clearNotification(this.f43a);
                                            MiPushClient.clearLocalNotificationType(this.f43a);
                                            PushMessageHandler.a();
                                            ao.a(this.f43a).m574b();
                                        }
                                    }
                                }
                            } else if ("syncing".equals(af.a(this.f43a).a(au.DISABLE_PUSH))) {
                                synchronized (af.class) {
                                    if (af.a(this.f43a).m559a(strA2)) {
                                        if (af.a(this.f43a).a(strA2) < 10) {
                                            af.a(this.f43a).b(strA2);
                                            ao.a(this.f43a).a(true, strA2);
                                        } else {
                                            af.a(this.f43a).c(strA2);
                                        }
                                    }
                                }
                            } else {
                                af.a(this.f43a).c(strA2);
                            }
                        } else if (ia.EnablePushMessage.f503a.equalsIgnoreCase(ihVar.f588d)) {
                            if (ihVar.f581a == 0) {
                                synchronized (af.class) {
                                    if (af.a(this.f43a).m559a(strA2)) {
                                        af.a(this.f43a).c(strA2);
                                        if ("syncing".equals(af.a(this.f43a).a(au.ENABLE_PUSH))) {
                                            af.a(this.f43a).a(au.ENABLE_PUSH, "synced");
                                        }
                                    }
                                }
                            } else if ("syncing".equals(af.a(this.f43a).a(au.ENABLE_PUSH))) {
                                synchronized (af.class) {
                                    if (af.a(this.f43a).m559a(strA2)) {
                                        if (af.a(this.f43a).a(strA2) < 10) {
                                            af.a(this.f43a).b(strA2);
                                            ao.a(this.f43a).a(false, strA2);
                                        } else {
                                            af.a(this.f43a).c(strA2);
                                        }
                                    }
                                }
                            } else {
                                af.a(this.f43a).c(strA2);
                            }
                            break;
                        } else if (ia.ThirdPartyRegUpdate.f503a.equalsIgnoreCase(ihVar.f588d)) {
                            b(ihVar);
                        } else if (ia.UploadTinyData.f503a.equalsIgnoreCase(ihVar.f588d)) {
                            a(ihVar);
                        }
                    } else if (jbVarA instanceof ip) {
                        ip ipVar = (ip) jbVarA;
                        if ("registration id expired".equalsIgnoreCase(ipVar.f647d)) {
                            List<String> allAlias = MiPushClient.getAllAlias(this.f43a);
                            List<String> allTopic = MiPushClient.getAllTopic(this.f43a);
                            List<String> allUserAccount = MiPushClient.getAllUserAccount(this.f43a);
                            String acceptTime = MiPushClient.getAcceptTime(this.f43a);
                            com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + ipVar.f647d + ", " + ipVar.m1035a());
                            MiPushClient.reInitialize(this.f43a, ie.RegIdExpired);
                            for (String str6 : allAlias) {
                                MiPushClient.removeAlias(this.f43a, str6);
                                MiPushClient.setAlias(this.f43a, str6, null);
                            }
                            for (String str7 : allTopic) {
                                MiPushClient.removeTopic(this.f43a, str7);
                                MiPushClient.subscribe(this.f43a, str7, null);
                            }
                            for (String str8 : allUserAccount) {
                                MiPushClient.removeAccount(this.f43a, str8);
                                MiPushClient.setUserAccount(this.f43a, str8, null);
                            }
                            String[] strArrSplit = acceptTime.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            if (strArrSplit.length == 2) {
                                MiPushClient.removeAcceptTime(this.f43a);
                                MiPushClient.addAcceptTime(this.f43a, strArrSplit[0], strArrSplit[1]);
                            }
                        } else if (ia.ClientInfoUpdateOk.f503a.equalsIgnoreCase(ipVar.f647d)) {
                            if (ipVar.m1036a() != null && ipVar.m1036a().containsKey(Constants.EXTRA_KEY_APP_VERSION)) {
                                b.m579a(this.f43a).m582a(ipVar.m1036a().get(Constants.EXTRA_KEY_APP_VERSION));
                            }
                        } else if (!ia.AwakeApp.f503a.equalsIgnoreCase(ipVar.f647d)) {
                            try {
                                if (ia.NormalClientConfigUpdate.f503a.equalsIgnoreCase(ipVar.f647d)) {
                                    io ioVar = new io();
                                    ja.a(ioVar, ipVar.m1041a());
                                    com.xiaomi.push.service.au.a(com.xiaomi.push.service.at.a(this.f43a), ioVar);
                                } else if (ia.CustomClientConfigUpdate.f503a.equalsIgnoreCase(ipVar.f647d)) {
                                    in inVar = new in();
                                    ja.a(inVar, ipVar.m1041a());
                                    com.xiaomi.push.service.au.a(com.xiaomi.push.service.at.a(this.f43a), inVar);
                                } else if (ia.SyncInfoResult.f503a.equalsIgnoreCase(ipVar.f647d)) {
                                    av.a(this.f43a, ipVar);
                                } else if (ia.ForceSync.f503a.equalsIgnoreCase(ipVar.f647d)) {
                                    com.xiaomi.channel.commonutils.logger.b.m538a("receive force sync notification");
                                    av.a(this.f43a, false);
                                } else if (ia.CancelPushMessage.f503a.equals(ipVar.f647d)) {
                                    com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + ipVar.f647d + ", " + ipVar.m1035a());
                                    if (ipVar.m1036a() != null) {
                                        int i3 = -2;
                                        if (ipVar.m1036a().containsKey(bd.L)) {
                                            String str9 = ipVar.m1036a().get(bd.L);
                                            if (!TextUtils.isEmpty(str9)) {
                                                try {
                                                    i3 = Integer.parseInt(str9);
                                                } catch (NumberFormatException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
                                        if (i3 >= -1) {
                                            MiPushClient.clearNotification(this.f43a, i3);
                                        } else {
                                            MiPushClient.clearNotification(this.f43a, ipVar.m1036a().containsKey(bd.J) ? ipVar.m1036a().get(bd.J) : "", ipVar.m1036a().containsKey(bd.K) ? ipVar.m1036a().get(bd.K) : "");
                                        }
                                    }
                                    a(ipVar);
                                } else {
                                    try {
                                        if (ia.HybridRegisterResult.f503a.equals(ipVar.f647d)) {
                                            ir irVar2 = new ir();
                                            ja.a(irVar2, ipVar.m1041a());
                                            MiPushClient4Hybrid.onReceiveRegisterResult(this.f43a, irVar2);
                                        } else if (ia.HybridUnregisterResult.f503a.equals(ipVar.f647d)) {
                                            ix ixVar = new ix();
                                            ja.a(ixVar, ipVar.m1041a());
                                            MiPushClient4Hybrid.onReceiveUnregisterResult(this.f43a, ixVar);
                                        } else if (!ia.PushLogUpload.f503a.equals(ipVar.f647d) && com.xiaomi.push.service.e.a(ipVar)) {
                                            com.xiaomi.channel.commonutils.logger.b.b("receive notification handle by cpra");
                                        }
                                    } catch (jg e2) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                                    }
                                }
                                break;
                            } catch (jg unused) {
                            }
                        } else if (imVar.m1028b() && ipVar.m1036a() != null && ipVar.m1036a().containsKey("awake_info")) {
                            String str10 = ipVar.m1036a().get("awake_info");
                            Context context3 = this.f43a;
                            o.a(context3, b.m579a(context3).m580a(), com.xiaomi.push.service.at.a(this.f43a).a(hv.AwakeInfoUploadWaySwitch.a(), 0), str10);
                        }
                    }
                    break;
            }
            return null;
        } catch (u e3) {
            com.xiaomi.channel.commonutils.logger.b.a(e3);
            a(imVar);
            ewVarA = ew.a(this.f43a);
            packageName = this.f43a.getPackageName();
            strM821a = ev.m821a(i);
            str2 = "19";
            ewVarA.b(packageName, strM821a, str, str2);
            s.c(this.f43a, imVar, z);
            return null;
        } catch (jg e4) {
            com.xiaomi.channel.commonutils.logger.b.a(e4);
            com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. is the reg expired?");
            ewVarA = ew.a(this.f43a);
            packageName = this.f43a.getPackageName();
            strM821a = ev.m821a(i);
            str2 = "20";
            ewVarA.b(packageName, strM821a, str, str2);
            s.c(this.f43a, imVar, z);
            return null;
        }
    }

    private PushMessageHandler.a a(im imVar, byte[] bArr) {
        String str;
        String str2 = null;
        try {
            jb jbVarA = ai.a(this.f43a, imVar);
            if (jbVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-recognized message. " + imVar.f623a);
                return null;
            }
            hq hqVarA = imVar.a();
            com.xiaomi.channel.commonutils.logger.b.m538a("message arrived: processing an arrived message, action=" + hqVarA);
            if (an.a[hqVarA.ordinal()] != 1) {
                return null;
            }
            if (imVar.m1028b()) {
                it itVar = (it) jbVarA;
                ic icVarA = itVar.a();
                if (icVarA != null) {
                    if (imVar.f624a != null && imVar.f624a.m987a() != null) {
                        str2 = imVar.f624a.f538a.get("jobkey");
                    }
                    MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(itVar, imVar.m1020a(), false);
                    miPushMessageGenerateMessage.setArrivedMessage(true);
                    com.xiaomi.channel.commonutils.logger.b.m538a("message arrived: receive a message, msgid=" + icVarA.m978a() + ", jobkey=" + str2);
                    return miPushMessageGenerateMessage;
                }
                str = "message arrived: receive an empty message without push content, drop it";
            } else {
                str = "message arrived: receiving an un-encrypt message(SendMessage).";
            }
        } catch (u e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            str = "message arrived: receive a message but decrypt failed. report when click.";
        } catch (jg e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            str = "message arrived: receive a message which action string is not valid. is the reg expired?";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
        return null;
    }

    public static am a(Context context) {
        if (a == null) {
            a = new am(context);
        }
        return a;
    }

    private void a() {
        SharedPreferences sharedPreferences = this.f43a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - sharedPreferences.getLong(Constants.SP_KEY_LAST_REINITIALIZE, 0L)) > 1800000) {
            MiPushClient.reInitialize(this.f43a, ie.PackageUnregistered);
            sharedPreferences.edit().putLong(Constants.SP_KEY_LAST_REINITIALIZE, jCurrentTimeMillis).commit();
        }
    }

    public static void a(Context context, String str) {
        synchronized (f41a) {
            f42a.remove(str);
            b.m579a(context);
            SharedPreferences sharedPreferencesA = b.a(context);
            String strA = bq.a(f42a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.u.a(editorEdit);
        }
    }

    private void a(ih ihVar) {
        String strA = ihVar.a();
        com.xiaomi.channel.commonutils.logger.b.b("receive ack " + strA);
        Map<String, String> mapM1001a = ihVar.m1001a();
        if (mapM1001a != null) {
            String str = mapM1001a.get("real_source");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.b("receive ack : messageId = " + strA + "  realSource = " + str);
            by.a(this.f43a).a(strA, str, Boolean.valueOf(ihVar.f581a == 0));
        }
    }

    private void a(im imVar) {
        com.xiaomi.channel.commonutils.logger.b.m538a("receive a message but decrypt failed. report now.");
        ip ipVar = new ip(imVar.m1020a().f536a, false);
        ipVar.c(ia.DecryptMessageFail.f503a);
        ipVar.b(imVar.m1021a());
        ipVar.d(imVar.f630b);
        ipVar.f642a = new HashMap();
        ipVar.f642a.put("regid", MiPushClient.getRegId(this.f43a));
        ao.a(this.f43a).a(ipVar, hq.Notification, false, (id) null);
    }

    private void a(ip ipVar) {
        ih ihVar = new ih();
        ihVar.c(ia.CancelPushMessageACK.f503a);
        ihVar.a(ipVar.m1035a());
        ihVar.a(ipVar.a());
        ihVar.b(ipVar.b());
        ihVar.e(ipVar.c());
        ihVar.a(0L);
        ihVar.d("success clear push message.");
        ao.a(this.f43a).a(ihVar, hq.Notification, false, true, null, false, this.f43a.getPackageName(), b.m579a(this.f43a).m580a(), false);
    }

    private void a(it itVar, im imVar) {
        id idVarM1020a = imVar.m1020a();
        if (idVarM1020a != null) {
            idVarM1020a = bk.a(idVarM1020a.m985a());
        }
        ig igVar = new ig();
        igVar.b(itVar.b());
        igVar.a(itVar.m1056a());
        igVar.a(itVar.a().a());
        if (!TextUtils.isEmpty(itVar.c())) {
            igVar.c(itVar.c());
        }
        if (!TextUtils.isEmpty(itVar.d())) {
            igVar.d(itVar.d());
        }
        igVar.a(ja.a(this.f43a, imVar));
        ao.a(this.f43a).a(igVar, hq.AckMessage, idVarM1020a);
    }

    private void a(String str, long j, e eVar) {
        au auVarA = l.a(eVar);
        if (auVarA == null) {
            return;
        }
        if (j == 0) {
            synchronized (af.class) {
                if (af.a(this.f43a).m559a(str)) {
                    af.a(this.f43a).c(str);
                    if ("syncing".equals(af.a(this.f43a).a(auVarA))) {
                        af.a(this.f43a).a(auVarA, "synced");
                    }
                }
            }
            return;
        }
        if (!"syncing".equals(af.a(this.f43a).a(auVarA))) {
            af.a(this.f43a).c(str);
            return;
        }
        synchronized (af.class) {
            if (af.a(this.f43a).m559a(str)) {
                if (af.a(this.f43a).a(str) < 10) {
                    af.a(this.f43a).b(str);
                    ao.a(this.f43a).a(str, auVarA, eVar);
                } else {
                    af.a(this.f43a).c(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m560a(Context context, String str) {
        synchronized (f41a) {
            b.m579a(context);
            SharedPreferences sharedPreferencesA = b.a(context);
            if (f42a == null) {
                String[] strArrSplit = sharedPreferencesA.getString("pref_msg_ids", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                f42a = new LinkedList();
                for (String str2 : strArrSplit) {
                    f42a.add(str2);
                }
            }
            if (f42a.contains(str)) {
                return true;
            }
            f42a.add(str);
            if (f42a.size() > 25) {
                f42a.poll();
            }
            String strA = bq.a(f42a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.u.a(editorEdit);
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m561a(im imVar) {
        Map<String, String> mapM987a = imVar.m1020a() == null ? null : imVar.m1020a().m987a();
        if (mapM987a == null) {
            return false;
        }
        String str = mapM987a.get(Constants.EXTRA_KEY_PUSH_SERVER_ACTION);
        return TextUtils.equals(str, Constants.EXTRA_VALUE_HYBRID_MESSAGE) || TextUtils.equals(str, Constants.EXTRA_VALUE_PLATFORM_MESSAGE);
    }

    private void b(ih ihVar) {
        long j;
        e eVar;
        com.xiaomi.channel.commonutils.logger.b.c("ASSEMBLE_PUSH : " + ihVar.toString());
        String strA = ihVar.a();
        Map<String, String> mapM1001a = ihVar.m1001a();
        if (mapM1001a != null) {
            String str = mapM1001a.get(Constants.ASSEMBLE_PUSH_REG_INFO);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("brand:" + ag.FCM.name())) {
                com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : receive fcm token sync ack");
                i.b(this.f43a, e.ASSEMBLE_PUSH_FCM, str);
                j = ihVar.f581a;
                eVar = e.ASSEMBLE_PUSH_FCM;
            } else {
                if (str.contains("brand:" + ag.HUAWEI.name())) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : receive hw token sync ack");
                    i.b(this.f43a, e.ASSEMBLE_PUSH_HUAWEI, str);
                    j = ihVar.f581a;
                    eVar = e.ASSEMBLE_PUSH_HUAWEI;
                } else {
                    if (str.contains("brand:" + ag.OPPO.name())) {
                        com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : receive COS token sync ack");
                        i.b(this.f43a, e.ASSEMBLE_PUSH_COS, str);
                        j = ihVar.f581a;
                        eVar = e.ASSEMBLE_PUSH_COS;
                    } else {
                        if (!str.contains("brand:" + ag.VIVO.name())) {
                            return;
                        }
                        com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                        i.b(this.f43a, e.ASSEMBLE_PUSH_FTOS, str);
                        j = ihVar.f581a;
                        eVar = e.ASSEMBLE_PUSH_FTOS;
                    }
                }
            }
            a(strA, j, eVar);
        }
    }

    private void b(im imVar) {
        id idVarM1020a = imVar.m1020a();
        if (idVarM1020a != null) {
            idVarM1020a = bk.a(idVarM1020a.m985a());
        }
        ig igVar = new ig();
        igVar.b(imVar.m1021a());
        igVar.a(idVarM1020a.m986a());
        igVar.a(idVarM1020a.m984a());
        if (!TextUtils.isEmpty(idVarM1020a.m991b())) {
            igVar.c(idVarM1020a.m991b());
        }
        igVar.a(ja.a(this.f43a, imVar));
        ao.a(this.f43a).a(igVar, hq.AckMessage, false, idVarM1020a);
    }

    public PushMessageHandler.a a(Intent intent) {
        String str;
        ew ewVarA;
        String packageName;
        String str2;
        ew ewVarA2;
        String packageName2;
        String str3;
        String action = intent.getAction();
        com.xiaomi.channel.commonutils.logger.b.m538a("receive an intent from server, action=" + action);
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if (!"com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            if ("com.xiaomi.mipush.ERROR".equals(action)) {
                MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
                im imVar = new im();
                try {
                    byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                    if (byteArrayExtra != null) {
                        ja.a(imVar, byteArrayExtra);
                    }
                } catch (jg unused) {
                }
                miPushCommandMessage.setCommand(String.valueOf(imVar.a()));
                miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
                miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
                com.xiaomi.channel.commonutils.logger.b.d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
                return miPushCommandMessage;
            }
            if (!"com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
                return null;
            }
            byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra2 == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an empty message, drop");
                return null;
            }
            im imVar2 = new im();
            try {
                ja.a(imVar2, byteArrayExtra2);
                b bVarM579a = b.m579a(this.f43a);
                if (com.xiaomi.push.service.af.m1161a(imVar2)) {
                    str = "message arrived: receive ignore reg message, ignore!";
                } else if (!bVarM579a.m588c()) {
                    str = "message arrived: receive message without registration. need unregister or re-register!";
                } else {
                    if (!bVarM579a.m588c() || !bVarM579a.m591f()) {
                        return a(imVar2, byteArrayExtra2);
                    }
                    str = "message arrived: app info is invalidated";
                }
                com.xiaomi.channel.commonutils.logger.b.d(str);
                return null;
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to deal with arrived message. " + e);
                return null;
            }
        }
        byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
        if (byteArrayExtra3 == null) {
            com.xiaomi.channel.commonutils.logger.b.d("receiving an empty message, drop");
            ew.a(this.f43a).a(this.f43a.getPackageName(), intent, "12");
            return null;
        }
        im imVar3 = new im();
        try {
            ja.a(imVar3, byteArrayExtra3);
            b bVarM579a2 = b.m579a(this.f43a);
            id idVarM1020a = imVar3.m1020a();
            if (imVar3.a() == hq.SendMessage && idVarM1020a != null && !bVarM579a2.m590e() && !booleanExtra) {
                idVarM1020a.a("mrt", stringExtra);
                idVarM1020a.a("mat", Long.toString(System.currentTimeMillis()));
                if (m561a(imVar3)) {
                    com.xiaomi.channel.commonutils.logger.b.b("this is a mina's message, ack later");
                    idVarM1020a.a(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS, String.valueOf(idVarM1020a.m984a()));
                    idVarM1020a.a(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS, String.valueOf((int) ja.a(this.f43a, imVar3)));
                } else {
                    b(imVar3);
                }
            }
            if (imVar3.a() == hq.SendMessage && !imVar3.m1028b()) {
                if (com.xiaomi.push.service.af.m1161a(imVar3)) {
                    com.xiaomi.channel.commonutils.logger.b.m538a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", imVar3.b(), idVarM1020a != null ? idVarM1020a.m986a() : ""));
                    ewVarA2 = ew.a(this.f43a);
                    packageName2 = this.f43a.getPackageName();
                    str3 = String.format("13: %1$s", imVar3.b());
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m538a(String.format("drop an un-encrypted messages. %1$s, %2$s", imVar3.b(), idVarM1020a != null ? idVarM1020a.m986a() : ""));
                    ewVarA2 = ew.a(this.f43a);
                    packageName2 = this.f43a.getPackageName();
                    str3 = String.format("14: %1$s", imVar3.b());
                }
                ewVarA2.a(packageName2, intent, str3);
                s.a(this.f43a, imVar3, booleanExtra);
                return null;
            }
            if (imVar3.a() == hq.SendMessage && imVar3.m1028b() && com.xiaomi.push.service.af.m1161a(imVar3) && (!booleanExtra || idVarM1020a == null || idVarM1020a.m987a() == null || !idVarM1020a.m987a().containsKey("notify_effect"))) {
                com.xiaomi.channel.commonutils.logger.b.m538a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", imVar3.b(), idVarM1020a != null ? idVarM1020a.m986a() : ""));
                ew.a(this.f43a).a(this.f43a.getPackageName(), intent, String.format("25: %1$s", imVar3.b()));
                s.b(this.f43a, imVar3, booleanExtra);
                return null;
            }
            if (bVarM579a2.m588c() || imVar3.f623a == hq.Registration) {
                if (!bVarM579a2.m588c() || !bVarM579a2.m591f()) {
                    return a(imVar3, booleanExtra, byteArrayExtra3, stringExtra2, intExtra, intent);
                }
                if (imVar3.f623a != hq.UnRegistration) {
                    s.e(this.f43a, imVar3, booleanExtra);
                    MiPushClient.unregisterPush(this.f43a);
                    return null;
                }
                bVarM579a2.m581a();
                MiPushClient.clearExtras(this.f43a);
                PushMessageHandler.a();
                return null;
            }
            if (com.xiaomi.push.service.af.m1161a(imVar3)) {
                return a(imVar3, booleanExtra, byteArrayExtra3, stringExtra2, intExtra, intent);
            }
            s.e(this.f43a, imVar3, booleanExtra);
            boolean zM589d = bVarM579a2.m589d();
            com.xiaomi.channel.commonutils.logger.b.d("receive message without registration. need re-register!registered?" + zM589d);
            ew.a(this.f43a).a(this.f43a.getPackageName(), intent, "15");
            if (!zM589d) {
                return null;
            }
            a();
            return null;
        } catch (jg e2) {
            e = e2;
            ewVarA = ew.a(this.f43a);
            packageName = this.f43a.getPackageName();
            str2 = "16";
            ewVarA.a(packageName, intent, str2);
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        } catch (Exception e3) {
            e = e3;
            ewVarA = ew.a(this.f43a);
            packageName = this.f43a.getPackageName();
            str2 = "17";
            ewVarA.a(packageName, intent, str2);
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    public List<String> a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long j = ((((Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        long j2 = ((((Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        return arrayList;
    }
}
