package com.xiaomi.push;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes3.dex */
public class fe implements fc.a {
    JobScheduler a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f330a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f331a = false;

    fe(Context context) {
        this.f330a = context;
        this.a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.fc.a
    public void a() {
        this.f331a = false;
        this.a.cancel(1);
    }

    void a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f330a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        builder.setPersisted(false);
        com.xiaomi.channel.commonutils.logger.b.c("schedule Job = " + builder.build().getId() + " in " + j);
        this.a.schedule(builder.build());
    }

    @Override // com.xiaomi.push.fc.a
    public void a(boolean z) {
        if (z || this.f331a) {
            long jB = gc.b();
            if (z) {
                a();
                jB -= SystemClock.elapsedRealtime() % jB;
            }
            this.f331a = true;
            a(jB);
        }
    }

    @Override // com.xiaomi.push.fc.a
    /* JADX INFO: renamed from: a */
    public boolean mo836a() {
        return this.f331a;
    }
}
