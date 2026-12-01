package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.cw;
import com.xiaomi.push.df;
import com.xiaomi.push.dm;
import com.xiaomi.push.el;
import com.xiaomi.push.ev;
import com.xiaomi.push.ew;
import com.xiaomi.push.fc;
import com.xiaomi.push.fl;
import com.xiaomi.push.fs;
import com.xiaomi.push.fw;
import com.xiaomi.push.fx;
import com.xiaomi.push.fz;
import com.xiaomi.push.gb;
import com.xiaomi.push.gc;
import com.xiaomi.push.gh;
import com.xiaomi.push.gl;
import com.xiaomi.push.gm;
import com.xiaomi.push.gn;
import com.xiaomi.push.gp;
import com.xiaomi.push.hb;
import com.xiaomi.push.hi;
import com.xiaomi.push.hk;
import com.xiaomi.push.hl;
import com.xiaomi.push.ho;
import com.xiaomi.push.hq;
import com.xiaomi.push.hu;
import com.xiaomi.push.hv;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.ja;
import com.xiaomi.push.jg;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class XMPushService extends Service implements fz {
    private static boolean b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ContentObserver f835a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fs f837a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fw f838a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fx f839a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f841a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private f f842a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private k f843a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private r f844a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private t f845a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bj f847a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.f f848a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f851a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ContentObserver f856b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f854a = false;
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f855b = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f834a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Class f850a = XMJobService.class;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ax f846a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.j f849a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Messenger f836a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Collection<al> f853a = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<n> f852a = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private gb f840a = new bz(this);

    private class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final Object f857a;

        private a() {
            this.f857a = new Object();
        }

        /* synthetic */ a(XMPushService xMPushService, bz bzVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.notifyAll in the UI thread!");
                return;
            }
            synchronized (this.f857a) {
                try {
                    this.f857a.notifyAll();
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("[Alarm] notify lock. " + e);
                }
            }
        }

        private void a(long j) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.wait in the UI thread!");
                return;
            }
            synchronized (this.f857a) {
                try {
                    this.f857a.wait(j);
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("[Alarm] interrupt from waiting state. " + e);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] heartbeat alarm has been triggered.");
            if (!bd.o.equals(intent.getAction())) {
                com.xiaomi.channel.commonutils.logger.b.m538a("[Alarm] cancel the old ping timer");
                fc.a();
                return;
            }
            if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
                com.xiaomi.channel.commonutils.logger.b.c("[Alarm] Ping XMChannelService on timer");
                try {
                    Intent intent2 = new Intent(context, (Class<?>) XMPushService.class);
                    intent2.putExtra("time_stamp", System.currentTimeMillis());
                    intent2.setAction("com.xiaomi.push.timer");
                    ServiceClient.getInstance(context).startServiceSafely(intent2);
                    a(3000L);
                    com.xiaomi.channel.commonutils.logger.b.m538a("[Alarm] heartbeat alarm finish in " + (System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable unused) {
                }
            }
        }
    }

    class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f858a;

        public b(az.b bVar) {
            super(9);
            this.f858a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind the client. " + this.f858a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            String str;
            try {
                if (!XMPushService.this.m1152c()) {
                    com.xiaomi.channel.commonutils.logger.b.d("trying bind while the connection is not created, quit!");
                    return;
                }
                az.b bVarA = az.a().a(this.f858a.g, this.f858a.f919b);
                if (bVarA == null) {
                    str = "ignore bind because the channel " + this.f858a.g + " is removed ";
                } else if (bVarA.f914a == az.c.unbind) {
                    bVarA.a(az.c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f838a.a(bVarA);
                    hk.a(XMPushService.this, bVarA);
                    return;
                } else {
                    str = "trying duplicate bind, ingore! " + bVarA.f914a;
                }
                com.xiaomi.channel.commonutils.logger.b.m538a(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("Meet error when trying to bind. " + e);
                XMPushService.this.a(10, e);
            } catch (Throwable unused) {
            }
        }
    }

    static class c extends j {
        private final az.b a;

        public c(az.b bVar) {
            super(12);
            this.a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind time out. chid=" + this.a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            this.a.a(az.c.unbind, 1, 21, (String) null, (String) null);
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return TextUtils.equals(((c) obj).a.g, this.a.g);
            }
            return false;
        }

        public int hashCode() {
            return this.a.g.hashCode();
        }
    }

    class d extends j {
        private fl a;

        public d(fl flVar) {
            super(8);
            this.a = flVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            XMPushService.this.f846a.a(this.a);
        }
    }

    public class e extends j {
        e() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            if (XMPushService.this.m1147a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                    return;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("should not connect. quit the job.");
        }
    }

    class f extends BroadcastReceiver {
        f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.channel.commonutils.logger.b.m538a("network changed, " + com.xiaomi.push.m.a(intent));
            XMPushService.this.onStart(intent, 1);
        }
    }

    public class g extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Exception f860a;
        public int b;

        g(int i, Exception exc) {
            super(2);
            this.b = i;
            this.f860a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            XMPushService.this.a(this.b, this.f860a);
        }
    }

    class h extends j {
        h() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            XMPushService.this.c();
        }
    }

    class i extends j {
        private Intent a;

        public i(Intent intent) {
            super(15);
            this.a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Handle intent action = " + this.a.getAction();
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            XMPushService.this.d(this.a);
        }
    }

    public static abstract class j extends com.xiaomi.push.service.j.b {
        public j(int i) {
            super(i);
        }

        public abstract String a();

        /* JADX INFO: renamed from: a */
        public abstract void mo917a();

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != 4 && this.a != 8) {
                com.xiaomi.channel.commonutils.logger.b.m539a(com.xiaomi.channel.commonutils.logger.a.a, a());
            }
            mo917a();
        }
    }

    class k extends BroadcastReceiver {
        k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.channel.commonutils.logger.b.m538a("[HB] hold short heartbeat, " + com.xiaomi.push.m.a(intent));
            if (intent == null || intent.getExtras() == null) {
                return;
            }
            XMPushService.this.onStart(intent, 1);
        }
    }

    class l extends j {
        public l() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            XMPushService.this.f849a.m1220a();
        }
    }

    class m extends j {
        private gn a;

        public m(gn gnVar) {
            super(8);
            this.a = gnVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            XMPushService.this.f846a.a(this.a);
        }
    }

    public interface n {
        /* JADX INFO: renamed from: a */
        void mo949a();
    }

    class o extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f863a;

        public o(boolean z) {
            super(4);
            this.f863a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            if (XMPushService.this.m1152c()) {
                try {
                    if (!this.f863a) {
                        hk.a();
                    }
                    XMPushService.this.f838a.b(this.f863a);
                } catch (gh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
        }
    }

    class p extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f864a;

        public p(az.b bVar) {
            super(4);
            this.f864a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "rebind the client. " + this.f864a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            try {
                this.f864a.a(az.c.unbind, 1, 16, (String) null, (String) null);
                XMPushService.this.f838a.a(this.f864a.g, this.f864a.f919b);
                XMPushService xMPushService = XMPushService.this;
                xMPushService.a(xMPushService.new b(this.f864a), 300L);
            } catch (gh e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                XMPushService.this.a(10, e);
            }
        }
    }

    class q extends j {
        q() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            XMPushService.this.a(11, (Exception) null);
            if (XMPushService.this.m1147a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                }
            }
        }
    }

    class r extends BroadcastReceiver {
        r() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    class s extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f865a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f866a;
        int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        String f867b;

        public s(az.b bVar, int i, String str, String str2) {
            super(9);
            this.f865a = bVar;
            this.b = i;
            this.f866a = str;
            this.f867b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "unbind the channel. " + this.f865a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo917a() {
            if (this.f865a.f914a != az.c.unbind && XMPushService.this.f838a != null) {
                try {
                    XMPushService.this.f838a.a(this.f865a.g, this.f865a.f919b);
                } catch (gh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
            this.f865a.a(az.c.unbind, this.b, 0, this.f867b, this.f866a);
        }
    }

    class t extends BroadcastReceiver {
        t() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!XMPushService.this.f854a) {
                XMPushService.this.f854a = true;
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("[HB] wifi changed, " + com.xiaomi.push.m.a(intent));
            XMPushService.this.onStart(intent, 1);
        }
    }

    private gn a(gn gnVar, String str, String str2) {
        StringBuilder sb;
        az azVarA = az.a();
        List<String> listM1191a = azVarA.m1191a(str);
        if (listM1191a.isEmpty()) {
            sb = new StringBuilder("open channel should be called first before sending a packet, pkg=");
        } else {
            gnVar.o(str);
            str = gnVar.k();
            if (TextUtils.isEmpty(str)) {
                str = listM1191a.get(0);
                gnVar.l(str);
            }
            az.b bVarA = azVarA.a(str, gnVar.m());
            if (m1152c()) {
                if (bVarA == null || bVarA.f914a != az.c.binded) {
                    sb = new StringBuilder("drop a packet as the channel is not opened, chid=");
                } else {
                    if (TextUtils.equals(str2, bVarA.i)) {
                        return gnVar;
                    }
                    sb = new StringBuilder("invalid session. ");
                    sb.append(str2);
                }
                com.xiaomi.channel.commonutils.logger.b.m538a(sb.toString());
                return null;
            }
            sb = new StringBuilder("drop a packet as the channel is not connected, chid=");
        }
        sb.append(str);
        com.xiaomi.channel.commonutils.logger.b.m538a(sb.toString());
        return null;
    }

    private az.b a(String str, Intent intent) {
        az.b bVarA = az.a().a(str, intent.getStringExtra(bd.p));
        if (bVarA == null) {
            bVarA = new az.b(this);
        }
        bVarA.g = intent.getStringExtra(bd.s);
        bVarA.f919b = intent.getStringExtra(bd.p);
        bVarA.c = intent.getStringExtra(bd.u);
        bVarA.f916a = intent.getStringExtra(bd.A);
        bVarA.e = intent.getStringExtra(bd.y);
        bVarA.f = intent.getStringExtra(bd.z);
        bVarA.f918a = intent.getBooleanExtra(bd.x, false);
        bVarA.h = intent.getStringExtra(bd.w);
        bVarA.i = intent.getStringExtra(bd.E);
        bVarA.d = intent.getStringExtra(bd.v);
        bVarA.f915a = this.f848a;
        bVarA.a((Messenger) intent.getParcelableExtra(bd.I));
        bVarA.f908a = getApplicationContext();
        az.a().a(bVarA);
        return bVarA;
    }

    private String a() {
        String strM1114a = com.xiaomi.push.m.m1114a("ro.miui.region");
        return TextUtils.isEmpty(strM1114a) ? com.xiaomi.push.m.m1114a("ro.product.locale.region") : strM1114a;
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
    }

    private void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        com.xiaomi.push.service.i.a(getApplicationContext()).m1216a(extras.getString("digest"));
    }

    private void a(Intent intent, int i2) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        ip ipVar = new ip();
        try {
            ja.a(ipVar, byteArrayExtra);
            com.xiaomi.push.am.a(getApplicationContext()).a((com.xiaomi.push.am.a) new com.xiaomi.push.service.b(ipVar, new WeakReference(this), booleanExtra), i2);
        } catch (jg unused) {
            com.xiaomi.channel.commonutils.logger.b.d("aw_ping : send help app ping  error");
        }
    }

    private void a(com.xiaomi.push.service.a aVar) {
        String str;
        String str2;
        if (aVar == null || !TextUtils.isEmpty(aVar.b()) || TextUtils.isEmpty(aVar.a())) {
            str = "no need to check country code";
        } else {
            String strA = "com.xiaomi.xmsf".equals(getPackageName()) ? a() : com.xiaomi.push.m.b();
            if (!TextUtils.isEmpty(strA)) {
                String strName = com.xiaomi.push.m.a(strA).name();
                if (TextUtils.equals(strName, aVar.a())) {
                    aVar.b(strA);
                    str2 = "update country code";
                } else {
                    str2 = "not update country code, because not equals " + strName;
                }
                com.xiaomi.channel.commonutils.logger.b.m538a(str2);
                return;
            }
            str = "check no country code";
        }
        com.xiaomi.channel.commonutils.logger.b.b(str);
    }

    private static void a(String str) {
        String str2;
        if (com.xiaomi.push.r.China.name().equals(str)) {
            cw.a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
            cw.a("cn.app.chat.xiaomi.net", "111.13.141.211:443");
            cw.a("cn.app.chat.xiaomi.net", "39.156.81.172:443");
            cw.a("cn.app.chat.xiaomi.net", "111.202.1.250:443");
            cw.a("cn.app.chat.xiaomi.net", "123.125.102.213:443");
            cw.a("resolver.msg.xiaomi.net", "111.13.142.153:443");
            cw.a("resolver.msg.xiaomi.net", "111.202.1.252:443");
            return;
        }
        if (!com.xiaomi.push.r.Global.name().equals(str)) {
            if (com.xiaomi.push.r.Europe.name().equals(str)) {
                str2 = "fr.app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.r.Russia.name().equals(str)) {
                cw.a("ru.app.chat.global.xiaomi.net", "ru.app.chat.global.xiaomi.net");
            } else if (!com.xiaomi.push.r.India.name().equals(str)) {
                return;
            } else {
                cw.a("ru.app.chat.global.xiaomi.net", "idmb.app.chat.global.xiaomi.net");
            }
            cw.a("resolver.msg.global.xiaomi.net", "161.117.97.14:443");
            cw.a("resolver.msg.global.xiaomi.net", "161.117.180.178:443");
        }
        str2 = "app.chat.global.xiaomi.net";
        cw.a(str2, str2);
        cw.a("resolver.msg.global.xiaomi.net", "161.117.97.14:443");
        cw.a("resolver.msg.global.xiaomi.net", "161.117.180.178:443");
    }

    private void a(String str, int i2) {
        Collection<az.b> collectionM1190a = az.a().m1190a(str);
        if (collectionM1190a != null) {
            for (az.b bVar : collectionM1190a) {
                if (bVar != null) {
                    a(new s(bVar, i2, null, null));
                }
            }
        }
        az.a().m1193a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) {
        try {
            com.xiaomi.push.as.a();
            for (int i2 = 100; i2 > 0; i2--) {
                if (com.xiaomi.push.bk.c(context)) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("network connectivity ok.");
                    return true;
                }
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception unused2) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m1135a(String str, Intent intent) {
        az.b bVarA = az.a().a(str, intent.getStringExtra(bd.p));
        boolean z = false;
        if (bVarA == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(bd.E);
        String stringExtra2 = intent.getStringExtra(bd.w);
        if (!TextUtils.isEmpty(bVarA.i) && !TextUtils.equals(stringExtra, bVarA.i)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("session changed. old session=" + bVarA.i + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(bVarA.h)) {
            return z;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("security changed. chid = " + str + " sechash = " + com.xiaomi.push.bp.a(stringExtra2));
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private int[] m1136a() {
        String[] strArrSplit;
        String strA = at.a(getApplicationContext()).a(hv.FallDownTimeRange.a(), "");
        if (!TextUtils.isEmpty(strA) && (strArrSplit = strA.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                iArr[1] = iIntValue;
                int i2 = iArr[0];
                if (i2 >= 0 && i2 <= 23 && iIntValue >= 0 && iIntValue <= 23 && i2 != iIntValue) {
                    return iArr;
                }
            } catch (NumberFormatException e2) {
                com.xiaomi.channel.commonutils.logger.b.d("parse falldown time range failure: " + e2);
            }
        }
        return null;
    }

    private String b() {
        String strB;
        com.xiaomi.push.as.a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        String strName = null;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            bg bgVarA = bg.a(this);
            strB = null;
            while (true) {
                if (!TextUtils.isEmpty(strB) && bgVarA.a() != 0) {
                    break;
                }
                if (TextUtils.isEmpty(strB)) {
                    strB = a();
                }
                try {
                    synchronized (obj) {
                        try {
                            obj.wait(100L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException unused) {
                }
            }
        } else {
            strB = com.xiaomi.push.m.b();
        }
        if (!TextUtils.isEmpty(strB)) {
            com.xiaomi.push.service.a.a(getApplicationContext()).b(strB);
            strName = com.xiaomi.push.m.a(strB).name();
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("wait region :" + strName + " cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return strName;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b7  */
    private void b(Intent intent) {
        long j2;
        fl flVarA;
        String stringExtra = intent.getStringExtra(bd.A);
        String stringExtra2 = intent.getStringExtra(bd.E);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        az azVarA = az.a();
        if (bundleExtra != null) {
            gm gmVar = (gm) a(new gm(bundleExtra), stringExtra, stringExtra2);
            if (gmVar == null) {
                return;
            } else {
                flVarA = fl.a(gmVar, azVarA.a(gmVar.k(), gmVar.m()).h);
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j2 = Long.parseLong(intent.getStringExtra(bd.p));
                } catch (NumberFormatException unused) {
                    j2 = 0;
                }
                String stringExtra3 = intent.getStringExtra(bd.f1129q);
                String stringExtra4 = intent.getStringExtra(bd.r);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                az.b bVarA = azVarA.a(stringExtra5, String.valueOf(j2));
                if (bVarA != null) {
                    fl flVar = new fl();
                    try {
                        flVar.a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    flVar.a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    flVar.a(j2, stringExtra3, stringExtra4);
                    flVar.a(intent.getStringExtra("ext_pkt_id"));
                    flVar.a(byteArrayExtra, bVarA.h);
                    com.xiaomi.channel.commonutils.logger.b.m538a("send a message: chid=" + stringExtra5 + ", packetId=" + intent.getStringExtra("ext_pkt_id"));
                    flVarA = flVar;
                } else {
                    flVarA = null;
                }
            } else {
                flVarA = null;
            }
        }
        if (flVarA != null) {
            c(new bm(this, flVarA));
        }
    }

    private void b(boolean z) {
        this.f834a = SystemClock.elapsedRealtime();
        if (m1152c()) {
            if (com.xiaomi.push.bk.b(this)) {
                c(new o(z));
                return;
            }
            c(new g(17, null));
        }
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        String str;
        com.xiaomi.push.service.a aVarA = com.xiaomi.push.service.a.a(getApplicationContext());
        String strA = aVarA.a();
        com.xiaomi.channel.commonutils.logger.b.m538a("region of cache is " + strA);
        if (TextUtils.isEmpty(strA)) {
            strA = b();
        } else {
            a(aVarA);
        }
        if (TextUtils.isEmpty(strA)) {
            this.f851a = com.xiaomi.push.r.China.name();
        } else {
            this.f851a = strA;
            aVarA.a(strA);
            if (com.xiaomi.push.r.Global.name().equals(this.f851a)) {
                str = "app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.r.Europe.name().equals(this.f851a)) {
                str = "fr.app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.r.Russia.name().equals(this.f851a)) {
                str = "ru.app.chat.global.xiaomi.net";
            } else if (com.xiaomi.push.r.India.name().equals(this.f851a)) {
                str = "idmb.app.chat.global.xiaomi.net";
            }
            fx.a(str);
        }
        if (com.xiaomi.push.r.China.name().equals(this.f851a)) {
            fx.a("cn.app.chat.xiaomi.net");
        }
        a(this.f851a);
        if (m1143i()) {
            cl clVar = new cl(this, 11);
            a(clVar);
            com.xiaomi.push.service.o.a(new cm(this, clVar));
        }
        try {
            if (com.xiaomi.push.w.m1240a()) {
                this.f848a.a(this);
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    private void c(Intent intent) {
        String stringExtra = intent.getStringExtra(bd.A);
        String stringExtra2 = intent.getStringExtra(bd.E);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        int length = parcelableArrayExtra.length;
        gm[] gmVarArr = new gm[length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i2 = 0; i2 < parcelableArrayExtra.length; i2++) {
            gm gmVar = new gm((Bundle) parcelableArrayExtra[i2]);
            gmVarArr[i2] = gmVar;
            gm gmVar2 = (gm) a(gmVar, stringExtra, stringExtra2);
            gmVarArr[i2] = gmVar2;
            if (gmVar2 == null) {
                return;
            }
        }
        az azVarA = az.a();
        fl[] flVarArr = new fl[length];
        for (int i3 = 0; i3 < length; i3++) {
            gm gmVar3 = gmVarArr[i3];
            flVarArr[i3] = fl.a(gmVar3, azVarA.a(gmVar3.k(), gmVar3.m()).h);
        }
        c(new com.xiaomi.push.service.c(this, flVarArr));
    }

    private void c(j jVar) {
        this.f849a.a(jVar);
    }

    private void c(boolean z) {
        try {
            if (com.xiaomi.push.w.m1240a()) {
                if (!z) {
                    sendBroadcast(new Intent("miui.intent.action.NETWORK_BLOCKED"));
                    return;
                }
                sendBroadcast(new Intent("miui.intent.action.NETWORK_CONNECTED"));
                for (al alVar : (al[]) this.f853a.toArray(new al[0])) {
                    alVar.mo1208a();
                }
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    private void d() {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            activeNetworkInfo = null;
        }
        com.xiaomi.push.service.i.a(getApplicationContext()).a(activeNetworkInfo);
        if (activeNetworkInfo != null) {
            StringBuilder sb = new StringBuilder("network changed,");
            sb.append("[type: " + activeNetworkInfo.getTypeName() + "[" + activeNetworkInfo.getSubtypeName() + "], state: " + activeNetworkInfo.getState() + "/" + activeNetworkInfo.getDetailedState());
            com.xiaomi.channel.commonutils.logger.b.m538a(sb.toString());
            NetworkInfo.State state = activeNetworkInfo.getState();
            if (state == NetworkInfo.State.SUSPENDED || state == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m538a("network changed, no active network");
        }
        if (hi.a() != null) {
            hi.a().m941a();
        }
        hb.m938a((Context) this);
        this.f837a.d();
        if (com.xiaomi.push.bk.b(this)) {
            if (m1152c() && m1140f()) {
                b(false);
            }
            if (!m1152c() && !m1153d()) {
                this.f849a.a(1);
                a(new e());
            }
            dm.a(this).a();
        } else {
            a(new g(2, null));
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Intent intent) {
        String str;
        com.xiaomi.push.service.f fVar;
        int i2;
        String str2;
        boolean z;
        String str3;
        j pVar;
        int i3;
        String strB;
        SharedPreferences sharedPreferences;
        String str4;
        bm bmVar;
        az azVarA = az.a();
        boolean z2 = true;
        int i4 = 0;
        if (bd.d.equalsIgnoreCase(intent.getAction()) || bd.j.equalsIgnoreCase(intent.getAction())) {
            String stringExtra = intent.getStringExtra(bd.s);
            if (!TextUtils.isEmpty(intent.getStringExtra(bd.w))) {
                if (TextUtils.isEmpty(stringExtra)) {
                    str = "channel id is empty, do nothing!";
                    com.xiaomi.channel.commonutils.logger.b.d(str);
                    return;
                }
                boolean zM1135a = m1135a(stringExtra, intent);
                az.b bVarA = a(stringExtra, intent);
                if (com.xiaomi.push.bk.c(this)) {
                    if (m1152c()) {
                        if (bVarA.f914a == az.c.unbind) {
                            pVar = new b(bVarA);
                        } else if (zM1135a) {
                            pVar = new p(bVarA);
                        } else if (bVarA.f914a == az.c.binding) {
                            str3 = String.format("the client is binding. %1$s %2$s.", bVarA.g, az.b.a(bVarA.f919b));
                        } else {
                            if (bVarA.f914a != az.c.binded) {
                                return;
                            }
                            fVar = this.f848a;
                            i2 = 0;
                            str2 = null;
                            z = true;
                        }
                        c(pVar);
                        return;
                    }
                    a(true);
                    return;
                }
                fVar = this.f848a;
                i2 = 2;
                str2 = null;
                z = false;
                fVar.a(this, bVarA, z, i2, str2);
                return;
            }
            str3 = "security is empty. ignore.";
            com.xiaomi.channel.commonutils.logger.b.m538a(str3);
            return;
        }
        if (bd.i.equalsIgnoreCase(intent.getAction())) {
            String stringExtra2 = intent.getStringExtra(bd.A);
            String stringExtra3 = intent.getStringExtra(bd.s);
            String stringExtra4 = intent.getStringExtra(bd.p);
            com.xiaomi.channel.commonutils.logger.b.m538a("Service called close channel chid = " + stringExtra3 + " res = " + az.b.a(stringExtra4));
            if (TextUtils.isEmpty(stringExtra3)) {
                Iterator<String> it = azVarA.m1191a(stringExtra2).iterator();
                while (it.hasNext()) {
                    a(it.next(), 2);
                }
                return;
            } else if (TextUtils.isEmpty(stringExtra4)) {
                a(stringExtra3, 2);
                return;
            } else {
                a(stringExtra3, stringExtra4, 2, null, null);
                return;
            }
        }
        if (bd.e.equalsIgnoreCase(intent.getAction())) {
            b(intent);
            return;
        }
        if (bd.g.equalsIgnoreCase(intent.getAction())) {
            c(intent);
            return;
        }
        if (bd.f.equalsIgnoreCase(intent.getAction())) {
            gn gnVarA = a(new gl(intent.getBundleExtra("ext_packet")), intent.getStringExtra(bd.A), intent.getStringExtra(bd.E));
            if (gnVarA == null) {
                return;
            } else {
                bmVar = new bm(this, fl.a(gnVarA, azVarA.a(gnVarA.k(), gnVarA.m()).h));
            }
        } else {
            if (!bd.h.equalsIgnoreCase(intent.getAction())) {
                if (!bd.k.equals(intent.getAction())) {
                    String string = null;
                    bVarA = null;
                    az.b bVarA2 = null;
                    string = null;
                    if (bd.l.equals(intent.getAction())) {
                        String stringExtra5 = intent.getStringExtra(bd.A);
                        List<String> listM1191a = azVarA.m1191a(stringExtra5);
                        if (!listM1191a.isEmpty()) {
                            String stringExtra6 = intent.getStringExtra(bd.s);
                            String stringExtra7 = intent.getStringExtra(bd.p);
                            if (TextUtils.isEmpty(stringExtra6)) {
                                stringExtra6 = listM1191a.get(0);
                            }
                            if (TextUtils.isEmpty(stringExtra7)) {
                                Collection<az.b> collectionM1190a = azVarA.m1190a(stringExtra6);
                                if (collectionM1190a != null && !collectionM1190a.isEmpty()) {
                                    bVarA2 = collectionM1190a.iterator().next();
                                }
                            } else {
                                bVarA2 = azVarA.a(stringExtra6, stringExtra7);
                            }
                            if (bVarA2 != null) {
                                if (intent.hasExtra(bd.y)) {
                                    bVarA2.e = intent.getStringExtra(bd.y);
                                }
                                if (intent.hasExtra(bd.z)) {
                                    bVarA2.f = intent.getStringExtra(bd.z);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        str4 = "open channel should be called first before update info, pkg=" + stringExtra5;
                    } else {
                        if ("android.intent.action.SCREEN_ON".equals(intent.getAction()) || "android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                            if (!"android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction()) && j() && fc.m835a()) {
                                    com.xiaomi.channel.commonutils.logger.b.m538a("enter falldown mode, stop alarm.");
                                    fc.a();
                                    return;
                                }
                                return;
                            }
                            if (j()) {
                                return;
                            }
                            com.xiaomi.channel.commonutils.logger.b.m538a("exit falldown mode, activate alarm.");
                            e();
                            if (m1152c() || m1153d()) {
                                return;
                            }
                            a(true);
                            return;
                        }
                        if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                            if (bg.a(getApplicationContext()).m1198a() && bg.a(getApplicationContext()).a() == 0) {
                                str4 = "register without being provisioned. " + intent.getStringExtra("mipush_app_package");
                            } else {
                                byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                                String stringExtra8 = intent.getStringExtra("mipush_app_package");
                                boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                                int intExtra = intent.getIntExtra("mipush_env_type", 1);
                                com.xiaomi.push.service.p.a(this).d(stringExtra8);
                                if (!booleanExtra || "com.xiaomi.xmsf".equals(getPackageName())) {
                                    a(byteArrayExtra, stringExtra8);
                                    return;
                                }
                                pVar = new ca(this, 14, intExtra, byteArrayExtra, stringExtra8);
                            }
                        } else {
                            if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                String stringExtra9 = intent.getStringExtra("mipush_app_package");
                                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                                boolean booleanExtra2 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                                if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                    com.xiaomi.push.service.p.a(this).a(stringExtra9);
                                    if (com.xiaomi.push.m.m1117a(getApplicationContext())) {
                                        aa.a(stringExtra9);
                                    }
                                }
                                a(stringExtra9, byteArrayExtra2, booleanExtra2);
                                return;
                            }
                            if (!bh.a.equals(intent.getAction())) {
                                if (bh.b.equals(intent.getAction())) {
                                    String stringExtra10 = intent.getStringExtra("data_cleared_pkg_name");
                                    if (TextUtils.isEmpty(stringExtra10)) {
                                        return;
                                    }
                                    try {
                                        sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                                        if (sharedPreferences != null) {
                                            try {
                                                string = sharedPreferences.getString(stringExtra10, null);
                                            } catch (Throwable th) {
                                                th = th;
                                                com.xiaomi.channel.commonutils.logger.b.m538a("Fail to get sp or appId : " + th);
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sharedPreferences = null;
                                    }
                                    if (!TextUtils.isEmpty(string)) {
                                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                        editorEdit.remove(stringExtra10);
                                        editorEdit.commit();
                                        if (af.m1164b((Context) this, stringExtra10)) {
                                            af.m1163b((Context) this, stringExtra10);
                                        }
                                        af.m1158a((Context) this, stringExtra10);
                                        if (m1152c()) {
                                            try {
                                                ab.a(this, ab.b(stringExtra10, string));
                                                com.xiaomi.channel.commonutils.logger.b.m538a("send app data cleared Message pkgName is : " + stringExtra10);
                                            } catch (gh e2) {
                                                com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e2);
                                                a(10, e2);
                                            }
                                        }
                                    }
                                    an.a((Context) this, stringExtra10);
                                    if (com.xiaomi.push.m.m1117a(getApplicationContext())) {
                                        aa.a(stringExtra10);
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                                    String stringExtra11 = intent.getStringExtra(bd.A);
                                    int intExtra2 = intent.getIntExtra(bd.B, -2);
                                    if (TextUtils.isEmpty(stringExtra11)) {
                                        return;
                                    }
                                    if (intExtra2 >= -1) {
                                        af.a(this, stringExtra11, intExtra2, intent.getIntExtra(bd.C, -1));
                                        return;
                                    } else {
                                        af.a(this, stringExtra11, intent.getStringExtra(bd.G), intent.getStringExtra(bd.H));
                                        return;
                                    }
                                }
                                if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                                    String stringExtra12 = intent.getStringExtra(bd.A);
                                    String stringExtra13 = intent.getStringExtra(bd.F);
                                    if (intent.hasExtra(bd.D)) {
                                        int intExtra3 = intent.getIntExtra(bd.D, 0);
                                        strB = com.xiaomi.push.bp.b(stringExtra12 + intExtra3);
                                        i4 = intExtra3;
                                        z2 = false;
                                    } else {
                                        strB = com.xiaomi.push.bp.b(stringExtra12);
                                    }
                                    if (TextUtils.isEmpty(stringExtra12) || !TextUtils.equals(stringExtra13, strB)) {
                                        str = "invalid notification for " + stringExtra12;
                                        com.xiaomi.channel.commonutils.logger.b.d(str);
                                        return;
                                    }
                                    if (z2) {
                                        af.m1163b((Context) this, stringExtra12);
                                        return;
                                    } else {
                                        af.b(this, stringExtra12, i4);
                                        return;
                                    }
                                }
                                if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                                    String stringExtra14 = intent.getStringExtra("mipush_app_package");
                                    if (!TextUtils.isEmpty(stringExtra14)) {
                                        com.xiaomi.push.service.p.a(this).b(stringExtra14);
                                    }
                                    if ("com.xiaomi.xmsf".equals(getPackageName())) {
                                        return;
                                    }
                                    a(19, (Exception) null);
                                    e();
                                    stopSelf();
                                    return;
                                }
                                if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                    String stringExtra15 = intent.getStringExtra("mipush_app_package");
                                    byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                                    String stringExtra16 = intent.getStringExtra("mipush_app_id");
                                    String stringExtra17 = intent.getStringExtra("mipush_app_token");
                                    if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                        com.xiaomi.push.service.p.a(this).c(stringExtra15);
                                    }
                                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                        com.xiaomi.push.service.p.a(this).e(stringExtra15);
                                        com.xiaomi.push.service.p.a(this).f(stringExtra15);
                                    }
                                    if (byteArrayExtra3 == null) {
                                        com.xiaomi.push.service.r.a(this, stringExtra15, byteArrayExtra3, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
                                        return;
                                    }
                                    com.xiaomi.push.service.r.b(stringExtra15, byteArrayExtra3);
                                    a(new com.xiaomi.push.service.q(this, stringExtra15, stringExtra16, stringExtra17, byteArrayExtra3));
                                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction()) && this.f842a == null) {
                                        this.f842a = new f();
                                        registerReceiver(this.f842a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                                    String stringExtra18 = intent.getStringExtra("mipush_app_package");
                                    byte[] byteArrayExtra4 = intent.getByteArrayExtra("mipush_payload");
                                    hu huVar = new hu();
                                    try {
                                        ja.a(huVar, byteArrayExtra4);
                                        ho.a(this).a(huVar, stringExtra18);
                                        return;
                                    } catch (jg e3) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e3);
                                        return;
                                    }
                                }
                                if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                                    com.xiaomi.channel.commonutils.logger.b.m538a("[Alarm] Service called on timer");
                                    if (!j()) {
                                        fc.a(false);
                                        if (m1140f()) {
                                            b(false);
                                        }
                                    } else if (fc.m835a()) {
                                        com.xiaomi.channel.commonutils.logger.b.m538a("enter falldown mode, stop alarm");
                                        fc.a();
                                    }
                                    a aVar = this.f841a;
                                    if (aVar != null) {
                                        aVar.a();
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                                    com.xiaomi.channel.commonutils.logger.b.m538a("Service called on check alive.");
                                    if (m1140f()) {
                                        b(false);
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                                    com.xiaomi.channel.commonutils.logger.b.m538a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                                    fc.a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
                                    return;
                                }
                                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                                    d();
                                    return;
                                }
                                if ("miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(intent.getAction())) {
                                    a(intent);
                                    return;
                                }
                                if ("com.xiaomi.xmsf.USE_INTELLIGENT_HB".equals(intent.getAction())) {
                                    if (intent.getExtras() == null || (i3 = intent.getExtras().getInt("effectivePeriod", 0)) <= 0 || i3 > 604800) {
                                        return;
                                    }
                                    com.xiaomi.push.service.i.a(getApplicationContext()).a(i3);
                                    return;
                                }
                                if ("action_cr_config".equals(intent.getAction())) {
                                    boolean booleanExtra3 = intent.getBooleanExtra("action_cr_event_switch", false);
                                    long longExtra = intent.getLongExtra("action_cr_event_frequency", 86400L);
                                    boolean booleanExtra4 = intent.getBooleanExtra("action_cr_perf_switch", false);
                                    long longExtra2 = intent.getLongExtra("action_cr_perf_frequency", 86400L);
                                    boolean booleanExtra5 = intent.getBooleanExtra("action_cr_event_en", true);
                                    long longExtra3 = intent.getLongExtra("action_cr_max_file_size", 1048576L);
                                    Config configBuild = Config.getBuilder().setEventUploadSwitchOpen(booleanExtra3).setEventUploadFrequency(longExtra).setPerfUploadSwitchOpen(booleanExtra4).setPerfUploadFrequency(longExtra2).setAESKey(com.xiaomi.push.bu.a(getApplicationContext())).setEventEncrypted(booleanExtra5).setMaxFileLength(longExtra3).build(getApplicationContext());
                                    if ("com.xiaomi.xmsf".equals(getPackageName()) || longExtra <= 0 || longExtra2 <= 0 || longExtra3 <= 0) {
                                        return;
                                    }
                                    ev.a(getApplicationContext(), configBuild);
                                    return;
                                }
                                if (!"action_help_ping".equals(intent.getAction())) {
                                    if ("action_aw_app_logic".equals(intent.getAction())) {
                                        e(intent);
                                        return;
                                    }
                                    return;
                                }
                                boolean booleanExtra6 = intent.getBooleanExtra("extra_help_ping_switch", false);
                                int intExtra4 = intent.getIntExtra("extra_help_ping_frequency", 0);
                                if (intExtra4 >= 0 && intExtra4 < 30) {
                                    com.xiaomi.channel.commonutils.logger.b.c("aw_ping: frquency need > 30s.");
                                    intExtra4 = 30;
                                }
                                boolean z3 = intExtra4 >= 0 ? booleanExtra6 : false;
                                com.xiaomi.channel.commonutils.logger.b.m538a("aw_ping: receive a aw_ping message. switch: " + z3 + " frequency: " + intExtra4);
                                if (!z3 || intExtra4 <= 0 || "com.xiaomi.xmsf".equals(getPackageName())) {
                                    return;
                                }
                                a(intent, intExtra4);
                                return;
                            }
                            String stringExtra19 = intent.getStringExtra("uninstall_pkg_name");
                            if (stringExtra19 == null || TextUtils.isEmpty(stringExtra19.trim())) {
                                return;
                            }
                            try {
                                PackageInfo packageInfo = getPackageManager().getPackageInfo(stringExtra19, 0);
                                if (packageInfo == null || packageInfo.applicationInfo == null || !com.xiaomi.push.j.m1086a(packageInfo.applicationInfo.uid)) {
                                    z2 = false;
                                } else {
                                    com.xiaomi.channel.commonutils.logger.b.m538a("xspace's app fake uninstalled " + stringExtra19);
                                }
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                            if (!"com.xiaomi.channel".equals(stringExtra19) || az.a().m1190a("1").isEmpty() || !z2) {
                                SharedPreferences sharedPreferences2 = getSharedPreferences("pref_registered_pkg_names", 0);
                                String string2 = sharedPreferences2.getString(stringExtra19, null);
                                if (TextUtils.isEmpty(string2) || !z2) {
                                    return;
                                }
                                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                                editorEdit2.remove(stringExtra19);
                                editorEdit2.commit();
                                if (af.m1164b((Context) this, stringExtra19)) {
                                    af.m1163b((Context) this, stringExtra19);
                                }
                                af.m1158a((Context) this, stringExtra19);
                                if (!m1152c() || string2 == null) {
                                    return;
                                }
                                try {
                                    ab.a(this, ab.a(stringExtra19, string2));
                                    com.xiaomi.channel.commonutils.logger.b.m538a("uninstall " + stringExtra19 + " msg sent");
                                    return;
                                } catch (gh e4) {
                                    com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e4.getMessage());
                                    a(10, e4);
                                    return;
                                }
                            }
                            a("1", 0);
                            str4 = "close the miliao channel as the app is uninstalled.";
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.m538a(str4);
                    return;
                }
                String stringExtra20 = intent.getStringExtra(bd.s);
                String stringExtra21 = intent.getStringExtra(bd.p);
                if (stringExtra20 == null) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.m538a("request reset connection from chid = " + stringExtra20);
                az.b bVarA3 = az.a().a(stringExtra20, stringExtra21);
                if (bVarA3 == null || !bVarA3.h.equals(intent.getStringExtra(bd.w)) || bVarA3.f914a != az.c.binded) {
                    return;
                }
                fw fwVarM1144a = m1144a();
                if (fwVarM1144a != null && fwVarM1144a.a(SystemClock.elapsedRealtime() - 15000)) {
                    return;
                } else {
                    pVar = new q();
                }
                c(pVar);
                return;
            }
            gn gnVarA2 = a(new gp(intent.getBundleExtra("ext_packet")), intent.getStringExtra(bd.A), intent.getStringExtra(bd.E));
            if (gnVarA2 == null) {
                return;
            } else {
                bmVar = new bm(this, fl.a(gnVarA2, azVarA.a(gnVarA2.k(), gnVarA2.m()).h));
            }
        }
        c(bmVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!m1147a()) {
            fc.a();
        } else {
            if (fc.m835a()) {
                return;
            }
            fc.a(true);
        }
    }

    private void e(Intent intent) {
        int i2;
        try {
            el.a(getApplicationContext()).a(new bf());
            String stringExtra = intent.getStringExtra("mipush_app_package");
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra == null) {
                return;
            }
            ip ipVar = new ip();
            ja.a(ipVar, byteArrayExtra);
            String strB = ipVar.b();
            Map<String, String> mapM1036a = ipVar.m1036a();
            if (mapM1036a != null) {
                String str = mapM1036a.get("extra_help_aw_info");
                String str2 = mapM1036a.get("extra_aw_app_online_cmd");
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    i2 = Integer.parseInt(str2);
                } catch (NumberFormatException unused) {
                    i2 = 0;
                }
                if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(strB) || TextUtils.isEmpty(str)) {
                    return;
                }
                el.a(getApplicationContext()).a(this, str, i2, stringExtra, strB);
            }
        } catch (jg e2) {
            com.xiaomi.channel.commonutils.logger.b.d("aw_logic: translate fail. " + e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public static boolean m1139e() {
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        String str;
        fw fwVar = this.f838a;
        if (fwVar == null || !fwVar.m867b()) {
            fw fwVar2 = this.f838a;
            if (fwVar2 == null || !fwVar2.m868c()) {
                this.f839a.b(com.xiaomi.push.bk.m644a((Context) this));
                g();
                if (this.f838a == null) {
                    az.a().a(this);
                    c(false);
                    return;
                }
                return;
            }
            str = "try to connect while is connected.";
        } else {
            str = "try to connect while connecting.";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    private boolean m1140f() {
        if (SystemClock.elapsedRealtime() - this.f834a < 30000) {
            return false;
        }
        return com.xiaomi.push.bk.d(this);
    }

    private void g() {
        try {
            this.f837a.a(this.f840a, new cd(this));
            this.f837a.e();
            this.f838a = this.f837a;
        } catch (gh e2) {
            com.xiaomi.channel.commonutils.logger.b.a("fail to create Slim connection", e2);
            this.f837a.b(3, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g, reason: collision with other method in class */
    public boolean m1141g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.Secure.getInt(getContentResolver(), "EXTREME_POWER_MODE_ENABLE", 0) == 1;
    }

    private void h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: collision with other method in class */
    public boolean m1142h() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    private void i() {
        synchronized (this.f852a) {
            this.f852a.clear();
        }
    }

    /* JADX INFO: renamed from: i, reason: collision with other method in class */
    private boolean m1143i() {
        return "com.xiaomi.xmsf".equals(getPackageName()) || !com.xiaomi.push.service.p.a(this).m1235b(getPackageName());
    }

    private boolean j() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && k() && !com.xiaomi.push.j.m1090b((Context) this) && !com.xiaomi.push.j.m1087a(getApplicationContext());
    }

    private boolean k() {
        int iIntValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i2 = this.a;
        int i3 = this.f855b;
        if (i2 > i3) {
            if (iIntValue >= i2 || iIntValue < i3) {
                return true;
            }
        } else if (i2 < i3 && iIntValue >= i2 && iIntValue < i3) {
            return true;
        }
        return false;
    }

    private boolean l() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return at.a(this).a(hv.ForegroundServiceSwitch.a(), false);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public fw m1144a() {
        return this.f838a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.service.f m1145a() {
        return new com.xiaomi.push.service.f();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m1146a() {
        if (SystemClock.elapsedRealtime() - this.f834a >= gc.a() && com.xiaomi.push.bk.d(this)) {
            b(true);
        }
    }

    public void a(int i2) {
        this.f849a.a(i2);
    }

    public void a(int i2, Exception exc) {
        StringBuilder sb = new StringBuilder("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        fw fwVar = this.f838a;
        sb.append(fwVar == null ? null : Integer.valueOf(fwVar.hashCode()));
        com.xiaomi.channel.commonutils.logger.b.m538a(sb.toString());
        fw fwVar2 = this.f838a;
        if (fwVar2 != null) {
            fwVar2.b(i2, exc);
            this.f838a = null;
        }
        a(7);
        a(4);
        az.a().a(this, i2);
    }

    public void a(fl flVar) throws gh {
        fw fwVar = this.f838a;
        if (fwVar == null) {
            throw new gh("try send msg while connection is null.");
        }
        fwVar.b(flVar);
    }

    @Override // com.xiaomi.push.fz
    public void a(fw fwVar) {
        com.xiaomi.channel.commonutils.logger.b.c("begin to connect...");
        hi.a().a(fwVar);
    }

    @Override // com.xiaomi.push.fz
    public void a(fw fwVar, int i2, Exception exc) {
        hi.a().a(fwVar, i2, exc);
        if (j()) {
            return;
        }
        a(false);
    }

    @Override // com.xiaomi.push.fz
    public void a(fw fwVar, Exception exc) {
        hi.a().a(fwVar, exc);
        c(false);
        if (j()) {
            return;
        }
        a(false);
    }

    public void a(j jVar) {
        a(jVar, 0L);
    }

    public void a(j jVar, long j2) {
        try {
            this.f849a.a(jVar, j2);
        } catch (IllegalStateException e2) {
            com.xiaomi.channel.commonutils.logger.b.m538a("can't execute job err = " + e2.getMessage());
        }
    }

    public void a(n nVar) {
        synchronized (this.f852a) {
            this.f852a.add(nVar);
        }
    }

    public void a(az.b bVar) {
        if (bVar != null) {
            long jA = bVar.a();
            com.xiaomi.channel.commonutils.logger.b.m538a("schedule rebind job in " + (jA / 1000));
            a(new b(bVar), jA);
        }
    }

    public void a(String str, String str2, int i2, String str3, String str4) {
        az.b bVarA = az.a().a(str, str2);
        if (bVarA != null) {
            a(new s(bVarA, i2, str4, str3));
        }
        az.a().m1194a(str, str2);
    }

    void a(String str, byte[] bArr, boolean z) {
        Collection<az.b> collectionM1190a = az.a().m1190a("5");
        if (collectionM1190a.isEmpty()) {
            if (!z) {
                return;
            }
        } else if (collectionM1190a.iterator().next().f914a == az.c.binded) {
            a(new cb(this, 4, str, bArr));
            return;
        } else if (!z) {
            return;
        }
        com.xiaomi.push.service.r.b(str, bArr);
    }

    public void a(boolean z) {
        this.f847a.a(z);
    }

    public void a(byte[] bArr, String str) {
        if (bArr == null) {
            com.xiaomi.push.service.r.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
            com.xiaomi.channel.commonutils.logger.b.m538a("register request without payload");
            return;
        }
        im imVar = new im();
        try {
            ja.a(imVar, bArr);
            if (imVar.f623a == hq.Registration) {
                iq iqVar = new iq();
                try {
                    ja.a(iqVar, imVar.m1026a());
                    com.xiaomi.push.service.r.a(imVar.b(), bArr);
                    a(new com.xiaomi.push.service.q(this, imVar.b(), iqVar.b(), iqVar.c(), bArr));
                    ew.a(getApplicationContext()).a(imVar.b(), "E100003", iqVar.a(), 6002, null);
                } catch (jg e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("app register error. " + e2);
                    com.xiaomi.push.service.r.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data action error.");
                }
            } else {
                com.xiaomi.push.service.r.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " registration action required.");
                com.xiaomi.channel.commonutils.logger.b.m538a("register request with invalid payload");
            }
        } catch (jg e3) {
            com.xiaomi.channel.commonutils.logger.b.d("app register fail. " + e3);
            com.xiaomi.push.service.r.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data container error.");
        }
    }

    public void a(fl[] flVarArr) throws gh {
        fw fwVar = this.f838a;
        if (fwVar == null) {
            throw new gh("try send msg while connection is null.");
        }
        fwVar.a(flVarArr);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1147a() {
        boolean zB = com.xiaomi.push.bk.b(this);
        boolean z = az.a().m1188a() > 0;
        boolean z2 = !m1151b();
        boolean zM1143i = m1143i();
        boolean z3 = !m1142h();
        boolean z4 = !m1141g();
        boolean z5 = zB && z && z2 && zM1143i && z3 && z4;
        if (!z5) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;!eps=%s", Boolean.valueOf(zB), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(zM1143i), Boolean.valueOf(z3), Boolean.valueOf(z4)));
        }
        return z5;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1148a(int i2) {
        return this.f849a.m1222a(i2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public com.xiaomi.push.service.f m1149b() {
        return this.f848a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    void m1150b() {
        com.xiaomi.push.service.i.a(getApplicationContext()).m1219d();
        Iterator it = new ArrayList(this.f852a).iterator();
        while (it.hasNext()) {
            ((n) it.next()).mo949a();
        }
    }

    @Override // com.xiaomi.push.fz
    public void b(fw fwVar) {
        hi.a().b(fwVar);
        c(true);
        this.f847a.m1200a();
        if (!fc.m835a() && !j()) {
            com.xiaomi.channel.commonutils.logger.b.m538a("reconnection successful, reactivate alarm.");
            fc.a(true);
        }
        Iterator<az.b> it = az.a().m1189a().iterator();
        while (it.hasNext()) {
            a(new b(it.next()));
        }
        if (this.f854a || !com.xiaomi.push.m.m1117a(getApplicationContext())) {
            return;
        }
        com.xiaomi.push.am.a(getApplicationContext()).a(new ce(this));
    }

    public void b(j jVar) {
        this.f849a.a(jVar.a, jVar);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1151b() {
        try {
            Class<?> clsA = com.xiaomi.push.w.a(this, "miui.os.Build");
            return clsA.getField("IS_CM_CUSTOMIZATION_TEST").getBoolean(null) || clsA.getField("IS_CU_CUSTOMIZATION_TEST").getBoolean(null) || clsA.getField("IS_CT_CUSTOMIZATION_TEST").getBoolean(null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m1152c() {
        fw fwVar = this.f838a;
        return fwVar != null && fwVar.m868c();
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m1153d() {
        fw fwVar = this.f838a;
        return fwVar != null && fwVar.m867b();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f836a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] strArrSplit;
        super.onCreate();
        com.xiaomi.channel.commonutils.logger.b.a(getApplicationContext());
        com.xiaomi.push.w.m1239a((Context) this);
        com.xiaomi.push.service.n nVarM1231a = com.xiaomi.push.service.o.m1231a((Context) this);
        if (nVarM1231a != null) {
            com.xiaomi.push.af.a(nVarM1231a.a);
        }
        bz bzVar = null;
        if (com.xiaomi.push.m.m1117a(getApplicationContext())) {
            HandlerThread handlerThread = new HandlerThread("hb-alarm");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.f841a = new a(this, bzVar);
            registerReceiver(this.f841a, new IntentFilter(bd.o), null, handler);
            b = true;
            handler.post(new cf(this));
        }
        this.f836a = new Messenger(new cg(this));
        be.a(this);
        ch chVar = new ch(this, null, 5222, "xiaomi.com", null);
        this.f839a = chVar;
        chVar.a(true);
        this.f837a = new fs(this, this.f839a);
        this.f848a = m1145a();
        fc.a(this);
        this.f837a.a(this);
        this.f846a = new ax(this);
        this.f847a = new bj(this);
        new com.xiaomi.push.service.g().a();
        hi.m942a().a(this);
        this.f849a = new com.xiaomi.push.service.j("Connection Controller Thread");
        az azVarA = az.a();
        azVarA.b();
        azVarA.a(new ci(this));
        if (l()) {
            h();
        }
        ho.a(this).a(new com.xiaomi.push.service.l(this), "UPLOADER_PUSH_CHANNEL");
        a(new hl(this));
        a(new bx(this));
        if (com.xiaomi.push.m.m1117a((Context) this)) {
            a(new ay());
        }
        a(new h());
        this.f853a.add(bq.a(this));
        if (m1143i()) {
            this.f842a = new f();
            registerReceiver(this.f842a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        if (com.xiaomi.push.m.m1117a(getApplicationContext())) {
            this.f845a = new t();
            registerReceiver(this.f845a, new IntentFilter("miui.net.wifi.DIGEST_INFORMATION_CHANGED"), "miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO", null);
            k kVar = new k();
            this.f843a = kVar;
            registerReceiver(kVar, new IntentFilter("com.xiaomi.xmsf.USE_INTELLIGENT_HB"), "com.xiaomi.xmsf.permission.INTELLIGENT_HB", null);
        }
        com.xiaomi.push.service.i.a(getApplicationContext()).m1215a();
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.Secure.getUriFor("EXTREME_POWER_MODE_ENABLE");
            if (uriFor != null) {
                this.f835a = new cj(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f835a);
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("register observer err:" + th.getMessage());
                }
            }
            Uri uriFor2 = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor2 != null) {
                this.f856b = new ck(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor2, false, this.f856b);
                } catch (Throwable th2) {
                    com.xiaomi.channel.commonutils.logger.b.d("register super-power-mode observer err:" + th2.getMessage());
                }
            }
            int[] iArrM1136a = m1136a();
            if (iArrM1136a != null) {
                this.f844a = new r();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                registerReceiver(this.f844a, intentFilter);
                this.a = iArrM1136a[0];
                this.f855b = iArrM1136a[1];
                com.xiaomi.channel.commonutils.logger.b.m538a("falldown initialized: " + this.a + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f855b);
            }
        }
        String str = "";
        if (nVarM1231a != null) {
            try {
                if (!TextUtils.isEmpty(nVarM1231a.f983a) && (strArrSplit = nVarM1231a.f983a.split("@")) != null && strArrSplit.length > 0) {
                    str = strArrSplit[0];
                }
            } catch (Exception unused) {
            }
        }
        df.m714a((Context) this);
        com.xiaomi.channel.commonutils.logger.b.e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", vc=" + com.xiaomi.push.g.a(getApplicationContext(), getPackageName()) + ", uuid=" + str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        f fVar = this.f842a;
        if (fVar != null) {
            a(fVar);
            this.f842a = null;
        }
        t tVar = this.f845a;
        if (tVar != null) {
            a(tVar);
            this.f845a = null;
        }
        k kVar = this.f843a;
        if (kVar != null) {
            a(kVar);
            this.f843a = null;
        }
        r rVar = this.f844a;
        if (rVar != null) {
            a(rVar);
            this.f844a = null;
        }
        a aVar = this.f841a;
        if (aVar != null) {
            a(aVar);
            this.f841a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f835a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f835a);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m538a("unregister observer err:" + th.getMessage());
            }
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f856b != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f856b);
            } catch (Throwable th2) {
                com.xiaomi.channel.commonutils.logger.b.d("unregister super-power-mode err:" + th2.getMessage());
            }
        }
        this.f853a.clear();
        this.f849a.m1223b();
        a(new cc(this, 2));
        a(new l());
        az.a().b();
        az.a().a(this, 15);
        az.a().m1192a();
        this.f837a.b(this);
        bo.a().m1206a();
        fc.a();
        i();
        super.onDestroy();
        com.xiaomi.channel.commonutils.logger.b.m538a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        i iVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            com.xiaomi.channel.commonutils.logger.b.d("onStart() with intent NULL");
        } else {
            com.xiaomi.channel.commonutils.logger.b.m538a(String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), intent.getStringExtra(bd.s), intent.getStringExtra(bd.A), intent.getStringExtra("mipush_app_package")));
        }
        if (intent != null && intent.getAction() != null) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f849a.m1221a()) {
                    com.xiaomi.channel.commonutils.logger.b.d("ERROR, the job controller is blocked.");
                    az.a().a(this, 14);
                    stopSelf();
                } else {
                    iVar = new i(intent);
                    a(iVar);
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                iVar = new i(intent);
                a(iVar);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 50) {
            com.xiaomi.channel.commonutils.logger.b.c("[Prefs] spend " + jCurrentTimeMillis2 + " ms, too more times.");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        onStart(intent, i3);
        return 1;
    }
}
