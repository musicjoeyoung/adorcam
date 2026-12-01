package com.xiaomi.push.service;

import android.content.Context;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.ia;
import com.xiaomi.push.ip;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bx implements XMPushService.n {
    private static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final boolean f950a = Log.isLoggable("UNDatas", 3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Map<Integer, Map<String, List<String>>> f949a = new HashMap();

    public bx(Context context) {
        a = context;
    }

    private static ip a(String str, String str2, String str3, String str4) {
        ip ipVar = new ip();
        if (str3 != null) {
            ipVar.c(str3);
        }
        if (str != null) {
            ipVar.b(str);
        }
        if (str2 != null) {
            ipVar.a(str2);
        }
        if (str4 != null) {
            ipVar.d(str4);
        }
        ipVar.a(false);
        return ipVar;
    }

    private static void a(Context context, ip ipVar) {
        if (f950a) {
            com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload message notification:" + ipVar);
        }
        com.xiaomi.push.am.a(context).a(new by(ipVar));
    }

    private static void b() {
        HashMap map = new HashMap();
        map.putAll(f949a);
        if (map.size() > 0) {
            for (Integer num : map.keySet()) {
                Map map2 = (Map) map.get(num);
                if (map2 != null && map2.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (String str : map2.keySet()) {
                        sb.append(str);
                        sb.append(Constants.COLON_SEPARATOR);
                        List list = (List) map2.get(str);
                        if (!com.xiaomi.push.x.a(list)) {
                            for (int i = 0; i < list.size(); i++) {
                                if (i != 0) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                sb.append((String) list.get(i));
                            }
                        }
                        sb.append(";");
                    }
                    ip ipVarA = a(null, aw.a(), ia.NotificationRemoved.f503a, null);
                    ipVarA.a("removed_reason", String.valueOf(num));
                    ipVarA.a("all_delete_msgId_appId", sb.toString());
                    com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload all removed messages reason: " + num + " allIds: " + sb.toString());
                    a(a, ipVarA);
                }
                f949a.remove(num);
            }
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.n
    /* JADX INFO: renamed from: a */
    public void mo949a() {
        Map<Integer, Map<String, List<String>>> map = f949a;
        if (map.size() > 0) {
            synchronized (map) {
                b();
            }
        }
    }
}
