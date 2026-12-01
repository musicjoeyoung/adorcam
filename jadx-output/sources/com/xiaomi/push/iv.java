package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class iv implements jb<iv, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f737a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f738a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f739a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f740a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f741b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f742c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f743d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f744e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f745f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f746g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f736a = new jr("XmPushActionSubscriptionResult");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 10, 6);
    private static final jj f = new jj("", (byte) 11, 7);
    private static final jj g = new jj("", (byte) 11, 8);
    private static final jj h = new jj("", (byte) 11, 9);
    private static final jj i = new jj("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(iv ivVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(ivVar.getClass())) {
            return getClass().getName().compareTo(ivVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1068a()).compareTo(Boolean.valueOf(ivVar.m1068a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1068a() && (iA9 = jc.a(this.f739a, ivVar.f739a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m1070b()).compareTo(Boolean.valueOf(ivVar.m1070b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1070b() && (iA8 = jc.a(this.f738a, ivVar.f738a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(m1071c()).compareTo(Boolean.valueOf(ivVar.m1071c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1071c() && (iA7 = jc.a(this.f741b, ivVar.f741b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ivVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = jc.a(this.f742c, ivVar.f742c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ivVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = jc.a(this.f737a, ivVar.f737a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ivVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = jc.a(this.f743d, ivVar.f743d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ivVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = jc.a(this.f744e, ivVar.f744e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ivVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = jc.a(this.f745f, ivVar.f745f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ivVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = jc.a(this.f746g, ivVar.f746g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f741b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1067a() throws jn {
        if (this.f741b != null) {
            return;
        }
        throw new jn("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m1067a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f739a = jmVar.mo1105a();
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 12) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        Cif cif = new Cif();
                        this.f738a = cif;
                        cif.a(jmVar);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f741b = jmVar.mo1105a();
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f742c = jmVar.mo1105a();
                    }
                    break;
                case 5:
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
                case 6:
                    if (jjVarMo1100a.a != 10) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f737a = jmVar.mo1099a();
                        a(true);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f743d = jmVar.mo1105a();
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f744e = jmVar.mo1105a();
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f745f = jmVar.mo1105a();
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f746g = jmVar.mo1105a();
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f740a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1068a() {
        return this.f739a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1069a(iv ivVar) {
        if (ivVar == null) {
            return false;
        }
        boolean zM1068a = m1068a();
        boolean zM1068a2 = ivVar.m1068a();
        if ((zM1068a || zM1068a2) && !(zM1068a && zM1068a2 && this.f739a.equals(ivVar.f739a))) {
            return false;
        }
        boolean zM1070b = m1070b();
        boolean zM1070b2 = ivVar.m1070b();
        if ((zM1070b || zM1070b2) && !(zM1070b && zM1070b2 && this.f738a.m998a(ivVar.f738a))) {
            return false;
        }
        boolean zM1071c = m1071c();
        boolean zM1071c2 = ivVar.m1071c();
        if ((zM1071c || zM1071c2) && !(zM1071c && zM1071c2 && this.f741b.equals(ivVar.f741b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ivVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f742c.equals(ivVar.f742c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ivVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f737a == ivVar.f737a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ivVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f743d.equals(ivVar.f743d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ivVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f744e.equals(ivVar.f744e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ivVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f745f.equals(ivVar.f745f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ivVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f746g.equals(ivVar.f746g);
        }
        return true;
    }

    public String b() {
        return this.f744e;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1067a();
        jmVar.a(f736a);
        if (this.f739a != null && m1068a()) {
            jmVar.a(a);
            jmVar.a(this.f739a);
            jmVar.b();
        }
        if (this.f738a != null && m1070b()) {
            jmVar.a(b);
            this.f738a.b(jmVar);
            jmVar.b();
        }
        if (this.f741b != null) {
            jmVar.a(c);
            jmVar.a(this.f741b);
            jmVar.b();
        }
        if (this.f742c != null && d()) {
            jmVar.a(d);
            jmVar.a(this.f742c);
            jmVar.b();
        }
        if (e()) {
            jmVar.a(e);
            jmVar.a(this.f737a);
            jmVar.b();
        }
        if (this.f743d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f743d);
            jmVar.b();
        }
        if (this.f744e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f744e);
            jmVar.b();
        }
        if (this.f745f != null && h()) {
            jmVar.a(h);
            jmVar.a(this.f745f);
            jmVar.b();
        }
        if (this.f746g != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f746g);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1070b() {
        return this.f738a != null;
    }

    public String c() {
        return this.f746g;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m1071c() {
        return this.f741b != null;
    }

    public boolean d() {
        return this.f742c != null;
    }

    public boolean e() {
        return this.f740a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof iv)) {
            return m1069a((iv) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f743d != null;
    }

    public boolean g() {
        return this.f744e != null;
    }

    public boolean h() {
        return this.f745f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f746g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        boolean z2 = false;
        if (m1068a()) {
            sb.append("debug:");
            String str = this.f739a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m1070b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            Cif cif = this.f738a;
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
        String str2 = this.f741b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f742c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f737a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f743d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f744e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f745f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f746g;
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
