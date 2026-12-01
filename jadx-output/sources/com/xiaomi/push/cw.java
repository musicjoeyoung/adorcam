package com.xiaomi.push;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.Key;
import com.google.common.base.Ascii;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cookie.SerializableCookie;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.module.PushChannelRegion;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    protected static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f175a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static cw f176a;
    private static String c;
    private static String d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f178a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cv f179a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected b f180a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f181a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected final Map<String, ct> f182a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final long f183b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f184b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private long f185c;
    protected static final Map<String, cs> b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static boolean f177a = false;

    public interface a {
        cw a(Context context, cv cvVar, b bVar, String str);
    }

    public interface b {
        String a(String str);
    }

    protected cw(Context context, cv cvVar, b bVar, String str) {
        this(context, cvVar, bVar, str, null, null);
    }

    protected cw(Context context, cv cvVar, b bVar, String str, String str2, String str3) {
        this.f182a = new HashMap();
        this.f181a = "0";
        this.f178a = 0L;
        this.f183b = 15L;
        this.f185c = 0L;
        this.f184b = "isp_prov_city_country_ip";
        this.f180a = bVar;
        this.f179a = cvVar == null ? new cx(this) : cvVar;
        this.f181a = str;
        c = str2 == null ? context.getPackageName() : str2;
        d = str3 == null ? f() : str3;
    }

    public static synchronized cw a() {
        cw cwVar;
        cwVar = f176a;
        if (cwVar == null) {
            throw new IllegalStateException("the host manager is not initialized yet.");
        }
        return cwVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static String m701a() {
        NetworkInfo activeNetworkInfo;
        Context context = a;
        if (context == null) {
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return EnvironmentCompat.MEDIA_UNKNOWN;
            }
            if (activeNetworkInfo.getType() != 1) {
                return activeNetworkInfo.getTypeName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + activeNetworkInfo.getSubtypeName();
            }
            WifiManager wifiManager = (WifiManager) a.getSystemService("wifi");
            if (wifiManager != null && wifiManager.getConnectionInfo() != null) {
                return "WIFI-" + wifiManager.getConnectionInfo().getSSID();
            }
            return EnvironmentCompat.MEDIA_UNKNOWN;
        } catch (Throwable unused) {
        }
    }

    static String a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
            for (int i = 0; i < bytes.length; i++) {
                byte b2 = bytes[i];
                int i2 = b2 & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b2 & Ascii.SI) ^ ((byte) (((b2 >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    private ArrayList<cs> a(ArrayList<String> arrayList) {
        JSONObject jSONObject;
        m710d();
        synchronized (this.f182a) {
            m706a();
            for (String str : this.f182a.keySet()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        Map<String, cs> map = b;
        synchronized (map) {
            for (Object obj : map.values().toArray()) {
                cs csVar = (cs) obj;
                if (!csVar.b()) {
                    b.remove(csVar.f172b);
                }
            }
        }
        if (!arrayList.contains(b())) {
            arrayList.add(b());
        }
        ArrayList<cs> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = bk.e(a) ? "wifi" : "wap";
            String strA = a(arrayList, str2, this.f181a, true);
            if (!TextUtils.isEmpty(strA)) {
                JSONObject jSONObject2 = new JSONObject(strA);
                com.xiaomi.channel.commonutils.logger.b.b(strA);
                if ("OK".equalsIgnoreCase(jSONObject2.getString(ExifInterface.LATITUDE_SOUTH))) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("R");
                    String string = jSONObject3.getString("province");
                    String string2 = jSONObject3.getString("city");
                    String string3 = jSONObject3.getString("isp");
                    String string4 = jSONObject3.getString("ip");
                    String string5 = jSONObject3.getString("country");
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(str2);
                    com.xiaomi.channel.commonutils.logger.b.c("get bucket: net=" + string3 + ", hosts=" + jSONObject4.toString());
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        String str3 = arrayList.get(i2);
                        JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray(str3);
                        if (jSONArrayOptJSONArray == null) {
                            com.xiaomi.channel.commonutils.logger.b.m538a("no bucket found for " + str3);
                            jSONObject = jSONObject4;
                        } else {
                            cs csVar2 = new cs(str3);
                            int i3 = 0;
                            while (i3 < jSONArrayOptJSONArray.length()) {
                                String string6 = jSONArrayOptJSONArray.getString(i3);
                                if (!TextUtils.isEmpty(string6)) {
                                    csVar2.a(new db(string6, jSONArrayOptJSONArray.length() - i3));
                                }
                                i3++;
                                jSONObject4 = jSONObject4;
                            }
                            jSONObject = jSONObject4;
                            arrayList2.set(i2, csVar2);
                            csVar2.g = string5;
                            csVar2.c = string;
                            csVar2.e = string3;
                            csVar2.f = string4;
                            csVar2.d = string2;
                            if (jSONObject3.has("stat-percent")) {
                                csVar2.a(jSONObject3.getDouble("stat-percent"));
                            }
                            if (jSONObject3.has("stat-domain")) {
                                csVar2.b(jSONObject3.getString("stat-domain"));
                            }
                            if (jSONObject3.has("ttl")) {
                                csVar2.a(((long) jSONObject3.getInt("ttl")) * 1000);
                            }
                            m705a(csVar2.a());
                        }
                        i2++;
                        jSONObject4 = jSONObject;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("reserved");
                    if (jSONObjectOptJSONObject != null) {
                        long j = jSONObject3.has("reserved-ttl") ? ((long) jSONObject3.getInt("reserved-ttl")) * 1000 : 604800000L;
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(next);
                            if (jSONArrayOptJSONArray2 == null) {
                                com.xiaomi.channel.commonutils.logger.b.m538a("no bucket found for " + next);
                            } else {
                                cs csVar3 = new cs(next);
                                csVar3.a(j);
                                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                    String string7 = jSONArrayOptJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        csVar3.a(new db(string7, jSONArrayOptJSONArray2.length() - i4));
                                    }
                                }
                                Map<String, cs> map2 = b;
                                synchronized (map2) {
                                    if (this.f179a.a(next)) {
                                        map2.put(next, csVar3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            cs csVar4 = arrayList2.get(i5);
            if (csVar4 != null) {
                a(arrayList.get(i5), csVar4);
            }
        }
        m709c();
        return arrayList2;
    }

    public static synchronized void a(Context context, cv cvVar, b bVar, String str, String str2, String str3) {
        Context applicationContext = context.getApplicationContext();
        a = applicationContext;
        if (applicationContext == null) {
            a = context;
        }
        if (f176a == null) {
            a aVar = f175a;
            if (aVar == null) {
                f176a = new cw(context, cvVar, bVar, str, str2, str3);
            } else {
                f176a = aVar.a(context, cvVar, bVar, str);
            }
        }
    }

    public static synchronized void a(a aVar) {
        f175a = aVar;
        f176a = null;
    }

    public static void a(String str, String str2) {
        Map<String, cs> map = b;
        cs csVar = map.get(str);
        synchronized (map) {
            try {
                if (csVar == null) {
                    cs csVar2 = new cs(str);
                    csVar2.a(604800000L);
                    csVar2.m694a(str2);
                    map.put(str, csVar2);
                } else {
                    csVar.m694a(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String f() {
        try {
            PackageInfo packageInfo = a.getPackageManager().getPackageInfo(a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public cs m702a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty");
        }
        return a(new URL(str).getHost(), true);
    }

    public cs a(String str, boolean z) {
        cs csVarE;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        if (!this.f179a.a(str)) {
            return null;
        }
        cs csVarC = c(str);
        if (csVarC == null || !csVarC.b()) {
            return (z && bk.b(a) && (csVarE = e(str)) != null) ? csVarE : new cy(this, str, csVarC);
        }
        return csVarC;
    }

    protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<bj> arrayList3 = new ArrayList();
        arrayList3.add(new bh("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new bh("conpt", a(bk.m644a(a))));
        }
        if (z) {
            arrayList3.add(new bh("reserved", "1"));
        }
        arrayList3.add(new bh("uuid", str2));
        arrayList3.add(new bh(com.xm.adorcam.common.Constants.Intent.INTENT_LIST_KEY, bq.a(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP)));
        arrayList3.add(new bh("countrycode", com.xiaomi.push.service.a.a(a).b()));
        cs csVarC = c(b());
        String str3 = String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", b());
        if (csVarC == null) {
            arrayList2.add(str3);
            Map<String, cs> map = b;
            synchronized (map) {
                cs csVar = map.get("resolver.msg.xiaomi.net");
                if (csVar != null) {
                    Iterator<String> it = csVar.a(true).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", it.next()));
                    }
                }
            }
        } else {
            arrayList2 = csVarC.a(str3);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e = null;
        while (it2.hasNext()) {
            Uri.Builder builderBuildUpon = Uri.parse(it2.next()).buildUpon();
            for (bj bjVar : arrayList3) {
                builderBuildUpon.appendQueryParameter(bjVar.a(), bjVar.b());
            }
            try {
                b bVar = this.f180a;
                return bVar == null ? bk.a(a, new URL(builderBuildUpon.toString())) : bVar.a(builderBuildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("network exception: " + e.getMessage());
        throw e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected JSONObject m703a() {
        JSONObject jSONObject;
        synchronized (this.f182a) {
            jSONObject = new JSONObject();
            jSONObject.put("ver", 2);
            JSONArray jSONArray = new JSONArray();
            Iterator<ct> it = this.f182a.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m698a());
            }
            jSONObject.put("data", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<cs> it2 = b.values().iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().m693a());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m704a() {
        synchronized (this.f182a) {
            this.f182a.clear();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m705a(String str) {
        this.f184b = str;
    }

    public void a(String str, cs csVar) {
        if (TextUtils.isEmpty(str) || csVar == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + csVar);
        }
        if (this.f179a.a(str)) {
            synchronized (this.f182a) {
                m706a();
                if (this.f182a.containsKey(str)) {
                    this.f182a.get(str).a(csVar);
                } else {
                    ct ctVar = new ct(str);
                    ctVar.a(csVar);
                    this.f182a.put(str, ctVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean m706a() {
        synchronized (this.f182a) {
            if (f177a) {
                return true;
            }
            f177a = true;
            this.f182a.clear();
            try {
                String strD = d();
                if (!TextUtils.isEmpty(strD)) {
                    m708b(strD);
                    com.xiaomi.channel.commonutils.logger.b.b("loading the new hosts succeed");
                    return true;
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m538a("load bucket failure: " + th.getMessage());
            }
            return false;
        }
    }

    public cs b(String str) {
        return a(str, true);
    }

    protected String b() {
        String strA = com.xiaomi.push.service.a.a(a).a();
        return (TextUtils.isEmpty(strA) || PushChannelRegion.China.name().equals(strA)) ? "resolver.msg.xiaomi.net" : "resolver.msg.global.xiaomi.net";
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m707b() {
        ArrayList<String> arrayList;
        synchronized (this.f182a) {
            m706a();
            arrayList = new ArrayList<>(this.f182a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ct ctVar = this.f182a.get(arrayList.get(size));
                if (ctVar != null && ctVar.a() != null) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<cs> arrayListA = a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayListA.get(i) != null) {
                a(arrayList.get(i), arrayListA.get(i));
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m708b(String str) {
        synchronized (this.f182a) {
            this.f182a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ver") != 2) {
                throw new JSONException("Bad version");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    ct ctVarA = new ct().a(jSONArrayOptJSONArray.getJSONObject(i));
                    this.f182a.put(ctVarA.m696a(), ctVarA);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("reserved");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i2);
                    String strOptString = jSONObject2.optString(SerializableCookie.HOST);
                    if (!TextUtils.isEmpty(strOptString)) {
                        try {
                            cs csVarA = new cs(strOptString).a(jSONObject2);
                            b.put(csVarA.f172b, csVarA);
                            com.xiaomi.channel.commonutils.logger.b.m538a("load local reserved host for " + csVarA.f172b);
                        } catch (JSONException unused) {
                            com.xiaomi.channel.commonutils.logger.b.m538a("parse reserved host fail.");
                        }
                    }
                }
            }
        }
    }

    protected cs c(String str) {
        ct ctVar;
        cs csVarA;
        synchronized (this.f182a) {
            m706a();
            ctVar = this.f182a.get(str);
        }
        if (ctVar == null || (csVarA = ctVar.a()) == null) {
            return null;
        }
        return csVarA;
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f182a) {
            for (Map.Entry<String, ct> entry : this.f182a.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":\n");
                sb.append(entry.getValue().toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m709c() {
        synchronized (this.f182a) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(a.openFileOutput(e(), 0)));
                String string = m703a().toString();
                if (!TextUtils.isEmpty(string)) {
                    bufferedWriter.write(string);
                }
                bufferedWriter.close();
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.m538a("persist bucket failure: " + e.getMessage());
            }
        }
    }

    public cs d(String str) {
        cs csVar;
        Map<String, cs> map = b;
        synchronized (map) {
            csVar = map.get(str);
        }
        return csVar;
    }

    protected String d() {
        BufferedReader bufferedReader;
        try {
            try {
                File file = new File(a.getFilesDir(), e());
                if (!file.isFile()) {
                    ac.a((Closeable) null);
                    return null;
                }
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb.toString();
                            ac.a(bufferedReader);
                            return string;
                        }
                        sb.append(line);
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("load host exception " + th.getMessage());
            return null;
        } finally {
            ac.a(bufferedReader);
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m710d() {
        String next;
        synchronized (this.f182a) {
            Iterator<ct> it = this.f182a.values().iterator();
            while (it.hasNext()) {
                it.next().a(true);
            }
            while (true) {
                Iterator<String> it2 = this.f182a.keySet().iterator();
                do {
                    if (it2.hasNext()) {
                        next = it2.next();
                    }
                } while (!this.f182a.get(next).m697a().isEmpty());
                this.f182a.remove(next);
            }
        }
    }

    protected cs e(String str) {
        if (System.currentTimeMillis() - this.f185c <= this.f178a * OkGo.DEFAULT_MILLISECONDS) {
            return null;
        }
        this.f185c = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        cs csVar = a(arrayList).get(0);
        if (csVar != null) {
            this.f178a = 0L;
            return csVar;
        }
        long j = this.f178a;
        if (j >= 15) {
            return null;
        }
        this.f178a = j + 1;
        return null;
    }

    protected String e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) a.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return "com.xiaomi";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return "com.xiaomi";
    }
}
