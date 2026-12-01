package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class it implements jb<it, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ic f714a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f715a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f716a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f718a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f720b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f721c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f722d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f723e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f724f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f725g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f726h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f713a = new jr("XmPushActionSendMessage");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 11, 5);
    private static final jj f = new jj("", (byte) 11, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", (byte) 12, 8);
    private static final jj i = new jj("", (byte) 2, 9);
    private static final jj j = new jj("", (byte) 13, 10);
    private static final jj k = new jj("", (byte) 11, 11);
    private static final jj l = new jj("", (byte) 11, 12);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f717a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f719a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(it itVar) {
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
        int iA12;
        if (!getClass().equals(itVar.getClass())) {
            return getClass().getName().compareTo(itVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1058a()).compareTo(Boolean.valueOf(itVar.m1058a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1058a() && (iA12 = jc.a(this.f716a, itVar.f716a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(m1060b()).compareTo(Boolean.valueOf(itVar.m1060b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1060b() && (iA11 = jc.a(this.f715a, itVar.f715a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(m1061c()).compareTo(Boolean.valueOf(itVar.m1061c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1061c() && (iA10 = jc.a(this.f720b, itVar.f720b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(m1062d()).compareTo(Boolean.valueOf(itVar.m1062d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m1062d() && (iA9 = jc.a(this.f721c, itVar.f721c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(m1063e()).compareTo(Boolean.valueOf(itVar.m1063e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m1063e() && (iA8 = jc.a(this.f722d, itVar.f722d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(m1064f()).compareTo(Boolean.valueOf(itVar.m1064f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m1064f() && (iA7 = jc.a(this.f723e, itVar.f723e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(itVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = jc.a(this.f724f, itVar.f724f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(itVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = jc.a(this.f714a, itVar.f714a)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(itVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = jc.a(this.f719a, itVar.f719a)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(itVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = jc.a(this.f718a, itVar.f718a)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(itVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = jc.a(this.f725g, itVar.f725g)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(itVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!l() || (iA = jc.a(this.f726h, itVar.f726h)) == 0) {
            return 0;
        }
        return iA;
    }

    public ic a() {
        return this.f714a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m1056a() {
        return this.f720b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1057a() throws jn {
        if (this.f720b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f721c != null) {
            return;
        }
        throw new jn("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m1057a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a == 11) {
                        this.f716a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f715a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f720b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f721c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 11) {
                        this.f722d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a == 11) {
                        this.f723e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a == 11) {
                        this.f724f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 12) {
                        ic icVar = new ic();
                        this.f714a = icVar;
                        icVar.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a == 2) {
                        this.f719a = jmVar.mo1110a();
                        a(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a == 13) {
                        jl jlVarMo1102a = jmVar.mo1102a();
                        this.f718a = new HashMap(jlVarMo1102a.f806a * 2);
                        for (int i2 = 0; i2 < jlVarMo1102a.f806a; i2++) {
                            this.f718a.put(jmVar.mo1105a(), jmVar.mo1105a());
                        }
                        jmVar.h();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a == 11) {
                        this.f725g = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 12:
                    if (jjVarMo1100a.a == 11) {
                        this.f726h = jmVar.mo1105a();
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

    public void a(boolean z) {
        this.f717a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1058a() {
        return this.f716a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1059a(it itVar) {
        if (itVar == null) {
            return false;
        }
        boolean zM1058a = m1058a();
        boolean zM1058a2 = itVar.m1058a();
        if ((zM1058a || zM1058a2) && !(zM1058a && zM1058a2 && this.f716a.equals(itVar.f716a))) {
            return false;
        }
        boolean zM1060b = m1060b();
        boolean zM1060b2 = itVar.m1060b();
        if ((zM1060b || zM1060b2) && !(zM1060b && zM1060b2 && this.f715a.m998a(itVar.f715a))) {
            return false;
        }
        boolean zM1061c = m1061c();
        boolean zM1061c2 = itVar.m1061c();
        if ((zM1061c || zM1061c2) && !(zM1061c && zM1061c2 && this.f720b.equals(itVar.f720b))) {
            return false;
        }
        boolean zM1062d = m1062d();
        boolean zM1062d2 = itVar.m1062d();
        if ((zM1062d || zM1062d2) && !(zM1062d && zM1062d2 && this.f721c.equals(itVar.f721c))) {
            return false;
        }
        boolean zM1063e = m1063e();
        boolean zM1063e2 = itVar.m1063e();
        if ((zM1063e || zM1063e2) && !(zM1063e && zM1063e2 && this.f722d.equals(itVar.f722d))) {
            return false;
        }
        boolean zM1064f = m1064f();
        boolean zM1064f2 = itVar.m1064f();
        if ((zM1064f || zM1064f2) && !(zM1064f && zM1064f2 && this.f723e.equals(itVar.f723e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = itVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f724f.equals(itVar.f724f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = itVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f714a.m981a(itVar.f714a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = itVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f719a == itVar.f719a)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = itVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f718a.equals(itVar.f718a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = itVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f725g.equals(itVar.f725g))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = itVar.l();
        if (zL || zL2) {
            return zL && zL2 && this.f726h.equals(itVar.f726h);
        }
        return true;
    }

    public String b() {
        return this.f721c;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1057a();
        jmVar.a(f713a);
        if (this.f716a != null && m1058a()) {
            jmVar.a(a);
            jmVar.a(this.f716a);
            jmVar.b();
        }
        if (this.f715a != null && m1060b()) {
            jmVar.a(b);
            this.f715a.b(jmVar);
            jmVar.b();
        }
        if (this.f720b != null) {
            jmVar.a(c);
            jmVar.a(this.f720b);
            jmVar.b();
        }
        if (this.f721c != null) {
            jmVar.a(d);
            jmVar.a(this.f721c);
            jmVar.b();
        }
        if (this.f722d != null && m1063e()) {
            jmVar.a(e);
            jmVar.a(this.f722d);
            jmVar.b();
        }
        if (this.f723e != null && m1064f()) {
            jmVar.a(f);
            jmVar.a(this.f723e);
            jmVar.b();
        }
        if (this.f724f != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f724f);
            jmVar.b();
        }
        if (this.f714a != null && h()) {
            jmVar.a(h);
            this.f714a.b(jmVar);
            jmVar.b();
        }
        if (i()) {
            jmVar.a(i);
            jmVar.a(this.f719a);
            jmVar.b();
        }
        if (this.f718a != null && j()) {
            jmVar.a(j);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f718a.size()));
            for (Map.Entry<String, String> entry : this.f718a.entrySet()) {
                jmVar.a(entry.getKey());
                jmVar.a(entry.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        if (this.f725g != null && k()) {
            jmVar.a(k);
            jmVar.a(this.f725g);
            jmVar.b();
        }
        if (this.f726h != null && l()) {
            jmVar.a(l);
            jmVar.a(this.f726h);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1060b() {
        return this.f715a != null;
    }

    public String c() {
        return this.f723e;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m1061c() {
        return this.f720b != null;
    }

    public String d() {
        return this.f724f;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m1062d() {
        return this.f721c != null;
    }

    public String e() {
        return this.f725g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m1063e() {
        return this.f722d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof it)) {
            return m1059a((it) obj);
        }
        return false;
    }

    public String f() {
        return this.f726h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m1064f() {
        return this.f723e != null;
    }

    public boolean g() {
        return this.f724f != null;
    }

    public boolean h() {
        return this.f714a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f717a.get(0);
    }

    public boolean j() {
        return this.f718a != null;
    }

    public boolean k() {
        return this.f725g != null;
    }

    public boolean l() {
        return this.f726h != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        boolean z2 = false;
        if (m1058a()) {
            sb.append("debug:");
            String str = this.f716a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m1060b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            Cif cif = this.f715a;
            if (cif == null) {
                sb.append("null");
            } else {
                sb.append(cif);
            }
        } else {
            z2 = z;
        }
        if (!z2) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f720b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f721c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (m1063e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f722d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m1064f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f723e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f724f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("message:");
            ic icVar = this.f714a;
            if (icVar == null) {
                sb.append("null");
            } else {
                sb.append(icVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f719a);
        }
        if (j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f718a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f725g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.f726h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
