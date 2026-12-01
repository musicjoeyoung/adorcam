package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class iz implements jb<iz, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f782a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f783a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f784a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f785a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f786b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f787c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f788d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f789e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f790f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f791g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f781a = new jr("XmPushActionUnSubscriptionResult");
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
    public int compareTo(iz izVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(izVar.getClass())) {
            return getClass().getName().compareTo(izVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1080a()).compareTo(Boolean.valueOf(izVar.m1080a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1080a() && (iA9 = jc.a(this.f784a, izVar.f784a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m1082b()).compareTo(Boolean.valueOf(izVar.m1082b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1082b() && (iA8 = jc.a(this.f783a, izVar.f783a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(m1083c()).compareTo(Boolean.valueOf(izVar.m1083c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1083c() && (iA7 = jc.a(this.f786b, izVar.f786b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(izVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = jc.a(this.f787c, izVar.f787c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(izVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = jc.a(this.f782a, izVar.f782a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(izVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = jc.a(this.f788d, izVar.f788d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(izVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = jc.a(this.f789e, izVar.f789e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(izVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = jc.a(this.f790f, izVar.f790f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(izVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = jc.a(this.f791g, izVar.f791g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f786b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1079a() throws jn {
        if (this.f786b != null) {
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
                m1079a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f784a = jmVar.mo1105a();
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 12) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        Cif cif = new Cif();
                        this.f783a = cif;
                        cif.a(jmVar);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f786b = jmVar.mo1105a();
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f787c = jmVar.mo1105a();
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
                        this.f782a = jmVar.mo1099a();
                        a(true);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f788d = jmVar.mo1105a();
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f789e = jmVar.mo1105a();
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f790f = jmVar.mo1105a();
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f791g = jmVar.mo1105a();
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f785a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1080a() {
        return this.f784a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1081a(iz izVar) {
        if (izVar == null) {
            return false;
        }
        boolean zM1080a = m1080a();
        boolean zM1080a2 = izVar.m1080a();
        if ((zM1080a || zM1080a2) && !(zM1080a && zM1080a2 && this.f784a.equals(izVar.f784a))) {
            return false;
        }
        boolean zM1082b = m1082b();
        boolean zM1082b2 = izVar.m1082b();
        if ((zM1082b || zM1082b2) && !(zM1082b && zM1082b2 && this.f783a.m998a(izVar.f783a))) {
            return false;
        }
        boolean zM1083c = m1083c();
        boolean zM1083c2 = izVar.m1083c();
        if ((zM1083c || zM1083c2) && !(zM1083c && zM1083c2 && this.f786b.equals(izVar.f786b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = izVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f787c.equals(izVar.f787c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = izVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f782a == izVar.f782a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = izVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f788d.equals(izVar.f788d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = izVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f789e.equals(izVar.f789e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = izVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f790f.equals(izVar.f790f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = izVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f791g.equals(izVar.f791g);
        }
        return true;
    }

    public String b() {
        return this.f789e;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1079a();
        jmVar.a(f781a);
        if (this.f784a != null && m1080a()) {
            jmVar.a(a);
            jmVar.a(this.f784a);
            jmVar.b();
        }
        if (this.f783a != null && m1082b()) {
            jmVar.a(b);
            this.f783a.b(jmVar);
            jmVar.b();
        }
        if (this.f786b != null) {
            jmVar.a(c);
            jmVar.a(this.f786b);
            jmVar.b();
        }
        if (this.f787c != null && d()) {
            jmVar.a(d);
            jmVar.a(this.f787c);
            jmVar.b();
        }
        if (e()) {
            jmVar.a(e);
            jmVar.a(this.f782a);
            jmVar.b();
        }
        if (this.f788d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f788d);
            jmVar.b();
        }
        if (this.f789e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f789e);
            jmVar.b();
        }
        if (this.f790f != null && h()) {
            jmVar.a(h);
            jmVar.a(this.f790f);
            jmVar.b();
        }
        if (this.f791g != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f791g);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1082b() {
        return this.f783a != null;
    }

    public String c() {
        return this.f791g;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m1083c() {
        return this.f786b != null;
    }

    public boolean d() {
        return this.f787c != null;
    }

    public boolean e() {
        return this.f785a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof iz)) {
            return m1081a((iz) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f788d != null;
    }

    public boolean g() {
        return this.f789e != null;
    }

    public boolean h() {
        return this.f790f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f791g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        boolean z2 = false;
        if (m1080a()) {
            sb.append("debug:");
            String str = this.f784a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m1082b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            Cif cif = this.f783a;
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
        String str2 = this.f786b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f787c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f782a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f788d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f789e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f790f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f791g;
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
