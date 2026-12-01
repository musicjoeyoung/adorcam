package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.gsls.gt.GT;
import com.mylhyl.acp.MiuiOs;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.gc;
import com.xiaomi.push.ho;
import com.xiaomi.push.hu;
import com.xiaomi.push.hv;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    private static volatile i a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f962a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Context f963a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final SharedPreferences f964a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final boolean f969b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private final boolean f970c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final AtomicInteger f966a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f965a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f967a = false;
    private String b = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final AtomicInteger f968b = new AtomicInteger(0);
    private final AtomicInteger c = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f961a = -1;

    private static class a {
        public static String a() {
            return "support_wifi_digest";
        }

        public static String a(String str) {
            return String.format("HB_%s", str);
        }

        public static String b() {
            return "record_support_wifi_digest_reported";
        }

        public static String b(String str) {
            return String.format("HB_dead_time_%s", str);
        }

        public static String c() {
            return "record_hb_count_start";
        }

        public static String d() {
            return "record_short_hb_count";
        }

        public static String e() {
            return "record_long_hb_count";
        }

        public static String f() {
            return "record_hb_change";
        }

        public static String g() {
            return "record_mobile_ptc";
        }

        public static String h() {
            return "record_wifi_ptc";
        }

        public static String i() {
            return "record_ptc_start";
        }

        public static String j() {
            return "keep_short_hb_effective_time";
        }
    }

    private i(Context context) {
        this.f963a = context;
        this.f970c = com.xiaomi.push.m.m1117a(context);
        this.f969b = at.a(context).a(hv.IntelligentHeartbeatSwitchBoolean.a(), true);
        SharedPreferences sharedPreferences = context.getSharedPreferences("hb_record", 0);
        this.f964a = sharedPreferences;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sharedPreferences.getLong(a.c(), -1L) == -1) {
            sharedPreferences.edit().putLong(a.c(), jCurrentTimeMillis).apply();
        }
        long j = sharedPreferences.getLong(a.i(), -1L);
        this.f962a = j;
        if (j == -1) {
            this.f962a = jCurrentTimeMillis;
            sharedPreferences.edit().putLong(a.i(), jCurrentTimeMillis).apply();
        }
    }

    private int a() {
        if (TextUtils.isEmpty(this.f965a)) {
            return -1;
        }
        try {
            return this.f964a.getInt(a.a(this.f965a), -1);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static i a(Context context) {
        if (a == null) {
            synchronized (i.class) {
                if (a == null) {
                    a = new i(context);
                }
            }
        }
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    private void a(String str, String str2, Map<String, String> map) {
        String str3;
        hu huVar = new hu();
        huVar.d(str);
        huVar.c("hb_name");
        huVar.a("hb_channel");
        huVar.a(1L);
        huVar.b(str2);
        huVar.a(false);
        huVar.b(System.currentTimeMillis());
        huVar.g(this.f963a.getPackageName());
        huVar.e("com.xiaomi.xmsf");
        if (map == null) {
            map = new HashMap<>();
        }
        n nVarM1231a = o.m1231a(this.f963a);
        if (nVarM1231a == null || TextUtils.isEmpty(nVarM1231a.f983a)) {
            str3 = null;
        } else {
            String[] strArrSplit = nVarM1231a.f983a.split("@");
            if (strArrSplit.length > 0) {
                str3 = strArrSplit[0];
            } else {
                str3 = null;
            }
        }
        map.put("uuid", str3);
        map.put("model", Build.MODEL);
        Context context = this.f963a;
        map.put("avc", String.valueOf(com.xiaomi.push.g.a(context, context.getPackageName())));
        map.put("pvc", String.valueOf(40002));
        map.put("cvc", String.valueOf(46));
        huVar.a(map);
        ho hoVarA = ho.a(this.f963a);
        if (hoVarA != null) {
            hoVarA.a(huVar, this.f963a.getPackageName());
        }
    }

    private void a(boolean z) {
        if (m1211c()) {
            int iIncrementAndGet = (z ? this.f968b : this.c).incrementAndGet();
            String str = GT.Annotations.GT_Object.TYPE.SHORT;
            com.xiaomi.channel.commonutils.logger.b.b(String.format("[HB] %s ping interval count: %s", z ? GT.Annotations.GT_Object.TYPE.SHORT : GT.Annotations.GT_Object.TYPE.LONG, Integer.valueOf(iIncrementAndGet)));
            if (iIncrementAndGet >= 5) {
                String strD = z ? a.d() : a.e();
                int i = this.f964a.getInt(strD, 0) + iIncrementAndGet;
                this.f964a.edit().putInt(strD, i).apply();
                if (!z) {
                    str = GT.Annotations.GT_Object.TYPE.LONG;
                }
                com.xiaomi.channel.commonutils.logger.b.m538a(String.format("[HB] accumulate %s hb count(%s) and write to file. ", str, Integer.valueOf(i)));
                (z ? this.f968b : this.c).set(0);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m1209a() {
        return this.f966a.get() >= Math.max(at.a(this.f963a).a(hv.IntelligentHeartbeatNATCountInt.a(), 5), 3);
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("W-") || str.startsWith("M-");
    }

    private long b() {
        return this.f964a.getLong(a.j(), -1L);
    }

    private void b(String str) {
        SharedPreferences.Editor editorRemove;
        if ("WIFI-ID-UNKNOWN".equals(str)) {
            String str2 = this.f965a;
            if (str2 == null || !str2.startsWith("W-")) {
                str = null;
                this.f965a = str;
            }
        } else {
            this.f965a = str;
        }
        int i = this.f964a.getInt(a.a(this.f965a), -1);
        long j = this.f964a.getLong(a.b(this.f965a), -1L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != -1) {
            if (j == -1) {
                editorRemove = this.f964a.edit().putLong(a.b(this.f965a), jCurrentTimeMillis + c());
            } else if (jCurrentTimeMillis > j) {
                editorRemove = this.f964a.edit().remove(a.a(this.f965a)).remove(a.b(this.f965a));
            }
            editorRemove.apply();
        }
        this.f966a.getAndSet(0);
        if (TextUtils.isEmpty(this.f965a) || a() != -1) {
            this.f967a = false;
        } else {
            this.f967a = true;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a(String.format("[HB] network changed, netid:%s, %s", this.f965a, Boolean.valueOf(this.f967a)));
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private boolean m1210b() {
        return (TextUtils.isEmpty(this.f965a) || !this.f965a.startsWith("M-") || at.a(this.f963a).a(hv.IntelligentHeartbeatUseInMobileNetworkBoolean.a(), false)) ? false : true;
    }

    private long c() {
        return at.a(this.f963a).a(hv.ShortHeartbeatEffectivePeriodMsLong.a(), 777600000L);
    }

    private void c(String str) {
        if (a(str)) {
            this.f964a.edit().putInt(a.a(str), 235000).apply();
            this.f964a.edit().putLong(a.b(this.f965a), System.currentTimeMillis() + c()).apply();
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m1211c() {
        return d() && at.a(this.f963a).a(hv.IntelligentHeartbeatDataCollectSwitchBoolean.a(), true) && com.xiaomi.push.r.China.name().equals(com.xiaomi.push.service.a.a(this.f963a).a());
    }

    private void d(String str) {
        String str2;
        String string;
        if (m1211c() && !TextUtils.isEmpty(str)) {
            if (str.startsWith("W-")) {
                str2 = ExifInterface.LONGITUDE_WEST;
            } else if (!str.startsWith("M-")) {
                return;
            } else {
                str2 = "M";
            }
            String strValueOf = String.valueOf(235000);
            String strValueOf2 = String.valueOf(System.currentTimeMillis() / 1000);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(":::");
            sb.append(str2);
            sb.append(":::");
            sb.append(strValueOf);
            sb.append(":::");
            sb.append(strValueOf2);
            String string2 = this.f964a.getString(a.f(), null);
            if (TextUtils.isEmpty(string2)) {
                string = sb.toString();
            } else {
                string = string2 + "###" + sb.toString();
            }
            this.f964a.edit().putString(a.f(), string).apply();
        }
    }

    private boolean d() {
        return this.f970c && (this.f969b || ((b() > System.currentTimeMillis() ? 1 : (b() == System.currentTimeMillis() ? 0 : -1)) >= 0));
    }

    private void e() {
        if (this.f964a.getBoolean(a.a(), false)) {
            return;
        }
        this.f964a.edit().putBoolean(a.a(), true).apply();
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m1212e() {
        long j = this.f964a.getLong(a.c(), -1L);
        if (j == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return j > jCurrentTimeMillis || jCurrentTimeMillis - j >= 259200000;
    }

    private void f() {
        String strG;
        int i = this.f961a;
        if (i != 0) {
            strG = i != 1 ? null : a.h();
        } else {
            strG = a.g();
        }
        if (TextUtils.isEmpty(strG)) {
            return;
        }
        if (this.f964a.getLong(a.i(), -1L) == -1) {
            this.f962a = System.currentTimeMillis();
            this.f964a.edit().putLong(a.i(), this.f962a).apply();
        }
        this.f964a.edit().putInt(strG, this.f964a.getInt(strG, 0) + 1).apply();
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    private boolean m1213f() {
        if (this.f962a == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f962a;
        return j > jCurrentTimeMillis || jCurrentTimeMillis - j >= 259200000;
    }

    private void g() {
        int i;
        String[] strArrSplit;
        String[] strArrSplit2;
        if (m1211c()) {
            String string = this.f964a.getString(a.f(), null);
            char c = 1;
            char c2 = 0;
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split("###")) != null) {
                int i2 = 0;
                while (i2 < strArrSplit.length) {
                    if (!TextUtils.isEmpty(strArrSplit[i2]) && (strArrSplit2 = strArrSplit[i2].split(":::")) != null && strArrSplit2.length >= 4) {
                        String str = strArrSplit2[c2];
                        String str2 = strArrSplit2[c];
                        String str3 = strArrSplit2[2];
                        String str4 = strArrSplit2[3];
                        HashMap map = new HashMap();
                        map.put(NotificationCompat.CATEGORY_EVENT, "change");
                        map.put("model", Build.MODEL);
                        map.put("net_type", str2);
                        map.put("net_name", str);
                        map.put("interval", str3);
                        map.put("timestamp", str4);
                        a("category_hb_change", null, map);
                        com.xiaomi.channel.commonutils.logger.b.m538a("[HB] report hb changed events.");
                    }
                    i2++;
                    c = 1;
                    c2 = 0;
                }
                this.f964a.edit().remove(a.f()).apply();
            }
            if (this.f964a.getBoolean(a.a(), false) && !this.f964a.getBoolean(a.b(), false)) {
                HashMap map2 = new HashMap();
                map2.put(NotificationCompat.CATEGORY_EVENT, "support");
                map2.put("model", Build.MODEL);
                map2.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
                a("category_hb_change", null, map2);
                com.xiaomi.channel.commonutils.logger.b.m538a("[HB] report support wifi digest events.");
                this.f964a.edit().putBoolean(a.b(), true).apply();
            }
            if (m1212e()) {
                int i3 = this.f964a.getInt(a.d(), 0);
                int i4 = this.f964a.getInt(a.e(), 0);
                if (i3 > 0 || i4 > 0) {
                    long j = this.f964a.getLong(a.c(), -1L);
                    String strValueOf = String.valueOf(235000);
                    String strValueOf2 = String.valueOf(j);
                    String strValueOf3 = String.valueOf(System.currentTimeMillis());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("interval", strValueOf);
                        jSONObject.put("c_short", String.valueOf(i3));
                        jSONObject.put("c_long", String.valueOf(i4));
                        jSONObject.put("count", String.valueOf(i3 + i4));
                        jSONObject.put("start_time", strValueOf2);
                        jSONObject.put("end_time", strValueOf3);
                        String string2 = jSONObject.toString();
                        HashMap map3 = new HashMap();
                        map3.put(NotificationCompat.CATEGORY_EVENT, "long_and_short_hb_count");
                        a("category_hb_count", string2, map3);
                        com.xiaomi.channel.commonutils.logger.b.m538a("[HB] report short/long hb count events.");
                    } catch (Throwable unused) {
                    }
                }
                this.f964a.edit().putInt(a.d(), 0).putInt(a.e(), 0).putLong(a.c(), System.currentTimeMillis()).apply();
            }
            if (m1213f()) {
                String strValueOf4 = String.valueOf(this.f962a);
                String strValueOf5 = String.valueOf(System.currentTimeMillis());
                int i5 = this.f964a.getInt(a.g(), 0);
                if (i5 > 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("net_type", "M");
                        jSONObject2.put("ptc", i5);
                        jSONObject2.put("start_time", strValueOf4);
                        jSONObject2.put("end_time", strValueOf5);
                        String string3 = jSONObject2.toString();
                        HashMap map4 = new HashMap();
                        map4.put(NotificationCompat.CATEGORY_EVENT, "ptc_event");
                        a("category_lc_ptc", string3, map4);
                        com.xiaomi.channel.commonutils.logger.b.m538a("[HB] report ping timeout count events of mobile network.");
                        this.f964a.edit().putInt(a.g(), 0).apply();
                    } catch (Throwable unused2) {
                        i = 0;
                        this.f964a.edit().putInt(a.g(), 0).apply();
                    }
                }
                i = 0;
                int i6 = this.f964a.getInt(a.h(), i);
                if (i6 > 0) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("net_type", ExifInterface.LONGITUDE_WEST);
                        jSONObject3.put("ptc", i6);
                        jSONObject3.put("start_time", strValueOf4);
                        jSONObject3.put("end_time", strValueOf5);
                        String string4 = jSONObject3.toString();
                        HashMap map5 = new HashMap();
                        map5.put(NotificationCompat.CATEGORY_EVENT, "ptc_event");
                        a("category_lc_ptc", string4, map5);
                        com.xiaomi.channel.commonutils.logger.b.m538a("[HB] report ping timeout count events of wifi network.");
                    } catch (Throwable unused3) {
                    }
                    this.f964a.edit().putInt(a.h(), 0).apply();
                }
                this.f962a = System.currentTimeMillis();
                this.f964a.edit().putLong(a.i(), this.f962a).apply();
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m1214a() {
        int iA;
        long jB = gc.b();
        if (this.f970c && !m1210b() && ((at.a(this.f963a).a(hv.IntelligentHeartbeatSwitchBoolean.a(), true) || b() >= System.currentTimeMillis()) && (iA = a()) != -1)) {
            jB = iA;
        }
        if (!TextUtils.isEmpty(this.f965a) && !"WIFI-ID-UNKNOWN".equals(this.f965a) && this.f961a == 1) {
            a(jB < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("[HB] ping interval:" + jB);
        return jB;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1215a() {
    }

    public void a(int i) {
        this.f964a.edit().putLong(a.j(), System.currentTimeMillis() + ((long) (i * 1000))).apply();
    }

    public synchronized void a(NetworkInfo networkInfo) {
        if (d()) {
            String str = null;
            if (networkInfo == null) {
                b(null);
            } else if (networkInfo.getType() == 0) {
                String subtypeName = networkInfo.getSubtypeName();
                if (!TextUtils.isEmpty(subtypeName) && !MiuiOs.UNKNOWN.equalsIgnoreCase(subtypeName)) {
                    str = "M-" + subtypeName;
                }
                b(str);
                this.f961a = 0;
            } else if (networkInfo.getType() == 1 || networkInfo.getType() == 6) {
                b("WIFI-ID-UNKNOWN");
                this.f961a = 1;
            } else {
                b(null);
            }
            this.f961a = -1;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m1216a(String str) {
        if (!TextUtils.isEmpty(str)) {
            e();
        }
        if (d() && !TextUtils.isEmpty(str)) {
            b("W-" + str);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m1217b() {
        if (d()) {
            f();
            if (this.f967a && !TextUtils.isEmpty(this.f965a) && this.f965a.equals(this.b)) {
                this.f966a.getAndIncrement();
                com.xiaomi.channel.commonutils.logger.b.m538a("[HB] ping timeout count:" + this.f966a);
                if (m1209a()) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("[HB] change hb interval for net:" + this.f965a);
                    c(this.f965a);
                    this.f967a = false;
                    this.f966a.getAndSet(0);
                    d(this.f965a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m1218c() {
        if (d()) {
            this.b = this.f965a;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m1219d() {
        if (d()) {
            g();
            if (this.f967a) {
                this.f966a.getAndSet(0);
            }
        }
    }
}
