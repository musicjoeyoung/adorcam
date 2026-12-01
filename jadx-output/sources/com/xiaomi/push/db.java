package com.xiaomi.push;

import com.lzy.okgo.cookie.SerializableCookie;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class db implements Comparable<db> {
    protected int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f187a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f188a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final LinkedList<cr> f189a;

    public db() {
        this(null, 0);
    }

    public db(String str) {
        this(str, 0);
    }

    public db(String str, int i) {
        this.f189a = new LinkedList<>();
        this.f187a = 0L;
        this.f188a = str;
        this.a = i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(db dbVar) {
        if (dbVar == null) {
            return 1;
        }
        return dbVar.a - this.a;
    }

    public synchronized db a(JSONObject jSONObject) {
        this.f187a = jSONObject.getLong("tt");
        this.a = jSONObject.getInt("wt");
        this.f188a = jSONObject.getString(SerializableCookie.HOST);
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f189a.add(new cr().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public synchronized JSONObject a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("tt", this.f187a);
        jSONObject.put("wt", this.a);
        jSONObject.put(SerializableCookie.HOST, this.f188a);
        JSONArray jSONArray = new JSONArray();
        Iterator<cr> it = this.f189a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m691a());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    protected synchronized void a(cr crVar) {
        if (crVar != null) {
            this.f189a.add(crVar);
            int iA = crVar.a();
            if (iA > 0) {
                this.a += crVar.a();
            } else {
                int i = 0;
                for (int size = this.f189a.size() - 1; size >= 0 && this.f189a.get(size).a() < 0; size--) {
                    i++;
                }
                this.a += iA * i;
            }
            if (this.f189a.size() > 30) {
                this.a -= this.f189a.remove().a();
            }
        }
    }

    public String toString() {
        return this.f188a + Constants.COLON_SEPARATOR + this.a;
    }
}
