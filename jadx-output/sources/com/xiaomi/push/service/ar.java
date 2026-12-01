package com.xiaomi.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import com.xiaomi.push.hv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ar {
    private static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f897a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static WeakHashMap<Integer, ar> f898a = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f899a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f900a;
    private String b;

    private ar(String str) {
        this.f900a = str;
    }

    private static int a(String str) {
        if (Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        try {
            return a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    private static NotificationManager a() {
        return (NotificationManager) a.getSystemService("notification");
    }

    public static ar a(Context context, String str) {
        a(context);
        int iHashCode = str.hashCode();
        ar arVar = f898a.get(Integer.valueOf(iHashCode));
        if (arVar != null) {
            return arVar;
        }
        ar arVar2 = new ar(str);
        f898a.put(Integer.valueOf(iHashCode), arVar2);
        return arVar2;
    }

    private static <T> T a(Object obj) {
        if (obj != null) {
            try {
                return (T) obj.getClass().getMethod("getList", null).invoke(obj, null);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static Object a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = a("mipush|%s|%s", str2, "");
        return str.startsWith(strA) ? a("mipush_%s_%s", str2, str.replace(strA, "")) : str;
    }

    private static String a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    private static void a(Context context) {
        if (a == null) {
            a = context.getApplicationContext();
            NotificationManager notificationManagerA = a();
            Boolean bool = (Boolean) com.xiaomi.push.bl.a((Object) notificationManagerA, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m1174a("fwk is support.init:" + bool);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            f899a = zBooleanValue;
            if (zBooleanValue) {
                f897a = com.xiaomi.push.bl.a((Object) notificationManagerA, "getService", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m1174a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m538a("NMHelper:" + str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m1175a() {
        if (com.xiaomi.push.m.m1116a() && at.a(a).a(hv.NotificationBelongToAppSwitch.a(), true)) {
            return f899a;
        }
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1176a(Context context) {
        a(context);
        return m1175a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private StatusBarNotification[] m1177a() {
        if (!com.xiaomi.push.m.m1117a(m1179a())) {
            return null;
        }
        try {
            Object objA = com.xiaomi.push.bl.a(f897a, "getActiveNotifications", m1179a().getPackageName());
            if (objA instanceof StatusBarNotification[]) {
                return (StatusBarNotification[]) objA;
            }
            return null;
        } catch (Throwable th) {
            m1174a("getAllNotifications error " + th);
            return null;
        }
    }

    private String b(String str) {
        return a(m1175a() ? "mipush|%s|%s" : "mipush_%s_%s", this.f900a, str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public NotificationChannel m1178a(String str) {
        NotificationChannel notificationChannel = null;
        try {
            if (m1175a()) {
                List<NotificationChannel> listM1182a = m1182a();
                if (listM1182a != null) {
                    Iterator<NotificationChannel> it = listM1182a.iterator();
                    while (it.hasNext()) {
                        NotificationChannel notificationChannelM4m = ComponentDialog$$ExternalSyntheticApiModelOutline0.m4m((Object) it.next());
                        if (str.equals(notificationChannelM4m.getId())) {
                            notificationChannel = notificationChannelM4m;
                            break;
                        }
                    }
                }
            } else {
                notificationChannel = a().getNotificationChannel(str);
            }
        } catch (Exception e) {
            m1174a("getNotificationChannel error" + e);
        }
        return notificationChannel;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Context m1179a() {
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m1180a() {
        return this.f900a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m1181a(String str) {
        if (TextUtils.isEmpty(str)) {
            return b();
        }
        return com.xiaomi.push.m.m1117a(m1179a()) ? b(str) : str;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    List<NotificationChannel> m1182a() {
        String str;
        String str2 = this.f900a;
        List<NotificationChannel> notificationChannels = null;
        try {
            if (m1175a()) {
                int iA = a(str2);
                if (iA != -1) {
                    Object obj = f897a;
                    Object[] objArr = {str2, Integer.valueOf(iA), false};
                    str = "mipush|%s|%s";
                    notificationChannels = (List) a(com.xiaomi.push.bl.a(obj, "getNotificationChannelsForPackage", objArr));
                } else {
                    str = null;
                }
            } else {
                notificationChannels = a().getNotificationChannels();
                str = "mipush_%s_%s";
            }
            if (!com.xiaomi.push.m.m1116a() || notificationChannels == null) {
                return notificationChannels;
            }
            ArrayList arrayList = new ArrayList();
            String strA = a(str, str2, "");
            Iterator<NotificationChannel> it = notificationChannels.iterator();
            while (it.hasNext()) {
                NotificationChannel notificationChannelM4m = ComponentDialog$$ExternalSyntheticApiModelOutline0.m4m((Object) it.next());
                if (notificationChannelM4m.getId().startsWith(strA)) {
                    arrayList.add(notificationChannelM4m);
                }
            }
            return arrayList;
        } catch (Exception e) {
            m1174a("getNotificationChannels error " + e);
            return notificationChannels;
        }
    }

    public void a(int i) {
        String str = this.f900a;
        try {
            if (!m1175a()) {
                a().cancel(i);
                return;
            }
            int iA = com.xiaomi.push.j.a();
            String packageName = m1179a().getPackageName();
            if (Build.VERSION.SDK_INT >= 30) {
                com.xiaomi.push.bl.b(f897a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(iA));
            } else {
                com.xiaomi.push.bl.b(f897a, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(iA));
            }
            m1174a("cancel succ:" + i);
        } catch (Exception e) {
            m1174a("cancel error" + e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e A[Catch: Exception -> 0x0021, TRY_LEAVE, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0006, B:5:0x000e, B:7:0x0019, B:8:0x001e), top: B:12:0x0006 }] */
    public void a(int i, Notification notification) {
        String str = this.f900a;
        NotificationManager notificationManagerA = a();
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (m1175a()) {
                notification.extras.putString("xmsf_target_package", str);
                if (i2 >= 29) {
                    notificationManagerA.notifyAsPackage(str, null, i, notification);
                } else {
                    notificationManagerA.notify(i, notification);
                }
            } else {
                notificationManagerA.notify(i, notification);
            }
        } catch (Exception unused) {
        }
    }

    void a(NotificationChannel notificationChannel) {
        String str = this.f900a;
        try {
            if (m1175a()) {
                int iA = a(str);
                if (iA != -1) {
                    com.xiaomi.push.bl.b(f897a, "createNotificationChannelsForPackage", str, Integer.valueOf(iA), a(Arrays.asList(notificationChannel)));
                }
            } else {
                a().createNotificationChannel(notificationChannel);
            }
        } catch (Exception e) {
            m1174a("createNotificationChannel error" + e);
        }
    }

    void a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f900a;
        try {
            if (z) {
                int iA = a(str);
                if (iA != -1) {
                    com.xiaomi.push.bl.b(f897a, "updateNotificationChannelForPackage", str, Integer.valueOf(iA), notificationChannel);
                }
            } else {
                a(notificationChannel);
            }
        } catch (Exception e) {
            m1174a("updateNotificationChannel error " + e);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1183a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(b(""));
    }

    String b() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = b("default");
        }
        return this.b;
    }

    String b(String str, String str2) {
        return m1175a() ? str : str2;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public List<StatusBarNotification> m1184b() {
        String str = this.f900a;
        NotificationManager notificationManagerA = a();
        ArrayList arrayList = null;
        try {
            if (m1175a()) {
                int iA = com.xiaomi.push.j.a();
                if (iA != -1) {
                    return (List) a(com.xiaomi.push.bl.a(f897a, "getAppActiveNotifications", str, Integer.valueOf(iA)));
                }
                return null;
            }
            StatusBarNotification[] activeNotifications = Build.VERSION.SDK_INT >= 23 ? notificationManagerA.getActiveNotifications() : m1177a();
            boolean zM1116a = com.xiaomi.push.m.m1116a();
            if (activeNotifications == null || activeNotifications.length <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (!zM1116a || str.equals(as.c(statusBarNotification.getNotification()))) {
                        arrayList2.add(statusBarNotification);
                    }
                }
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                m1174a("getActiveNotifications error " + th);
                return arrayList;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f900a + "}";
    }
}
