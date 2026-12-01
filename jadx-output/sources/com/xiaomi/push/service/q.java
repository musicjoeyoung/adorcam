package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.gh;
import com.xiaomi.push.service.XMPushService.b;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public class q extends XMPushService.j {
    private XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f987a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f988a;
    private String b;
    private String c;

    public q(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.a = xMPushService;
        this.f987a = str;
        this.f988a = bArr;
        this.b = str2;
        this.c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        az.b next;
        n nVarM1231a = o.m1231a((Context) this.a);
        if (nVarM1231a == null) {
            try {
                nVarM1231a = o.a(this.a, this.f987a, this.b, this.c);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to register push account. " + e);
            }
        }
        if (nVarM1231a == null) {
            com.xiaomi.channel.commonutils.logger.b.d("no account for mipush");
            r.a(this.a, ErrorCode.ERROR_AUTHERICATION_ERROR, "no account.");
            return;
        }
        Collection<az.b> collectionM1190a = az.a().m1190a("5");
        if (collectionM1190a.isEmpty()) {
            next = nVarM1231a.a(this.a);
            ab.a(this.a, next);
            az.a().a(next);
        } else {
            next = collectionM1190a.iterator().next();
        }
        if (!this.a.m1152c()) {
            this.a.a(true);
            return;
        }
        try {
            if (next.f914a == az.c.binded) {
                ab.a(this.a, this.f987a, this.f988a);
            } else if (next.f914a == az.c.unbind) {
                XMPushService xMPushService = this.a;
                xMPushService.getClass();
                xMPushService.a(xMPushService.new b(next));
            }
        } catch (gh e2) {
            com.xiaomi.channel.commonutils.logger.b.d("meet error, disconnect connection. " + e2);
            this.a.a(10, e2);
        }
    }
}
