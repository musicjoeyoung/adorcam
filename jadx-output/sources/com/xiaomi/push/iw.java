package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class iw implements jb<iw, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f748a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f749a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f750a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f751a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f752a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f753b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f754c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f755d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f756e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f757f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f758g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f759h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f760i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f747a = new jr("XmPushActionUnRegistration");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 11, 5);
    private static final jj f = new jj("", (byte) 11, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", (byte) 11, 8);
    private static final jj i = new jj("", (byte) 11, 9);
    private static final jj j = new jj("", (byte) 11, 10);
    private static final jj k = new jj("", (byte) 2, 11);
    private static final jj l = new jj("", (byte) 10, 12);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(iw iwVar) {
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
        if (!getClass().equals(iwVar.getClass())) {
            return getClass().getName().compareTo(iwVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1072a()).compareTo(Boolean.valueOf(iwVar.m1072a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1072a() && (iA12 = jc.a(this.f750a, iwVar.f750a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(iwVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA11 = jc.a(this.f749a, iwVar.f749a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(iwVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA10 = jc.a(this.f753b, iwVar.f753b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(iwVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA9 = jc.a(this.f754c, iwVar.f754c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(iwVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA8 = jc.a(this.f755d, iwVar.f755d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(iwVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA7 = jc.a(this.f756e, iwVar.f756e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(iwVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = jc.a(this.f757f, iwVar.f757f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(iwVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = jc.a(this.f758g, iwVar.f758g)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(iwVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = jc.a(this.f759h, iwVar.f759h)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(iwVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = jc.a(this.f760i, iwVar.f760i)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(iwVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = jc.a(this.f752a, iwVar.f752a)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(iwVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!l() || (iA = jc.a(this.f748a, iwVar.f748a)) == 0) {
            return 0;
        }
        return iA;
    }

    public iw a(String str) {
        this.f753b = str;
        return this;
    }

    public void a() throws jn {
        if (this.f753b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f754c != null) {
            return;
        }
        throw new jn("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f750a = jmVar.mo1105a();
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 12) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        Cif cif = new Cif();
                        this.f749a = cif;
                        cif.a(jmVar);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f753b = jmVar.mo1105a();
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f754c = jmVar.mo1105a();
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f755d = jmVar.mo1105a();
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f756e = jmVar.mo1105a();
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f757f = jmVar.mo1105a();
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f758g = jmVar.mo1105a();
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f759h = jmVar.mo1105a();
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f760i = jmVar.mo1105a();
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a != 2) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f752a = jmVar.mo1110a();
                        a(true);
                    }
                    break;
                case 12:
                    if (jjVarMo1100a.a != 10) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f748a = jmVar.mo1099a();
                        b(true);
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
        this.f751a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1072a() {
        return this.f750a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1073a(iw iwVar) {
        if (iwVar == null) {
            return false;
        }
        boolean zM1072a = m1072a();
        boolean zM1072a2 = iwVar.m1072a();
        if ((zM1072a || zM1072a2) && !(zM1072a && zM1072a2 && this.f750a.equals(iwVar.f750a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = iwVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f749a.m998a(iwVar.f749a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = iwVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f753b.equals(iwVar.f753b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = iwVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f754c.equals(iwVar.f754c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = iwVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f755d.equals(iwVar.f755d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = iwVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f756e.equals(iwVar.f756e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = iwVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f757f.equals(iwVar.f757f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = iwVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f758g.equals(iwVar.f758g))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = iwVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f759h.equals(iwVar.f759h))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = iwVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f760i.equals(iwVar.f760i))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = iwVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f752a == iwVar.f752a)) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = iwVar.l();
        if (zL || zL2) {
            return zL && zL2 && this.f748a == iwVar.f748a;
        }
        return true;
    }

    public iw b(String str) {
        this.f754c = str;
        return this;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        a();
        jmVar.a(f747a);
        if (this.f750a != null && m1072a()) {
            jmVar.a(a);
            jmVar.a(this.f750a);
            jmVar.b();
        }
        if (this.f749a != null && b()) {
            jmVar.a(b);
            this.f749a.b(jmVar);
            jmVar.b();
        }
        if (this.f753b != null) {
            jmVar.a(c);
            jmVar.a(this.f753b);
            jmVar.b();
        }
        if (this.f754c != null) {
            jmVar.a(d);
            jmVar.a(this.f754c);
            jmVar.b();
        }
        if (this.f755d != null && e()) {
            jmVar.a(e);
            jmVar.a(this.f755d);
            jmVar.b();
        }
        if (this.f756e != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f756e);
            jmVar.b();
        }
        if (this.f757f != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f757f);
            jmVar.b();
        }
        if (this.f758g != null && h()) {
            jmVar.a(h);
            jmVar.a(this.f758g);
            jmVar.b();
        }
        if (this.f759h != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f759h);
            jmVar.b();
        }
        if (this.f760i != null && j()) {
            jmVar.a(j);
            jmVar.a(this.f760i);
            jmVar.b();
        }
        if (k()) {
            jmVar.a(k);
            jmVar.a(this.f752a);
            jmVar.b();
        }
        if (l()) {
            jmVar.a(l);
            jmVar.a(this.f748a);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f751a.set(1, z);
    }

    public boolean b() {
        return this.f749a != null;
    }

    public iw c(String str) {
        this.f755d = str;
        return this;
    }

    public boolean c() {
        return this.f753b != null;
    }

    public iw d(String str) {
        this.f757f = str;
        return this;
    }

    public boolean d() {
        return this.f754c != null;
    }

    public iw e(String str) {
        this.f758g = str;
        return this;
    }

    public boolean e() {
        return this.f755d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof iw)) {
            return m1073a((iw) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f756e != null;
    }

    public boolean g() {
        return this.f757f != null;
    }

    public boolean h() {
        return this.f758g != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f759h != null;
    }

    public boolean j() {
        return this.f760i != null;
    }

    public boolean k() {
        return this.f751a.get(0);
    }

    public boolean l() {
        return this.f751a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        boolean z2 = false;
        if (m1072a()) {
            sb.append("debug:");
            String str = this.f750a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            Cif cif = this.f749a;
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
        String str2 = this.f753b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f754c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("regId:");
            String str4 = this.f755d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str5 = this.f756e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f757f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("token:");
            String str7 = this.f758g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str8 = this.f759h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f760i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f752a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f748a);
        }
        sb.append(")");
        return sb.toString();
    }
}
