package com.xiaomi.push;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class fu implements gi {
    public static boolean a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fw f378a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SimpleDateFormat f381a = new SimpleDateFormat("hh:mm:ss aaa");

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f377a = null;
    private a b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fz f379a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f380a = "[Slim] ";

    class a implements gb, gj {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f382a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f383a;

        a(boolean z) {
            this.f383a = z;
            this.f382a = z ? " RCV " : " Sent ";
        }

        @Override // com.xiaomi.push.gb
        public void a(fl flVar) {
            StringBuilder sb;
            String string;
            if (fu.a) {
                sb = new StringBuilder("[Slim] ");
                sb.append(fu.this.f381a.format(new Date()));
                sb.append(this.f382a);
                string = flVar.toString();
            } else {
                sb = new StringBuilder("[Slim] ");
                sb.append(fu.this.f381a.format(new Date()));
                sb.append(this.f382a);
                sb.append(" Blob [");
                sb.append(flVar.m841a());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(flVar.a());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(flVar.e());
                string = "]";
            }
            sb.append(string);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
            if (flVar == null || flVar.a() != 99999) {
                return;
            }
            String strM841a = flVar.m841a();
            fl flVar2 = null;
            if (!this.f383a) {
                if ("BIND".equals(strM841a)) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("build binded result for loopback.");
                    ef.d dVar = new ef.d();
                    dVar.a(true);
                    dVar.c("login success.");
                    dVar.b(FirebaseAnalytics.Param.SUCCESS);
                    dVar.a(FirebaseAnalytics.Param.SUCCESS);
                    fl flVar3 = new fl();
                    flVar3.a(dVar.a(), (String) null);
                    flVar3.a((short) 2);
                    flVar3.a(99999);
                    flVar3.a("BIND", (String) null);
                    flVar3.a(flVar.e());
                    flVar3.b(null);
                    flVar3.c(flVar.g());
                    flVar2 = flVar3;
                } else if (!"UBND".equals(strM841a) && "SECMSG".equals(strM841a)) {
                    fl flVar4 = new fl();
                    flVar4.a(99999);
                    flVar4.a("SECMSG", (String) null);
                    flVar4.c(flVar.g());
                    flVar4.a(flVar.e());
                    flVar4.a(flVar.m843a());
                    flVar4.b(flVar.f());
                    flVar4.a(flVar.m846a(com.xiaomi.push.service.az.a().a(String.valueOf(99999), flVar.g()).h), (String) null);
                    flVar2 = flVar4;
                }
            }
            if (flVar2 != null) {
                for (Map.Entry<gb, fw.a> entry : fu.this.f378a.m864a().entrySet()) {
                    if (fu.this.f377a != entry.getKey()) {
                        entry.getValue().a(flVar2);
                    }
                }
            }
        }

        @Override // com.xiaomi.push.gb
        public void a(gn gnVar) {
            StringBuilder sb;
            String strMo922a;
            if (fu.a) {
                sb = new StringBuilder("[Slim] ");
                sb.append(fu.this.f381a.format(new Date()));
                sb.append(this.f382a);
                sb.append(" PKT ");
                strMo922a = gnVar.mo922a();
            } else {
                sb = new StringBuilder("[Slim] ");
                sb.append(fu.this.f381a.format(new Date()));
                sb.append(this.f382a);
                sb.append(" PKT [");
                sb.append(gnVar.k());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(gnVar.j());
                strMo922a = "]";
            }
            sb.append(strMo922a);
            com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
        }

        @Override // com.xiaomi.push.gj
        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean mo859a(gn gnVar) {
            return true;
        }
    }

    public fu(fw fwVar) {
        this.f378a = fwVar;
        a();
    }

    private void a() {
        this.f377a = new a(true);
        this.b = new a(false);
        fw fwVar = this.f378a;
        a aVar = this.f377a;
        fwVar.a(aVar, aVar);
        fw fwVar2 = this.f378a;
        a aVar2 = this.b;
        fwVar2.b(aVar2, aVar2);
        this.f379a = new fv(this);
    }
}
