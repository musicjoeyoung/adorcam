package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class ir implements jb<ir, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f685a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f686a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f687a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f688a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f689a = new BitSet(5);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f690b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f691b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f692b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f693c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f694c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f695d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f696e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f697f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f698g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f699h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f700i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f701j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f702k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f703l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f684a = new jr("XmPushActionRegistrationResult");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 10, 6);
    private static final jj f = new jj("", (byte) 11, 7);
    private static final jj g = new jj("", (byte) 11, 8);
    private static final jj h = new jj("", (byte) 11, 9);
    private static final jj i = new jj("", (byte) 11, 10);
    private static final jj j = new jj("", (byte) 10, 11);
    private static final jj k = new jj("", (byte) 11, 12);
    private static final jj l = new jj("", (byte) 11, 13);
    private static final jj m = new jj("", (byte) 10, 14);
    private static final jj n = new jj("", (byte) 11, 15);
    private static final jj o = new jj("", (byte) 8, 16);
    private static final jj p = new jj("", (byte) 11, 17);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final jj f1128q = new jj("", (byte) 8, 18);
    private static final jj r = new jj("", (byte) 11, 19);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ir irVar) {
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
        if (!getClass().equals(irVar.getClass())) {
            return getClass().getName().compareTo(irVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1051a()).compareTo(Boolean.valueOf(irVar.m1051a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1051a() && (iA18 = jc.a(this.f688a, irVar.f688a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m1053b()).compareTo(Boolean.valueOf(irVar.m1053b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1053b() && (iA17 = jc.a(this.f687a, irVar.f687a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(irVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA16 = jc.a(this.f692b, irVar.f692b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(irVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = jc.a(this.f694c, irVar.f694c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(irVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = jc.a(this.f686a, irVar.f686a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(irVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = jc.a(this.f695d, irVar.f695d)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(irVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = jc.a(this.f696e, irVar.f696e)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(irVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = jc.a(this.f697f, irVar.f697f)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(irVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = jc.a(this.f698g, irVar.f698g)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(irVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = jc.a(this.f691b, irVar.f691b)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(irVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = jc.a(this.f699h, irVar.f699h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(irVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = jc.a(this.f700i, irVar.f700i)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(irVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = jc.a(this.f693c, irVar.f693c)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(irVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = jc.a(this.f701j, irVar.f701j)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(irVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = jc.a(this.f685a, irVar.f685a)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(irVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = jc.a(this.f702k, irVar.f702k)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(irVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = jc.a(this.f690b, irVar.f690b)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(irVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!r() || (iA = jc.a(this.f703l, irVar.f703l)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f686a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m1049a() {
        return this.f692b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1050a() throws jn {
        if (this.f692b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f694c != null) {
            return;
        }
        throw new jn("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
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
                m1050a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f688a = jmVar.mo1105a();
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 12) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        Cif cif = new Cif();
                        this.f687a = cif;
                        cif.a(jmVar);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f692b = jmVar.mo1105a();
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f694c = jmVar.mo1105a();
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
                        this.f686a = jmVar.mo1099a();
                        a(true);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f695d = jmVar.mo1105a();
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f696e = jmVar.mo1105a();
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f697f = jmVar.mo1105a();
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f698g = jmVar.mo1105a();
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a != 10) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f691b = jmVar.mo1099a();
                        b(true);
                    }
                    break;
                case 12:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f699h = jmVar.mo1105a();
                    }
                    break;
                case 13:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f700i = jmVar.mo1105a();
                    }
                    break;
                case 14:
                    if (jjVarMo1100a.a != 10) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f693c = jmVar.mo1099a();
                        c(true);
                    }
                    break;
                case 15:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f701j = jmVar.mo1105a();
                    }
                    break;
                case 16:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f685a = jmVar.mo1098a();
                        d(true);
                    }
                    break;
                case 17:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f702k = jmVar.mo1105a();
                    }
                    break;
                case 18:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f690b = jmVar.mo1098a();
                        e(true);
                    }
                    break;
                case 19:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f703l = jmVar.mo1105a();
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f689a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1051a() {
        return this.f688a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1052a(ir irVar) {
        if (irVar == null) {
            return false;
        }
        boolean zM1051a = m1051a();
        boolean zM1051a2 = irVar.m1051a();
        if ((zM1051a || zM1051a2) && !(zM1051a && zM1051a2 && this.f688a.equals(irVar.f688a))) {
            return false;
        }
        boolean zM1053b = m1053b();
        boolean zM1053b2 = irVar.m1053b();
        if ((zM1053b || zM1053b2) && !(zM1053b && zM1053b2 && this.f687a.m998a(irVar.f687a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = irVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f692b.equals(irVar.f692b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = irVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f694c.equals(irVar.f694c))) || this.f686a != irVar.f686a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = irVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f695d.equals(irVar.f695d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = irVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f696e.equals(irVar.f696e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = irVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f697f.equals(irVar.f697f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = irVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f698g.equals(irVar.f698g))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = irVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f691b == irVar.f691b)) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = irVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f699h.equals(irVar.f699h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = irVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f700i.equals(irVar.f700i))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = irVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f693c == irVar.f693c)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = irVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f701j.equals(irVar.f701j))) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = irVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f685a == irVar.f685a)) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = irVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f702k.equals(irVar.f702k))) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = irVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f690b == irVar.f690b)) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = irVar.r();
        if (zR || zR2) {
            return zR && zR2 && this.f703l.equals(irVar.f703l);
        }
        return true;
    }

    public String b() {
        return this.f698g;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1050a();
        jmVar.a(f684a);
        if (this.f688a != null && m1051a()) {
            jmVar.a(a);
            jmVar.a(this.f688a);
            jmVar.b();
        }
        if (this.f687a != null && m1053b()) {
            jmVar.a(b);
            this.f687a.b(jmVar);
            jmVar.b();
        }
        if (this.f692b != null) {
            jmVar.a(c);
            jmVar.a(this.f692b);
            jmVar.b();
        }
        if (this.f694c != null) {
            jmVar.a(d);
            jmVar.a(this.f694c);
            jmVar.b();
        }
        jmVar.a(e);
        jmVar.a(this.f686a);
        jmVar.b();
        if (this.f695d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f695d);
            jmVar.b();
        }
        if (this.f696e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f696e);
            jmVar.b();
        }
        if (this.f697f != null && h()) {
            jmVar.a(h);
            jmVar.a(this.f697f);
            jmVar.b();
        }
        if (this.f698g != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f698g);
            jmVar.b();
        }
        if (j()) {
            jmVar.a(j);
            jmVar.a(this.f691b);
            jmVar.b();
        }
        if (this.f699h != null && k()) {
            jmVar.a(k);
            jmVar.a(this.f699h);
            jmVar.b();
        }
        if (this.f700i != null && l()) {
            jmVar.a(l);
            jmVar.a(this.f700i);
            jmVar.b();
        }
        if (m()) {
            jmVar.a(m);
            jmVar.a(this.f693c);
            jmVar.b();
        }
        if (this.f701j != null && n()) {
            jmVar.a(n);
            jmVar.a(this.f701j);
            jmVar.b();
        }
        if (o()) {
            jmVar.a(o);
            jmVar.mo1109a(this.f685a);
            jmVar.b();
        }
        if (this.f702k != null && p()) {
            jmVar.a(p);
            jmVar.a(this.f702k);
            jmVar.b();
        }
        if (q()) {
            jmVar.a(f1128q);
            jmVar.mo1109a(this.f690b);
            jmVar.b();
        }
        if (this.f703l != null && r()) {
            jmVar.a(r);
            jmVar.a(this.f703l);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f689a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1053b() {
        return this.f687a != null;
    }

    public void c(boolean z) {
        this.f689a.set(2, z);
    }

    public boolean c() {
        return this.f692b != null;
    }

    public void d(boolean z) {
        this.f689a.set(3, z);
    }

    public boolean d() {
        return this.f694c != null;
    }

    public void e(boolean z) {
        this.f689a.set(4, z);
    }

    public boolean e() {
        return this.f689a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ir)) {
            return m1052a((ir) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f695d != null;
    }

    public boolean g() {
        return this.f696e != null;
    }

    public boolean h() {
        return this.f697f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f698g != null;
    }

    public boolean j() {
        return this.f689a.get(1);
    }

    public boolean k() {
        return this.f699h != null;
    }

    public boolean l() {
        return this.f700i != null;
    }

    public boolean m() {
        return this.f689a.get(2);
    }

    public boolean n() {
        return this.f701j != null;
    }

    public boolean o() {
        return this.f689a.get(3);
    }

    public boolean p() {
        return this.f702k != null;
    }

    public boolean q() {
        return this.f689a.get(4);
    }

    public boolean r() {
        return this.f703l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistrationResult(");
        boolean z2 = false;
        if (m1051a()) {
            sb.append("debug:");
            String str = this.f688a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m1053b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            Cif cif = this.f687a;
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
        String str2 = this.f692b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f694c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f686a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f695d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("regId:");
            String str5 = this.f696e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("regSecret:");
            String str6 = this.f697f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str7 = this.f698g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("registeredAt:");
            sb.append(this.f691b);
        }
        if (k()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f699h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("clientId:");
            String str9 = this.f700i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f693c);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str10 = this.f701j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f685a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("hybridPushEndpoint:");
            String str11 = this.f702k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (q()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f690b);
        }
        if (r()) {
            sb.append(", ");
            sb.append("region:");
            String str12 = this.f703l;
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
