package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class iu implements jb<iu, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f728a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f729a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f730a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f731b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f732c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f733d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f734e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f735f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f727a = new jr("XmPushActionSubscription");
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
    public int compareTo(iu iuVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(iuVar.getClass())) {
            return getClass().getName().compareTo(iuVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1065a()).compareTo(Boolean.valueOf(iuVar.m1065a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1065a() && (iA8 = jc.a(this.f729a, iuVar.f729a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(iuVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = jc.a(this.f728a, iuVar.f728a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(iuVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = jc.a(this.f731b, iuVar.f731b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(iuVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = jc.a(this.f732c, iuVar.f732c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(iuVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = jc.a(this.f733d, iuVar.f733d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(iuVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = jc.a(this.f734e, iuVar.f734e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(iuVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = jc.a(this.f735f, iuVar.f735f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(iuVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!h() || (iA = jc.a(this.f730a, iuVar.f730a)) == 0) {
            return 0;
        }
        return iA;
    }

    public iu a(String str) {
        this.f731b = str;
        return this;
    }

    public void a() throws jn {
        if (this.f731b == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f732c == null) {
            throw new jn("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f733d != null) {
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
                        this.f729a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f728a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f731b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f732c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 11) {
                        this.f733d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a == 11) {
                        this.f734e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a == 11) {
                        this.f735f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 15) {
                        jk jkVarMo1101a = jmVar.mo1101a();
                        this.f730a = new ArrayList(jkVarMo1101a.f805a);
                        for (int i = 0; i < jkVarMo1101a.f805a; i++) {
                            this.f730a.add(jmVar.mo1105a());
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
    public boolean m1065a() {
        return this.f729a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1066a(iu iuVar) {
        if (iuVar == null) {
            return false;
        }
        boolean zM1065a = m1065a();
        boolean zM1065a2 = iuVar.m1065a();
        if ((zM1065a || zM1065a2) && !(zM1065a && zM1065a2 && this.f729a.equals(iuVar.f729a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = iuVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f728a.m998a(iuVar.f728a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = iuVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f731b.equals(iuVar.f731b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = iuVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f732c.equals(iuVar.f732c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = iuVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f733d.equals(iuVar.f733d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = iuVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f734e.equals(iuVar.f734e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = iuVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f735f.equals(iuVar.f735f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = iuVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f730a.equals(iuVar.f730a);
        }
        return true;
    }

    public iu b(String str) {
        this.f732c = str;
        return this;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        a();
        jmVar.a(f727a);
        if (this.f729a != null && m1065a()) {
            jmVar.a(a);
            jmVar.a(this.f729a);
            jmVar.b();
        }
        if (this.f728a != null && b()) {
            jmVar.a(b);
            this.f728a.b(jmVar);
            jmVar.b();
        }
        if (this.f731b != null) {
            jmVar.a(c);
            jmVar.a(this.f731b);
            jmVar.b();
        }
        if (this.f732c != null) {
            jmVar.a(d);
            jmVar.a(this.f732c);
            jmVar.b();
        }
        if (this.f733d != null) {
            jmVar.a(e);
            jmVar.a(this.f733d);
            jmVar.b();
        }
        if (this.f734e != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f734e);
            jmVar.b();
        }
        if (this.f735f != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f735f);
            jmVar.b();
        }
        if (this.f730a != null && h()) {
            jmVar.a(h);
            jmVar.a(new jk((byte) 11, this.f730a.size()));
            Iterator<String> it = this.f730a.iterator();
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
        return this.f728a != null;
    }

    public iu c(String str) {
        this.f733d = str;
        return this;
    }

    public boolean c() {
        return this.f731b != null;
    }

    public iu d(String str) {
        this.f734e = str;
        return this;
    }

    public boolean d() {
        return this.f732c != null;
    }

    public iu e(String str) {
        this.f735f = str;
        return this;
    }

    public boolean e() {
        return this.f733d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof iu)) {
            return m1066a((iu) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f734e != null;
    }

    public boolean g() {
        return this.f735f != null;
    }

    public boolean h() {
        return this.f730a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        boolean z2 = false;
        if (m1065a()) {
            sb.append("debug:");
            String str = this.f729a;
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
            Cif cif = this.f728a;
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
        String str2 = this.f731b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f732c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f733d;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f734e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f735f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f730a;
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
