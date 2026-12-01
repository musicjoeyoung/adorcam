package com.xiaomi.push;

import android.text.TextUtils;
import com.lzy.okgo.cookie.SerializableCookie;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class ct {
    private String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ArrayList<cs> f173a = new ArrayList<>();

    public ct() {
    }

    public ct(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.a = str;
    }

    public synchronized cs a() {
        for (int size = this.f173a.size() - 1; size >= 0; size--) {
            cs csVar = this.f173a.get(size);
            if (csVar.m695a()) {
                cw.a().m705a(csVar.a());
                return csVar;
            }
        }
        return null;
    }

    public synchronized ct a(JSONObject jSONObject) {
        this.a = jSONObject.getString(SerializableCookie.HOST);
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f173a.add(new cs(this.a).a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m696a() {
        return this.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ArrayList<cs> m697a() {
        return this.f173a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m698a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put(SerializableCookie.HOST, this.a);
        JSONArray jSONArray = new JSONArray();
        Iterator<cs> it = this.f173a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m693a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public synchronized void a(cs csVar) {
        int i = 0;
        while (i < this.f173a.size()) {
            if (this.f173a.get(i).a(csVar)) {
                this.f173a.set(i, csVar);
                break;
            }
            i++;
        }
        if (i >= this.f173a.size()) {
            this.f173a.add(csVar);
        }
    }

    public synchronized void a(boolean z) {
        ArrayList<cs> arrayList;
        for (int size = this.f173a.size() - 1; size >= 0; size--) {
            cs csVar = this.f173a.get(size);
            if (z) {
                if (csVar.c()) {
                    arrayList = this.f173a;
                    arrayList.remove(size);
                }
            } else if (!csVar.b()) {
                arrayList = this.f173a;
                arrayList.remove(size);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("\n");
        Iterator<cs> it = this.f173a.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }
}
