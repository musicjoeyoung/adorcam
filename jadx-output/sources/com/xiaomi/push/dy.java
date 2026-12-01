package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class dy {
    private static volatile dy a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f230a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f231a;

    public interface a {
        void a();
    }

    private dy(Context context) {
        this.f230a = context;
    }

    public static int a(int i) {
        return Math.max(60, i);
    }

    public static dy a(Context context) {
        if (a == null) {
            synchronized (dy.class) {
                if (a == null) {
                    a = new dy(context);
                }
            }
        }
        return a;
    }

    private void a(com.xiaomi.push.service.at atVar, am amVar, boolean z) {
        if (atVar.a(hv.UploadSwitch.a(), true)) {
            ed edVar = new ed(this.f230a);
            if (z) {
                amVar.a((am.a) edVar, a(atVar.a(hv.UploadFrequency.a(), 86400)));
            } else {
                amVar.m613a((am.a) edVar);
            }
        }
    }

    private boolean a() {
        try {
            Context applicationContext = this.f230a;
            if (!(applicationContext instanceof Application)) {
                applicationContext = applicationContext.getApplicationContext();
            }
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new ds(this.f230a, String.valueOf(System.currentTimeMillis() / 1000)));
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        a aVar;
        am amVarA = am.a(this.f230a);
        com.xiaomi.push.service.at atVarA = com.xiaomi.push.service.at.a(this.f230a);
        SharedPreferences sharedPreferences = this.f230a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("first_try_ts", jCurrentTimeMillis);
        if (j == jCurrentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", jCurrentTimeMillis).commit();
        }
        if (Math.abs(jCurrentTimeMillis - j) < 172800000) {
            return;
        }
        a(atVarA, amVarA, false);
        if (atVarA.a(hv.StorageCollectionSwitch.a(), true)) {
            int iA = a(atVarA.a(hv.StorageCollectionFrequency.a(), 86400));
            amVarA.a(new ec(this.f230a, iA), iA, 0);
        }
        boolean zA = atVarA.a(hv.AppIsInstalledCollectionSwitch.a(), false);
        String strA = atVarA.a(hv.AppIsInstalledList.a(), (String) null);
        if (zA && !TextUtils.isEmpty(strA)) {
            int iA2 = a(atVarA.a(hv.AppIsInstalledCollectionFrequency.a(), 86400));
            amVarA.a(new ea(this.f230a, iA2, strA), iA2, 0);
        }
        if (m.m1117a(this.f230a) && (aVar = this.f231a) != null) {
            aVar.a();
        }
        if (atVarA.a(hv.ActivityTSSwitch.a(), false)) {
            a();
        }
        a(atVarA, amVarA, true);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m733a() {
        am.a(this.f230a).a(new dz(this));
    }
}
