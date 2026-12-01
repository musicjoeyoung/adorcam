package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class hl implements XMPushService.n {
    private static boolean a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f460a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f461a;
    private boolean b;

    public hl(Context context) {
        this.f461a = context;
    }

    private String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f461a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    private void a(Context context) {
        this.b = com.xiaomi.push.service.at.a(context).a(hv.TinyDataUploadSwitch.a(), true);
        int iA = com.xiaomi.push.service.at.a(context).a(hv.TinyDataUploadFrequency.a(), 7200);
        this.f460a = iA;
        this.f460a = Math.max(60, iA);
    }

    public static void a(boolean z) {
        a = z;
    }

    private boolean a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f461a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f460a);
    }

    private boolean a(hp hpVar) {
        if (!bk.b(this.f461a) || hpVar == null || TextUtils.isEmpty(a(this.f461a.getPackageName())) || !new File(this.f461a.getFilesDir(), "tiny_data.data").exists() || a) {
            return false;
        }
        return !com.xiaomi.push.service.at.a(this.f461a).a(hv.ScreenOnOrChargingTinyDataUploadSwitch.a(), false) || j.m1087a(this.f461a) || j.m1090b(this.f461a);
    }

    @Override // com.xiaomi.push.service.XMPushService.n
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo949a() {
        a(this.f461a);
        if (this.b && a()) {
            com.xiaomi.channel.commonutils.logger.b.m538a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            hp hpVarA = ho.a(this.f461a).a();
            if (a(hpVarA)) {
                a = true;
                hm.a(this.f461a, hpVarA);
            } else {
                com.xiaomi.channel.commonutils.logger.b.m538a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
            }
        }
    }
}
