package com.xiaomi.push;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class fs extends gd {
    private fn a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fo f374a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread f375a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f376a;

    public fs(XMPushService xMPushService, fx fxVar) {
        super(xMPushService, fxVar);
    }

    private fl a(boolean z) {
        fr frVar = new fr();
        if (z) {
            frVar.a("1");
        }
        byte[] bArrM948a = hk.m948a();
        if (bArrM948a != null) {
            ef.j jVar = new ef.j();
            jVar.a(a.a(bArrM948a));
            frVar.a(jVar.a(), (String) null);
        }
        return frVar;
    }

    private void h() throws gh {
        try {
            this.a = new fn(this.f406a.getInputStream(), this);
            this.f374a = new fo(this.f406a.getOutputStream(), this);
            ft ftVar = new ft(this, "Blob Reader (" + this.b + ")");
            this.f375a = ftVar;
            ftVar.start();
        } catch (Exception e) {
            throw new gh("Error to init reader and writer", e);
        }
    }

    @Override // com.xiaomi.push.gd
    /* JADX INFO: renamed from: a */
    protected synchronized void mo916a() {
        h();
        this.f374a.a();
    }

    @Override // com.xiaomi.push.gd
    protected synchronized void a(int i, Exception exc) {
        fn fnVar = this.a;
        if (fnVar != null) {
            fnVar.b();
            this.a = null;
        }
        fo foVar = this.f374a;
        if (foVar != null) {
            try {
                foVar.b();
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
            this.f374a = null;
        }
        this.f376a = null;
        super.a(i, exc);
    }

    void a(fl flVar) {
        if (flVar == null) {
            return;
        }
        if (flVar.m844a()) {
            com.xiaomi.channel.commonutils.logger.b.m538a("[Slim] RCV blob chid=" + flVar.a() + "; id=" + flVar.e() + "; errCode=" + flVar.b() + "; err=" + flVar.m848c());
        }
        if (flVar.a() == 0) {
            if ("PING".equals(flVar.m841a())) {
                com.xiaomi.channel.commonutils.logger.b.m538a("[Slim] RCV ping id=" + flVar.e());
                g();
            } else if ("CLOSE".equals(flVar.m841a())) {
                c(13, null);
            }
        }
        Iterator<fw.a> it = this.f393a.values().iterator();
        while (it.hasNext()) {
            it.next().a(flVar);
        }
    }

    @Override // com.xiaomi.push.fw
    @Deprecated
    public void a(gn gnVar) throws gh {
        b(fl.a(gnVar, (String) null));
    }

    @Override // com.xiaomi.push.fw
    public synchronized void a(com.xiaomi.push.service.az.b bVar) {
        fk.a(bVar, c(), this);
    }

    @Override // com.xiaomi.push.fw
    public synchronized void a(String str, String str2) {
        fk.a(str, str2, this);
    }

    @Override // com.xiaomi.push.gd
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected void mo854a(boolean z) throws gh {
        if (this.f374a == null) {
            throw new gh("The BlobWriter is null.");
        }
        fl flVarA = a(z);
        com.xiaomi.channel.commonutils.logger.b.m538a("[Slim] SND ping id=" + flVarA.e());
        b(flVarA);
        f();
    }

    @Override // com.xiaomi.push.gd, com.xiaomi.push.fw
    public void a(fl[] flVarArr) throws gh {
        for (fl flVar : flVarArr) {
            b(flVar);
        }
    }

    @Override // com.xiaomi.push.fw
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo855a() {
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized byte[] m856a() {
        if (this.f376a == null && !TextUtils.isEmpty(this.f390a)) {
            String strM1201a = com.xiaomi.push.service.bo.m1201a();
            this.f376a = com.xiaomi.push.service.bi.a(this.f390a.getBytes(), (this.f390a.substring(this.f390a.length() / 2) + strM1201a.substring(strM1201a.length() / 2)).getBytes());
        }
        return this.f376a;
    }

    @Override // com.xiaomi.push.fw
    public void b(fl flVar) throws gh {
        if (ai.f83a) {
            m.b(this.b);
        }
        fo foVar = this.f374a;
        if (foVar == null) {
            throw new gh("the writer is null.");
        }
        try {
            int iA = foVar.a(flVar);
            this.d = SystemClock.elapsedRealtime();
            String strF = flVar.f();
            if (!TextUtils.isEmpty(strF)) {
                hb.a(this.f389a, strF, iA, false, true, System.currentTimeMillis());
            }
            Iterator<fw.a> it = this.f396b.values().iterator();
            while (it.hasNext()) {
                it.next().a(flVar);
            }
        } catch (Exception e) {
            throw new gh(e);
        }
    }

    void b(gn gnVar) {
        if (gnVar == null) {
            return;
        }
        Iterator<fw.a> it = this.f393a.values().iterator();
        while (it.hasNext()) {
            it.next().a(gnVar);
        }
    }
}
