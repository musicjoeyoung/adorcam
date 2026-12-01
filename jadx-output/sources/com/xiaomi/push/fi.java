package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class fi implements jb<fi, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f337a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f338a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f339a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f340a = new BitSet(6);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f341b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f342b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f343c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f344c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public int f345d;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f346d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public int f347e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f336a = new jr("StatsEvent");
    private static final jj a = new jj("", (byte) 3, 1);
    private static final jj b = new jj("", (byte) 8, 2);
    private static final jj c = new jj("", (byte) 8, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 11, 5);
    private static final jj f = new jj("", (byte) 8, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", (byte) 11, 8);
    private static final jj i = new jj("", (byte) 8, 9);
    private static final jj j = new jj("", (byte) 8, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(fi fiVar) {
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
        if (!getClass().equals(fiVar.getClass())) {
            return getClass().getName().compareTo(fiVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m837a()).compareTo(Boolean.valueOf(fiVar.m837a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m837a() && (iA10 = jc.a(this.f337a, fiVar.f337a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(fiVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = jc.a(this.f338a, fiVar.f338a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(fiVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = jc.a(this.f341b, fiVar.f341b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(fiVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = jc.a(this.f339a, fiVar.f339a)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(fiVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = jc.a(this.f342b, fiVar.f342b)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(fiVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = jc.a(this.f343c, fiVar.f343c)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(fiVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = jc.a(this.f344c, fiVar.f344c)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(fiVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = jc.a(this.f346d, fiVar.f346d)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(fiVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = jc.a(this.f345d, fiVar.f345d)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(fiVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = jc.a(this.f347e, fiVar.f347e)) == 0) {
            return 0;
        }
        return iA;
    }

    public fi a(byte b2) {
        this.f337a = b2;
        a(true);
        return this;
    }

    public fi a(int i2) {
        this.f338a = i2;
        b(true);
        return this;
    }

    public fi a(String str) {
        this.f339a = str;
        return this;
    }

    public void a() throws jn {
        if (this.f339a != null) {
            return;
        }
        throw new jn("Required field 'connpt' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                if (!m837a()) {
                    throw new jn("Required field 'chid' was not found in serialized data! Struct: " + toString());
                }
                if (!b()) {
                    throw new jn("Required field 'type' was not found in serialized data! Struct: " + toString());
                }
                if (!c()) {
                    throw new jn("Required field 'value' was not found in serialized data! Struct: " + toString());
                }
                a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 3) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f337a = jmVar.a();
                        a(true);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f338a = jmVar.mo1098a();
                        b(true);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f341b = jmVar.mo1098a();
                        c(true);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f339a = jmVar.mo1105a();
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f342b = jmVar.mo1105a();
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f343c = jmVar.mo1098a();
                        d(true);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f344c = jmVar.mo1105a();
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f346d = jmVar.mo1105a();
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f345d = jmVar.mo1098a();
                        e(true);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f347e = jmVar.mo1098a();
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
        this.f340a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m837a() {
        return this.f340a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m838a(fi fiVar) {
        if (fiVar == null || this.f337a != fiVar.f337a || this.f338a != fiVar.f338a || this.f341b != fiVar.f341b) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = fiVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f339a.equals(fiVar.f339a))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = fiVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f342b.equals(fiVar.f342b))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = fiVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f343c == fiVar.f343c)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = fiVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f344c.equals(fiVar.f344c))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = fiVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f346d.equals(fiVar.f346d))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = fiVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f345d == fiVar.f345d)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = fiVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f347e == fiVar.f347e;
        }
        return true;
    }

    public fi b(int i2) {
        this.f341b = i2;
        c(true);
        return this;
    }

    public fi b(String str) {
        this.f342b = str;
        return this;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) {
        a();
        jmVar.a(f336a);
        jmVar.a(a);
        jmVar.a(this.f337a);
        jmVar.b();
        jmVar.a(b);
        jmVar.mo1109a(this.f338a);
        jmVar.b();
        jmVar.a(c);
        jmVar.mo1109a(this.f341b);
        jmVar.b();
        if (this.f339a != null) {
            jmVar.a(d);
            jmVar.a(this.f339a);
            jmVar.b();
        }
        if (this.f342b != null && e()) {
            jmVar.a(e);
            jmVar.a(this.f342b);
            jmVar.b();
        }
        if (f()) {
            jmVar.a(f);
            jmVar.mo1109a(this.f343c);
            jmVar.b();
        }
        if (this.f344c != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f344c);
            jmVar.b();
        }
        if (this.f346d != null && h()) {
            jmVar.a(h);
            jmVar.a(this.f346d);
            jmVar.b();
        }
        if (i()) {
            jmVar.a(i);
            jmVar.mo1109a(this.f345d);
            jmVar.b();
        }
        if (j()) {
            jmVar.a(j);
            jmVar.mo1109a(this.f347e);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f340a.set(1, z);
    }

    public boolean b() {
        return this.f340a.get(1);
    }

    public fi c(int i2) {
        this.f343c = i2;
        d(true);
        return this;
    }

    public fi c(String str) {
        this.f344c = str;
        return this;
    }

    public void c(boolean z) {
        this.f340a.set(2, z);
    }

    public boolean c() {
        return this.f340a.get(2);
    }

    public fi d(int i2) {
        this.f345d = i2;
        e(true);
        return this;
    }

    public fi d(String str) {
        this.f346d = str;
        return this;
    }

    public void d(boolean z) {
        this.f340a.set(3, z);
    }

    public boolean d() {
        return this.f339a != null;
    }

    public void e(boolean z) {
        this.f340a.set(4, z);
    }

    public boolean e() {
        return this.f342b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof fi)) {
            return m838a((fi) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f340a.set(5, z);
    }

    public boolean f() {
        return this.f340a.get(3);
    }

    public boolean g() {
        return this.f344c != null;
    }

    public boolean h() {
        return this.f346d != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f340a.get(4);
    }

    public boolean j() {
        return this.f340a.get(5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(chid:");
        sb.append((int) this.f337a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f338a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f341b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f339a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f342b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f343c);
        }
        if (g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f344c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f346d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f345d);
        }
        if (j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f347e);
        }
        sb.append(")");
        return sb.toString();
    }
}
