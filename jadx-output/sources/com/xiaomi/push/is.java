package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class is implements jb<is, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f705a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f706a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f707a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f708a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f709b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f710c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f711d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f712e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f704a = new jr("XmPushActionSendFeedbackResult");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 10, 6);
    private static final jj f = new jj("", (byte) 11, 7);
    private static final jj g = new jj("", (byte) 11, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(is isVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!getClass().equals(isVar.getClass())) {
            return getClass().getName().compareTo(isVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1054a()).compareTo(Boolean.valueOf(isVar.m1054a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1054a() && (iA7 = jc.a(this.f707a, isVar.f707a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(isVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA6 = jc.a(this.f706a, isVar.f706a)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(isVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA5 = jc.a(this.f709b, isVar.f709b)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(isVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = jc.a(this.f710c, isVar.f710c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(isVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = jc.a(this.f705a, isVar.f705a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(isVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = jc.a(this.f711d, isVar.f711d)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(isVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!g() || (iA = jc.a(this.f712e, isVar.f712e)) == 0) {
            return 0;
        }
        return iA;
    }

    public void a() throws jn {
        if (this.f709b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f710c != null) {
            return;
        }
        throw new jn("Required field 'appId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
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
                a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f707a = jmVar.mo1105a();
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 12) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        Cif cif = new Cif();
                        this.f706a = cif;
                        cif.a(jmVar);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f709b = jmVar.mo1105a();
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f710c = jmVar.mo1105a();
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
                        this.f705a = jmVar.mo1099a();
                        a(true);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f711d = jmVar.mo1105a();
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f712e = jmVar.mo1105a();
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f708a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1054a() {
        return this.f707a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1055a(is isVar) {
        if (isVar == null) {
            return false;
        }
        boolean zM1054a = m1054a();
        boolean zM1054a2 = isVar.m1054a();
        if ((zM1054a || zM1054a2) && !(zM1054a && zM1054a2 && this.f707a.equals(isVar.f707a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = isVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f706a.m998a(isVar.f706a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = isVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f709b.equals(isVar.f709b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = isVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f710c.equals(isVar.f710c))) || this.f705a != isVar.f705a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = isVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f711d.equals(isVar.f711d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = isVar.g();
        if (zG || zG2) {
            return zG && zG2 && this.f712e.equals(isVar.f712e);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        a();
        jmVar.a(f704a);
        if (this.f707a != null && m1054a()) {
            jmVar.a(a);
            jmVar.a(this.f707a);
            jmVar.b();
        }
        if (this.f706a != null && b()) {
            jmVar.a(b);
            this.f706a.b(jmVar);
            jmVar.b();
        }
        if (this.f709b != null) {
            jmVar.a(c);
            jmVar.a(this.f709b);
            jmVar.b();
        }
        if (this.f710c != null) {
            jmVar.a(d);
            jmVar.a(this.f710c);
            jmVar.b();
        }
        jmVar.a(e);
        jmVar.a(this.f705a);
        jmVar.b();
        if (this.f711d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f711d);
            jmVar.b();
        }
        if (this.f712e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f712e);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public boolean b() {
        return this.f706a != null;
    }

    public boolean c() {
        return this.f709b != null;
    }

    public boolean d() {
        return this.f710c != null;
    }

    public boolean e() {
        return this.f708a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof is)) {
            return m1055a((is) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f711d != null;
    }

    public boolean g() {
        return this.f712e != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        boolean z2 = false;
        if (m1054a()) {
            sb.append("debug:");
            String str = this.f707a;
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
            Cif cif = this.f706a;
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
        String str2 = this.f709b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f710c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f705a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f711d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f712e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
