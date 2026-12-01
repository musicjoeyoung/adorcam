package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class ix implements jb<ix, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f762a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f763a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f764a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f765a = new BitSet(3);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f766b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f767b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f768c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f769c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f770d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f771e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f761a = new jr("XmPushActionUnRegistrationResult");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 10, 6);
    private static final jj f = new jj("", (byte) 11, 7);
    private static final jj g = new jj("", (byte) 11, 8);
    private static final jj h = new jj("", (byte) 10, 9);
    private static final jj i = new jj("", (byte) 10, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ix ixVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(ixVar.getClass())) {
            return getClass().getName().compareTo(ixVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1075a()).compareTo(Boolean.valueOf(ixVar.m1075a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1075a() && (iA9 = jc.a(this.f764a, ixVar.f764a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ixVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA8 = jc.a(this.f763a, ixVar.f763a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ixVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA7 = jc.a(this.f767b, ixVar.f767b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ixVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = jc.a(this.f769c, ixVar.f769c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ixVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = jc.a(this.f762a, ixVar.f762a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ixVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = jc.a(this.f770d, ixVar.f770d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ixVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = jc.a(this.f771e, ixVar.f771e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ixVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = jc.a(this.f766b, ixVar.f766b)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ixVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = jc.a(this.f768c, ixVar.f768c)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f771e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1074a() throws jn {
        if (this.f767b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f769c != null) {
            return;
        }
        throw new jn("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                if (!e()) {
                    throw new jn("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
                }
                m1074a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f764a = jmVar.mo1105a();
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 12) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        Cif cif = new Cif();
                        this.f763a = cif;
                        cif.a(jmVar);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f767b = jmVar.mo1105a();
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f769c = jmVar.mo1105a();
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
                        this.f762a = jmVar.mo1099a();
                        a(true);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f770d = jmVar.mo1105a();
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f771e = jmVar.mo1105a();
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a != 10) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f766b = jmVar.mo1099a();
                        b(true);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a != 10) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f768c = jmVar.mo1099a();
                        c(true);
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f765a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1075a() {
        return this.f764a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1076a(ix ixVar) {
        if (ixVar == null) {
            return false;
        }
        boolean zM1075a = m1075a();
        boolean zM1075a2 = ixVar.m1075a();
        if ((zM1075a || zM1075a2) && !(zM1075a && zM1075a2 && this.f764a.equals(ixVar.f764a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ixVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f763a.m998a(ixVar.f763a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ixVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f767b.equals(ixVar.f767b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ixVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f769c.equals(ixVar.f769c))) || this.f762a != ixVar.f762a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ixVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f770d.equals(ixVar.f770d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ixVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f771e.equals(ixVar.f771e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ixVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f766b == ixVar.f766b)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ixVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f768c == ixVar.f768c;
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1074a();
        jmVar.a(f761a);
        if (this.f764a != null && m1075a()) {
            jmVar.a(a);
            jmVar.a(this.f764a);
            jmVar.b();
        }
        if (this.f763a != null && b()) {
            jmVar.a(b);
            this.f763a.b(jmVar);
            jmVar.b();
        }
        if (this.f767b != null) {
            jmVar.a(c);
            jmVar.a(this.f767b);
            jmVar.b();
        }
        if (this.f769c != null) {
            jmVar.a(d);
            jmVar.a(this.f769c);
            jmVar.b();
        }
        jmVar.a(e);
        jmVar.a(this.f762a);
        jmVar.b();
        if (this.f770d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f770d);
            jmVar.b();
        }
        if (this.f771e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f771e);
            jmVar.b();
        }
        if (h()) {
            jmVar.a(h);
            jmVar.a(this.f766b);
            jmVar.b();
        }
        if (i()) {
            jmVar.a(i);
            jmVar.a(this.f768c);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f765a.set(1, z);
    }

    public boolean b() {
        return this.f763a != null;
    }

    public void c(boolean z) {
        this.f765a.set(2, z);
    }

    public boolean c() {
        return this.f767b != null;
    }

    public boolean d() {
        return this.f769c != null;
    }

    public boolean e() {
        return this.f765a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ix)) {
            return m1076a((ix) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f770d != null;
    }

    public boolean g() {
        return this.f771e != null;
    }

    public boolean h() {
        return this.f765a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f765a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        boolean z2 = false;
        if (m1075a()) {
            sb.append("debug:");
            String str = this.f764a;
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
            Cif cif = this.f763a;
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
        String str2 = this.f767b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f769c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f762a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f770d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f771e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f766b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f768c);
        }
        sb.append(")");
        return sb.toString();
    }
}
