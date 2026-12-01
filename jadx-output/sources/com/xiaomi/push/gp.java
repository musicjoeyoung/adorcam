package com.xiaomi.push;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class gp extends gn {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f424a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b f425a;
    private String b;

    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public gp(Bundle bundle) {
        super(bundle);
        this.f425a = b.available;
        this.b = null;
        this.a = Integer.MIN_VALUE;
        this.f424a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f425a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f424a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public gp(b bVar) {
        this.f425a = b.available;
        this.b = null;
        this.a = Integer.MIN_VALUE;
        this.f424a = null;
        a(bVar);
    }

    @Override // com.xiaomi.push.gn
    public Bundle a() {
        Bundle bundleA = super.a();
        b bVar = this.f425a;
        if (bVar != null) {
            bundleA.putString("ext_pres_type", bVar.toString());
        }
        String str = this.b;
        if (str != null) {
            bundleA.putString("ext_pres_status", str);
        }
        int i = this.a;
        if (i != Integer.MIN_VALUE) {
            bundleA.putInt("ext_pres_prio", i);
        }
        a aVar = this.f424a;
        if (aVar != null && aVar != a.available) {
            bundleA.putString("ext_pres_mode", this.f424a.toString());
        }
        return bundleA;
    }

    @Override // com.xiaomi.push.gn
    /* JADX INFO: renamed from: a */
    public String mo922a() {
        StringBuilder sb = new StringBuilder("<presence");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
            sb.append("\"");
        }
        if (j() != null) {
            sb.append(" id=\"");
            sb.append(j());
            sb.append("\"");
        }
        if (l() != null) {
            sb.append(" to=\"");
            sb.append(gy.a(l()));
            sb.append("\"");
        }
        if (m() != null) {
            sb.append(" from=\"");
            sb.append(gy.a(m()));
            sb.append("\"");
        }
        if (k() != null) {
            sb.append(" chid=\"");
            sb.append(gy.a(k()));
            sb.append("\"");
        }
        if (this.f425a != null) {
            sb.append(" type=\"");
            sb.append(this.f425a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.b != null) {
            sb.append("<status>");
            sb.append(gy.a(this.b));
            sb.append("</status>");
        }
        if (this.a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.a);
            sb.append("</priority>");
        }
        a aVar = this.f424a;
        if (aVar != null && aVar != a.available) {
            sb.append("<show>");
            sb.append(this.f424a);
            sb.append("</show>");
        }
        sb.append(o());
        gr grVarA = a();
        if (grVarA != null) {
            sb.append(grVarA.m926a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    public void a(int i) {
        if (i >= -128 && i <= 128) {
            this.a = i;
            return;
        }
        throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
    }

    public void a(a aVar) {
        this.f424a = aVar;
    }

    public void a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException("Type cannot be null");
        }
        this.f425a = bVar;
    }

    public void a(String str) {
        this.b = str;
    }
}
