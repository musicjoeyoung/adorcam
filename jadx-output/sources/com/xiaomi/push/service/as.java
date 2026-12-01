package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class as {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f902a = {"com.mi.globalbrowser", "com.android.browser"};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f901a = null;
    public static final Pair<String, String> a = new Pair<>("canShowBadge", "canShowBadge");
    public static final Pair<String, String> b = new Pair<>("canFloat", "canShowFloat");
    public static final Pair<String, String> c = new Pair<>("canShowOnKeyguard", "canShowOnKeyguard");
    public static final Pair<String, String> d = new Pair<>("canSound", "canSound");
    public static final Pair<String, String> e = new Pair<>("canVibrate", "canVibrate");
    public static final Pair<String, String> f = new Pair<>("canLights", "canLights");

    public static int a(ContentResolver contentResolver) {
        try {
            return Settings.Global.getInt(contentResolver, "user_aggregate", 0);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m538a("get user aggregate failed, " + e2);
            return 0;
        }
    }

    static int a(Context context, String str) {
        return com.xiaomi.push.g.b(context, str);
    }

    public static <T> T a(Notification notification, String str) {
        if (notification.extras == null) {
            return null;
        }
        try {
            return (T) notification.extras.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    public static <T> T a(Object obj, String str, T t) {
        Object objA;
        Object obj2 = null;
        try {
            if (obj instanceof Notification) {
                objA = a((Notification) obj, str);
            } else {
                if (!(obj instanceof Map)) {
                    if (obj instanceof Bundle) {
                        objA = ((Bundle) obj).get(str);
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m538a("not support get value from classType:" + obj);
                    }
                    if (obj2 == null) {
                        return t;
                    }
                    return (T) obj2;
                }
                objA = ((Map) obj).get(str);
            }
            obj2 = objA;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m538a("get value error " + e2);
        }
        if (obj2 == null) {
            return t;
        }
        return (T) obj2;
    }

    public static String a(Notification notification) {
        CharSequence charSequence;
        if (notification.extras != null) {
            charSequence = notification.extras.getCharSequence(NotificationCompat.EXTRA_TITLE);
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence(NotificationCompat.EXTRA_TITLE_BIG);
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customTitle");
            }
        } else {
            charSequence = null;
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    public static String a(Object obj) {
        return (String) a(obj, "msg_busi_type", "");
    }

    static void a(Notification notification, int i) {
        try {
            if (notification.extras != null) {
                notification.extras.putInt("miui.messageCount", i);
            }
            Object objA = com.xiaomi.push.bl.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.bl.a(objA, "setMessageCount", Integer.valueOf(i));
            }
        } catch (Exception unused) {
        }
    }

    static void a(Notification notification, int i, int i2) {
        if (notification != null) {
            if (notification.extras == null) {
                notification.extras = new Bundle();
            }
            notification.extras.putInt("is_priority", i);
            notification.extras.putInt("mipush_class", i2);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m1185a(Notification notification, String str) {
        try {
            if (notification.extras != null) {
                notification.extras.putString("target_package", str);
            }
            Object objA = com.xiaomi.push.bl.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.bl.a(objA, "setTargetPkg", str);
            }
        } catch (Exception unused) {
        }
    }

    static void a(Notification notification, boolean z) {
        try {
            if (notification.extras != null) {
                notification.extras.putBoolean("miui.enableFloat", z);
            }
            Object objA = com.xiaomi.push.bl.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.bl.a(objA, "setEnableFloat", Boolean.valueOf(z));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    static void a(Context context, Intent intent) {
        String str;
        int i = -1;
        do {
            str = i < 0 ? f901a : f902a[i];
            if (TextUtils.isEmpty(str)) {
                i++;
            } else {
                intent.setPackage(str);
                try {
                    if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                        i++;
                    }
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("not found xm browser:" + e2);
                }
            }
            intent.setPackage(str);
            f901a = str;
        } while (i < f902a.length);
        str = null;
        intent.setPackage(str);
        f901a = str;
    }

    public static void a(Map<String, String> map, Bundle bundle, String str) {
        if (map == null || bundle == null || TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("cp map to b fail:" + str);
        } else if (TextUtils.isEmpty(map.get(str))) {
            bundle.remove(str);
        } else {
            bundle.putString(str, map.get(str));
        }
    }

    public static boolean a(Notification.Builder builder, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setGroupAlertBehavior(z ? 2 : 1);
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.b("not support setGroupAlertBehavior");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1186a(ContentResolver contentResolver) {
        int iA = a(contentResolver);
        return iA == 1 || iA == 2;
    }

    public static boolean a(Map<String, String> map) {
        return Boolean.parseBoolean((String) a(map, "not_suppress", "true"));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Notification.Action[] m1187a(Notification notification) {
        Parcelable[] parcelableArray;
        if (notification.actions != null) {
            return notification.actions;
        }
        if (notification.extras == null || (parcelableArray = notification.extras.getParcelableArray("mipush.customActions")) == null) {
            return null;
        }
        return (Notification.Action[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Notification.Action[].class);
    }

    public static String b(Notification notification) {
        CharSequence charSequence;
        if (notification.extras != null) {
            charSequence = notification.extras.getCharSequence(NotificationCompat.EXTRA_TEXT);
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customContent");
            }
        } else {
            charSequence = null;
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    public static void b(Notification notification, boolean z) {
        try {
            if (notification.extras != null) {
                notification.extras.putBoolean("miui.enableKeyguard", z);
            }
            Object objA = com.xiaomi.push.bl.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.bl.a(objA, "setEnableKeyguard", Boolean.valueOf(z));
            }
        } catch (Exception unused) {
        }
    }

    public static String c(Notification notification) {
        Object objA;
        String string = null;
        try {
            string = notification.extras != null ? notification.extras.getString("target_package") : null;
            return (!TextUtils.isEmpty(string) || (objA = com.xiaomi.push.bl.a(notification, "extraNotification")) == null) ? string : (String) com.xiaomi.push.bl.a(objA, "getTargetPkg", new Object[0]);
        } catch (Exception unused) {
            return string;
        }
    }
}
