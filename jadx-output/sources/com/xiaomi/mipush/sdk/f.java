package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.hv;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class f implements AbstractPushManager {
    private static volatile f a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f67a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PushConfiguration f68a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f70a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<e, AbstractPushManager> f69a = new HashMap();

    private f(Context context) {
        this.f67a = context.getApplicationContext();
    }

    public static f a(Context context) {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = new f(context);
                }
            }
        }
        return a;
    }

    private void a() {
        AbstractPushManager abstractPushManagerA;
        AbstractPushManager abstractPushManagerA2;
        AbstractPushManager abstractPushManagerA3;
        AbstractPushManager abstractPushManagerA4;
        PushConfiguration pushConfiguration = this.f68a;
        if (pushConfiguration != null) {
            if (pushConfiguration.getOpenHmsPush()) {
                StringBuilder sb = new StringBuilder("ASSEMBLE_PUSH : ");
                sb.append(" HW user switch : " + this.f68a.getOpenHmsPush() + " HW online switch : " + i.m602a(this.f67a, e.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + ag.HUAWEI.equals(n.a(this.f67a)));
                com.xiaomi.channel.commonutils.logger.b.m538a(sb.toString());
            }
            if (this.f68a.getOpenHmsPush() && i.m602a(this.f67a, e.ASSEMBLE_PUSH_HUAWEI) && ag.HUAWEI.equals(n.a(this.f67a))) {
                if (!m597a(e.ASSEMBLE_PUSH_HUAWEI)) {
                    a(e.ASSEMBLE_PUSH_HUAWEI, ak.a(this.f67a, e.ASSEMBLE_PUSH_HUAWEI));
                }
                com.xiaomi.channel.commonutils.logger.b.c("hw manager add to list");
            } else if (m597a(e.ASSEMBLE_PUSH_HUAWEI) && (abstractPushManagerA = a(e.ASSEMBLE_PUSH_HUAWEI)) != null) {
                m596a(e.ASSEMBLE_PUSH_HUAWEI);
                abstractPushManagerA.unregister();
            }
            if (this.f68a.getOpenFCMPush()) {
                StringBuilder sb2 = new StringBuilder("ASSEMBLE_PUSH : ");
                sb2.append(" FCM user switch : " + this.f68a.getOpenFCMPush() + " FCM online switch : " + i.m602a(this.f67a, e.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + n.m605a(this.f67a));
                com.xiaomi.channel.commonutils.logger.b.m538a(sb2.toString());
            }
            if (this.f68a.getOpenFCMPush() && i.m602a(this.f67a, e.ASSEMBLE_PUSH_FCM) && n.m605a(this.f67a)) {
                if (!m597a(e.ASSEMBLE_PUSH_FCM)) {
                    a(e.ASSEMBLE_PUSH_FCM, ak.a(this.f67a, e.ASSEMBLE_PUSH_FCM));
                }
                com.xiaomi.channel.commonutils.logger.b.c("fcm manager add to list");
            } else if (m597a(e.ASSEMBLE_PUSH_FCM) && (abstractPushManagerA2 = a(e.ASSEMBLE_PUSH_FCM)) != null) {
                m596a(e.ASSEMBLE_PUSH_FCM);
                abstractPushManagerA2.unregister();
            }
            if (this.f68a.getOpenCOSPush()) {
                StringBuilder sb3 = new StringBuilder("ASSEMBLE_PUSH : ");
                sb3.append(" COS user switch : " + this.f68a.getOpenCOSPush() + " COS online switch : " + i.m602a(this.f67a, e.ASSEMBLE_PUSH_COS) + " COS isSupport : " + n.b(this.f67a));
                com.xiaomi.channel.commonutils.logger.b.m538a(sb3.toString());
            }
            if (this.f68a.getOpenCOSPush() && i.m602a(this.f67a, e.ASSEMBLE_PUSH_COS) && n.b(this.f67a)) {
                a(e.ASSEMBLE_PUSH_COS, ak.a(this.f67a, e.ASSEMBLE_PUSH_COS));
            } else if (m597a(e.ASSEMBLE_PUSH_COS) && (abstractPushManagerA3 = a(e.ASSEMBLE_PUSH_COS)) != null) {
                m596a(e.ASSEMBLE_PUSH_COS);
                abstractPushManagerA3.unregister();
            }
            if (this.f68a.getOpenFTOSPush() && i.m602a(this.f67a, e.ASSEMBLE_PUSH_FTOS) && n.c(this.f67a)) {
                a(e.ASSEMBLE_PUSH_FTOS, ak.a(this.f67a, e.ASSEMBLE_PUSH_FTOS));
            } else {
                if (!m597a(e.ASSEMBLE_PUSH_FTOS) || (abstractPushManagerA4 = a(e.ASSEMBLE_PUSH_FTOS)) == null) {
                    return;
                }
                m596a(e.ASSEMBLE_PUSH_FTOS);
                abstractPushManagerA4.unregister();
            }
        }
    }

    public AbstractPushManager a(e eVar) {
        return this.f69a.get(eVar);
    }

    public void a(PushConfiguration pushConfiguration) {
        this.f68a = pushConfiguration;
        this.f70a = com.xiaomi.push.service.at.a(this.f67a).a(hv.AggregatePushSwitch.a(), true);
        if (this.f68a.getOpenHmsPush() || this.f68a.getOpenFCMPush() || this.f68a.getOpenCOSPush()) {
            com.xiaomi.push.service.at.a(this.f67a).a(new g(this, 101, "assemblePush"));
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m596a(e eVar) {
        this.f69a.remove(eVar);
    }

    public void a(e eVar, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f69a.containsKey(eVar)) {
                this.f69a.remove(eVar);
            }
            this.f69a.put(eVar, abstractPushManager);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m597a(e eVar) {
        return this.f69a.containsKey(eVar);
    }

    public boolean b(e eVar) {
        int i = h.a[eVar.ordinal()];
        boolean openCOSPush = false;
        if (i == 1) {
            PushConfiguration pushConfiguration = this.f68a;
            if (pushConfiguration != null) {
                return pushConfiguration.getOpenHmsPush();
            }
            return false;
        }
        if (i == 2) {
            PushConfiguration pushConfiguration2 = this.f68a;
            if (pushConfiguration2 != null) {
                return pushConfiguration2.getOpenFCMPush();
            }
            return false;
        }
        if (i == 3) {
            PushConfiguration pushConfiguration3 = this.f68a;
            if (pushConfiguration3 != null) {
                openCOSPush = pushConfiguration3.getOpenCOSPush();
            }
        } else if (i != 4) {
            return false;
        }
        PushConfiguration pushConfiguration4 = this.f68a;
        return pushConfiguration4 != null ? pushConfiguration4.getOpenFTOSPush() : openCOSPush;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : assemble push register");
        if (this.f69a.size() <= 0) {
            a();
        }
        if (this.f69a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f69a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            i.m599a(this.f67a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        com.xiaomi.channel.commonutils.logger.b.m538a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f69a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f69a.clear();
    }
}
