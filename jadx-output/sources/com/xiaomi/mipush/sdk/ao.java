package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.bk;
import com.xiaomi.push.bp;
import com.xiaomi.push.dc;
import com.xiaomi.push.ew;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.hu;
import com.xiaomi.push.hv;
import com.xiaomi.push.ia;
import com.xiaomi.push.id;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.iw;
import com.xiaomi.push.ja;
import com.xiaomi.push.jb;
import com.xiaomi.push.service.bd;
import com.xiaomi.push.service.bg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ao {
    private static ao a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ArrayList<a> f44a = new ArrayList<>();
    private static boolean b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f45a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f47a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f48a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f52a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f51a = new ArrayList();
    private boolean c = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Intent f46a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Integer f49a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f50a = null;

    static class a<T extends jb<T, ?>> {
        hq a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        T f53a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f54a;

        a() {
        }
    }

    private ao(Context context) {
        this.f52a = false;
        this.f47a = null;
        this.f45a = context.getApplicationContext();
        this.f52a = m567c();
        b = m568d();
        this.f47a = new ap(this, Looper.getMainLooper());
        if (com.xiaomi.push.m.m1117a(context)) {
            com.xiaomi.push.service.e.a(new aq(this));
        }
        Intent intentB = b();
        if (intentB != null) {
            b(intentB);
        }
    }

    private synchronized int a() {
        return this.f45a.getSharedPreferences("mipush_extra", 0).getInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, -1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private Intent m562a() {
        return (!m572a() || "com.xiaomi.xmsf".equals(this.f45a.getPackageName())) ? e() : d();
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    public static synchronized ao a(Context context) {
        if (a == null) {
            a = new ao(context);
        }
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m565a() {
        try {
            return this.f45a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, au auVar, boolean z, HashMap<String, String> map) {
        ip ipVar;
        String str2;
        if (b.m579a(this.f45a).m586b() && bk.b(this.f45a)) {
            ip ipVar2 = new ip();
            ipVar2.a(true);
            Intent intentM562a = m562a();
            if (TextUtils.isEmpty(str)) {
                str = com.xiaomi.push.service.aw.a();
                ipVar2.a(str);
                ipVar = z ? new ip(str, true) : null;
                synchronized (af.class) {
                    af.a(this.f45a).m558a(str);
                }
            } else {
                ipVar2.a(str);
                ipVar = z ? new ip(str, true) : null;
            }
            switch (at.a[auVar.ordinal()]) {
                case 1:
                    ipVar2.c(ia.DisablePushMessage.f503a);
                    ipVar.c(ia.DisablePushMessage.f503a);
                    if (map != null) {
                        ipVar2.a(map);
                        ipVar.a(map);
                    }
                    str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                    intentM562a.setAction(str2);
                    break;
                case 2:
                    ipVar2.c(ia.EnablePushMessage.f503a);
                    ipVar.c(ia.EnablePushMessage.f503a);
                    if (map != null) {
                        ipVar2.a(map);
                        ipVar.a(map);
                    }
                    str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                    intentM562a.setAction(str2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    ipVar2.c(ia.ThirdPartyRegUpdate.f503a);
                    if (map != null) {
                        ipVar2.a(map);
                    }
                    break;
            }
            com.xiaomi.channel.commonutils.logger.b.e("type:" + auVar + ", " + str);
            ipVar2.b(b.m579a(this.f45a).m580a());
            ipVar2.d(this.f45a.getPackageName());
            a(ipVar2, hq.Notification, false, (id) null);
            if (z) {
                ipVar.b(b.m579a(this.f45a).m580a());
                ipVar.d(this.f45a.getPackageName());
                byte[] bArrA = ja.a(ai.a(this.f45a, ipVar, hq.Notification, false, this.f45a.getPackageName(), b.m579a(this.f45a).m580a()));
                if (bArrA != null) {
                    dc.a(this.f45a.getPackageName(), this.f45a, ipVar, hq.Notification, bArrA.length);
                    intentM562a.putExtra("mipush_payload", bArrA);
                    intentM562a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    intentM562a.putExtra("mipush_app_id", b.m579a(this.f45a).m580a());
                    intentM562a.putExtra("mipush_app_token", b.m579a(this.f45a).b());
                    c(intentM562a);
                }
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 19;
            int iOrdinal = auVar.ordinal();
            messageObtain.obj = str;
            messageObtain.arg1 = iOrdinal;
            this.f47a.sendMessageDelayed(messageObtain, 5000L);
        }
    }

    private Intent b() {
        if (!"com.xiaomi.xmsf".equals(this.f45a.getPackageName())) {
            return c();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel xmsf create own channel");
        return e();
    }

    private void b(Intent intent) {
        try {
            if (com.xiaomi.push.m.m1116a() || Build.VERSION.SDK_INT < 26) {
                this.f45a.startService(intent);
            } else {
                d(intent);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private Intent c() {
        if (m572a()) {
            com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start miui china channel");
            return d();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start  own channel");
        return e();
    }

    private synchronized void c(int i) {
        this.f45a.getSharedPreferences("mipush_extra", 0).edit().putInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, i).commit();
    }

    private void c(Intent intent) {
        int iA = com.xiaomi.push.service.at.a(this.f45a).a(hv.ServiceBootMode.a(), hr.START.a());
        int iA2 = a();
        boolean z = iA == hr.BIND.a() && b;
        int iA3 = (z ? hr.BIND : hr.START).a();
        if (iA3 != iA2) {
            m573a(iA3);
        }
        if (z) {
            d(intent);
        } else {
            b(intent);
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m567c() {
        try {
            PackageInfo packageInfo = this.f45a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            return packageInfo != null && packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    private Intent d() {
        Intent intent = new Intent();
        String packageName = this.f45a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m565a());
        intent.putExtra("mipush_app_package", packageName);
        f();
        return intent;
    }

    private synchronized void d(Intent intent) {
        try {
            if (this.c) {
                Message messageA = a(intent);
                if (this.f51a.size() >= 50) {
                    this.f51a.remove(0);
                }
                this.f51a.add(messageA);
                return;
            }
            if (this.f48a == null) {
                this.f45a.bindService(intent, new as(this), 1);
                this.c = true;
                this.f51a.clear();
                this.f51a.add(a(intent));
            } else {
                try {
                    this.f48a.send(a(intent));
                } catch (RemoteException unused) {
                    this.f48a = null;
                    this.c = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m568d() {
        if (m572a()) {
            try {
                return this.f45a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private Intent e() {
        Intent intent = new Intent();
        String packageName = this.f45a.getPackageName();
        g();
        intent.setComponent(new ComponentName(this.f45a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m569e() {
        String packageName = this.f45a.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f45a.getApplicationInfo().flags & 1) != 0;
    }

    private void f() {
        try {
            PackageManager packageManager = this.f45a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f45a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    private void g() {
        try {
            PackageManager packageManager = this.f45a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f45a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m570a() {
        b(m562a());
    }

    public void a(int i) {
        a(i, 0);
    }

    void a(int i, int i2) {
        Intent intentM562a = m562a();
        intentM562a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM562a.putExtra(bd.A, this.f45a.getPackageName());
        intentM562a.putExtra(bd.B, i);
        intentM562a.putExtra(bd.C, i2);
        c(intentM562a);
    }

    void a(int i, String str) {
        Intent intentM562a = m562a();
        intentM562a.setAction("com.xiaomi.mipush.thirdparty");
        intentM562a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        intentM562a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        b(intentM562a);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m571a(Intent intent) {
        intent.fillIn(m562a(), 24);
        c(intent);
    }

    public final void a(hu huVar) {
        Intent intentM562a = m562a();
        byte[] bArrA = ja.a(huVar);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        intentM562a.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        intentM562a.putExtra("mipush_payload", bArrA);
        b(intentM562a);
    }

    public final void a(iq iqVar, boolean z) {
        ew.a(this.f45a.getApplicationContext()).a(this.f45a.getPackageName(), "E100003", iqVar.a(), 6001, null);
        this.f46a = null;
        b.m579a(this.f45a).f59a = iqVar.a();
        Intent intentM562a = m562a();
        byte[] bArrA = ja.a(ai.a(this.f45a, iqVar, hq.Registration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("register fail, because msgBytes is null.");
            return;
        }
        intentM562a.setAction("com.xiaomi.mipush.REGISTER_APP");
        intentM562a.putExtra("mipush_app_id", b.m579a(this.f45a).m580a());
        intentM562a.putExtra("mipush_payload", bArrA);
        intentM562a.putExtra("mipush_session", this.f50a);
        intentM562a.putExtra("mipush_env_chanage", z);
        intentM562a.putExtra("mipush_env_type", b.m579a(this.f45a).a());
        if (bk.b(this.f45a) && m575b()) {
            c(intentM562a);
        } else {
            this.f46a = intentM562a;
        }
    }

    public final void a(iw iwVar) {
        byte[] bArrA = ja.a(ai.a(this.f45a, iwVar, hq.UnRegistration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent intentM562a = m562a();
        intentM562a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        intentM562a.putExtra("mipush_app_id", b.m579a(this.f45a).m580a());
        intentM562a.putExtra("mipush_payload", bArrA);
        c(intentM562a);
    }

    public final <T extends jb<T, ?>> void a(T t, hq hqVar, id idVar) {
        a(t, hqVar, !hqVar.equals(hq.Registration), idVar);
    }

    public <T extends jb<T, ?>> void a(T t, hq hqVar, boolean z) {
        a aVar = new a();
        aVar.f53a = t;
        aVar.a = hqVar;
        aVar.f54a = z;
        ArrayList<a> arrayList = f44a;
        synchronized (arrayList) {
            arrayList.add(aVar);
            if (arrayList.size() > 10) {
                arrayList.remove(0);
            }
        }
    }

    public final <T extends jb<T, ?>> void a(T t, hq hqVar, boolean z, id idVar) {
        a(t, hqVar, z, true, idVar, true);
    }

    public final <T extends jb<T, ?>> void a(T t, hq hqVar, boolean z, id idVar, boolean z2) {
        a(t, hqVar, z, true, idVar, z2);
    }

    public final <T extends jb<T, ?>> void a(T t, hq hqVar, boolean z, boolean z2, id idVar, boolean z3) {
        a(t, hqVar, z, z2, idVar, z3, this.f45a.getPackageName(), b.m579a(this.f45a).m580a());
    }

    public final <T extends jb<T, ?>> void a(T t, hq hqVar, boolean z, boolean z2, id idVar, boolean z3, String str, String str2) {
        a(t, hqVar, z, z2, idVar, z3, str, str2, true);
    }

    public final <T extends jb<T, ?>> void a(T t, hq hqVar, boolean z, boolean z2, id idVar, boolean z3, String str, String str2, boolean z4) {
        a(t, hqVar, z, z2, idVar, z3, str, str2, z4, true);
    }

    public final <T extends jb<T, ?>> void a(T t, hq hqVar, boolean z, boolean z2, id idVar, boolean z3, String str, String str2, boolean z4, boolean z5) {
        if (z5 && !b.m579a(this.f45a).m588c()) {
            if (z2) {
                a(t, hqVar, z);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m538a("drop the message before initialization.");
                return;
            }
        }
        im imVarA = z4 ? ai.a(this.f45a, t, hqVar, z, str, str2) : ai.b(this.f45a, t, hqVar, z, str, str2);
        if (idVar != null) {
            imVarA.a(idVar);
        }
        byte[] bArrA = ja.a(imVarA);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("send message fail, because msgBytes is null.");
            return;
        }
        dc.a(this.f45a.getPackageName(), this.f45a, t, hqVar, bArrA.length);
        Intent intentM562a = m562a();
        intentM562a.setAction("com.xiaomi.mipush.SEND_MESSAGE");
        intentM562a.putExtra("mipush_payload", bArrA);
        intentM562a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
        c(intentM562a);
    }

    public final void a(String str, au auVar, e eVar) {
        af.a(this.f45a).a(auVar, "syncing");
        a(str, auVar, false, i.m598a(this.f45a, eVar));
    }

    public void a(String str, String str2) {
        Intent intentM562a = m562a();
        intentM562a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM562a.putExtra(bd.A, this.f45a.getPackageName());
        intentM562a.putExtra(bd.G, str);
        intentM562a.putExtra(bd.H, str2);
        c(intentM562a);
    }

    public final void a(boolean z) {
        a(z, (String) null);
    }

    public final void a(boolean z, String str) {
        au auVar;
        if (z) {
            af.a(this.f45a).a(au.DISABLE_PUSH, "syncing");
            af.a(this.f45a).a(au.ENABLE_PUSH, "");
            auVar = au.DISABLE_PUSH;
        } else {
            af.a(this.f45a).a(au.ENABLE_PUSH, "syncing");
            af.a(this.f45a).a(au.DISABLE_PUSH, "");
            auVar = au.ENABLE_PUSH;
        }
        a(str, auVar, true, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m572a() {
        return this.f52a && 1 == b.m579a(this.f45a).a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m573a(int i) {
        if (!b.m579a(this.f45a).m586b()) {
            return false;
        }
        c(i);
        ip ipVar = new ip();
        ipVar.a(com.xiaomi.push.service.aw.a());
        ipVar.b(b.m579a(this.f45a).m580a());
        ipVar.d(this.f45a.getPackageName());
        ipVar.c(ia.ClientABTest.f503a);
        ipVar.f642a = new HashMap();
        ipVar.f642a.put("boot_mode", i + "");
        a(this.f45a).a(ipVar, hq.Notification, false, (id) null);
        return true;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m574b() {
        Intent intentM562a = m562a();
        intentM562a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        c(intentM562a);
    }

    public void b(int i) {
        Intent intentM562a = m562a();
        intentM562a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM562a.putExtra(bd.A, this.f45a.getPackageName());
        intentM562a.putExtra(bd.D, i);
        intentM562a.putExtra(bd.F, bp.b(this.f45a.getPackageName() + i));
        c(intentM562a);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m575b() {
        if (!m572a() || !m569e()) {
            return true;
        }
        if (this.f49a == null) {
            Integer numValueOf = Integer.valueOf(bg.a(this.f45a).a());
            this.f49a = numValueOf;
            if (numValueOf.intValue() == 0) {
                this.f45a.getContentResolver().registerContentObserver(bg.a(this.f45a).m1197a(), false, new ar(this, new Handler(Looper.getMainLooper())));
            }
        }
        return this.f49a.intValue() != 0;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m576c() {
        Intent intent = this.f46a;
        if (intent != null) {
            c(intent);
            this.f46a = null;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m577d() {
        ArrayList<a> arrayList = f44a;
        synchronized (arrayList) {
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            for (a aVar : arrayList) {
                a(aVar.f53a, aVar.a, aVar.f54a, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f44a.clear();
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public void m578e() {
        Intent intentM562a = m562a();
        intentM562a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM562a.putExtra(bd.A, this.f45a.getPackageName());
        intentM562a.putExtra(bd.F, bp.b(this.f45a.getPackageName()));
        c(intentM562a);
    }
}
