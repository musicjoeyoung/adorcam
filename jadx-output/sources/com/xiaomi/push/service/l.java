package com.xiaomi.push.service;

import com.xiaomi.push.hp;
import com.xiaomi.push.hu;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class l implements hp {
    private final XMPushService a;

    public l(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    @Override // com.xiaomi.push.hp
    public void a(List<hu> list, String str, String str2) {
        this.a.a(new m(this, 4, str, list, str2));
    }
}
