package com.xiaomi.push;

import com.xm.adorcam.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cr {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f167a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f168a;
    private long b;
    private long c;

    public cr() {
        this(0, 0L, 0L, null);
    }

    public cr(int i, long j, long j2, Exception exc) {
        this.a = i;
        this.f167a = j;
        this.c = j2;
        this.b = System.currentTimeMillis();
        if (exc != null) {
            this.f168a = exc.getClass().getSimpleName();
        }
    }

    public int a() {
        return this.a;
    }

    public cr a(JSONObject jSONObject) {
        this.f167a = jSONObject.getLong("cost");
        this.c = jSONObject.getLong("size");
        this.b = jSONObject.getLong(Constants.JsonKey.JSON_TS_KEY);
        this.a = jSONObject.getInt("wt");
        this.f168a = jSONObject.optString("expt");
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public JSONObject m691a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f167a);
        jSONObject.put("size", this.c);
        jSONObject.put(Constants.JsonKey.JSON_TS_KEY, this.b);
        jSONObject.put("wt", this.a);
        jSONObject.put("expt", this.f168a);
        return jSONObject;
    }
}
