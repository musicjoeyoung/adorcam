package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.cs;
import com.xiaomi.push.cw;
import com.xiaomi.push.dm;
import com.xiaomi.push.ef;
import com.xiaomi.push.fh;
import com.xiaomi.push.fl;
import com.xiaomi.push.fx;
import com.xiaomi.push.gk;
import com.xiaomi.push.gl;
import com.xiaomi.push.gm;
import com.xiaomi.push.gn;
import com.xiaomi.push.hb;
import com.xiaomi.push.hk;
import com.xm.adorcam.views.AlertView;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class ax {
    private XMPushService a;

    ax(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    private void a(gk gkVar) {
        String strC = gkVar.c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        String[] strArrSplit = strC.split(";");
        cs csVarA = cw.a().a(fx.a(), false);
        if (csVarA == null || strArrSplit.length <= 0) {
            return;
        }
        csVarA.a(strArrSplit);
        this.a.a(20, (Exception) null);
        this.a.a(true);
    }

    private void b(gn gnVar) {
        az.b bVarA;
        String strL = gnVar.l();
        String strK = gnVar.k();
        if (TextUtils.isEmpty(strL) || TextUtils.isEmpty(strK) || (bVarA = az.a().a(strK, strL)) == null) {
            return;
        }
        hb.a(this.a, bVarA.f916a, hb.a(gnVar.mo922a()), true, true, System.currentTimeMillis());
    }

    private void c(fl flVar) {
        az.b bVarA;
        String strG = flVar.g();
        String string = Integer.toString(flVar.a());
        if (TextUtils.isEmpty(strG) || TextUtils.isEmpty(string) || (bVarA = az.a().a(string, strG)) == null) {
            return;
        }
        hb.a(this.a, bVarA.f916a, flVar.c(), true, true, System.currentTimeMillis());
    }

    public void a(fl flVar) {
        if (5 != flVar.a()) {
            c(flVar);
        }
        try {
            b(flVar);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("handle Blob chid = " + flVar.a() + " cmd = " + flVar.m841a() + " packetid = " + flVar.e() + " failure ", e);
        }
    }

    public void a(gn gnVar) {
        if (!"5".equals(gnVar.k())) {
            b(gnVar);
        }
        String strK = gnVar.k();
        if (TextUtils.isEmpty(strK)) {
            strK = "1";
            gnVar.l("1");
        }
        if (strK.equals("0")) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Received wrong packet with chid = 0 : " + gnVar.mo922a());
        }
        if (gnVar instanceof gl) {
            gk gkVarA = gnVar.a("kick");
            if (gkVarA != null) {
                String strL = gnVar.l();
                String strA = gkVarA.a("type");
                String strA2 = gkVarA.a("reason");
                com.xiaomi.channel.commonutils.logger.b.m538a("kicked by server, chid=" + strK + " res=" + az.b.a(strL) + " type=" + strA + " reason=" + strA2);
                if (!"wait".equals(strA)) {
                    this.a.a(strK, strL, 3, strA2, strA);
                    az.a().m1194a(strK, strL);
                    return;
                }
                az.b bVarA = az.a().a(strK, strL);
                if (bVarA != null) {
                    this.a.a(bVarA);
                    bVarA.a(az.c.unbind, 3, 0, strA2, strA);
                    return;
                }
                return;
            }
        } else if (gnVar instanceof gm) {
            gm gmVar = (gm) gnVar;
            if ("redir".equals(gmVar.b())) {
                gk gkVarA2 = gmVar.a("hosts");
                if (gkVarA2 != null) {
                    a(gkVarA2);
                    return;
                }
                return;
            }
        }
        this.a.m1149b().a(this.a, strK, gnVar);
    }

    public void b(fl flVar) {
        StringBuilder sb;
        String strM800a;
        String string;
        az.c cVar;
        int i;
        String strM841a = flVar.m841a();
        if (flVar.a() != 0) {
            String string2 = Integer.toString(flVar.a());
            if ("SECMSG".equals(flVar.m841a())) {
                if (!flVar.m844a()) {
                    this.a.m1149b().a(this.a, string2, flVar);
                    return;
                }
                sb = new StringBuilder("Recv SECMSG errCode = ");
                sb.append(flVar.b());
                sb.append(" errStr = ");
                strM800a = flVar.m848c();
            } else {
                if (!"BIND".equals(strM841a)) {
                    if ("KICK".equals(strM841a)) {
                        ef.g gVarA = ef.g.a(flVar.m845a());
                        String strG = flVar.g();
                        String strM795a = gVarA.m795a();
                        String strM797b = gVarA.m797b();
                        com.xiaomi.channel.commonutils.logger.b.m538a("kicked by server, chid=" + string2 + " res= " + az.b.a(strG) + " type=" + strM795a + " reason=" + strM797b);
                        if (!"wait".equals(strM795a)) {
                            this.a.a(string2, strG, 3, strM797b, strM795a);
                            az.a().m1194a(string2, strG);
                            return;
                        }
                        az.b bVarA = az.a().a(string2, strG);
                        if (bVarA != null) {
                            this.a.a(bVarA);
                            bVarA.a(az.c.unbind, 3, 0, strM797b, strM795a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ef.d dVarA = ef.d.a(flVar.m845a());
                String strG2 = flVar.g();
                az.b bVarA2 = az.a().a(string2, strG2);
                if (bVarA2 == null) {
                    return;
                }
                if (dVarA.m774a()) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("SMACK: channel bind succeeded, chid=" + flVar.a());
                    bVarA2.a(az.c.binded, 1, 0, (String) null, (String) null);
                    return;
                }
                String strM773a = dVarA.m773a();
                if ("auth".equals(strM773a)) {
                    if ("invalid-sig".equals(dVarA.m775b())) {
                        com.xiaomi.channel.commonutils.logger.b.m538a("SMACK: bind error invalid-sig token = " + bVarA2.c + " sec = " + bVarA2.h);
                        hk.a(0, fh.BIND_INVALID_SIG.a(), 1, null, 0);
                    }
                    cVar = az.c.unbind;
                    i = 5;
                } else {
                    if (AlertView.CANCEL.equals(strM773a)) {
                        cVar = az.c.unbind;
                        i = 7;
                    } else if ("wait".equals(strM773a)) {
                        this.a.a(bVarA2);
                        bVarA2.a(az.c.unbind, 1, 7, dVarA.m775b(), strM773a);
                    }
                    string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + dVarA.m775b();
                }
                bVarA2.a(cVar, 1, i, dVarA.m775b(), strM773a);
                az.a().m1194a(string2, strG2);
                string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + dVarA.m775b();
            }
            com.xiaomi.channel.commonutils.logger.b.m538a(string);
        }
        if ("PING".equals(strM841a)) {
            byte[] bArrM845a = flVar.m845a();
            if (bArrM845a != null && bArrM845a.length > 0) {
                ef.j jVarA = ef.j.a(bArrM845a);
                if (jVarA.m808b()) {
                    bo.a().a(jVarA.m806a());
                }
            }
            if (!"com.xiaomi.xmsf".equals(this.a.getPackageName())) {
                this.a.m1146a();
            }
            if ("1".equals(flVar.e())) {
                com.xiaomi.channel.commonutils.logger.b.m538a("received a server ping");
            } else {
                hk.b();
            }
            this.a.m1150b();
            return;
        }
        if ("SYNC".equals(strM841a)) {
            if ("CONF".equals(flVar.m847b())) {
                bo.a().a(ef.b.a(flVar.m845a()));
                return;
            }
            if (TextUtils.equals("U", flVar.m847b())) {
                ef.k kVarA = ef.k.a(flVar.m845a());
                dm.a(this.a).a(kVarA.m810a(), kVarA.m813b(), new Date(kVarA.m809a()), new Date(kVarA.m812b()), kVarA.c() * 1024, kVarA.e());
                fl flVar2 = new fl();
                flVar2.a(0);
                flVar2.a(flVar.m841a(), "UCA");
                flVar2.a(flVar.e());
                XMPushService xMPushService = this.a;
                xMPushService.a(new bm(xMPushService, flVar2));
                return;
            }
            if (!TextUtils.equals("P", flVar.m847b())) {
                return;
            }
            ef.i iVarA = ef.i.a(flVar.m845a());
            fl flVar3 = new fl();
            flVar3.a(0);
            flVar3.a(flVar.m841a(), "PCA");
            flVar3.a(flVar.e());
            ef.i iVar = new ef.i();
            if (iVarA.m804a()) {
                iVar.a(iVarA.m803a());
            }
            flVar3.a(iVar.a(), (String) null);
            XMPushService xMPushService2 = this.a;
            xMPushService2.a(new bm(xMPushService2, flVar3));
            sb = new StringBuilder("ACK msgP: id = ");
            strM800a = flVar.e();
        } else {
            if (!"NOTIFY".equals(flVar.m841a())) {
                return;
            }
            ef.h hVarA = ef.h.a(flVar.m845a());
            sb = new StringBuilder("notify by server err = ");
            sb.append(hVarA.c());
            sb.append(" desc = ");
            strM800a = hVarA.m800a();
        }
        sb.append(strM800a);
        string = sb.toString();
        com.xiaomi.channel.commonutils.logger.b.m538a(string);
    }
}
