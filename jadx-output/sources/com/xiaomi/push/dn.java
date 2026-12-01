package com.xiaomi.push;

import com.xiaomi.push.dm.c;
import java.io.File;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
class dn extends dm.b {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ dm f213a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    File f214a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f215a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Date f216a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f217a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    final /* synthetic */ Date f218b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    dn(dm dmVar, int i, Date date, Date date2, String str, String str2, boolean z) {
        super();
        this.f213a = dmVar;
        this.a = i;
        this.f216a = date;
        this.f218b = date2;
        this.f215a = str;
        this.b = str2;
        this.f217a = z;
    }

    @Override // com.xiaomi.push.dm.b, com.xiaomi.push.ap.b
    public void b() {
        if (ae.d()) {
            try {
                File file = new File(this.f213a.f206a.getExternalFilesDir(null) + "/.logcache");
                file.mkdirs();
                if (file.isDirectory()) {
                    dl dlVar = new dl();
                    dlVar.a(this.a);
                    this.f214a = dlVar.a(this.f213a.f206a, this.f216a, this.f218b, file);
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.xiaomi.push.ap.b
    /* JADX INFO: renamed from: c */
    public void mo728c() {
        File file = this.f214a;
        if (file != null && file.exists()) {
            this.f213a.f207a.add(this.f213a.new c(this.f215a, this.b, this.f214a, this.f217a));
        }
        this.f213a.a(0L);
    }
}
