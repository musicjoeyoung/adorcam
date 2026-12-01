package com.xiaomi.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.blankj.utilcode.util.AppUtils$$ExternalSyntheticApiModelOutline0;
import com.xiaomi.push.g$$ExternalSyntheticApiModelOutline0;
import com.xiaomi.push.hv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class ao {
    private static ao a = new ao();

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        List<b> f892a;
        List<b> b;

        private a() {
            this.f892a = new ArrayList();
            this.b = new ArrayList();
        }
    }

    private class b {
        int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Notification f893a;

        public b(int i, Notification notification) {
            this.a = i;
            this.f893a = notification;
        }

        public String toString() {
            return "id:" + this.a;
        }
    }

    private ao() {
    }

    private int a(String str, String str2) {
        return ("GroupSummary" + str + str2).hashCode();
    }

    public static ao a() {
        return a;
    }

    private String a(Notification notification) {
        if (notification == null || notification.extras == null) {
            return null;
        }
        return notification.extras.getString("push_src_group_name");
    }

    private List<StatusBarNotification> a(ar arVar) {
        List<StatusBarNotification> listM1184b = arVar != null ? arVar.m1184b() : null;
        if (listM1184b == null || listM1184b.size() == 0) {
            return null;
        }
        return listM1184b;
    }

    private void a(Context context, int i, Notification notification, boolean z) {
        String str;
        String strC = as.c(notification);
        if (TextUtils.isEmpty(strC)) {
            str = "group auto not extract pkg from notification:" + i;
        } else {
            List<StatusBarNotification> listA = a(ar.a(context, strC));
            if (listA != null) {
                String strB = b(notification);
                HashMap map = new HashMap();
                for (StatusBarNotification statusBarNotification : listA) {
                    if (statusBarNotification.getNotification() != null && statusBarNotification.getId() != i) {
                        a(map, statusBarNotification);
                    }
                }
                for (Map.Entry<String, a> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        a value = entry.getValue();
                        if (z && key.equals(strB) && !m1173b(notification)) {
                            (m1172a(notification) ? value.b : value.f892a).add(new b(i, notification));
                        }
                        int size = value.f892a.size();
                        if (value.b.size() <= 0) {
                            if (z && size >= 2) {
                                a(context, strC, key, value.f892a.get(0).f893a);
                            }
                        } else if (size <= 0) {
                            a(context, strC, key);
                        }
                    }
                }
                return;
            }
            str = "group auto not get notifications";
        }
        com.xiaomi.channel.commonutils.logger.b.m538a(str);
    }

    private void a(Context context, String str, String str2) {
        com.xiaomi.channel.commonutils.logger.b.b("group cancel summary:" + str2);
        ar.a(context, str).a(a(str, str2));
    }

    private void a(Context context, String str, String str2, Notification notification) {
        Notification.Builder defaults;
        try {
            if (TextUtils.isEmpty(str2)) {
                com.xiaomi.channel.commonutils.logger.b.m538a("group show summary group is null");
                return;
            }
            int iA = as.a(context, str);
            if (iA == 0) {
                com.xiaomi.channel.commonutils.logger.b.m538a("group show summary not get icon from " + str);
                return;
            }
            ar arVarA = ar.a(context, str);
            if (Build.VERSION.SDK_INT >= 26) {
                String strB = arVarA.b(notification.getChannelId(), "groupSummary");
                NotificationChannel notificationChannelM1178a = arVarA.m1178a(strB);
                if ("groupSummary".equals(strB) && notificationChannelM1178a == null) {
                    g$$ExternalSyntheticApiModelOutline0.m903m();
                    arVarA.a(AppUtils$$ExternalSyntheticApiModelOutline0.m(strB, "group_summary", 3));
                }
                g$$ExternalSyntheticApiModelOutline0.m$1();
                defaults = g$$ExternalSyntheticApiModelOutline0.m(context, strB);
            } else {
                defaults = new Notification.Builder(context).setPriority(0).setDefaults(-1);
            }
            as.a(defaults, true);
            Notification notificationBuild = defaults.setContentTitle("GroupSummary").setContentText("GroupSummary").setSmallIcon(Icon.createWithResource(str, iA)).setAutoCancel(true).setGroup(str2).setGroupSummary(true).build();
            if (!com.xiaomi.push.m.m1121c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                as.m1185a(notificationBuild, str);
            }
            int iA2 = a(str, str2);
            arVarA.a(iA2, notificationBuild);
            com.xiaomi.channel.commonutils.logger.b.b("group show summary notify:" + iA2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("group show summary error " + e);
        }
    }

    private void a(Map<String, a> map, StatusBarNotification statusBarNotification) {
        String strB = b(statusBarNotification.getNotification());
        a aVar = map.get(strB);
        if (aVar == null) {
            aVar = new a();
            map.put(strB, aVar);
        }
        (m1172a(statusBarNotification.getNotification()) ? aVar.b : aVar.f892a).add(new b(statusBarNotification.getId(), statusBarNotification.getNotification()));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m1171a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m1172a(Notification notification) {
        if (notification == null) {
            return false;
        }
        Object objA = com.xiaomi.push.bl.a((Object) notification, "isGroupSummary", (Object[]) null);
        if (objA instanceof Boolean) {
            return ((Boolean) objA).booleanValue();
        }
        return false;
    }

    private boolean a(Context context) {
        if (b(context) && ar.m1176a(context)) {
            return at.a(context).a(hv.LatestNotificationNotIntoGroupSwitch.a(), false);
        }
        return false;
    }

    private String b(Notification notification) {
        if (notification == null) {
            return null;
        }
        return m1173b(notification) ? a(notification) : notification.getGroup();
    }

    private void b(Context context, int i, Notification notification) {
        String str;
        String strC = as.c(notification);
        if (TextUtils.isEmpty(strC)) {
            str = "group restore not extract pkg from notification:" + i;
        } else {
            ar arVarA = ar.a(context, strC);
            List<StatusBarNotification> listA = a(arVarA);
            if (listA != null) {
                for (StatusBarNotification statusBarNotification : listA) {
                    Notification notification2 = statusBarNotification.getNotification();
                    if (notification2 != null && m1173b(notification2) && statusBarNotification.getId() != i) {
                        Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
                        builderRecoverBuilder.setGroup(a(notification2));
                        as.a(builderRecoverBuilder, m1172a(notification2));
                        arVarA.a(statusBarNotification.getId(), builderRecoverBuilder.build());
                        com.xiaomi.channel.commonutils.logger.b.b("group restore notification:" + statusBarNotification.getId());
                    }
                }
                return;
            }
            str = "group restore not get notifications";
        }
        com.xiaomi.channel.commonutils.logger.b.m538a(str);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private boolean m1173b(Notification notification) {
        if (notification == null || notification.getGroup() == null || notification.extras == null) {
            return false;
        }
        long j = notification.extras.getLong("push_src_group_time");
        return notification.getGroup().equals(String.format("pushmask_%s_%s", Long.valueOf(j), a(notification)));
    }

    private boolean b(Context context) {
        return at.a(context).a(hv.NotificationAutoGroupSwitch.a(), true);
    }

    public String a(Context context, Notification.Builder builder, String str) {
        if (!m1171a() || !a(context)) {
            return str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle extras = builder.getExtras();
        extras.putString("push_src_group_name", str);
        extras.putLong("push_src_group_time", jCurrentTimeMillis);
        return String.format("pushmask_%s_%s", Long.valueOf(jCurrentTimeMillis), str);
    }

    public void a(Context context, int i, Notification notification) {
        if (m1171a()) {
            if (a(context)) {
                try {
                    b(context, i, notification);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("group notify handle restore error " + e);
                }
            }
            if (b(context)) {
                try {
                    a(context, i, notification, true);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("group notify handle auto error " + e2);
                }
            }
        }
    }
}
