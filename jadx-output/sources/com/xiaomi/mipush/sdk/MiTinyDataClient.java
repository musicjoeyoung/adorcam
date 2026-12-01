package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.push.hq;
import com.xiaomi.push.hu;
import com.xiaomi.push.id;
import com.xiaomi.push.ip;
import com.xiaomi.push.service.bs;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class MiTinyDataClient {
    public static final String PENDING_REASON_APPID = "com.xiaomi.xmpushsdk.tinydataPending.appId";
    public static final String PENDING_REASON_CHANNEL = "com.xiaomi.xmpushsdk.tinydataPending.channel";
    public static final String PENDING_REASON_INIT = "com.xiaomi.xmpushsdk.tinydataPending.init";

    public static class a {
        private static volatile a a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Context f25a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Boolean f27a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f28a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private C0044a f26a = new C0044a();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final ArrayList<hu> f29a = new ArrayList<>();

        /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a$a, reason: collision with other inner class name */
        public class C0044a {

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private ScheduledFuture<?> f32a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private ScheduledThreadPoolExecutor f33a = new ScheduledThreadPoolExecutor(1);

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            public final ArrayList<hu> f31a = new ArrayList<>();

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private final Runnable f30a = new ab(this);

            public C0044a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a() {
                if (this.f32a == null) {
                    this.f32a = this.f33a.scheduleAtFixedRate(this.f30a, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b() {
                hu huVarRemove = this.f31a.remove(0);
                for (ip ipVar : bs.a(Arrays.asList(huVarRemove), a.this.f25a.getPackageName(), b.m579a(a.this.f25a).m580a(), 30720)) {
                    com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + huVarRemove.d());
                    ao.a(a.this.f25a).a(ipVar, hq.Notification, true, (id) null);
                }
            }

            public void a(hu huVar) {
                this.f33a.execute(new aa(this, huVar));
            }
        }

        public static a a() {
            if (a == null) {
                synchronized (a.class) {
                    if (a == null) {
                        a = new a();
                    }
                }
            }
            return a;
        }

        private void a(hu huVar) {
            synchronized (this.f29a) {
                if (!this.f29a.contains(huVar)) {
                    this.f29a.add(huVar);
                    if (this.f29a.size() > 100) {
                        this.f29a.remove(0);
                    }
                }
            }
        }

        private boolean a(Context context) {
            if (!ao.a(context).m572a()) {
                return true;
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
                return packageInfo != null && packageInfo.versionCode >= 108;
            } catch (Exception unused) {
                return false;
            }
        }

        private boolean b(Context context) {
            return b.m579a(context).m580a() == null && !a(this.f25a);
        }

        private boolean b(hu huVar) {
            if (bs.a(huVar, false)) {
                return false;
            }
            if (!this.f27a.booleanValue()) {
                this.f26a.a(huVar);
                return true;
            }
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + huVar.d());
            ao.a(this.f25a).a(huVar);
            return true;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public void m552a(Context context) {
            if (context == null) {
                com.xiaomi.channel.commonutils.logger.b.m538a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f25a = context;
            this.f27a = Boolean.valueOf(a(context));
            b(MiTinyDataClient.PENDING_REASON_INIT);
        }

        public synchronized void a(String str) {
            if (TextUtils.isEmpty(str)) {
                com.xiaomi.channel.commonutils.logger.b.m538a("channel is null, MiTinyDataClientImp.setChannel(String) failed.");
            } else {
                this.f28a = str;
                b(MiTinyDataClient.PENDING_REASON_CHANNEL);
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m553a() {
            return this.f25a != null;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public synchronized boolean m554a(hu huVar) {
            String str;
            if (huVar == null) {
                return false;
            }
            if (bs.a(huVar, true)) {
                return false;
            }
            boolean z = TextUtils.isEmpty(huVar.m954a()) && TextUtils.isEmpty(this.f28a);
            boolean z2 = !m553a();
            Context context = this.f25a;
            boolean z3 = context == null || b(context);
            if (!z2 && !z && !z3) {
                com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item immediately." + huVar.d());
                if (TextUtils.isEmpty(huVar.d())) {
                    huVar.f(com.xiaomi.push.service.aw.a());
                }
                if (TextUtils.isEmpty(huVar.m954a())) {
                    huVar.a(this.f28a);
                }
                if (TextUtils.isEmpty(huVar.c())) {
                    huVar.e(this.f25a.getPackageName());
                }
                if (huVar.a() <= 0) {
                    huVar.b(System.currentTimeMillis());
                }
                return b(huVar);
            }
            if (z) {
                str = "MiTinyDataClient Pending " + huVar.b() + " reason is com.xiaomi.xmpushsdk.tinydataPending.channel";
            } else {
                if (!z2) {
                    if (z3) {
                        str = "MiTinyDataClient Pending " + huVar.b() + " reason is com.xiaomi.xmpushsdk.tinydataPending.appId";
                    }
                    a(huVar);
                    return true;
                }
                str = "MiTinyDataClient Pending " + huVar.b() + " reason is com.xiaomi.xmpushsdk.tinydataPending.init";
            }
            com.xiaomi.channel.commonutils.logger.b.c(str);
            a(huVar);
            return true;
        }

        public void b(String str) {
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f29a) {
                arrayList.addAll(this.f29a);
                this.f29a.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m554a((hu) it.next());
            }
        }
    }

    public static void init(Context context, String str) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.m538a("context is null, MiTinyDataClient.init(Context, String) failed.");
            return;
        }
        a.a().m552a(context);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("channel is null or empty, MiTinyDataClient.init(Context, String) failed.");
        } else {
            a.a().a(str);
        }
    }

    public static boolean upload(Context context, hu huVar) {
        com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.upload " + huVar.d());
        if (!a.a().m553a()) {
            a.a().m552a(context);
        }
        return a.a().m554a(huVar);
    }

    public static boolean upload(Context context, String str, String str2, long j, String str3) {
        hu huVar = new hu();
        huVar.d(str);
        huVar.c(str2);
        huVar.a(j);
        huVar.b(str3);
        huVar.a(true);
        huVar.a("push_sdk_channel");
        return upload(context, huVar);
    }

    public static boolean upload(String str, String str2, long j, String str3) {
        hu huVar = new hu();
        huVar.d(str);
        huVar.c(str2);
        huVar.a(j);
        huVar.b(str3);
        return a.a().m554a(huVar);
    }
}
