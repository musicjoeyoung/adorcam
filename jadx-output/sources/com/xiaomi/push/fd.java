package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes3.dex */
class fd implements fc.a {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Context f329a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f328a = null;
    private volatile long a = 0;

    public fd(Context context) {
        this.f329a = null;
        this.f329a = context;
    }

    private void a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 2, Long.valueOf(j), pendingIntent);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("[Alarm] invoke setExact method meet error. " + e);
        }
    }

    @Override // com.xiaomi.push.fc.a
    public void a() {
        if (this.f328a != null) {
            try {
                ((AlarmManager) this.f329a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(this.f328a);
            } catch (Exception unused) {
            } finally {
                this.f328a = null;
                com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
                this.a = 0L;
            }
        }
        this.a = 0L;
    }

    public void a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f329a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.f328a = PendingIntent.getBroadcast(this.f329a, 0, intent, 0);
        if (Build.VERSION.SDK_INT >= 23) {
            bl.a((Object) alarmManager, "setExactAndAllowWhileIdle", 2, Long.valueOf(j), this.f328a);
        } else {
            a(alarmManager, j, this.f328a);
        }
        com.xiaomi.channel.commonutils.logger.b.c("[Alarm] register timer " + j);
    }

    @Override // com.xiaomi.push.fc.a
    public void a(boolean z) {
        long jM1214a = com.xiaomi.push.service.i.a(this.f329a).m1214a();
        if (z || this.a != 0) {
            if (z) {
                a();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!z && this.a != 0) {
                if (this.a <= jElapsedRealtime) {
                    this.a += jM1214a;
                    if (this.a < jElapsedRealtime) {
                    }
                }
                Intent intent = new Intent(com.xiaomi.push.service.bd.o);
                intent.setPackage(this.f329a.getPackageName());
                a(intent, this.a);
            }
            jM1214a -= jElapsedRealtime % jM1214a;
            this.a = jElapsedRealtime + jM1214a;
            Intent intent2 = new Intent(com.xiaomi.push.service.bd.o);
            intent2.setPackage(this.f329a.getPackageName());
            a(intent2, this.a);
        }
    }

    @Override // com.xiaomi.push.fc.a
    /* JADX INFO: renamed from: a */
    public boolean mo836a() {
        return this.a != 0;
    }
}
