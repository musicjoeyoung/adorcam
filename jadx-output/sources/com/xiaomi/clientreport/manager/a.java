package com.xiaomi.clientreport.manager;

import android.content.Context;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.am;
import com.xiaomi.push.bq;
import com.xiaomi.push.br;
import com.xiaomi.push.bs;
import com.xiaomi.push.bt;
import com.xiaomi.push.bu;
import com.xiaomi.push.bx;
import com.xiaomi.push.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static final int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile a f7a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f8a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Config f9a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IEventProcessor f10a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IPerfProcessor f11a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f12a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ExecutorService f14a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> f13a = new HashMap<>();
    private HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> b = new HashMap<>();

    static {
        a = m.m1116a() ? 30 : 10;
    }

    private a(Context context) {
        this.f8a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a() {
        HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> map = this.b;
        if (map == null) {
            return 0;
        }
        Iterator<String> it = map.keySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            ArrayList<com.xiaomi.clientreport.data.a> arrayList = this.b.get(it.next());
            size += arrayList != null ? arrayList.size() : 0;
        }
        return size;
    }

    public static a a(Context context) {
        if (f7a == null) {
            synchronized (a.class) {
                if (f7a == null) {
                    f7a = new a(context);
                }
            }
        }
        return f7a;
    }

    private void a(am.a aVar, int i) {
        am.a(this.f8a).b(aVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b() {
        HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> map = this.f13a;
        int i = 0;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, com.xiaomi.clientreport.data.a> map2 = this.f13a.get(it.next());
                if (map2 != null) {
                    Iterator<String> it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        com.xiaomi.clientreport.data.a aVar = map2.get(it2.next());
                        if (aVar instanceof PerfClientReport) {
                            i = (int) (((long) i) + ((PerfClientReport) aVar).perfCounts);
                        }
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(EventClientReport eventClientReport) {
        IEventProcessor iEventProcessor = this.f10a;
        if (iEventProcessor != null) {
            iEventProcessor.mo546a(eventClientReport);
            if (a() < 10) {
                a(new d(this), a);
            } else {
                d();
                am.a(this.f8a).m614a("100888");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PerfClientReport perfClientReport) {
        IPerfProcessor iPerfProcessor = this.f11a;
        if (iPerfProcessor != null) {
            iPerfProcessor.mo546a(perfClientReport);
            if (b() < 10) {
                a(new f(this), a);
            } else {
                e();
                am.a(this.f8a).m614a("100889");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f10a.b();
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("we: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            this.f11a.b();
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("wp: " + e.getMessage());
        }
    }

    private void f() {
        if (a(this.f8a).m543a().isEventUploadSwitchOpen()) {
            br brVar = new br(this.f8a);
            int eventUploadFrequency = (int) a(this.f8a).m543a().getEventUploadFrequency();
            if (eventUploadFrequency < 1800) {
                eventUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - bx.a(this.f8a).a("sp_client_report_status", "event_last_upload_time", 0L) > eventUploadFrequency * 1000) {
                am.a(this.f8a).a(new h(this, brVar), 10);
            }
            synchronized (a.class) {
                if (!am.a(this.f8a).a((am.a) brVar, eventUploadFrequency)) {
                    am.a(this.f8a).m614a("100886");
                    am.a(this.f8a).a((am.a) brVar, eventUploadFrequency);
                }
            }
        }
    }

    private void g() {
        if (a(this.f8a).m543a().isPerfUploadSwitchOpen()) {
            bs bsVar = new bs(this.f8a);
            int perfUploadFrequency = (int) a(this.f8a).m543a().getPerfUploadFrequency();
            if (perfUploadFrequency < 1800) {
                perfUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - bx.a(this.f8a).a("sp_client_report_status", "perf_last_upload_time", 0L) > perfUploadFrequency * 1000) {
                am.a(this.f8a).a(new i(this, bsVar), 15);
            }
            synchronized (a.class) {
                if (!am.a(this.f8a).a((am.a) bsVar, perfUploadFrequency)) {
                    am.a(this.f8a).m614a("100887");
                    am.a(this.f8a).a((am.a) bsVar, perfUploadFrequency);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Config m543a() {
        if (this.f9a == null) {
            this.f9a = Config.defaultConfig(this.f8a);
        }
        return this.f9a;
    }

    public EventClientReport a(int i, String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.eventContent = str;
        eventClientReport.eventTime = System.currentTimeMillis();
        eventClientReport.eventType = i;
        eventClientReport.eventId = bq.a(6);
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = "E100004";
        eventClientReport.setAppPackageName(this.f8a.getPackageName());
        eventClientReport.setSdkVersion(this.f12a);
        return eventClientReport;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m544a() {
        a(this.f8a).f();
        a(this.f8a).g();
    }

    public void a(Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        this.f9a = config;
        this.f10a = iEventProcessor;
        this.f11a = iPerfProcessor;
        iEventProcessor.setEventMap(this.b);
        this.f11a.setPerfMap(this.f13a);
    }

    public void a(EventClientReport eventClientReport) {
        if (m543a().isEventUploadSwitchOpen()) {
            this.f14a.execute(new b(this, eventClientReport));
        }
    }

    public void a(PerfClientReport perfClientReport) {
        if (m543a().isPerfUploadSwitchOpen()) {
            this.f14a.execute(new c(this, perfClientReport));
        }
    }

    public void a(String str) {
        this.f12a = str;
    }

    public void a(boolean z, boolean z2, long j, long j2) {
        Config config = this.f9a;
        if (config != null) {
            if (z == config.isEventUploadSwitchOpen() && z2 == this.f9a.isPerfUploadSwitchOpen() && j == this.f9a.getEventUploadFrequency() && j2 == this.f9a.getPerfUploadFrequency()) {
                return;
            }
            long eventUploadFrequency = this.f9a.getEventUploadFrequency();
            long perfUploadFrequency = this.f9a.getPerfUploadFrequency();
            Config configBuild = Config.getBuilder().setAESKey(bu.a(this.f8a)).setEventEncrypted(this.f9a.isEventEncrypted()).setEventUploadSwitchOpen(z).setEventUploadFrequency(j).setPerfUploadSwitchOpen(z2).setPerfUploadFrequency(j2).build(this.f8a);
            this.f9a = configBuild;
            if (!configBuild.isEventUploadSwitchOpen()) {
                am.a(this.f8a).m614a("100886");
            } else if (eventUploadFrequency != configBuild.getEventUploadFrequency()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f8a.getPackageName() + "reset event job " + configBuild.getEventUploadFrequency());
                f();
            }
            if (!this.f9a.isPerfUploadSwitchOpen()) {
                am.a(this.f8a).m614a("100887");
                return;
            }
            if (perfUploadFrequency != configBuild.getPerfUploadFrequency()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f8a.getPackageName() + " reset perf job " + configBuild.getPerfUploadFrequency());
                g();
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m545b() {
        if (m543a().isEventUploadSwitchOpen()) {
            bt btVar = new bt();
            btVar.a(this.f8a);
            btVar.a(this.f10a);
            this.f14a.execute(btVar);
        }
    }

    public void c() {
        if (m543a().isPerfUploadSwitchOpen()) {
            bt btVar = new bt();
            btVar.a(this.f11a);
            btVar.a(this.f8a);
            this.f14a.execute(btVar);
        }
    }
}
