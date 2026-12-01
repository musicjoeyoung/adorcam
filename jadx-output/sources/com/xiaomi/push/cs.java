package com.xiaomi.push;

import android.text.TextUtils;
import com.lzy.okgo.cookie.SerializableCookie;
import com.xm.adorcam.common.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cs {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f169a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f170a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f172b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    protected String h;
    private String i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<db> f171a = new ArrayList<>();
    private double a = 0.1d;
    private String j = "s.mi1.cc";
    private long b = 86400000;

    public cs(String str) {
        this.f170a = "";
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f169a = System.currentTimeMillis();
        this.f171a.add(new db(str, -1));
        this.f170a = cw.m701a();
        this.f172b = str;
    }

    private synchronized void c(String str) {
        Iterator<db> it = this.f171a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f188a, str)) {
                it.remove();
            }
        }
    }

    public synchronized cs a(JSONObject jSONObject) {
        this.f170a = jSONObject.optString("net");
        this.b = jSONObject.getLong("ttl");
        this.a = jSONObject.getDouble("pct");
        this.f169a = jSONObject.getLong(Constants.JsonKey.JSON_TS_KEY);
        this.d = jSONObject.optString("city");
        this.c = jSONObject.optString("prv");
        this.g = jSONObject.optString("cty");
        this.e = jSONObject.optString("isp");
        this.f = jSONObject.optString("ip");
        this.f172b = jSONObject.optString(SerializableCookie.HOST);
        this.h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            a(new db().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public synchronized String a() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        if (TextUtils.isEmpty(this.e)) {
            return "hardcode_isp";
        }
        String strA = bq.a(new String[]{this.e, this.c, this.d, this.g, this.f}, "_");
        this.i = strA;
        return strA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<String> m692a() {
        return a(false);
    }

    public ArrayList<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty.");
        }
        URL url = new URL(str);
        if (!TextUtils.equals(url.getHost(), this.f172b)) {
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = a(true).iterator();
        while (it.hasNext()) {
            cu cuVarA = cu.a(it.next(), url.getPort());
            arrayList.add(new URL(url.getProtocol(), cuVarA.m700a(), cuVarA.a(), url.getFile()).toString());
        }
        return arrayList;
    }

    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        int iIndexOf;
        int size = this.f171a.size();
        db[] dbVarArr = new db[size];
        this.f171a.toArray(dbVarArr);
        Arrays.sort(dbVarArr);
        arrayList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            db dbVar = dbVarArr[i];
            String strSubstring = (z || (iIndexOf = dbVar.f188a.indexOf(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR)) == -1) ? dbVar.f188a : dbVar.f188a.substring(0, iIndexOf);
            arrayList.add(strSubstring);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m693a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("net", this.f170a);
        jSONObject.put("ttl", this.b);
        jSONObject.put("pct", this.a);
        jSONObject.put(Constants.JsonKey.JSON_TS_KEY, this.f169a);
        jSONObject.put("city", this.d);
        jSONObject.put("prv", this.c);
        jSONObject.put("cty", this.g);
        jSONObject.put("isp", this.e);
        jSONObject.put("ip", this.f);
        jSONObject.put(SerializableCookie.HOST, this.f172b);
        jSONObject.put("xf", this.h);
        JSONArray jSONArray = new JSONArray();
        Iterator<db> it = this.f171a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public void a(double d) {
        this.a = d;
    }

    public void a(long j) {
        if (j > 0) {
            this.b = j;
        } else {
            throw new IllegalArgumentException("the duration is invalid " + j);
        }
    }

    synchronized void a(db dbVar) {
        c(dbVar.f188a);
        this.f171a.add(dbVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m694a(String str) {
        a(new db(str));
    }

    public void a(String str, int i, long j, long j2, Exception exc) {
        a(str, new cr(i, j, j2, exc));
    }

    public void a(String str, long j, long j2) {
        try {
            b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    public void a(String str, long j, long j2, Exception exc) {
        try {
            b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    public synchronized void a(String str, cr crVar) {
        for (db dbVar : this.f171a) {
            if (TextUtils.equals(str, dbVar.f188a)) {
                dbVar.a(crVar);
                break;
            }
        }
    }

    public synchronized void a(String[] strArr) {
        int i;
        int size = this.f171a.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (i < length) {
                if (TextUtils.equals(this.f171a.get(size).f188a, strArr[i])) {
                    this.f171a.remove(size);
                    break;
                }
                i++;
            }
            size--;
        }
        int i2 = 0;
        for (db dbVar : this.f171a) {
            if (dbVar.a > i2) {
                i2 = dbVar.a;
            }
        }
        while (i < strArr.length) {
            a(new db(strArr[i], (strArr.length + i2) - i));
            i++;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m695a() {
        return TextUtils.equals(this.f170a, cw.m701a());
    }

    public boolean a(cs csVar) {
        return TextUtils.equals(this.f170a, csVar.f170a);
    }

    public void b(String str) {
        this.j = str;
    }

    public void b(String str, long j, long j2) {
        a(str, 0, j, j2, null);
    }

    public void b(String str, long j, long j2, Exception exc) {
        a(str, -1, j, j2, exc);
    }

    public boolean b() {
        return System.currentTimeMillis() - this.f169a < this.b;
    }

    boolean c() {
        long j = this.b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f169a;
        return jCurrentTimeMillis - j2 > j || (jCurrentTimeMillis - j2 > this.b && this.f170a.startsWith("WIFI-"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f170a);
        sb.append("\n");
        sb.append(a());
        for (db dbVar : this.f171a) {
            sb.append("\n");
            sb.append(dbVar.toString());
        }
        sb.append("\n");
        return sb.toString();
    }
}
