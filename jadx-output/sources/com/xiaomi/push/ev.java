package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.manager.ClientReportClient;
import com.xm.sdk.struct.APPToDevS;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ev {
    private static a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, ia> f311a;

    public interface a {
        void uploader(Context context, hu huVar);
    }

    public static int a(int i) {
        if (i > 0) {
            return i + 1000;
        }
        return -1;
    }

    public static int a(Enum r1) {
        if (r1 != null) {
            if (r1 instanceof hq) {
                return r1.ordinal() + 1001;
            }
            if (r1 instanceof ia) {
                return r1.ordinal() + APPToDevS.xMP2P_CMD_HEART_BEATS;
            }
            if (r1 instanceof fg) {
                return r1.ordinal() + 3001;
            }
        }
        return -1;
    }

    public static Config a(Context context) {
        boolean zA = com.xiaomi.push.service.at.a(context).a(hv.PerfUploadSwitch.a(), false);
        boolean zA2 = com.xiaomi.push.service.at.a(context).a(hv.EventUploadNewSwitch.a(), false);
        return Config.getBuilder().setEventUploadSwitchOpen(zA2).setEventUploadFrequency(com.xiaomi.push.service.at.a(context).a(hv.EventUploadFrequency.a(), 86400)).setPerfUploadSwitchOpen(zA).setPerfUploadFrequency(com.xiaomi.push.service.at.a(context).a(hv.PerfUploadFrequency.a(), 86400)).build(context);
    }

    public static EventClientReport a(Context context, String str, String str2, int i, long j, String str3) {
        EventClientReport eventClientReportA = a(str);
        eventClientReportA.eventId = str2;
        eventClientReportA.eventType = i;
        eventClientReportA.eventTime = j;
        eventClientReportA.eventContent = str3;
        return eventClientReportA;
    }

    public static EventClientReport a(String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = str;
        return eventClientReport;
    }

    public static PerfClientReport a() {
        PerfClientReport perfClientReport = new PerfClientReport();
        perfClientReport.production = 1000;
        perfClientReport.reportType = 1000;
        perfClientReport.clientInterfaceId = "P100000";
        return perfClientReport;
    }

    public static PerfClientReport a(Context context, int i, long j, long j2) {
        PerfClientReport perfClientReportA = a();
        perfClientReportA.code = i;
        perfClientReportA.perfCounts = j;
        perfClientReportA.perfLatencies = j2;
        return perfClientReportA;
    }

    public static hu a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        hu huVar = new hu();
        huVar.d("category_client_report_data");
        huVar.a("push_sdk_channel");
        huVar.a(1L);
        huVar.b(str);
        huVar.a(true);
        huVar.b(System.currentTimeMillis());
        huVar.g(context.getPackageName());
        huVar.e("com.xiaomi.xmsf");
        huVar.f(com.xiaomi.push.service.bs.a());
        huVar.c("quality_support");
        return huVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static ia m820a(String str) {
        if (f311a == null) {
            synchronized (ia.class) {
                if (f311a == null) {
                    f311a = new HashMap();
                    for (ia iaVar : ia.values()) {
                        f311a.put(iaVar.f503a.toLowerCase(), iaVar);
                    }
                }
            }
        }
        ia iaVar2 = f311a.get(str.toLowerCase());
        return iaVar2 != null ? iaVar2 : ia.Invalid;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m821a(int i) {
        if (i == 1000) {
            return "E100000";
        }
        if (i == 3000) {
            return "E100002";
        }
        if (i == 2000) {
            return "E100001";
        }
        return i == 6000 ? "E100003" : "";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m822a(Context context) {
        ClientReportClient.updateConfig(context, a(context));
    }

    public static void a(Context context, Config config) {
        ClientReportClient.init(context, config, new et(context), new eu(context));
    }

    private static void a(Context context, hu huVar) {
        if (m823a(context.getApplicationContext())) {
            com.xiaomi.push.service.bt.a(context.getApplicationContext(), huVar);
            return;
        }
        a aVar = a;
        if (aVar != null) {
            aVar.uploader(context, huVar);
        }
    }

    public static void a(Context context, List<String> list) {
        if (list == null) {
            return;
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                hu huVarA = a(context, it.next());
                if (!com.xiaomi.push.service.bs.a(huVarA, false)) {
                    a(context, huVarA);
                }
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.d(th.getMessage());
        }
    }

    public static void a(a aVar) {
        a = aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m823a(Context context) {
        return (context == null || TextUtils.isEmpty(context.getPackageName()) || !"com.xiaomi.xmsf".equals(context.getPackageName())) ? false : true;
    }
}
