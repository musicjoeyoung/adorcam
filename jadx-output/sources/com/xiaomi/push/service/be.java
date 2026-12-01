package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.cs;
import com.xiaomi.push.cv;
import com.xiaomi.push.cw;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.fh;
import com.xiaomi.push.fw;
import com.xiaomi.push.gy;
import com.xiaomi.push.hi;
import com.xiaomi.push.hk;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class be extends bo.a implements cw.a {
    private long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f927a;

    static class a implements cw.b {
        a() {
        }

        @Override // com.xiaomi.push.cw.b
        public String a(String str) throws IOException {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("sdkver", String.valueOf(46));
            builderBuildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            builderBuildUpon.appendQueryParameter("os", gy.a(Build.MODEL + Constants.COLON_SEPARATOR + Build.VERSION.INCREMENTAL));
            builderBuildUpon.appendQueryParameter("mi", String.valueOf(com.xiaomi.push.w.a()));
            String string = builderBuildUpon.toString();
            com.xiaomi.channel.commonutils.logger.b.c("fetch bucket from : " + string);
            URL url = new URL(string);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = com.xiaomi.push.bk.a(com.xiaomi.push.w.m1237a(), url);
                hk.a(url.getHost() + Constants.COLON_SEPARATOR + port, (int) (System.currentTimeMillis() - jCurrentTimeMillis), null);
                return strA;
            } catch (IOException e) {
                hk.a(url.getHost() + Constants.COLON_SEPARATOR + port, -1, e);
                throw e;
            }
        }
    }

    static class b extends cw {
        protected b(Context context, cv cvVar, cw.b bVar, String str) {
            super(context, cvVar, bVar, str);
        }

        @Override // com.xiaomi.push.cw
        protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
            try {
                if (hi.m942a().m947a()) {
                    str2 = bo.m1201a();
                }
                return super.a(arrayList, str, str2, z);
            } catch (IOException e) {
                hk.a(0, fh.GSLB_ERR.a(), 1, null, com.xiaomi.push.bk.c(a) ? 1 : 0);
                throw e;
            }
        }
    }

    be(XMPushService xMPushService) {
        this.f927a = xMPushService;
    }

    public static void a(XMPushService xMPushService) {
        be beVar = new be(xMPushService);
        bo.a().a(beVar);
        synchronized (cw.class) {
            cw.a(beVar);
            cw.a(xMPushService, null, new a(), "0", "push", "2.2");
        }
    }

    @Override // com.xiaomi.push.cw.a
    public cw a(Context context, cv cvVar, cw.b bVar, String str) {
        return new b(context, cvVar, bVar, str);
    }

    @Override // com.xiaomi.push.service.bo.a
    public void a(ee.a aVar) {
    }

    @Override // com.xiaomi.push.service.bo.a
    public void a(ef.b bVar) {
        cs csVarB;
        if (bVar.m761b() && bVar.m760a() && System.currentTimeMillis() - this.a > 3600000) {
            com.xiaomi.channel.commonutils.logger.b.m538a("fetch bucket :" + bVar.m760a());
            this.a = System.currentTimeMillis();
            cw cwVarA = cw.a();
            cwVarA.m704a();
            cwVarA.m707b();
            fw fwVarM1144a = this.f927a.m1144a();
            if (fwVarM1144a == null || (csVarB = cwVarA.b(fwVarM1144a.m862a().c())) == null) {
                return;
            }
            ArrayList<String> arrayListM692a = csVarB.m692a();
            Iterator<String> it = arrayListM692a.iterator();
            while (it.hasNext()) {
                if (it.next().equals(fwVarM1144a.mo863a())) {
                    return;
                }
            }
            if (arrayListM692a.isEmpty()) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("bucket changed, force reconnect");
            this.f927a.a(0, (Exception) null);
            this.f927a.a(false);
        }
    }
}
