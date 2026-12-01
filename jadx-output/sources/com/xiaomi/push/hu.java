package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class hu implements jb<hu, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f474a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f475a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f476a = new BitSet(3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f477a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f478a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f479b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f480b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f481c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f482d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f483e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f484f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f485g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f473a = new jr("ClientUploadDataItem");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 11, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 10, 4);
    private static final jj e = new jj("", (byte) 10, 5);
    private static final jj f = new jj("", (byte) 2, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", (byte) 11, 8);
    private static final jj i = new jj("", (byte) 11, 9);
    private static final jj j = new jj("", (byte) 13, 10);
    private static final jj k = new jj("", (byte) 11, 11);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hu huVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        if (!getClass().equals(huVar.getClass())) {
            return getClass().getName().compareTo(huVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m958a()).compareTo(Boolean.valueOf(huVar.m958a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m958a() && (iA11 = jc.a(this.f475a, huVar.f475a)) != 0) {
            return iA11;
        }
        int iCompareTo2 = Boolean.valueOf(m960b()).compareTo(Boolean.valueOf(huVar.m960b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m960b() && (iA10 = jc.a(this.f480b, huVar.f480b)) != 0) {
            return iA10;
        }
        int iCompareTo3 = Boolean.valueOf(m961c()).compareTo(Boolean.valueOf(huVar.m961c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m961c() && (iA9 = jc.a(this.f481c, huVar.f481c)) != 0) {
            return iA9;
        }
        int iCompareTo4 = Boolean.valueOf(m962d()).compareTo(Boolean.valueOf(huVar.m962d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m962d() && (iA8 = jc.a(this.f474a, huVar.f474a)) != 0) {
            return iA8;
        }
        int iCompareTo5 = Boolean.valueOf(m963e()).compareTo(Boolean.valueOf(huVar.m963e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m963e() && (iA7 = jc.a(this.f479b, huVar.f479b)) != 0) {
            return iA7;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(huVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA6 = jc.a(this.f478a, huVar.f478a)) != 0) {
            return iA6;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(huVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA5 = jc.a(this.f482d, huVar.f482d)) != 0) {
            return iA5;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(huVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA4 = jc.a(this.f483e, huVar.f483e)) != 0) {
            return iA4;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(huVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA3 = jc.a(this.f484f, huVar.f484f)) != 0) {
            return iA3;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(huVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA2 = jc.a(this.f477a, huVar.f477a)) != 0) {
            return iA2;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(huVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (!k() || (iA = jc.a(this.f485g, huVar.f485g)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f479b;
    }

    public hu a(long j2) {
        this.f474a = j2;
        m957a(true);
        return this;
    }

    public hu a(String str) {
        this.f475a = str;
        return this;
    }

    public hu a(Map<String, String> map) {
        this.f477a = map;
        return this;
    }

    public hu a(boolean z) {
        this.f478a = z;
        c(true);
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m954a() {
        return this.f475a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m955a() {
        return this.f477a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m956a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m956a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a == 11) {
                        this.f475a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a == 11) {
                        this.f480b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f481c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 10) {
                        this.f474a = jmVar.mo1099a();
                        m957a(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 10) {
                        this.f479b = jmVar.mo1099a();
                        b(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a == 2) {
                        this.f478a = jmVar.mo1110a();
                        c(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a == 11) {
                        this.f482d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 11) {
                        this.f483e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a == 11) {
                        this.f484f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a == 13) {
                        jl jlVarMo1102a = jmVar.mo1102a();
                        this.f477a = new HashMap(jlVarMo1102a.f806a * 2);
                        for (int i2 = 0; i2 < jlVarMo1102a.f806a; i2++) {
                            this.f477a.put(jmVar.mo1105a(), jmVar.mo1105a());
                        }
                        jmVar.h();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a == 11) {
                        this.f485g = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
            }
            jmVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f477a == null) {
            this.f477a = new HashMap();
        }
        this.f477a.put(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m957a(boolean z) {
        this.f476a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m958a() {
        return this.f475a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m959a(hu huVar) {
        if (huVar == null) {
            return false;
        }
        boolean zM958a = m958a();
        boolean zM958a2 = huVar.m958a();
        if ((zM958a || zM958a2) && !(zM958a && zM958a2 && this.f475a.equals(huVar.f475a))) {
            return false;
        }
        boolean zM960b = m960b();
        boolean zM960b2 = huVar.m960b();
        if ((zM960b || zM960b2) && !(zM960b && zM960b2 && this.f480b.equals(huVar.f480b))) {
            return false;
        }
        boolean zM961c = m961c();
        boolean zM961c2 = huVar.m961c();
        if ((zM961c || zM961c2) && !(zM961c && zM961c2 && this.f481c.equals(huVar.f481c))) {
            return false;
        }
        boolean zM962d = m962d();
        boolean zM962d2 = huVar.m962d();
        if ((zM962d || zM962d2) && !(zM962d && zM962d2 && this.f474a == huVar.f474a)) {
            return false;
        }
        boolean zM963e = m963e();
        boolean zM963e2 = huVar.m963e();
        if ((zM963e || zM963e2) && !(zM963e && zM963e2 && this.f479b == huVar.f479b)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = huVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f478a == huVar.f478a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = huVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f482d.equals(huVar.f482d))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = huVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f483e.equals(huVar.f483e))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = huVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f484f.equals(huVar.f484f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = huVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f477a.equals(huVar.f477a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = huVar.k();
        if (zK || zK2) {
            return zK && zK2 && this.f485g.equals(huVar.f485g);
        }
        return true;
    }

    public hu b(long j2) {
        this.f479b = j2;
        b(true);
        return this;
    }

    public hu b(String str) {
        this.f480b = str;
        return this;
    }

    public String b() {
        return this.f481c;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) {
        m956a();
        jmVar.a(f473a);
        if (this.f475a != null && m958a()) {
            jmVar.a(a);
            jmVar.a(this.f475a);
            jmVar.b();
        }
        if (this.f480b != null && m960b()) {
            jmVar.a(b);
            jmVar.a(this.f480b);
            jmVar.b();
        }
        if (this.f481c != null && m961c()) {
            jmVar.a(c);
            jmVar.a(this.f481c);
            jmVar.b();
        }
        if (m962d()) {
            jmVar.a(d);
            jmVar.a(this.f474a);
            jmVar.b();
        }
        if (m963e()) {
            jmVar.a(e);
            jmVar.a(this.f479b);
            jmVar.b();
        }
        if (f()) {
            jmVar.a(f);
            jmVar.a(this.f478a);
            jmVar.b();
        }
        if (this.f482d != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f482d);
            jmVar.b();
        }
        if (this.f483e != null && h()) {
            jmVar.a(h);
            jmVar.a(this.f483e);
            jmVar.b();
        }
        if (this.f484f != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f484f);
            jmVar.b();
        }
        if (this.f477a != null && j()) {
            jmVar.a(j);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f477a.size()));
            for (Map.Entry<String, String> entry : this.f477a.entrySet()) {
                jmVar.a(entry.getKey());
                jmVar.a(entry.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        if (this.f485g != null && k()) {
            jmVar.a(k);
            jmVar.a(this.f485g);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f476a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m960b() {
        return this.f480b != null;
    }

    public hu c(String str) {
        this.f481c = str;
        return this;
    }

    public String c() {
        return this.f483e;
    }

    public void c(boolean z) {
        this.f476a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m961c() {
        return this.f481c != null;
    }

    public hu d(String str) {
        this.f482d = str;
        return this;
    }

    public String d() {
        return this.f484f;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m962d() {
        return this.f476a.get(0);
    }

    public hu e(String str) {
        this.f483e = str;
        return this;
    }

    public String e() {
        return this.f485g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m963e() {
        return this.f476a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hu)) {
            return m959a((hu) obj);
        }
        return false;
    }

    public hu f(String str) {
        this.f484f = str;
        return this;
    }

    public boolean f() {
        return this.f476a.get(2);
    }

    public hu g(String str) {
        this.f485g = str;
        return this;
    }

    public boolean g() {
        return this.f482d != null;
    }

    public boolean h() {
        return this.f483e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f484f != null;
    }

    public boolean j() {
        return this.f477a != null;
    }

    public boolean k() {
        return this.f485g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        boolean z2 = false;
        if (m958a()) {
            sb.append("channel:");
            String str = this.f475a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m960b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f480b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        }
        if (m961c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f481c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        }
        if (m962d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f474a);
            z = false;
        }
        if (m963e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f479b);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f478a);
            z = false;
        }
        if (g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f482d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f483e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
            z = false;
        }
        if (i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f484f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
            z = false;
        }
        if (j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f477a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        } else {
            z2 = z;
        }
        if (k()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f485g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
