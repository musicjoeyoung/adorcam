package com.xiaomi.push;

import android.os.Bundle;
import com.xm.adorcam.common.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class gl extends gn {
    private a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, String> f416a;

    public static class a {
        public static final a a = new a("get");
        public static final a b = new a("set");
        public static final a c = new a(Constants.JsonKey.JSON_RESULT_KEY);
        public static final a d = new a(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        public static final a e = new a("command");

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f417a;

        private a(String str) {
            this.f417a = str;
        }

        public static a a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            a aVar = a;
            if (aVar.toString().equals(lowerCase)) {
                return aVar;
            }
            a aVar2 = b;
            if (aVar2.toString().equals(lowerCase)) {
                return aVar2;
            }
            a aVar3 = d;
            if (aVar3.toString().equals(lowerCase)) {
                return aVar3;
            }
            a aVar4 = c;
            if (aVar4.toString().equals(lowerCase)) {
                return aVar4;
            }
            a aVar5 = e;
            if (aVar5.toString().equals(lowerCase)) {
                return aVar5;
            }
            return null;
        }

        public String toString() {
            return this.f417a;
        }
    }

    public gl() {
        this.a = a.a;
        this.f416a = new HashMap();
    }

    public gl(Bundle bundle) {
        super(bundle);
        this.a = a.a;
        this.f416a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.a = a.a(bundle.getString("ext_iq_type"));
        }
    }

    @Override // com.xiaomi.push.gn
    public Bundle a() {
        Bundle bundleA = super.a();
        a aVar = this.a;
        if (aVar != null) {
            bundleA.putString("ext_iq_type", aVar.toString());
        }
        return bundleA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public a m921a() {
        return this.a;
    }

    @Override // com.xiaomi.push.gn
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo922a() {
        String str;
        StringBuilder sb = new StringBuilder("<iq ");
        if (j() != null) {
            sb.append("id=\"" + j() + "\" ");
        }
        if (l() != null) {
            sb.append("to=\"");
            sb.append(gy.a(l()));
            sb.append("\" ");
        }
        if (m() != null) {
            sb.append("from=\"");
            sb.append(gy.a(m()));
            sb.append("\" ");
        }
        if (k() != null) {
            sb.append("chid=\"");
            sb.append(gy.a(k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f416a.entrySet()) {
            sb.append(gy.a(entry.getKey()));
            sb.append("=\"");
            sb.append(gy.a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.a == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(m921a());
            str = "\">";
        }
        sb.append(str);
        String strB = b();
        if (strB != null) {
            sb.append(strB);
        }
        sb.append(o());
        gr grVarA = a();
        if (grVarA != null) {
            sb.append(grVarA.m926a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    public void a(a aVar) {
        if (aVar == null) {
            aVar = a.a;
        }
        this.a = aVar;
    }

    public synchronized void a(Map<String, String> map) {
        this.f416a.putAll(map);
    }

    public String b() {
        return null;
    }
}
