package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ih implements jb<ih, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f582a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f583a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f585a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f586b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f587c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f588d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f589e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f590f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f591g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f580a = new jr("XmPushActionAckNotification");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 11, 5);
    private static final jj f = new jj("", (byte) 10, 7);
    private static final jj g = new jj("", (byte) 11, 8);
    private static final jj h = new jj("", (byte) 13, 9);
    private static final jj i = new jj("", (byte) 11, 10);
    private static final jj j = new jj("", (byte) 11, 11);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f584a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f581a = 0;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ih ihVar) {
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
        if (!getClass().equals(ihVar.getClass())) {
            return getClass().getName().compareTo(ihVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1003a()).compareTo(Boolean.valueOf(ihVar.m1003a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1003a() && (iA10 = jc.a(this.f583a, ihVar.f583a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m1005b()).compareTo(Boolean.valueOf(ihVar.m1005b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1005b() && (iA9 = jc.a(this.f582a, ihVar.f582a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ihVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = jc.a(this.f586b, ihVar.f586b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ihVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = jc.a(this.f587c, ihVar.f587c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ihVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = jc.a(this.f588d, ihVar.f588d)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ihVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = jc.a(this.f581a, ihVar.f581a)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ihVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = jc.a(this.f589e, ihVar.f589e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ihVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = jc.a(this.f585a, ihVar.f585a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ihVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = jc.a(this.f590f, ihVar.f590f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ihVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = jc.a(this.f591g, ihVar.f591g)) == 0) {
            return 0;
        }
        return iA;
    }

    public ih a(long j2) {
        this.f581a = j2;
        a(true);
        return this;
    }

    public ih a(Cif cif) {
        this.f582a = cif;
        return this;
    }

    public ih a(String str) {
        this.f586b = str;
        return this;
    }

    public String a() {
        return this.f586b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m1001a() {
        return this.f585a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1002a() throws jn {
        if (this.f586b != null) {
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
                m1002a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a == 11) {
                        this.f583a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f582a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f586b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f587c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 11) {
                        this.f588d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
                case 7:
                    if (jjVarMo1100a.a == 10) {
                        this.f581a = jmVar.mo1099a();
                        a(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 11) {
                        this.f589e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a == 13) {
                        jl jlVarMo1102a = jmVar.mo1102a();
                        this.f585a = new HashMap(jlVarMo1102a.f806a * 2);
                        for (int i2 = 0; i2 < jlVarMo1102a.f806a; i2++) {
                            this.f585a.put(jmVar.mo1105a(), jmVar.mo1105a());
                        }
                        jmVar.h();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a == 11) {
                        this.f590f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a == 11) {
                        this.f591g = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f584a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1003a() {
        return this.f583a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1004a(ih ihVar) {
        if (ihVar == null) {
            return false;
        }
        boolean zM1003a = m1003a();
        boolean zM1003a2 = ihVar.m1003a();
        if ((zM1003a || zM1003a2) && !(zM1003a && zM1003a2 && this.f583a.equals(ihVar.f583a))) {
            return false;
        }
        boolean zM1005b = m1005b();
        boolean zM1005b2 = ihVar.m1005b();
        if ((zM1005b || zM1005b2) && !(zM1005b && zM1005b2 && this.f582a.m998a(ihVar.f582a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ihVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f586b.equals(ihVar.f586b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ihVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f587c.equals(ihVar.f587c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ihVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f588d.equals(ihVar.f588d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ihVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f581a == ihVar.f581a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ihVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f589e.equals(ihVar.f589e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ihVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f585a.equals(ihVar.f585a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ihVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f590f.equals(ihVar.f590f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ihVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f591g.equals(ihVar.f591g);
        }
        return true;
    }

    public ih b(String str) {
        this.f587c = str;
        return this;
    }

    public String b() {
        return this.f588d;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1002a();
        jmVar.a(f580a);
        if (this.f583a != null && m1003a()) {
            jmVar.a(a);
            jmVar.a(this.f583a);
            jmVar.b();
        }
        if (this.f582a != null && m1005b()) {
            jmVar.a(b);
            this.f582a.b(jmVar);
            jmVar.b();
        }
        if (this.f586b != null) {
            jmVar.a(c);
            jmVar.a(this.f586b);
            jmVar.b();
        }
        if (this.f587c != null && d()) {
            jmVar.a(d);
            jmVar.a(this.f587c);
            jmVar.b();
        }
        if (this.f588d != null && e()) {
            jmVar.a(e);
            jmVar.a(this.f588d);
            jmVar.b();
        }
        if (f()) {
            jmVar.a(f);
            jmVar.a(this.f581a);
            jmVar.b();
        }
        if (this.f589e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f589e);
            jmVar.b();
        }
        if (this.f585a != null && h()) {
            jmVar.a(h);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f585a.size()));
            for (Map.Entry<String, String> entry : this.f585a.entrySet()) {
                jmVar.a(entry.getKey());
                jmVar.a(entry.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        if (this.f590f != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f590f);
            jmVar.b();
        }
        if (this.f591g != null && j()) {
            jmVar.a(j);
            jmVar.a(this.f591g);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1005b() {
        return this.f582a != null;
    }

    public ih c(String str) {
        this.f588d = str;
        return this;
    }

    public boolean c() {
        return this.f586b != null;
    }

    public ih d(String str) {
        this.f589e = str;
        return this;
    }

    public boolean d() {
        return this.f587c != null;
    }

    public ih e(String str) {
        this.f590f = str;
        return this;
    }

    public boolean e() {
        return this.f588d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ih)) {
            return m1004a((ih) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f584a.get(0);
    }

    public boolean g() {
        return this.f589e != null;
    }

    public boolean h() {
        return this.f585a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f590f != null;
    }

    public boolean j() {
        return this.f591g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        boolean z2 = false;
        if (m1003a()) {
            sb.append("debug:");
            String str = this.f583a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m1005b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            Cif cif = this.f582a;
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
        String str2 = this.f586b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f587c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f588d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f581a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f589e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f585a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f590f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f591g;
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
