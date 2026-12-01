package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.if, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public class Cif implements jb<Cif, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f552a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f557d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f550a = new jr("Target");
    private static final jj a = new jj("", (byte) 10, 1);
    private static final jj b = new jj("", (byte) 11, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 2, 5);
    private static final jj f = new jj("", (byte) 11, 7);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f553a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f551a = 5;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f555b = "xiaomi.com";

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f556c = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f554a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Cif cif) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        if (!getClass().equals(cif.getClass())) {
            return getClass().getName().compareTo(cif.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m997a()).compareTo(Boolean.valueOf(cif.m997a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m997a() && (iA6 = jc.a(this.f551a, cif.f551a)) != 0) {
            return iA6;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(cif.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA5 = jc.a(this.f552a, cif.f552a)) != 0) {
            return iA5;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(cif.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA4 = jc.a(this.f555b, cif.f555b)) != 0) {
            return iA4;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(cif.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA3 = jc.a(this.f556c, cif.f556c)) != 0) {
            return iA3;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(cif.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA2 = jc.a(this.f554a, cif.f554a)) != 0) {
            return iA2;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(cif.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (!f() || (iA = jc.a(this.f557d, cif.f557d)) == 0) {
            return 0;
        }
        return iA;
    }

    public void a() throws jn {
        if (this.f552a != null) {
            return;
        }
        throw new jn("Required field 'userId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                break;
            }
            short s = jjVarMo1100a.f804a;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 5) {
                                if (s == 7 && jjVarMo1100a.a == 11) {
                                    this.f557d = jmVar.mo1105a();
                                } else {
                                    jp.a(jmVar, jjVarMo1100a.a);
                                }
                            } else if (jjVarMo1100a.a == 2) {
                                this.f554a = jmVar.mo1110a();
                                b(true);
                            } else {
                                jp.a(jmVar, jjVarMo1100a.a);
                            }
                        } else if (jjVarMo1100a.a == 11) {
                            this.f556c = jmVar.mo1105a();
                        } else {
                            jp.a(jmVar, jjVarMo1100a.a);
                        }
                    } else if (jjVarMo1100a.a == 11) {
                        this.f555b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                } else if (jjVarMo1100a.a == 11) {
                    this.f552a = jmVar.mo1105a();
                } else {
                    jp.a(jmVar, jjVarMo1100a.a);
                }
            } else if (jjVarMo1100a.a == 10) {
                this.f551a = jmVar.mo1099a();
                a(true);
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
        jmVar.f();
        if (m997a()) {
            a();
        } else {
            throw new jn("Required field 'channelId' was not found in serialized data! Struct: " + toString());
        }
    }

    public void a(boolean z) {
        this.f553a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m997a() {
        return this.f553a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m998a(Cif cif) {
        if (cif == null || this.f551a != cif.f551a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = cif.b();
        if ((zB || zB2) && !(zB && zB2 && this.f552a.equals(cif.f552a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = cif.c();
        if ((zC || zC2) && !(zC && zC2 && this.f555b.equals(cif.f555b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = cif.d();
        if ((zD || zD2) && !(zD && zD2 && this.f556c.equals(cif.f556c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = cif.e();
        if ((zE || zE2) && !(zE && zE2 && this.f554a == cif.f554a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = cif.f();
        if (zF || zF2) {
            return zF && zF2 && this.f557d.equals(cif.f557d);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) {
        a();
        jmVar.a(f550a);
        jmVar.a(a);
        jmVar.a(this.f551a);
        jmVar.b();
        if (this.f552a != null) {
            jmVar.a(b);
            jmVar.a(this.f552a);
            jmVar.b();
        }
        if (this.f555b != null && c()) {
            jmVar.a(c);
            jmVar.a(this.f555b);
            jmVar.b();
        }
        if (this.f556c != null && d()) {
            jmVar.a(d);
            jmVar.a(this.f556c);
            jmVar.b();
        }
        if (e()) {
            jmVar.a(e);
            jmVar.a(this.f554a);
            jmVar.b();
        }
        if (this.f557d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f557d);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f553a.set(1, z);
    }

    public boolean b() {
        return this.f552a != null;
    }

    public boolean c() {
        return this.f555b != null;
    }

    public boolean d() {
        return this.f556c != null;
    }

    public boolean e() {
        return this.f553a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Cif)) {
            return m998a((Cif) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f557d != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(channelId:");
        sb.append(this.f551a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f552a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f555b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f556c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f554a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f557d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
