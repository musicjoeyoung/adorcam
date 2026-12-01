package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class ib implements jb<ib, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f505a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f506a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f507a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f508a = new BitSet(6);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f509a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f510b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f511b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f512c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f504a = new jr("OnlineConfigItem");
    private static final jj a = new jj("", (byte) 8, 1);
    private static final jj b = new jj("", (byte) 8, 2);
    private static final jj c = new jj("", (byte) 2, 3);
    private static final jj d = new jj("", (byte) 8, 4);
    private static final jj e = new jj("", (byte) 10, 5);
    private static final jj f = new jj("", (byte) 11, 6);
    private static final jj g = new jj("", (byte) 2, 7);

    public int a() {
        return this.f505a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ib ibVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!getClass().equals(ibVar.getClass())) {
            return getClass().getName().compareTo(ibVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m974a()).compareTo(Boolean.valueOf(ibVar.m974a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m974a() && (iA7 = jc.a(this.f505a, ibVar.f505a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(m976b()).compareTo(Boolean.valueOf(ibVar.m976b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m976b() && (iA6 = jc.a(this.f510b, ibVar.f510b)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(m977c()).compareTo(Boolean.valueOf(ibVar.m977c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m977c() && (iA5 = jc.a(this.f509a, ibVar.f509a)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ibVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = jc.a(this.f512c, ibVar.f512c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ibVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = jc.a(this.f506a, ibVar.f506a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ibVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = jc.a(this.f507a, ibVar.f507a)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ibVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!h() || (iA = jc.a(this.f511b, ibVar.f511b)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m971a() {
        return this.f506a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m972a() {
        return this.f507a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m973a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m973a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f505a = jmVar.mo1098a();
                        a(true);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f510b = jmVar.mo1098a();
                        b(true);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 2) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f509a = jmVar.mo1110a();
                        c(true);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f512c = jmVar.mo1098a();
                        d(true);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a != 10) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f506a = jmVar.mo1099a();
                        e(true);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f507a = jmVar.mo1105a();
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 2) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f511b = jmVar.mo1110a();
                        f(true);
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
        this.f508a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m974a() {
        return this.f508a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m975a(ib ibVar) {
        if (ibVar == null) {
            return false;
        }
        boolean zM974a = m974a();
        boolean zM974a2 = ibVar.m974a();
        if ((zM974a || zM974a2) && !(zM974a && zM974a2 && this.f505a == ibVar.f505a)) {
            return false;
        }
        boolean zM976b = m976b();
        boolean zM976b2 = ibVar.m976b();
        if ((zM976b || zM976b2) && !(zM976b && zM976b2 && this.f510b == ibVar.f510b)) {
            return false;
        }
        boolean zM977c = m977c();
        boolean zM977c2 = ibVar.m977c();
        if ((zM977c || zM977c2) && !(zM977c && zM977c2 && this.f509a == ibVar.f509a)) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ibVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f512c == ibVar.f512c)) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ibVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f506a == ibVar.f506a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ibVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f507a.equals(ibVar.f507a))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ibVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f511b == ibVar.f511b;
        }
        return true;
    }

    public int b() {
        return this.f510b;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) {
        m973a();
        jmVar.a(f504a);
        if (m974a()) {
            jmVar.a(a);
            jmVar.mo1109a(this.f505a);
            jmVar.b();
        }
        if (m976b()) {
            jmVar.a(b);
            jmVar.mo1109a(this.f510b);
            jmVar.b();
        }
        if (m977c()) {
            jmVar.a(c);
            jmVar.a(this.f509a);
            jmVar.b();
        }
        if (d()) {
            jmVar.a(d);
            jmVar.mo1109a(this.f512c);
            jmVar.b();
        }
        if (e()) {
            jmVar.a(e);
            jmVar.a(this.f506a);
            jmVar.b();
        }
        if (this.f507a != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f507a);
            jmVar.b();
        }
        if (h()) {
            jmVar.a(g);
            jmVar.a(this.f511b);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f508a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m976b() {
        return this.f508a.get(1);
    }

    public int c() {
        return this.f512c;
    }

    public void c(boolean z) {
        this.f508a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m977c() {
        return this.f508a.get(2);
    }

    public void d(boolean z) {
        this.f508a.set(3, z);
    }

    public boolean d() {
        return this.f508a.get(3);
    }

    public void e(boolean z) {
        this.f508a.set(4, z);
    }

    public boolean e() {
        return this.f508a.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ib)) {
            return m975a((ib) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f508a.set(5, z);
    }

    public boolean f() {
        return this.f507a != null;
    }

    public boolean g() {
        return this.f511b;
    }

    public boolean h() {
        return this.f508a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        boolean z2 = false;
        if (m974a()) {
            sb.append("key:");
            sb.append(this.f505a);
            z = false;
        } else {
            z = true;
        }
        if (m976b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f510b);
            z = false;
        }
        if (m977c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f509a);
            z = false;
        }
        if (d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f512c);
            z = false;
        }
        if (e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f506a);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f507a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
        } else {
            z2 = z;
        }
        if (h()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f511b);
        }
        sb.append(")");
        return sb.toString();
    }
}
