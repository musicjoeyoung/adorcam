package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.hq;
import com.xiaomi.push.ia;
import com.xiaomi.push.id;
import com.xiaomi.push.ip;

/* JADX INFO: loaded from: classes3.dex */
public class MiPushClient4VR {
    public static void uploadData(Context context, String str) {
        ip ipVar = new ip();
        ipVar.c(ia.VRUpload.f503a);
        ipVar.b(b.m579a(context).m580a());
        ipVar.d(context.getPackageName());
        ipVar.a("data", str);
        ipVar.a(com.xiaomi.push.service.aw.a());
        ao.a(context).a(ipVar, hq.Notification, (id) null);
    }
}
