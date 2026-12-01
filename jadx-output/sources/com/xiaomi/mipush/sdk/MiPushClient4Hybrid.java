package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.bq;
import com.xiaomi.push.fg;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.id;
import com.xiaomi.push.ie;
import com.xiaomi.push.ig;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.ir;
import com.xiaomi.push.iw;
import com.xiaomi.push.ix;
import com.xiaomi.push.ja;
import com.xiaomi.push.service.bk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MiPushClient4Hybrid {
    private static MiPushCallback sCallback;
    private static Map<String, b.a> dataMap = new HashMap();
    private static Map<String, Long> sRegisterTimeMap = new HashMap();

    public static class MiPushCallback {
        public void onCommandResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveRegisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveUnregisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }
    }

    private static void addPullNotificationTime(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_pull_notification_" + str, System.currentTimeMillis()).commit();
    }

    private static short getDeviceStatus(MiPushMessage miPushMessage, boolean z) {
        String str = miPushMessage.getExtra() == null ? "" : miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
        int iIntValue = !TextUtils.isEmpty(str) ? Integer.valueOf(str).intValue() : 0;
        if (!z) {
            iIntValue = (iIntValue & (-4)) + com.xiaomi.push.g.a.NOT_ALLOWED.a();
        }
        return (short) iIntValue;
    }

    public static boolean isRegistered(Context context, String str) {
        return b.m579a(context).a(str) != null;
    }

    public static void onReceiveRegisterResult(Context context, ir irVar) {
        ArrayList arrayList;
        b.a aVar;
        String strB = irVar.b();
        if (irVar.a() == 0 && (aVar = dataMap.get(strB)) != null) {
            aVar.a(irVar.f696e, irVar.f697f);
            b.m579a(context).a(strB, aVar);
        }
        if (TextUtils.isEmpty(irVar.f696e)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.add(irVar.f696e);
        }
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(fg.COMMAND_REGISTER.f333a, arrayList, irVar.f686a, irVar.f695d, null);
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveRegisterResult(strB, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void onReceiveUnregisterResult(Context context, ix ixVar) {
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(fg.COMMAND_UNREGISTER.f333a, null, ixVar.f762a, ixVar.f770d, null);
        String strA = ixVar.a();
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveUnregisterResult(strA, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        if (b.m579a(context).m584a(str2, str3, str)) {
            ArrayList arrayList = new ArrayList();
            b.a aVarA = b.m579a(context).a(str);
            if (aVarA != null) {
                arrayList.add(aVarA.c);
                MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(fg.COMMAND_REGISTER.f333a, arrayList, 0L, null, null);
                MiPushCallback miPushCallback = sCallback;
                if (miPushCallback != null) {
                    miPushCallback.onReceiveRegisterResult(str, miPushCommandMessageGenerateCommandMessage);
                }
            }
            if (shouldPullNotification(context, str)) {
                ip ipVar = new ip();
                ipVar.b(str2);
                ipVar.c(ia.PullOfflineMessage.f503a);
                ipVar.a(com.xiaomi.push.service.aw.a());
                ipVar.a(false);
                ao.a(context).a(ipVar, hq.Notification, false, true, null, false, str, str2);
                com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid pull offline pass through message");
                addPullNotificationTime(context, str);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - (sRegisterTimeMap.get(str) != null ? sRegisterTimeMap.get(str).longValue() : 0L)) < 5000) {
            com.xiaomi.channel.commonutils.logger.b.m538a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
            return;
        }
        sRegisterTimeMap.put(str, Long.valueOf(jCurrentTimeMillis));
        String strA = bq.a(6);
        b.a aVar = new b.a(context);
        aVar.c(str2, str3, strA);
        dataMap.put(str, aVar);
        iq iqVar = new iq();
        iqVar.a(com.xiaomi.push.service.aw.a());
        iqVar.b(str2);
        iqVar.e(str3);
        iqVar.d(str);
        iqVar.f(strA);
        iqVar.c(com.xiaomi.push.g.m874a(context, context.getPackageName()));
        iqVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        iqVar.h("4_0_2");
        iqVar.a(40002);
        iqVar.a(ie.Init);
        if (!com.xiaomi.push.m.d()) {
            String strG = com.xiaomi.push.j.g(context);
            if (!TextUtils.isEmpty(strG)) {
                iqVar.i(bq.a(strG));
            }
        }
        int iA = com.xiaomi.push.j.a();
        if (iA >= 0) {
            iqVar.c(iA);
        }
        ip ipVar2 = new ip();
        ipVar2.c(ia.HybridRegister.f503a);
        ipVar2.b(b.m579a(context).m580a());
        ipVar2.d(context.getPackageName());
        ipVar2.a(ja.a(iqVar));
        ipVar2.a(com.xiaomi.push.service.aw.a());
        ao.a(context).a(ipVar2, hq.Notification, (id) null);
    }

    public static void removeDuplicateCache(Context context, MiPushMessage miPushMessage) {
        String messageId = miPushMessage.getExtra() != null ? miPushMessage.getExtra().get("jobkey") : null;
        if (TextUtils.isEmpty(messageId)) {
            messageId = miPushMessage.getMessageId();
        }
        am.a(context, messageId);
    }

    public static void reportMessageArrived(Context context, MiPushMessage miPushMessage, boolean z) {
        if (miPushMessage == null || miPushMessage.getExtra() == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("do not ack message, message is null");
            return;
        }
        try {
            ig igVar = new ig();
            igVar.b(b.m579a(context).m580a());
            igVar.a(miPushMessage.getMessageId());
            igVar.a(Long.valueOf(miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS)).longValue());
            igVar.a(getDeviceStatus(miPushMessage, z));
            if (!TextUtils.isEmpty(miPushMessage.getTopic())) {
                igVar.c(miPushMessage.getTopic());
            }
            ao.a(context).a(igVar, hq.AckMessage, false, bk.a(PushMessageHelper.generateMessage(miPushMessage)));
            com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid ack mina message, messageId is " + miPushMessage.getMessageId());
        } catch (Throwable th) {
            try {
                com.xiaomi.channel.commonutils.logger.b.a(th);
            } finally {
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS);
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
            }
        }
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        MiPushClient.reportMessageClicked(context, miPushMessage);
    }

    public static void setCallback(MiPushCallback miPushCallback) {
        sCallback = miPushCallback;
    }

    private static boolean shouldPullNotification(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        StringBuilder sb = new StringBuilder("last_pull_notification_");
        sb.append(str);
        return Math.abs(System.currentTimeMillis() - sharedPreferences.getLong(sb.toString(), -1L)) > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public static void unregisterPush(Context context, String str) {
        sRegisterTimeMap.remove(str);
        b.a aVarA = b.m579a(context).a(str);
        if (aVarA == null) {
            return;
        }
        iw iwVar = new iw();
        iwVar.a(com.xiaomi.push.service.aw.a());
        iwVar.d(str);
        iwVar.b(aVarA.f62a);
        iwVar.c(aVarA.c);
        iwVar.e(aVarA.b);
        ip ipVar = new ip();
        ipVar.c(ia.HybridUnregister.f503a);
        ipVar.b(b.m579a(context).m580a());
        ipVar.d(context.getPackageName());
        ipVar.a(ja.a(iwVar));
        ipVar.a(com.xiaomi.push.service.aw.a());
        ao.a(context).a(ipVar, hq.Notification, (id) null);
        b.m579a(context).b(str);
    }

    public static void uploadClearMessageData(Context context, LinkedList<? extends Object> linkedList) {
        com.xiaomi.push.service.af.a(context, linkedList);
    }
}
