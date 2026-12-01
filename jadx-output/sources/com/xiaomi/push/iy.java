package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class iy implements jb<iy, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f773a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f774a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f775a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f776b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f777c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f778d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f779e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f780f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f772a = new jr("XmPushActionUnSubscription");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 11, 5);
    private static final jj f = new jj("", (byte) 11, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", Ascii.SI, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(iy iyVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(iyVar.getClass())) {
            return getClass().getName().compareTo(iyVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1077a()).compareTo(Boolean.valueOf(iyVar.m1077a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1077a() && (iA8 = jc.a(this.f774a, iyVar.f774a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(iyVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = jc.a(this.f773a, iyVar.f773a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(iyVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = jc.a(this.f776b, iyVar.f776b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(iyVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = jc.a(this.f777c, iyVar.f777c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(iyVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = jc.a(this.f778d, iyVar.f778d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(iyVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = jc.a(this.f779e, iyVar.f779e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(iyVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = jc.a(this.f780f, iyVar.f780f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(iyVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!h() || (iA = jc.a(this.f775a, iyVar.f775a)) == 0) {
            return 0;
        }
        return iA;
    }

    public iy a(String str) {
        this.f776b = str;
        return this;
    }

    public void a() throws jn {
        if (this.f776b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f777c == null) {
            throw new jn("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f778d != null) {
            return;
        }
        throw new jn("Required field 'topic' was not present! Struct: " + toString());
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
                a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a == 11) {
                        this.f774a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f773a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f776b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f777c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 11) {
                        this.f778d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a == 11) {
                        this.f779e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a == 11) {
                        this.f780f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 15) {
                        jk jkVarMo1101a = jmVar.mo1101a();
                        this.f775a = new ArrayList(jkVarMo1101a.f805a);
                        for (int i = 0; i < jkVarMo1101a.f805a; i++) {
                            this.f775a.add(jmVar.mo1105a());
                        }
                        jmVar.i();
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

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1077a() {
        return this.f774a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1078a(iy iyVar) {
        if (iyVar == null) {
            return false;
        }
        boolean zM1077a = m1077a();
        boolean zM1077a2 = iyVar.m1077a();
        if ((zM1077a || zM1077a2) && !(zM1077a && zM1077a2 && this.f774a.equals(iyVar.f774a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = iyVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f773a.m998a(iyVar.f773a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = iyVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f776b.equals(iyVar.f776b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = iyVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f777c.equals(iyVar.f777c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = iyVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f778d.equals(iyVar.f778d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = iyVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f779e.equals(iyVar.f779e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = iyVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f780f.equals(iyVar.f780f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = iyVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f775a.equals(iyVar.f775a);
        }
        return true;
    }

    public iy b(String str) {
        this.f777c = str;
        return this;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        a();
        jmVar.a(f772a);
        if (this.f774a != null && m1077a()) {
            jmVar.a(a);
            jmVar.a(this.f774a);
            jmVar.b();
        }
        if (this.f773a != null && b()) {
            jmVar.a(b);
            this.f773a.b(jmVar);
            jmVar.b();
        }
        if (this.f776b != null) {
            jmVar.a(c);
            jmVar.a(this.f776b);
            jmVar.b();
        }
        if (this.f777c != null) {
            jmVar.a(d);
            jmVar.a(this.f777c);
            jmVar.b();
        }
        if (this.f778d != null) {
            jmVar.a(e);
            jmVar.a(this.f778d);
            jmVar.b();
        }
        if (this.f779e != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f779e);
            jmVar.b();
        }
        if (this.f780f != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f780f);
            jmVar.b();
        }
        if (this.f775a != null && h()) {
            jmVar.a(h);
            jmVar.a(new jk((byte) 11, this.f775a.size()));
            Iterator<String> it = this.f775a.iterator();
            while (it.hasNext()) {
                jmVar.a(it.next());
            }
            jmVar.e();
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public boolean b() {
        return this.f773a != null;
    }

    public iy c(String str) {
        this.f778d = str;
        return this;
    }

    public boolean c() {
        return this.f776b != null;
    }

    public iy d(String str) {
        this.f779e = str;
        return this;
    }

    public boolean d() {
        return this.f777c != null;
    }

    public iy e(String str) {
        this.f780f = str;
        return this;
    }

    public boolean e() {
        return this.f778d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof iy)) {
            return m1078a((iy) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f779e != null;
    }

    public boolean g() {
        return this.f780f != null;
    }

    public boolean h() {
        return this.f775a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        boolean z2 = false;
        if (m1077a()) {
            sb.append("debug:");
            String str = this.f774a;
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
            Cif cif = this.f773a;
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
        String str2 = this.f776b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f777c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f778d;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f779e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f780f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f775a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
