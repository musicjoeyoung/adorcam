package com.xiaomi.push;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
class cm implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ck.a f165a;

    cm(ck.a aVar, Context context) {
        this.f165a = aVar;
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027 A[Catch: Exception -> 0x002f, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {Exception -> 0x002f, blocks: (B:9:0x001e, B:10:0x0021, B:12:0x0027), top: B:40:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0042 A[Catch: Exception -> 0x004a, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {Exception -> 0x004a, blocks: (B:21:0x0039, B:22:0x003c, B:24:0x0042), top: B:43:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0061 A[Catch: Exception -> 0x0069, FINALLY_INSNS, TRY_LEAVE, TryCatch #3 {Exception -> 0x0069, blocks: (B:31:0x0058, B:32:0x005b, B:34:0x0061), top: B:45:0x0058 }] */
    @Override // java.lang.Runnable
    public void run() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = this.f165a.a();
            if (sQLiteDatabaseA != null && sQLiteDatabaseA.isOpen()) {
                sQLiteDatabaseA.beginTransaction();
                this.f165a.a(this.a, sQLiteDatabaseA);
                sQLiteDatabaseA.setTransactionSuccessful();
            }
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                    if (this.f165a.f156a != null) {
                    }
                } catch (Exception e) {
                    e = e;
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            } else if (this.f165a.f156a != null) {
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                    if (this.f165a.f156a != null) {
                    }
                } catch (Exception e3) {
                    e = e3;
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            } else if (this.f165a.f156a != null) {
            }
        } finally {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                    if (this.f165a.f156a != null) {
                        this.f165a.f156a.close();
                    }
                } catch (Exception e4) {
                    com.xiaomi.channel.commonutils.logger.b.a(e4);
                    this.f165a.a(this.a);
                }
            } else if (this.f165a.f156a != null) {
                this.f165a.f156a.close();
            }
            this.f165a.a(this.a);
        }
    }
}
