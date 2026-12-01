package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class ic implements jb<ic, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f514a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public id f515a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f516a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f517a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f518a = new BitSet(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f519a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f520b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f521b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f522c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f523c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f524d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f525e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f526f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f527g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f528h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f529i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f530j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f531k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f532l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f513a = new jr("PushMessage");
    private static final jj a = new jj("", (byte) 12, 1);
    private static final jj b = new jj("", (byte) 11, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 10, 5);
    private static final jj f = new jj("", (byte) 10, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", (byte) 11, 8);
    private static final jj i = new jj("", (byte) 11, 9);
    private static final jj j = new jj("", (byte) 11, 10);
    private static final jj k = new jj("", (byte) 11, 11);
    private static final jj l = new jj("", (byte) 12, 12);
    private static final jj m = new jj("", (byte) 11, 13);
    private static final jj n = new jj("", (byte) 2, 14);
    private static final jj o = new jj("", (byte) 11, 15);
    private static final jj p = new jj("", (byte) 10, 16);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final jj f1125q = new jj("", (byte) 11, 20);
    private static final jj r = new jj("", (byte) 11, 21);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ic icVar) {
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
        int iA13;
        int iA14;
        int iA15;
        int iA16;
        int iA17;
        int iA18;
        if (!getClass().equals(icVar.getClass())) {
            return getClass().getName().compareTo(icVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m980a()).compareTo(Boolean.valueOf(icVar.m980a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m980a() && (iA18 = jc.a(this.f516a, icVar.f516a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m982b()).compareTo(Boolean.valueOf(icVar.m982b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m982b() && (iA17 = jc.a(this.f517a, icVar.f517a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(m983c()).compareTo(Boolean.valueOf(icVar.m983c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m983c() && (iA16 = jc.a(this.f521b, icVar.f521b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(icVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = jc.a(this.f523c, icVar.f523c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(icVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = jc.a(this.f514a, icVar.f514a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(icVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = jc.a(this.f520b, icVar.f520b)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(icVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = jc.a(this.f524d, icVar.f524d)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(icVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = jc.a(this.f525e, icVar.f525e)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(icVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = jc.a(this.f526f, icVar.f526f)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(icVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = jc.a(this.f527g, icVar.f527g)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(icVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = jc.a(this.f528h, icVar.f528h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(icVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = jc.a(this.f515a, icVar.f515a)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(icVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = jc.a(this.f529i, icVar.f529i)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(icVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = jc.a(this.f519a, icVar.f519a)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(icVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = jc.a(this.f530j, icVar.f530j)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(icVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = jc.a(this.f522c, icVar.f522c)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(icVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = jc.a(this.f531k, icVar.f531k)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(icVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!r() || (iA = jc.a(this.f532l, icVar.f532l)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f514a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m978a() {
        return this.f517a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m979a() throws jn {
        if (this.f517a == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f521b == null) {
            throw new jn("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f523c != null) {
            return;
        }
        throw new jn("Required field 'payload' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m979a();
                return;
            }
            short s = jjVarMo1100a.f804a;
            if (s != 20) {
                if (s != 21) {
                    switch (s) {
                        case 1:
                            if (jjVarMo1100a.a != 12) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                Cif cif = new Cif();
                                this.f516a = cif;
                                cif.a(jmVar);
                            }
                            break;
                        case 2:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f517a = jmVar.mo1105a();
                            }
                            break;
                        case 3:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f521b = jmVar.mo1105a();
                            }
                            break;
                        case 4:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f523c = jmVar.mo1105a();
                            }
                            break;
                        case 5:
                            if (jjVarMo1100a.a != 10) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f514a = jmVar.mo1099a();
                                a(true);
                            }
                            break;
                        case 6:
                            if (jjVarMo1100a.a != 10) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f520b = jmVar.mo1099a();
                                b(true);
                            }
                            break;
                        case 7:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f524d = jmVar.mo1105a();
                            }
                            break;
                        case 8:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f525e = jmVar.mo1105a();
                            }
                            break;
                        case 9:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f526f = jmVar.mo1105a();
                            }
                            break;
                        case 10:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f527g = jmVar.mo1105a();
                            }
                            break;
                        case 11:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f528h = jmVar.mo1105a();
                            }
                            break;
                        case 12:
                            if (jjVarMo1100a.a != 12) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                id idVar = new id();
                                this.f515a = idVar;
                                idVar.a(jmVar);
                            }
                            break;
                        case 13:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f529i = jmVar.mo1105a();
                            }
                            break;
                        case 14:
                            if (jjVarMo1100a.a != 2) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f519a = jmVar.mo1110a();
                                c(true);
                            }
                            break;
                        case 15:
                            if (jjVarMo1100a.a != 11) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f530j = jmVar.mo1105a();
                            }
                            break;
                        case 16:
                            if (jjVarMo1100a.a != 10) {
                                jp.a(jmVar, jjVarMo1100a.a);
                            } else {
                                this.f522c = jmVar.mo1099a();
                                d(true);
                            }
                            break;
                        default:
                            jp.a(jmVar, jjVarMo1100a.a);
                            break;
                    }
                } else if (jjVarMo1100a.a == 11) {
                    this.f532l = jmVar.mo1105a();
                } else {
                    jp.a(jmVar, jjVarMo1100a.a);
                }
            } else if (jjVarMo1100a.a == 11) {
                this.f531k = jmVar.mo1105a();
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f518a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m980a() {
        return this.f516a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m981a(ic icVar) {
        if (icVar == null) {
            return false;
        }
        boolean zM980a = m980a();
        boolean zM980a2 = icVar.m980a();
        if ((zM980a || zM980a2) && !(zM980a && zM980a2 && this.f516a.m998a(icVar.f516a))) {
            return false;
        }
        boolean zM982b = m982b();
        boolean zM982b2 = icVar.m982b();
        if ((zM982b || zM982b2) && !(zM982b && zM982b2 && this.f517a.equals(icVar.f517a))) {
            return false;
        }
        boolean zM983c = m983c();
        boolean zM983c2 = icVar.m983c();
        if ((zM983c || zM983c2) && !(zM983c && zM983c2 && this.f521b.equals(icVar.f521b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = icVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f523c.equals(icVar.f523c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = icVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f514a == icVar.f514a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = icVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f520b == icVar.f520b)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = icVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f524d.equals(icVar.f524d))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = icVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f525e.equals(icVar.f525e))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = icVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f526f.equals(icVar.f526f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = icVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f527g.equals(icVar.f527g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = icVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f528h.equals(icVar.f528h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = icVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f515a.m990a(icVar.f515a))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = icVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f529i.equals(icVar.f529i))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = icVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f519a == icVar.f519a)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = icVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f530j.equals(icVar.f530j))) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = icVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f522c == icVar.f522c)) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = icVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f531k.equals(icVar.f531k))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = icVar.r();
        if (zR || zR2) {
            return zR && zR2 && this.f532l.equals(icVar.f532l);
        }
        return true;
    }

    public String b() {
        return this.f521b;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m979a();
        jmVar.a(f513a);
        if (this.f516a != null && m980a()) {
            jmVar.a(a);
            this.f516a.b(jmVar);
            jmVar.b();
        }
        if (this.f517a != null) {
            jmVar.a(b);
            jmVar.a(this.f517a);
            jmVar.b();
        }
        if (this.f521b != null) {
            jmVar.a(c);
            jmVar.a(this.f521b);
            jmVar.b();
        }
        if (this.f523c != null) {
            jmVar.a(d);
            jmVar.a(this.f523c);
            jmVar.b();
        }
        if (e()) {
            jmVar.a(e);
            jmVar.a(this.f514a);
            jmVar.b();
        }
        if (f()) {
            jmVar.a(f);
            jmVar.a(this.f520b);
            jmVar.b();
        }
        if (this.f524d != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f524d);
            jmVar.b();
        }
        if (this.f525e != null && h()) {
            jmVar.a(h);
            jmVar.a(this.f525e);
            jmVar.b();
        }
        if (this.f526f != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f526f);
            jmVar.b();
        }
        if (this.f527g != null && j()) {
            jmVar.a(j);
            jmVar.a(this.f527g);
            jmVar.b();
        }
        if (this.f528h != null && k()) {
            jmVar.a(k);
            jmVar.a(this.f528h);
            jmVar.b();
        }
        if (this.f515a != null && l()) {
            jmVar.a(l);
            this.f515a.b(jmVar);
            jmVar.b();
        }
        if (this.f529i != null && m()) {
            jmVar.a(m);
            jmVar.a(this.f529i);
            jmVar.b();
        }
        if (n()) {
            jmVar.a(n);
            jmVar.a(this.f519a);
            jmVar.b();
        }
        if (this.f530j != null && o()) {
            jmVar.a(o);
            jmVar.a(this.f530j);
            jmVar.b();
        }
        if (p()) {
            jmVar.a(p);
            jmVar.a(this.f522c);
            jmVar.b();
        }
        if (this.f531k != null && q()) {
            jmVar.a(f1125q);
            jmVar.a(this.f531k);
            jmVar.b();
        }
        if (this.f532l != null && r()) {
            jmVar.a(r);
            jmVar.a(this.f532l);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f518a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m982b() {
        return this.f517a != null;
    }

    public String c() {
        return this.f523c;
    }

    public void c(boolean z) {
        this.f518a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m983c() {
        return this.f521b != null;
    }

    public void d(boolean z) {
        this.f518a.set(3, z);
    }

    public boolean d() {
        return this.f523c != null;
    }

    public boolean e() {
        return this.f518a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ic)) {
            return m981a((ic) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f518a.get(1);
    }

    public boolean g() {
        return this.f524d != null;
    }

    public boolean h() {
        return this.f525e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f526f != null;
    }

    public boolean j() {
        return this.f527g != null;
    }

    public boolean k() {
        return this.f528h != null;
    }

    public boolean l() {
        return this.f515a != null;
    }

    public boolean m() {
        return this.f529i != null;
    }

    public boolean n() {
        return this.f518a.get(2);
    }

    public boolean o() {
        return this.f530j != null;
    }

    public boolean p() {
        return this.f518a.get(3);
    }

    public boolean q() {
        return this.f531k != null;
    }

    public boolean r() {
        return this.f532l != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m980a()) {
            sb.append("to:");
            Cif cif = this.f516a;
            if (cif == null) {
                sb.append("null");
            } else {
                sb.append(cif);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f517a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f521b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f523c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f514a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f520b);
        }
        if (g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f524d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f525e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f526f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f527g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f528h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            id idVar = this.f515a;
            if (idVar == null) {
                sb.append("null");
            } else {
                sb.append(idVar);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f529i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f519a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f530j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f522c);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f531k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f532l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
