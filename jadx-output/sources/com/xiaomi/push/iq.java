package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class iq implements jb<iq, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f654a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f655a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ie f656a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f657a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f658a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f660a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f662b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f663b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f664b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f666c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f667c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f669d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f670e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f671f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f672g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f673h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f674i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f675j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f676k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f677l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public String f678m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    public String f679n;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    public String f680o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    public String f681p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    public String f682q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    public String f683r;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f653a = new jr("XmPushActionRegistration");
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
    private static final jj k = new jj("", (byte) 11, 11);
    private static final jj l = new jj("", (byte) 11, 12);
    private static final jj m = new jj("", (byte) 8, 13);
    private static final jj n = new jj("", (byte) 8, 14);
    private static final jj o = new jj("", (byte) 11, 15);
    private static final jj p = new jj("", (byte) 11, 16);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final jj f1127q = new jj("", (byte) 11, 17);
    private static final jj r = new jj("", (byte) 11, 18);
    private static final jj s = new jj("", (byte) 8, 19);
    private static final jj t = new jj("", (byte) 8, 20);
    private static final jj u = new jj("", (byte) 2, 21);
    private static final jj v = new jj("", (byte) 10, 22);
    private static final jj w = new jj("", (byte) 10, 23);
    private static final jj x = new jj("", (byte) 11, 24);
    private static final jj y = new jj("", (byte) 11, 25);
    private static final jj z = new jj("", (byte) 2, 26);
    private static final jj A = new jj("", (byte) 13, 100);
    private static final jj B = new jj("", (byte) 2, 101);
    private static final jj C = new jj("", (byte) 11, 102);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f659a = new BitSet(8);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f661a = true;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f668c = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f665b = false;

    public boolean A() {
        return this.f660a != null;
    }

    public boolean B() {
        return this.f659a.get(7);
    }

    public boolean C() {
        return this.f683r != null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(iq iqVar) {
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
        int iA21;
        int iA22;
        int iA23;
        int iA24;
        int iA25;
        int iA26;
        int iA27;
        int iA28;
        int iA29;
        if (!getClass().equals(iqVar.getClass())) {
            return getClass().getName().compareTo(iqVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1045a()).compareTo(Boolean.valueOf(iqVar.m1045a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1045a() && (iA29 = jc.a(this.f658a, iqVar.f658a)) != 0) {
            return iA29;
        }
        int iCompareTo2 = Boolean.valueOf(m1047b()).compareTo(Boolean.valueOf(iqVar.m1047b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1047b() && (iA28 = jc.a(this.f657a, iqVar.f657a)) != 0) {
            return iA28;
        }
        int iCompareTo3 = Boolean.valueOf(m1048c()).compareTo(Boolean.valueOf(iqVar.m1048c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1048c() && (iA27 = jc.a(this.f664b, iqVar.f664b)) != 0) {
            return iA27;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(iqVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA26 = jc.a(this.f667c, iqVar.f667c)) != 0) {
            return iA26;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(iqVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA25 = jc.a(this.f669d, iqVar.f669d)) != 0) {
            return iA25;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(iqVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA24 = jc.a(this.f670e, iqVar.f670e)) != 0) {
            return iA24;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(iqVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA23 = jc.a(this.f671f, iqVar.f671f)) != 0) {
            return iA23;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(iqVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA22 = jc.a(this.f672g, iqVar.f672g)) != 0) {
            return iA22;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(iqVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA21 = jc.a(this.f673h, iqVar.f673h)) != 0) {
            return iA21;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(iqVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA20 = jc.a(this.f674i, iqVar.f674i)) != 0) {
            return iA20;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(iqVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA19 = jc.a(this.f675j, iqVar.f675j)) != 0) {
            return iA19;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(iqVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA18 = jc.a(this.f676k, iqVar.f676k)) != 0) {
            return iA18;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(iqVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA17 = jc.a(this.f654a, iqVar.f654a)) != 0) {
            return iA17;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(iqVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA16 = jc.a(this.f662b, iqVar.f662b)) != 0) {
            return iA16;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(iqVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA15 = jc.a(this.f677l, iqVar.f677l)) != 0) {
            return iA15;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(iqVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA14 = jc.a(this.f678m, iqVar.f678m)) != 0) {
            return iA14;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(iqVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA13 = jc.a(this.f679n, iqVar.f679n)) != 0) {
            return iA13;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(iqVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA12 = jc.a(this.f680o, iqVar.f680o)) != 0) {
            return iA12;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(iqVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA11 = jc.a(this.f666c, iqVar.f666c)) != 0) {
            return iA11;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(iqVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (t() && (iA10 = jc.a(this.f656a, iqVar.f656a)) != 0) {
            return iA10;
        }
        int iCompareTo21 = Boolean.valueOf(u()).compareTo(Boolean.valueOf(iqVar.u()));
        if (iCompareTo21 != 0) {
            return iCompareTo21;
        }
        if (u() && (iA9 = jc.a(this.f661a, iqVar.f661a)) != 0) {
            return iA9;
        }
        int iCompareTo22 = Boolean.valueOf(v()).compareTo(Boolean.valueOf(iqVar.v()));
        if (iCompareTo22 != 0) {
            return iCompareTo22;
        }
        if (v() && (iA8 = jc.a(this.f655a, iqVar.f655a)) != 0) {
            return iA8;
        }
        int iCompareTo23 = Boolean.valueOf(w()).compareTo(Boolean.valueOf(iqVar.w()));
        if (iCompareTo23 != 0) {
            return iCompareTo23;
        }
        if (w() && (iA7 = jc.a(this.f663b, iqVar.f663b)) != 0) {
            return iA7;
        }
        int iCompareTo24 = Boolean.valueOf(x()).compareTo(Boolean.valueOf(iqVar.x()));
        if (iCompareTo24 != 0) {
            return iCompareTo24;
        }
        if (x() && (iA6 = jc.a(this.f681p, iqVar.f681p)) != 0) {
            return iA6;
        }
        int iCompareTo25 = Boolean.valueOf(y()).compareTo(Boolean.valueOf(iqVar.y()));
        if (iCompareTo25 != 0) {
            return iCompareTo25;
        }
        if (y() && (iA5 = jc.a(this.f682q, iqVar.f682q)) != 0) {
            return iA5;
        }
        int iCompareTo26 = Boolean.valueOf(z()).compareTo(Boolean.valueOf(iqVar.z()));
        if (iCompareTo26 != 0) {
            return iCompareTo26;
        }
        if (z() && (iA4 = jc.a(this.f665b, iqVar.f665b)) != 0) {
            return iA4;
        }
        int iCompareTo27 = Boolean.valueOf(A()).compareTo(Boolean.valueOf(iqVar.A()));
        if (iCompareTo27 != 0) {
            return iCompareTo27;
        }
        if (A() && (iA3 = jc.a(this.f660a, iqVar.f660a)) != 0) {
            return iA3;
        }
        int iCompareTo28 = Boolean.valueOf(B()).compareTo(Boolean.valueOf(iqVar.B()));
        if (iCompareTo28 != 0) {
            return iCompareTo28;
        }
        if (B() && (iA2 = jc.a(this.f668c, iqVar.f668c)) != 0) {
            return iA2;
        }
        int iCompareTo29 = Boolean.valueOf(C()).compareTo(Boolean.valueOf(iqVar.C()));
        if (iCompareTo29 != 0) {
            return iCompareTo29;
        }
        if (!C() || (iA = jc.a(this.f683r, iqVar.f683r)) == 0) {
            return 0;
        }
        return iA;
    }

    public iq a(int i2) {
        this.f654a = i2;
        a(true);
        return this;
    }

    public iq a(ie ieVar) {
        this.f656a = ieVar;
        return this;
    }

    public iq a(String str) {
        this.f664b = str;
        return this;
    }

    public String a() {
        return this.f664b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1044a() throws jn {
        if (this.f664b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f667c == null) {
            throw new jn("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f671f != null) {
            return;
        }
        throw new jn("Required field 'token' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m1044a();
                return;
            }
            short s2 = jjVarMo1100a.f804a;
            switch (s2) {
                case 1:
                    if (jjVarMo1100a.a == 11) {
                        this.f658a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f657a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f664b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f667c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 11) {
                        this.f669d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a == 11) {
                        this.f670e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a == 11) {
                        this.f671f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 11) {
                        this.f672g = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a == 11) {
                        this.f673h = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a == 11) {
                        this.f674i = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a == 11) {
                        this.f675j = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 12:
                    if (jjVarMo1100a.a == 11) {
                        this.f676k = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 13:
                    if (jjVarMo1100a.a == 8) {
                        this.f654a = jmVar.mo1098a();
                        a(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 14:
                    if (jjVarMo1100a.a == 8) {
                        this.f662b = jmVar.mo1098a();
                        b(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 15:
                    if (jjVarMo1100a.a == 11) {
                        this.f677l = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 16:
                    if (jjVarMo1100a.a == 11) {
                        this.f678m = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 17:
                    if (jjVarMo1100a.a == 11) {
                        this.f679n = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 18:
                    if (jjVarMo1100a.a == 11) {
                        this.f680o = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 19:
                    if (jjVarMo1100a.a == 8) {
                        this.f666c = jmVar.mo1098a();
                        c(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 20:
                    if (jjVarMo1100a.a == 8) {
                        this.f656a = ie.a(jmVar.mo1098a());
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 21:
                    if (jjVarMo1100a.a == 2) {
                        this.f661a = jmVar.mo1110a();
                        d(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 22:
                    if (jjVarMo1100a.a == 10) {
                        this.f655a = jmVar.mo1099a();
                        e(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 23:
                    if (jjVarMo1100a.a == 10) {
                        this.f663b = jmVar.mo1099a();
                        f(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 24:
                    if (jjVarMo1100a.a == 11) {
                        this.f681p = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 25:
                    if (jjVarMo1100a.a == 11) {
                        this.f682q = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 26:
                    if (jjVarMo1100a.a == 2) {
                        this.f665b = jmVar.mo1110a();
                        g(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                default:
                    switch (s2) {
                        case 100:
                            if (jjVarMo1100a.a == 13) {
                                jl jlVarMo1102a = jmVar.mo1102a();
                                this.f660a = new HashMap(jlVarMo1102a.f806a * 2);
                                for (int i2 = 0; i2 < jlVarMo1102a.f806a; i2++) {
                                    this.f660a.put(jmVar.mo1105a(), jmVar.mo1105a());
                                }
                                jmVar.h();
                            } else {
                                jp.a(jmVar, jjVarMo1100a.a);
                            }
                            break;
                        case 101:
                            if (jjVarMo1100a.a == 2) {
                                this.f668c = jmVar.mo1110a();
                                h(true);
                            } else {
                                jp.a(jmVar, jjVarMo1100a.a);
                            }
                            break;
                        case 102:
                            if (jjVarMo1100a.a == 11) {
                                this.f683r = jmVar.mo1105a();
                            } else {
                                jp.a(jmVar, jjVarMo1100a.a);
                            }
                            break;
                        default:
                            jp.a(jmVar, jjVarMo1100a.a);
                            break;
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z2) {
        this.f659a.set(0, z2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1045a() {
        return this.f658a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1046a(iq iqVar) {
        if (iqVar == null) {
            return false;
        }
        boolean zM1045a = m1045a();
        boolean zM1045a2 = iqVar.m1045a();
        if ((zM1045a || zM1045a2) && !(zM1045a && zM1045a2 && this.f658a.equals(iqVar.f658a))) {
            return false;
        }
        boolean zM1047b = m1047b();
        boolean zM1047b2 = iqVar.m1047b();
        if ((zM1047b || zM1047b2) && !(zM1047b && zM1047b2 && this.f657a.m998a(iqVar.f657a))) {
            return false;
        }
        boolean zM1048c = m1048c();
        boolean zM1048c2 = iqVar.m1048c();
        if ((zM1048c || zM1048c2) && !(zM1048c && zM1048c2 && this.f664b.equals(iqVar.f664b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = iqVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f667c.equals(iqVar.f667c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = iqVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f669d.equals(iqVar.f669d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = iqVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f670e.equals(iqVar.f670e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = iqVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f671f.equals(iqVar.f671f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = iqVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f672g.equals(iqVar.f672g))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = iqVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f673h.equals(iqVar.f673h))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = iqVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f674i.equals(iqVar.f674i))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = iqVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f675j.equals(iqVar.f675j))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = iqVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f676k.equals(iqVar.f676k))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = iqVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f654a == iqVar.f654a)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = iqVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f662b == iqVar.f662b)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = iqVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f677l.equals(iqVar.f677l))) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = iqVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f678m.equals(iqVar.f678m))) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = iqVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f679n.equals(iqVar.f679n))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = iqVar.r();
        if ((zR || zR2) && !(zR && zR2 && this.f680o.equals(iqVar.f680o))) {
            return false;
        }
        boolean zS = s();
        boolean zS2 = iqVar.s();
        if ((zS || zS2) && !(zS && zS2 && this.f666c == iqVar.f666c)) {
            return false;
        }
        boolean zT = t();
        boolean zT2 = iqVar.t();
        if ((zT || zT2) && !(zT && zT2 && this.f656a.equals(iqVar.f656a))) {
            return false;
        }
        boolean zU = u();
        boolean zU2 = iqVar.u();
        if ((zU || zU2) && !(zU && zU2 && this.f661a == iqVar.f661a)) {
            return false;
        }
        boolean zV = v();
        boolean zV2 = iqVar.v();
        if ((zV || zV2) && !(zV && zV2 && this.f655a == iqVar.f655a)) {
            return false;
        }
        boolean zW = w();
        boolean zW2 = iqVar.w();
        if ((zW || zW2) && !(zW && zW2 && this.f663b == iqVar.f663b)) {
            return false;
        }
        boolean zX = x();
        boolean zX2 = iqVar.x();
        if ((zX || zX2) && !(zX && zX2 && this.f681p.equals(iqVar.f681p))) {
            return false;
        }
        boolean zY = y();
        boolean zY2 = iqVar.y();
        if ((zY || zY2) && !(zY && zY2 && this.f682q.equals(iqVar.f682q))) {
            return false;
        }
        boolean z2 = z();
        boolean z3 = iqVar.z();
        if ((z2 || z3) && !(z2 && z3 && this.f665b == iqVar.f665b)) {
            return false;
        }
        boolean zA = A();
        boolean zA2 = iqVar.A();
        if ((zA || zA2) && !(zA && zA2 && this.f660a.equals(iqVar.f660a))) {
            return false;
        }
        boolean zB = B();
        boolean zB2 = iqVar.B();
        if ((zB || zB2) && !(zB && zB2 && this.f668c == iqVar.f668c)) {
            return false;
        }
        boolean zC = C();
        boolean zC2 = iqVar.C();
        if (zC || zC2) {
            return zC && zC2 && this.f683r.equals(iqVar.f683r);
        }
        return true;
    }

    public iq b(int i2) {
        this.f662b = i2;
        b(true);
        return this;
    }

    public iq b(String str) {
        this.f667c = str;
        return this;
    }

    public String b() {
        return this.f667c;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1044a();
        jmVar.a(f653a);
        if (this.f658a != null && m1045a()) {
            jmVar.a(a);
            jmVar.a(this.f658a);
            jmVar.b();
        }
        if (this.f657a != null && m1047b()) {
            jmVar.a(b);
            this.f657a.b(jmVar);
            jmVar.b();
        }
        if (this.f664b != null) {
            jmVar.a(c);
            jmVar.a(this.f664b);
            jmVar.b();
        }
        if (this.f667c != null) {
            jmVar.a(d);
            jmVar.a(this.f667c);
            jmVar.b();
        }
        if (this.f669d != null && e()) {
            jmVar.a(e);
            jmVar.a(this.f669d);
            jmVar.b();
        }
        if (this.f670e != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f670e);
            jmVar.b();
        }
        if (this.f671f != null) {
            jmVar.a(g);
            jmVar.a(this.f671f);
            jmVar.b();
        }
        if (this.f672g != null && h()) {
            jmVar.a(h);
            jmVar.a(this.f672g);
            jmVar.b();
        }
        if (this.f673h != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f673h);
            jmVar.b();
        }
        if (this.f674i != null && j()) {
            jmVar.a(j);
            jmVar.a(this.f674i);
            jmVar.b();
        }
        if (this.f675j != null && k()) {
            jmVar.a(k);
            jmVar.a(this.f675j);
            jmVar.b();
        }
        if (this.f676k != null && l()) {
            jmVar.a(l);
            jmVar.a(this.f676k);
            jmVar.b();
        }
        if (m()) {
            jmVar.a(m);
            jmVar.mo1109a(this.f654a);
            jmVar.b();
        }
        if (n()) {
            jmVar.a(n);
            jmVar.mo1109a(this.f662b);
            jmVar.b();
        }
        if (this.f677l != null && o()) {
            jmVar.a(o);
            jmVar.a(this.f677l);
            jmVar.b();
        }
        if (this.f678m != null && p()) {
            jmVar.a(p);
            jmVar.a(this.f678m);
            jmVar.b();
        }
        if (this.f679n != null && q()) {
            jmVar.a(f1127q);
            jmVar.a(this.f679n);
            jmVar.b();
        }
        if (this.f680o != null && r()) {
            jmVar.a(r);
            jmVar.a(this.f680o);
            jmVar.b();
        }
        if (s()) {
            jmVar.a(s);
            jmVar.mo1109a(this.f666c);
            jmVar.b();
        }
        if (this.f656a != null && t()) {
            jmVar.a(t);
            jmVar.mo1109a(this.f656a.a());
            jmVar.b();
        }
        if (u()) {
            jmVar.a(u);
            jmVar.a(this.f661a);
            jmVar.b();
        }
        if (v()) {
            jmVar.a(v);
            jmVar.a(this.f655a);
            jmVar.b();
        }
        if (w()) {
            jmVar.a(w);
            jmVar.a(this.f663b);
            jmVar.b();
        }
        if (this.f681p != null && x()) {
            jmVar.a(x);
            jmVar.a(this.f681p);
            jmVar.b();
        }
        if (this.f682q != null && y()) {
            jmVar.a(y);
            jmVar.a(this.f682q);
            jmVar.b();
        }
        if (z()) {
            jmVar.a(z);
            jmVar.a(this.f665b);
            jmVar.b();
        }
        if (this.f660a != null && A()) {
            jmVar.a(A);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f660a.size()));
            for (Map.Entry<String, String> entry : this.f660a.entrySet()) {
                jmVar.a(entry.getKey());
                jmVar.a(entry.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        if (B()) {
            jmVar.a(B);
            jmVar.a(this.f668c);
            jmVar.b();
        }
        if (this.f683r != null && C()) {
            jmVar.a(C);
            jmVar.a(this.f683r);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z2) {
        this.f659a.set(1, z2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1047b() {
        return this.f657a != null;
    }

    public iq c(int i2) {
        this.f666c = i2;
        c(true);
        return this;
    }

    public iq c(String str) {
        this.f669d = str;
        return this;
    }

    public String c() {
        return this.f671f;
    }

    public void c(boolean z2) {
        this.f659a.set(2, z2);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m1048c() {
        return this.f664b != null;
    }

    public iq d(String str) {
        this.f670e = str;
        return this;
    }

    public void d(boolean z2) {
        this.f659a.set(3, z2);
    }

    public boolean d() {
        return this.f667c != null;
    }

    public iq e(String str) {
        this.f671f = str;
        return this;
    }

    public void e(boolean z2) {
        this.f659a.set(4, z2);
    }

    public boolean e() {
        return this.f669d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof iq)) {
            return m1046a((iq) obj);
        }
        return false;
    }

    public iq f(String str) {
        this.f672g = str;
        return this;
    }

    public void f(boolean z2) {
        this.f659a.set(5, z2);
    }

    public boolean f() {
        return this.f670e != null;
    }

    public iq g(String str) {
        this.f673h = str;
        return this;
    }

    public void g(boolean z2) {
        this.f659a.set(6, z2);
    }

    public boolean g() {
        return this.f671f != null;
    }

    public iq h(String str) {
        this.f676k = str;
        return this;
    }

    public void h(boolean z2) {
        this.f659a.set(7, z2);
    }

    public boolean h() {
        return this.f672g != null;
    }

    public int hashCode() {
        return 0;
    }

    public iq i(String str) {
        this.f680o = str;
        return this;
    }

    public boolean i() {
        return this.f673h != null;
    }

    public boolean j() {
        return this.f674i != null;
    }

    public boolean k() {
        return this.f675j != null;
    }

    public boolean l() {
        return this.f676k != null;
    }

    public boolean m() {
        return this.f659a.get(0);
    }

    public boolean n() {
        return this.f659a.get(1);
    }

    public boolean o() {
        return this.f677l != null;
    }

    public boolean p() {
        return this.f678m != null;
    }

    public boolean q() {
        return this.f679n != null;
    }

    public boolean r() {
        return this.f680o != null;
    }

    public boolean s() {
        return this.f659a.get(2);
    }

    public boolean t() {
        return this.f656a != null;
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("XmPushActionRegistration(");
        boolean z3 = false;
        if (m1045a()) {
            sb.append("debug:");
            String str = this.f658a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (m1047b()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("target:");
            Cif cif = this.f657a;
            if (cif == null) {
                sb.append("null");
            } else {
                sb.append(cif);
            }
        } else {
            z3 = z2;
        }
        if (!z3) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f664b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f667c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str4 = this.f669d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f670e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        sb.append(", ");
        sb.append("token:");
        String str6 = this.f671f;
        if (str6 == null) {
            sb.append("null");
        } else {
            sb.append(str6);
        }
        if (h()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str7 = this.f672g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f673h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("sdkVersion:");
            String str9 = this.f674i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str10 = this.f675j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("pushSdkVersionName:");
            String str11 = this.f676k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f654a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f662b);
        }
        if (o()) {
            sb.append(", ");
            sb.append("androidId:");
            String str12 = this.f677l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("imei:");
            String str13 = this.f678m;
            if (str13 == null) {
                sb.append("null");
            } else {
                sb.append(str13);
            }
        }
        if (q()) {
            sb.append(", ");
            sb.append("serial:");
            String str14 = this.f679n;
            if (str14 == null) {
                sb.append("null");
            } else {
                sb.append(str14);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str15 = this.f680o;
            if (str15 == null) {
                sb.append("null");
            } else {
                sb.append(str15);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("spaceId:");
            sb.append(this.f666c);
        }
        if (t()) {
            sb.append(", ");
            sb.append("reason:");
            ie ieVar = this.f656a;
            if (ieVar == null) {
                sb.append("null");
            } else {
                sb.append(ieVar);
            }
        }
        if (u()) {
            sb.append(", ");
            sb.append("validateToken:");
            sb.append(this.f661a);
        }
        if (v()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f655a);
        }
        if (w()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f663b);
        }
        if (x()) {
            sb.append(", ");
            sb.append("subImei:");
            String str16 = this.f681p;
            if (str16 == null) {
                sb.append("null");
            } else {
                sb.append(str16);
            }
        }
        if (y()) {
            sb.append(", ");
            sb.append("subImeiMd5:");
            String str17 = this.f682q;
            if (str17 == null) {
                sb.append("null");
            } else {
                sb.append(str17);
            }
        }
        if (z()) {
            sb.append(", ");
            sb.append("isHybridFrame:");
            sb.append(this.f665b);
        }
        if (A()) {
            sb.append(", ");
            sb.append("connectionAttrs:");
            Map<String, String> map = this.f660a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (B()) {
            sb.append(", ");
            sb.append("cleanOldRegInfo:");
            sb.append(this.f668c);
        }
        if (C()) {
            sb.append(", ");
            sb.append("oldRegId:");
            String str18 = this.f683r;
            if (str18 == null) {
                sb.append("null");
            } else {
                sb.append(str18);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        return this.f659a.get(3);
    }

    public boolean v() {
        return this.f659a.get(4);
    }

    public boolean w() {
        return this.f659a.get(5);
    }

    public boolean x() {
        return this.f681p != null;
    }

    public boolean y() {
        return this.f682q != null;
    }

    public boolean z() {
        return this.f659a.get(6);
    }
}
