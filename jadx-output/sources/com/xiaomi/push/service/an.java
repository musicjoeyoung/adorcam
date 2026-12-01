package com.xiaomi.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.blankj.utilcode.util.AppUtils$$ExternalSyntheticApiModelOutline0;
import com.xiaomi.push.g$$ExternalSyntheticApiModelOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class an {
    private static boolean a = Log.isLoggable("NCHelper", 3);

    private static NotificationChannel a(String str, NotificationChannel notificationChannel) {
        g$$ExternalSyntheticApiModelOutline0.m903m();
        NotificationChannel notificationChannelM = AppUtils$$ExternalSyntheticApiModelOutline0.m(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannelM.setDescription(notificationChannel.getDescription());
        notificationChannelM.enableVibration(notificationChannel.shouldVibrate());
        notificationChannelM.enableLights(notificationChannel.shouldShowLights());
        notificationChannelM.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannelM.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannelM;
    }

    private static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    public static String a(ar arVar) {
        String strB = arVar.b();
        try {
            String strM877b = com.xiaomi.push.g.m877b(arVar.m1179a(), arVar.m1180a());
            g$$ExternalSyntheticApiModelOutline0.m903m();
            NotificationChannel notificationChannelM = AppUtils$$ExternalSyntheticApiModelOutline0.m(strB, strM877b, 3);
            if (a) {
                a("create default channel:" + notificationChannelM);
            }
            a(arVar, notificationChannelM);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m539a("NCHelper", "create default channel error " + e);
        }
        return strB;
    }

    public static String a(ar arVar, String str, CharSequence charSequence, String str2, int i, int i2, String str3) {
        String strM1181a = arVar.m1181a(str);
        try {
            if (a) {
                a("createChannel: appChannelId:" + strM1181a + " serverChannelId:" + str + " serverChannelName:" + ((Object) charSequence) + " serverChannelDesc:" + str2 + " serverChannelNotifyType:" + i + " serverChannelName:" + ((Object) charSequence) + " serverChannelImportance:" + i2 + " channelSoundStr:" + str3);
            }
            g$$ExternalSyntheticApiModelOutline0.m903m();
            NotificationChannel notificationChannelM = AppUtils$$ExternalSyntheticApiModelOutline0.m(strM1181a, charSequence, i2);
            notificationChannelM.setDescription(str2);
            notificationChannelM.enableVibration((i & 2) != 0);
            notificationChannelM.enableLights((i & 4) != 0);
            if ((i & 1) == 0) {
                notificationChannelM.setSound(null, null);
            } else if (!TextUtils.isEmpty(str3)) {
                if (str3.startsWith("android.resource://" + arVar.m1180a())) {
                    notificationChannelM.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
            if (a) {
                a("create channel:" + notificationChannelM);
            }
            a(arVar, notificationChannelM);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m539a("NCHelper", "create channel error " + e);
        }
        return strM1181a;
    }

    public static void a(Context context, String str) {
        if (!com.xiaomi.push.m.m1117a(context) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ar arVarA = ar.a(context, str);
            Set<String> setKeySet = a(context).getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (String str2 : setKeySet) {
                if (arVarA.m1183a(str2)) {
                    arrayList.add(str2);
                    if (a) {
                        a("delete channel copy record:" + str2);
                    }
                }
            }
            a(context, arrayList);
        } catch (Exception unused) {
        }
    }

    private static void a(Context context, List<String> list) {
        if (a) {
            a("deleteCopiedChannelRecord:" + list);
        }
        if (list.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = a(context).edit();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.apply();
    }

    private static void a(ar arVar, NotificationChannel notificationChannel) throws Exception {
        if (arVar == null || notificationChannel == null) {
            throw new Exception("params cannot be null");
        }
        if (TextUtils.isEmpty(notificationChannel.getId())) {
            throw new Exception("serverChannel id cannot be empty");
        }
        Context contextM1179a = arVar.m1179a();
        String id = notificationChannel.getId();
        String strA = ar.a(id, arVar.m1180a());
        if (a) {
            a("appChannelId:" + id + " oldChannelId:" + strA);
        }
        if (!com.xiaomi.push.m.m1117a(contextM1179a) || TextUtils.equals(id, strA)) {
            NotificationChannel notificationChannelM1178a = arVar.m1178a(id);
            if (a) {
                a("elseLogic getNotificationChannel:" + notificationChannelM1178a);
            }
            if (notificationChannelM1178a != null) {
                return;
            }
        } else {
            NotificationManager notificationManager = (NotificationManager) contextM1179a.getSystemService("notification");
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(strA);
            NotificationChannel notificationChannelM1178a2 = arVar.m1178a(id);
            if (a) {
                a("xmsfChannel:" + notificationChannel2);
                a("appChannel:" + notificationChannelM1178a2);
            }
            if (notificationChannel2 != null) {
                NotificationChannel notificationChannelA = a(id, notificationChannel2);
                if (a) {
                    a("copyXmsf copyXmsfChannel:" + notificationChannelA);
                }
                if (notificationChannelM1178a2 != null) {
                    arVar.a(notificationChannelA, !a(notificationChannelM1178a2));
                } else {
                    arVar.a(notificationChannelA);
                }
                b(contextM1179a, id);
                notificationManager.deleteNotificationChannel(strA);
                return;
            }
            if (notificationChannelM1178a2 != null) {
                if (m1170a(contextM1179a, id) || !a(notificationChannel, notificationChannelM1178a2)) {
                    return;
                }
                if (a) {
                    a("appHack updateNotificationChannel:" + notificationChannel);
                }
                arVar.a(notificationChannel, !a(notificationChannelM1178a2));
                return;
            }
            if (a) {
                a("appHack createNotificationChannel:" + notificationChannel);
            }
        }
        arVar.a(notificationChannel);
    }

    private static void a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m539a("NCHelper", str);
    }

    private static boolean a(NotificationChannel notificationChannel) {
        int iIntValue;
        try {
            iIntValue = ((Integer) com.xiaomi.push.bl.b((Object) notificationChannel, "getUserLockedFields", new Object[0])).intValue();
            try {
                if (a) {
                    a("isUserLockedChannel:" + iIntValue + " " + notificationChannel);
                }
            } catch (Exception e) {
                e = e;
                com.xiaomi.channel.commonutils.logger.b.m539a("NCHelper", "is user locked error" + e);
            }
        } catch (Exception e2) {
            e = e2;
            iIntValue = 0;
        }
        return iIntValue > 0;
    }

    private static boolean a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        boolean z2 = true;
        if (TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            z = false;
        } else {
            if (a) {
                a("appHack channelConfigLowerCompare:getName");
            }
            z = true;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (a) {
                a("appHack channelConfigLowerCompare:getDescription");
            }
            z = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (a) {
                a("appHack channelConfigLowerCompare:getImportance  " + notificationChannel.getImportance() + " " + notificationChannel2.getImportance());
            }
            z = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (a) {
                a("appHack channelConfigLowerCompare:enableVibration");
            }
            z = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (a) {
                a("appHack channelConfigLowerCompare:enableLights");
            }
            z = true;
        }
        if ((notificationChannel.getSound() != null) != (notificationChannel2.getSound() != null)) {
            notificationChannel.setSound(null, null);
            if (a) {
                a("appHack channelConfigLowerCompare:setSound");
            }
        } else {
            z2 = z;
        }
        if (a) {
            a("appHack channelConfigLowerCompare:isDifferent:" + z2);
        }
        return z2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m1170a(Context context, String str) {
        if (a) {
            a("checkCopeidChannel:newFullChannelId:" + str + "  " + a(context).getBoolean(str, false));
        }
        return a(context).getBoolean(str, false);
    }

    private static void b(Context context, String str) {
        if (a) {
            a("recordCopiedChannel:" + str);
        }
        a(context).edit().putBoolean(str, true).apply();
    }
}
