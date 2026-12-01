package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ig implements jb<ig, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f559a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f560a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f561a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public it f562a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f563a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f565a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public short f566a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f568b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public short f569b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f570c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f571d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f572e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f573f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f574g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f575h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f576i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f577j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f578k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f579l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f558a = new jr("XmPushActionAckMessage");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 10, 5);
    private static final jj f = new jj("", (byte) 11, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", (byte) 12, 8);
    private static final jj i = new jj("", (byte) 11, 9);
    private static final jj j = new jj("", (byte) 11, 10);
    private static final jj k = new jj("", (byte) 2, 11);
    private static final jj l = new jj("", (byte) 11, 12);
    private static final jj m = new jj("", (byte) 11, 13);
    private static final jj n = new jj("", (byte) 11, 14);
    private static final jj o = new jj("", (byte) 6, 15);
    private static final jj p = new jj("", (byte) 6, 16);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final jj f1126q = new jj("", (byte) 11, 20);
    private static final jj r = new jj("", (byte) 11, 21);
    private static final jj s = new jj("", (byte) 8, 22);
    private static final jj t = new jj("", (byte) 13, 23);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f564a = new BitSet(5);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f567a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ig igVar) {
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
        int iA19;
        int iA20;
        if (!getClass().equals(igVar.getClass())) {
            return getClass().getName().compareTo(igVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m999a()).compareTo(Boolean.valueOf(igVar.m999a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m999a() && (iA20 = jc.a(this.f563a, igVar.f563a)) != 0) {
            return iA20;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(igVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA19 = jc.a(this.f561a, igVar.f561a)) != 0) {
            return iA19;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(igVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA18 = jc.a(this.f568b, igVar.f568b)) != 0) {
            return iA18;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(igVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA17 = jc.a(this.f570c, igVar.f570c)) != 0) {
            return iA17;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(igVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA16 = jc.a(this.f560a, igVar.f560a)) != 0) {
            return iA16;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(igVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA15 = jc.a(this.f571d, igVar.f571d)) != 0) {
            return iA15;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(igVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA14 = jc.a(this.f572e, igVar.f572e)) != 0) {
            return iA14;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(igVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA13 = jc.a(this.f562a, igVar.f562a)) != 0) {
            return iA13;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(igVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA12 = jc.a(this.f573f, igVar.f573f)) != 0) {
            return iA12;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(igVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA11 = jc.a(this.f574g, igVar.f574g)) != 0) {
            return iA11;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(igVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA10 = jc.a(this.f567a, igVar.f567a)) != 0) {
            return iA10;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(igVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA9 = jc.a(this.f575h, igVar.f575h)) != 0) {
            return iA9;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(igVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA8 = jc.a(this.f576i, igVar.f576i)) != 0) {
            return iA8;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(igVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA7 = jc.a(this.f577j, igVar.f577j)) != 0) {
            return iA7;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(igVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA6 = jc.a(this.f566a, igVar.f566a)) != 0) {
            return iA6;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(igVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA5 = jc.a(this.f569b, igVar.f569b)) != 0) {
            return iA5;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(igVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA4 = jc.a(this.f578k, igVar.f578k)) != 0) {
            return iA4;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(igVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA3 = jc.a(this.f579l, igVar.f579l)) != 0) {
            return iA3;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(igVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA2 = jc.a(this.f559a, igVar.f559a)) != 0) {
            return iA2;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(igVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (!t() || (iA = jc.a(this.f565a, igVar.f565a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ig a(long j2) {
        this.f560a = j2;
        a(true);
        return this;
    }

    public ig a(String str) {
        this.f568b = str;
        return this;
    }

    public ig a(short s2) {
        this.f566a = s2;
        c(true);
        return this;
    }

    public void a() throws jn {
        if (this.f568b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f570c != null) {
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
                    throw new jn("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
                }
                a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a == 11) {
                        this.f563a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f561a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f568b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f570c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 10) {
                        this.f560a = jmVar.mo1099a();
                        a(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a == 11) {
                        this.f571d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a == 11) {
                        this.f572e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 12) {
                        it itVar = new it();
                        this.f562a = itVar;
                        itVar.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a == 11) {
                        this.f573f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a == 11) {
                        this.f574g = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a == 2) {
                        this.f567a = jmVar.mo1110a();
                        b(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 12:
                    if (jjVarMo1100a.a == 11) {
                        this.f575h = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 13:
                    if (jjVarMo1100a.a == 11) {
                        this.f576i = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 14:
                    if (jjVarMo1100a.a == 11) {
                        this.f577j = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 15:
                    if (jjVarMo1100a.a == 6) {
                        this.f566a = jmVar.mo1107a();
                        c(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 16:
                    if (jjVarMo1100a.a == 6) {
                        this.f569b = jmVar.mo1107a();
                        d(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 17:
                case 18:
                case 19:
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
                case 20:
                    if (jjVarMo1100a.a == 11) {
                        this.f578k = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 21:
                    if (jjVarMo1100a.a == 11) {
                        this.f579l = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 22:
                    if (jjVarMo1100a.a == 8) {
                        this.f559a = jmVar.mo1098a();
                        e(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 23:
                    if (jjVarMo1100a.a == 13) {
                        jl jlVarMo1102a = jmVar.mo1102a();
                        this.f565a = new HashMap(jlVarMo1102a.f806a * 2);
                        for (int i2 = 0; i2 < jlVarMo1102a.f806a; i2++) {
                            this.f565a.put(jmVar.mo1105a(), jmVar.mo1105a());
                        }
                        jmVar.h();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f564a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m999a() {
        return this.f563a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1000a(ig igVar) {
        if (igVar == null) {
            return false;
        }
        boolean zM999a = m999a();
        boolean zM999a2 = igVar.m999a();
        if ((zM999a || zM999a2) && !(zM999a && zM999a2 && this.f563a.equals(igVar.f563a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = igVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f561a.m998a(igVar.f561a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = igVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f568b.equals(igVar.f568b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = igVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f570c.equals(igVar.f570c))) || this.f560a != igVar.f560a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = igVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f571d.equals(igVar.f571d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = igVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f572e.equals(igVar.f572e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = igVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f562a.m1059a(igVar.f562a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = igVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f573f.equals(igVar.f573f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = igVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f574g.equals(igVar.f574g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = igVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f567a == igVar.f567a)) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = igVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f575h.equals(igVar.f575h))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = igVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f576i.equals(igVar.f576i))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = igVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f577j.equals(igVar.f577j))) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = igVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f566a == igVar.f566a)) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = igVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f569b == igVar.f569b)) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = igVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f578k.equals(igVar.f578k))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = igVar.r();
        if ((zR || zR2) && !(zR && zR2 && this.f579l.equals(igVar.f579l))) {
            return false;
        }
        boolean zS = s();
        boolean zS2 = igVar.s();
        if ((zS || zS2) && !(zS && zS2 && this.f559a == igVar.f559a)) {
            return false;
        }
        boolean zT = t();
        boolean zT2 = igVar.t();
        if (zT || zT2) {
            return zT && zT2 && this.f565a.equals(igVar.f565a);
        }
        return true;
    }

    public ig b(String str) {
        this.f570c = str;
        return this;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        a();
        jmVar.a(f558a);
        if (this.f563a != null && m999a()) {
            jmVar.a(a);
            jmVar.a(this.f563a);
            jmVar.b();
        }
        if (this.f561a != null && b()) {
            jmVar.a(b);
            this.f561a.b(jmVar);
            jmVar.b();
        }
        if (this.f568b != null) {
            jmVar.a(c);
            jmVar.a(this.f568b);
            jmVar.b();
        }
        if (this.f570c != null) {
            jmVar.a(d);
            jmVar.a(this.f570c);
            jmVar.b();
        }
        jmVar.a(e);
        jmVar.a(this.f560a);
        jmVar.b();
        if (this.f571d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f571d);
            jmVar.b();
        }
        if (this.f572e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f572e);
            jmVar.b();
        }
        if (this.f562a != null && h()) {
            jmVar.a(h);
            this.f562a.b(jmVar);
            jmVar.b();
        }
        if (this.f573f != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f573f);
            jmVar.b();
        }
        if (this.f574g != null && j()) {
            jmVar.a(j);
            jmVar.a(this.f574g);
            jmVar.b();
        }
        if (k()) {
            jmVar.a(k);
            jmVar.a(this.f567a);
            jmVar.b();
        }
        if (this.f575h != null && l()) {
            jmVar.a(l);
            jmVar.a(this.f575h);
            jmVar.b();
        }
        if (this.f576i != null && m()) {
            jmVar.a(m);
            jmVar.a(this.f576i);
            jmVar.b();
        }
        if (this.f577j != null && n()) {
            jmVar.a(n);
            jmVar.a(this.f577j);
            jmVar.b();
        }
        if (o()) {
            jmVar.a(o);
            jmVar.a(this.f566a);
            jmVar.b();
        }
        if (p()) {
            jmVar.a(p);
            jmVar.a(this.f569b);
            jmVar.b();
        }
        if (this.f578k != null && q()) {
            jmVar.a(f1126q);
            jmVar.a(this.f578k);
            jmVar.b();
        }
        if (this.f579l != null && r()) {
            jmVar.a(r);
            jmVar.a(this.f579l);
            jmVar.b();
        }
        if (s()) {
            jmVar.a(s);
            jmVar.mo1109a(this.f559a);
            jmVar.b();
        }
        if (this.f565a != null && t()) {
            jmVar.a(t);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f565a.size()));
            for (Map.Entry<String, String> entry : this.f565a.entrySet()) {
                jmVar.a(entry.getKey());
                jmVar.a(entry.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f564a.set(1, z);
    }

    public boolean b() {
        return this.f561a != null;
    }

    public ig c(String str) {
        this.f571d = str;
        return this;
    }

    public void c(boolean z) {
        this.f564a.set(2, z);
    }

    public boolean c() {
        return this.f568b != null;
    }

    public ig d(String str) {
        this.f572e = str;
        return this;
    }

    public void d(boolean z) {
        this.f564a.set(3, z);
    }

    public boolean d() {
        return this.f570c != null;
    }

    public void e(boolean z) {
        this.f564a.set(4, z);
    }

    public boolean e() {
        return this.f564a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ig)) {
            return m1000a((ig) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f571d != null;
    }

    public boolean g() {
        return this.f572e != null;
    }

    public boolean h() {
        return this.f562a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f573f != null;
    }

    public boolean j() {
        return this.f574g != null;
    }

    public boolean k() {
        return this.f564a.get(1);
    }

    public boolean l() {
        return this.f575h != null;
    }

    public boolean m() {
        return this.f576i != null;
    }

    public boolean n() {
        return this.f577j != null;
    }

    public boolean o() {
        return this.f564a.get(2);
    }

    public boolean p() {
        return this.f564a.get(3);
    }

    public boolean q() {
        return this.f578k != null;
    }

    public boolean r() {
        return this.f579l != null;
    }

    public boolean s() {
        return this.f564a.get(4);
    }

    public boolean t() {
        return this.f565a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        boolean z2 = false;
        if (m999a()) {
            sb.append("debug:");
            String str = this.f563a;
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
            Cif cif = this.f561a;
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
        String str2 = this.f568b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f570c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f560a);
        if (f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f571d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f572e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("request:");
            it itVar = this.f562a;
            if (itVar == null) {
                sb.append("null");
            } else {
                sb.append(itVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f573f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f574g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f567a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f575h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.f576i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f577j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.f566a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.f569b);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f578k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f579l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f559a);
        }
        if (t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f565a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
