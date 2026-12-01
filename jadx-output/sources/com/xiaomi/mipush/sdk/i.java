package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.xiaomi.push.bk;
import com.xiaomi.push.bp;
import com.xiaomi.push.im;
import com.xm.adorcam.views.AlertView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    private static HashMap<String, String> a = new HashMap<>();

    public static MiPushMessage a(String str) {
        MiPushMessage miPushMessage = new MiPushMessage();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("messageId")) {
                    miPushMessage.setMessageId(jSONObject.getString("messageId"));
                }
                if (jSONObject.has("description")) {
                    miPushMessage.setDescription(jSONObject.getString("description"));
                }
                if (jSONObject.has(AlertView.TITLE)) {
                    miPushMessage.setTitle(jSONObject.getString(AlertView.TITLE));
                }
                if (jSONObject.has(FirebaseAnalytics.Param.CONTENT)) {
                    miPushMessage.setContent(jSONObject.getString(FirebaseAnalytics.Param.CONTENT));
                }
                if (jSONObject.has("passThrough")) {
                    miPushMessage.setPassThrough(jSONObject.getInt("passThrough"));
                }
                if (jSONObject.has("notifyType")) {
                    miPushMessage.setNotifyType(jSONObject.getInt("notifyType"));
                }
                if (jSONObject.has("messageType")) {
                    miPushMessage.setMessageType(jSONObject.getInt("messageType"));
                }
                if (jSONObject.has("alias")) {
                    miPushMessage.setAlias(jSONObject.getString("alias"));
                }
                if (jSONObject.has("topic")) {
                    miPushMessage.setTopic(jSONObject.getString("topic"));
                }
                if (jSONObject.has("user_account")) {
                    miPushMessage.setUserAccount(jSONObject.getString("user_account"));
                }
                if (jSONObject.has("notifyId")) {
                    miPushMessage.setNotifyId(jSONObject.getInt("notifyId"));
                }
                if (jSONObject.has("category")) {
                    miPushMessage.setCategory(jSONObject.getString("category"));
                }
                if (jSONObject.has("isNotified")) {
                    miPushMessage.setNotified(jSONObject.getBoolean("isNotified"));
                }
                if (jSONObject.has("extra")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("extra");
                    Iterator<String> itKeys = jSONObject2.keys();
                    HashMap map = new HashMap();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject2.getString(next));
                    }
                    if (map.size() > 0) {
                        miPushMessage.setExtra(map);
                    }
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            }
        }
        return miPushMessage;
    }

    protected static PushMessageReceiver a(Context context) {
        ResolveInfo next;
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.activityInfo == null || !next.activityInfo.packageName.equals(context.getPackageName())) {
                    }
                }
                next = null;
            } else {
                next = null;
            }
            if (next != null) {
                return (PushMessageReceiver) com.xiaomi.push.w.a(context, next.activityInfo.name).newInstance();
            }
            return null;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            return null;
        }
    }

    static String a(Context context, e eVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strA = a(eVar);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return sharedPreferences.getString(strA, "");
    }

    protected static synchronized String a(Context context, String str) {
        String str2;
        str2 = a.get(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    public static String a(e eVar) {
        int i = k.a[eVar.ordinal()];
        if (i == 1) {
            return "hms_push_token";
        }
        if (i == 2) {
            return "fcm_push_token_v2";
        }
        if (i == 3) {
            return "cos_push_token";
        }
        if (i != 4) {
            return null;
        }
        return "ftos_push_token";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static HashMap<String, String> m598a(Context context, e eVar) {
        StringBuilder sb;
        ag agVar;
        HashMap<String, String> map = new HashMap<>();
        String strA = a(eVar);
        if (TextUtils.isEmpty(strA)) {
            return map;
        }
        int i = k.a[eVar.ordinal()];
        String string = null;
        ApplicationInfo applicationInfo = null;
        if (i == 1) {
            try {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            }
            string = "brand:" + n.a(context).name() + "~token:" + a(context, strA) + "~package_name:" + context.getPackageName() + "~app_id:" + (applicationInfo != null ? applicationInfo.metaData.getInt(Constants.HUAWEI_HMS_CLIENT_APPID) : -1);
        } else if (i != 2) {
            if (i == 3) {
                sb = new StringBuilder("brand:");
                agVar = ag.OPPO;
            } else if (i == 4) {
                sb = new StringBuilder("brand:");
                agVar = ag.VIVO;
            }
            sb.append(agVar.name());
            sb.append("~token:");
            sb.append(a(context, strA));
            sb.append("~package_name:");
            sb.append(context.getPackageName());
            string = sb.toString();
        } else {
            string = new com.xiaomi.push.x.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR).a(Constants.PHONE_BRAND, ag.FCM.name()).a("token", a(context, strA)).a(Constants.PACKAGE_NAME, context.getPackageName()).a(Constants.VERSION, 40002).toString();
        }
        map.put(Constants.ASSEMBLE_PUSH_REG_INFO, string);
        return map;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m599a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strA = a(e.ASSEMBLE_PUSH_HUAWEI);
        String strA2 = a(e.ASSEMBLE_PUSH_FCM);
        if (TextUtils.isEmpty(sharedPreferences.getString(strA, "")) || !TextUtils.isEmpty(sharedPreferences.getString(strA2, ""))) {
            return;
        }
        ao.a(context).a(2, strA);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m600a(Context context, e eVar) {
        String strA = a(eVar);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        com.xiaomi.push.u.a(context.getSharedPreferences("mipush_extra", 0).edit().putString(strA, ""));
    }

    public static void a(Context context, e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strA = a(eVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return;
        }
        boolean z = !TextUtils.equals(b.m579a(context).m587c(), sharedPreferences.getString("last_check_token", ""));
        String string = sharedPreferences.getString(strA, "");
        if (!TextUtils.isEmpty(string) && str.equals(string) && !z) {
            com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : do not need to send token");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : send token upload, check:" + z);
        a(eVar, str);
        au auVarA = l.a(eVar);
        if (auVarA == null) {
            return;
        }
        ao.a(context).a((String) null, auVarA, eVar);
    }

    public static void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey("pushMsg")) {
            return;
        }
        intent.putExtra(PushMessageHelper.KEY_MESSAGE, a(extras.getString("pushMsg")));
    }

    private static synchronized void a(e eVar, String str) {
        String strA = a(eVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
        } else if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : token is null");
        } else {
            a.put(strA, str);
        }
    }

    public static void a(String str, int i) {
        MiTinyDataClient.upload("hms_push_error", str, 1L, "error code = " + i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m601a(Context context) {
        if (context == null) {
            return false;
        }
        return bk.b(context);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m602a(Context context, e eVar) {
        if (l.m604a(eVar) != null) {
            return com.xiaomi.push.service.at.a(context).a(l.m604a(eVar).a(), true);
        }
        return false;
    }

    public static boolean a(im imVar, e eVar) {
        if (imVar == null || imVar.m1020a() == null || imVar.m1020a().m987a() == null) {
            return false;
        }
        return (eVar == e.ASSEMBLE_PUSH_FCM ? FirebaseMessaging.INSTANCE_ID_SCOPE : "").equalsIgnoreCase(imVar.m1020a().m987a().get("assemble_push_type"));
    }

    public static byte[] a(Context context, im imVar, e eVar) {
        if (a(imVar, eVar)) {
            return bp.m653a(a(context, eVar));
        }
        return null;
    }

    public static String b(e eVar) {
        int i = k.a[eVar.ordinal()];
        if (i == 1) {
            return "hms_push_error";
        }
        if (i == 2) {
            return "fcm_push_error";
        }
        if (i == 3) {
            return "cos_push_error";
        }
        if (i != 4) {
            return null;
        }
        return "ftos_push_error";
    }

    public static void b(Context context) {
        f.a(context).register();
    }

    public static void b(Context context, e eVar, String str) {
        com.xiaomi.push.am.a(context).a(new j(str, context, eVar));
    }

    public static void c(Context context) {
        f.a(context).unregister();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void d(Context context, e eVar, String str) {
        String strA = a(eVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return;
        }
        com.xiaomi.push.u.a(context.getSharedPreferences("mipush_extra", 0).edit().putString(strA, str).putString("last_check_token", b.m579a(context).m587c()));
        com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : update sp file success!  " + str);
    }
}
