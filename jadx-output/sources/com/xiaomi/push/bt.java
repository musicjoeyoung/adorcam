package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;

/* JADX INFO: loaded from: classes3.dex */
public class bt implements Runnable {
    private Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.clientreport.processor.c f136a;

    public void a(Context context) {
        this.a = context;
    }

    public void a(com.xiaomi.clientreport.processor.c cVar) {
        this.f136a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        bx bxVarA;
        String str;
        long jCurrentTimeMillis;
        try {
            com.xiaomi.clientreport.processor.c cVar = this.f136a;
            if (cVar != null) {
                cVar.a();
            }
            com.xiaomi.channel.commonutils.logger.b.c("begin read and send perf / event");
            com.xiaomi.clientreport.processor.c cVar2 = this.f136a;
            if (cVar2 instanceof IEventProcessor) {
                bxVarA = bx.a(this.a);
                str = "event_last_upload_time";
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (!(cVar2 instanceof IPerfProcessor)) {
                    return;
                }
                bxVarA = bx.a(this.a);
                str = "perf_last_upload_time";
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            bxVarA.m661a("sp_client_report_status", str, jCurrentTimeMillis);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
