package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import com.lzy.okgo.OkGo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class az {
    private static az a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, HashMap<String, b>> f907a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f906a = new ArrayList();

    public interface a {
        void a();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Context f908a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Messenger f910a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService f912a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public f f915a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f916a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f918a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f919b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        c f914a = c.unbind;
        private int a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<a> f917a = new ArrayList();
        c b = null;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f920b = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService.c f911a = new XMPushService.c(this);

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        IBinder.DeathRecipient f909a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final C0046b f913a = new C0046b();

        public interface a {
            void a(c cVar, c cVar2, int i);
        }

        /* JADX INFO: renamed from: com.xiaomi.push.service.az$b$b, reason: collision with other inner class name */
        class C0046b extends XMPushService.j {

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            String f921a;
            int b;

            /* JADX INFO: renamed from: b, reason: collision with other field name */
            String f922b;
            int c;

            public C0046b() {
                super(0);
            }

            public XMPushService.j a(int i, int i2, String str, String str2) {
                this.b = i;
                this.c = i2;
                this.f922b = str2;
                this.f921a = str;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* JADX INFO: renamed from: a */
            public void mo917a() {
                if (b.this.a(this.b, this.c, this.f922b)) {
                    b.this.a(this.b, this.c, this.f921a, this.f922b);
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.b(" ignore notify client :" + b.this.g);
            }
        }

        class c implements IBinder.DeathRecipient {
            final Messenger a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            final b f923a;

            c(b bVar, Messenger messenger) {
                this.f923a = bVar;
                this.a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                com.xiaomi.channel.commonutils.logger.b.b("peer died, chid = " + this.f923a.g);
                b.this.f912a.a(new bb(this, 0), 0L);
                if ("9".equals(this.f923a.g) && "com.xiaomi.xmsf".equals(b.this.f912a.getPackageName())) {
                    b.this.f912a.a(new bc(this, 0), OkGo.DEFAULT_MILLISECONDS);
                }
            }
        }

        public b() {
        }

        public b(XMPushService xMPushService) {
            this.f912a = xMPushService;
            a(new ba(this));
        }

        public static String a(String str) {
            int iLastIndexOf;
            return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf("/")) == -1) ? "" : str.substring(iLastIndexOf + 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2, String str, String str2) {
            c cVar = this.f914a;
            this.b = cVar;
            if (i == 2) {
                this.f915a.a(this.f908a, this, i2);
                return;
            }
            if (i == 3) {
                this.f915a.a(this.f908a, this, str2, str);
                return;
            }
            if (i == 1) {
                boolean z = cVar == c.binded;
                if (!z && "wait".equals(str2)) {
                    this.a++;
                } else if (z) {
                    this.a = 0;
                    if (this.f910a != null) {
                        try {
                            this.f910a.send(Message.obtain(null, 16, this.f912a.f836a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f915a.a(this.f912a, this, z, i2, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2, String str) {
            boolean z;
            StringBuilder sb;
            c cVar = this.b;
            if (cVar == null || !(z = this.f920b)) {
                return true;
            }
            if (cVar == this.f914a) {
                sb = new StringBuilder(" status recovered, don't notify client:");
            } else {
                if (this.f910a != null && z) {
                    com.xiaomi.channel.commonutils.logger.b.b("Peer alive notify status to client:" + this.g);
                    return true;
                }
                sb = new StringBuilder("peer died, ignore notify ");
            }
            sb.append(this.g);
            com.xiaomi.channel.commonutils.logger.b.b(sb.toString());
            return false;
        }

        private boolean b(int i, int i2, String str) {
            if (i == 1) {
                return (this.f914a == c.binded || !this.f912a.m1152c() || i2 == 21 || (i2 == 7 && "wait".equals(str))) ? false : true;
            }
            if (i == 2) {
                return this.f912a.m1152c();
            }
            if (i != 3) {
                return false;
            }
            return !"wait".equals(str);
        }

        public long a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((long) ((this.a + 1) * 15))) * 1000;
        }

        public String a(int i) {
            if (i == 1) {
                return "OPEN";
            }
            if (i != 2) {
                return i != 3 ? EnvironmentCompat.MEDIA_UNKNOWN : "KICK";
            }
            return "CLOSE";
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        void m1196a() {
            try {
                Messenger messenger = this.f910a;
                if (messenger != null && this.f909a != null) {
                    messenger.getBinder().unlinkToDeath(this.f909a, 0);
                }
            } catch (Exception unused) {
            }
            this.b = null;
        }

        void a(Messenger messenger) {
            m1196a();
            try {
                if (messenger != null) {
                    this.f910a = messenger;
                    this.f920b = true;
                    this.f909a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f909a, 0);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.b("peer linked with old sdk chid = " + this.g);
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.b("peer linkToDeath err: " + e.getMessage());
                this.f910a = null;
                this.f920b = false;
            }
        }

        public void a(a aVar) {
            synchronized (this.f917a) {
                this.f917a.add(aVar);
            }
        }

        public void a(c cVar, int i, int i2, String str, String str2) {
            boolean z;
            synchronized (this.f917a) {
                Iterator<a> it = this.f917a.iterator();
                while (it.hasNext()) {
                    it.next().a(this.f914a, cVar, i2);
                }
            }
            c cVar2 = this.f914a;
            int i3 = 0;
            if (cVar2 != cVar) {
                com.xiaomi.channel.commonutils.logger.b.m538a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, a(i), bd.a(i2), str, str2, this.g));
                this.f914a = cVar;
            }
            if (this.f915a == null) {
                com.xiaomi.channel.commonutils.logger.b.d("status changed while the client dispatcher is missing");
                return;
            }
            if (cVar == c.binding) {
                return;
            }
            if (this.b != null && (z = this.f920b)) {
                i3 = (this.f910a == null || !z) ? 10100 : 1000;
            }
            this.f912a.b(this.f913a);
            if (b(i, i2, str2)) {
                a(i, i2, str, str2);
            } else {
                this.f912a.a(this.f913a.a(i, i2, str, str2), i3);
            }
        }

        public void b(a aVar) {
            synchronized (this.f917a) {
                this.f917a.remove(aVar);
            }
        }
    }

    public enum c {
        unbind,
        binding,
        binded
    }

    private az() {
    }

    public static synchronized az a() {
        if (a == null) {
            a = new az();
        }
        return a;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("@");
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized int m1188a() {
        return this.f907a.size();
    }

    public synchronized b a(String str, String str2) {
        HashMap<String, b> map = this.f907a.get(str);
        if (map == null) {
            return null;
        }
        return map.get(a(str2));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<b> m1189a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        Iterator<HashMap<String, b>> it = this.f907a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<b> m1190a(String str) {
        if (this.f907a.containsKey(str)) {
            return ((HashMap) this.f907a.get(str).clone()).values();
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<String> m1191a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<HashMap<String, b>> it = this.f907a.values().iterator();
        while (it.hasNext()) {
            for (b bVar : it.next().values()) {
                if (str.equals(bVar.f916a)) {
                    arrayList.add(bVar.g);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m1192a() {
        Iterator<b> it = m1189a().iterator();
        while (it.hasNext()) {
            it.next().m1196a();
        }
        this.f907a.clear();
    }

    public synchronized void a(Context context) {
        Iterator<HashMap<String, b>> it = this.f907a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(Context context, int i) {
        Iterator<HashMap<String, b>> it = this.f907a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(a aVar) {
        this.f906a.add(aVar);
    }

    public synchronized void a(b bVar) {
        HashMap<String, b> map = this.f907a.get(bVar.g);
        if (map == null) {
            map = new HashMap<>();
            this.f907a.put(bVar.g, map);
        }
        map.put(a(bVar.f919b), bVar);
        Iterator<a> it = this.f906a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m1193a(String str) {
        HashMap<String, b> map = this.f907a.get(str);
        if (map != null) {
            Iterator<b> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().m1196a();
            }
            map.clear();
            this.f907a.remove(str);
        }
        Iterator<a> it2 = this.f906a.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m1194a(String str, String str2) {
        HashMap<String, b> map = this.f907a.get(str);
        if (map != null) {
            b bVar = map.get(a(str2));
            if (bVar != null) {
                bVar.m1196a();
            }
            map.remove(a(str2));
            if (map.isEmpty()) {
                this.f907a.remove(str);
            }
        }
        Iterator<a> it = this.f906a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public synchronized void b() {
        this.f906a.clear();
    }
}
