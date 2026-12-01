package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.hq;
import com.xiaomi.push.id;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class m extends XMPushService.j {
    final /* synthetic */ l a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f981a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ List f982a;
    final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(l lVar, int i, String str, List list, String str2) {
        super(i);
        this.a = lVar;
        this.f981a = str;
        this.f982a = list;
        this.b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "Send tiny data.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo917a() {
        String strA = this.a.a(this.f981a);
        ArrayList<ip> arrayListA = bs.a(this.f982a, this.f981a, strA, 32768);
        if (arrayListA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
            return;
        }
        for (ip ipVar : arrayListA) {
            ipVar.a("uploadWay", "longXMPushService");
            im imVarA = ab.a(this.f981a, strA, ipVar, hq.Notification);
            if (!TextUtils.isEmpty(this.b) && !TextUtils.equals(this.f981a, this.b)) {
                if (imVarA.m1020a() == null) {
                    id idVar = new id();
                    idVar.a("-1");
                    imVarA.a(idVar);
                }
                imVarA.m1020a().b("ext_traffic_source_pkg", this.b);
            }
            this.a.a.a(this.f981a, ja.a(imVarA), true);
        }
    }
}
