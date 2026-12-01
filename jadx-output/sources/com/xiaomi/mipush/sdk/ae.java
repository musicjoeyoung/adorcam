package com.xiaomi.mipush.sdk;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.push.hq;
import com.xiaomi.push.hw;
import com.xiaomi.push.ia;
import com.xiaomi.push.id;
import com.xiaomi.push.ii;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends com.xiaomi.push.am.a {
    private Context a;

    public ae(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return ExifInterface.GPS_MEASUREMENT_2D;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.push.service.at atVarA = com.xiaomi.push.service.at.a(this.a);
        ii iiVar = new ii();
        iiVar.a(com.xiaomi.push.service.au.a(atVarA, hw.MISC_CONFIG));
        iiVar.b(com.xiaomi.push.service.au.a(atVarA, hw.PLUGIN_CONFIG));
        ip ipVar = new ip("-1", false);
        ipVar.c(ia.DailyCheckClientConfig.f503a);
        ipVar.a(ja.a(iiVar));
        ao.a(this.a).a(ipVar, hq.Notification, (id) null);
    }
}
