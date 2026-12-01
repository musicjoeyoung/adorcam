package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ik implements jb<ik, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f599a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f600a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f601a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f603a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f605b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f607c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f608d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f609e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f598a = new jr("XmPushActionCommand");
    private static final jj a = new jj("", (byte) 12, 2);
    private static final jj b = new jj("", (byte) 11, 3);
    private static final jj c = new jj("", (byte) 11, 4);
    private static final jj d = new jj("", (byte) 11, 5);
    private static final jj e = new jj("", Ascii.SI, 6);
    private static final jj f = new jj("", (byte) 11, 7);
    private static final jj g = new jj("", (byte) 11, 9);
    private static final jj h = new jj("", (byte) 2, 10);
    private static final jj i = new jj("", (byte) 2, 11);
    private static final jj j = new jj("", (byte) 10, 12);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f602a = new BitSet(3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f604a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f606b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ik ikVar) {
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
        if (!getClass().equals(ikVar.getClass())) {
            return getClass().getName().compareTo(ikVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1012a()).compareTo(Boolean.valueOf(ikVar.m1012a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1012a() && (iA10 = jc.a(this.f600a, ikVar.f600a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ikVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = jc.a(this.f601a, ikVar.f601a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ikVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = jc.a(this.f605b, ikVar.f605b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ikVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = jc.a(this.f607c, ikVar.f607c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ikVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = jc.a(this.f603a, ikVar.f603a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ikVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = jc.a(this.f608d, ikVar.f608d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ikVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = jc.a(this.f609e, ikVar.f609e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ikVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = jc.a(this.f604a, ikVar.f604a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ikVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = jc.a(this.f606b, ikVar.f606b)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ikVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = jc.a(this.f599a, ikVar.f599a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ik a(String str) {
        this.f601a = str;
        return this;
    }

    public ik a(List<String> list) {
        this.f603a = list;
        return this;
    }

    public String a() {
        return this.f607c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1010a() throws jn {
        if (this.f601a == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f605b == null) {
            throw new jn("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f607c != null) {
            return;
        }
        throw new jn("Required field 'cmdName' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m1010a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f600a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f601a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f605b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 11) {
                        this.f607c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a == 15) {
                        jk jkVarMo1101a = jmVar.mo1101a();
                        this.f603a = new ArrayList(jkVarMo1101a.f805a);
                        for (int i2 = 0; i2 < jkVarMo1101a.f805a; i2++) {
                            this.f603a.add(jmVar.mo1105a());
                        }
                        jmVar.i();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a == 11) {
                        this.f608d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
                case 9:
                    if (jjVarMo1100a.a == 11) {
                        this.f609e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a == 2) {
                        this.f604a = jmVar.mo1110a();
                        a(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a == 2) {
                        this.f606b = jmVar.mo1110a();
                        b(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 12:
                    if (jjVarMo1100a.a == 10) {
                        this.f599a = jmVar.mo1099a();
                        c(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
            }
            jmVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1011a(String str) {
        if (this.f603a == null) {
            this.f603a = new ArrayList();
        }
        this.f603a.add(str);
    }

    public void a(boolean z) {
        this.f602a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1012a() {
        return this.f600a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1013a(ik ikVar) {
        if (ikVar == null) {
            return false;
        }
        boolean zM1012a = m1012a();
        boolean zM1012a2 = ikVar.m1012a();
        if ((zM1012a || zM1012a2) && !(zM1012a && zM1012a2 && this.f600a.m998a(ikVar.f600a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ikVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f601a.equals(ikVar.f601a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ikVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f605b.equals(ikVar.f605b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ikVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f607c.equals(ikVar.f607c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ikVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f603a.equals(ikVar.f603a))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ikVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f608d.equals(ikVar.f608d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ikVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f609e.equals(ikVar.f609e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ikVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f604a == ikVar.f604a)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ikVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f606b == ikVar.f606b)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ikVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f599a == ikVar.f599a;
        }
        return true;
    }

    public ik b(String str) {
        this.f605b = str;
        return this;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1010a();
        jmVar.a(f598a);
        if (this.f600a != null && m1012a()) {
            jmVar.a(a);
            this.f600a.b(jmVar);
            jmVar.b();
        }
        if (this.f601a != null) {
            jmVar.a(b);
            jmVar.a(this.f601a);
            jmVar.b();
        }
        if (this.f605b != null) {
            jmVar.a(c);
            jmVar.a(this.f605b);
            jmVar.b();
        }
        if (this.f607c != null) {
            jmVar.a(d);
            jmVar.a(this.f607c);
            jmVar.b();
        }
        if (this.f603a != null && e()) {
            jmVar.a(e);
            jmVar.a(new jk((byte) 11, this.f603a.size()));
            Iterator<String> it = this.f603a.iterator();
            while (it.hasNext()) {
                jmVar.a(it.next());
            }
            jmVar.e();
            jmVar.b();
        }
        if (this.f608d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f608d);
            jmVar.b();
        }
        if (this.f609e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f609e);
            jmVar.b();
        }
        if (h()) {
            jmVar.a(h);
            jmVar.a(this.f604a);
            jmVar.b();
        }
        if (i()) {
            jmVar.a(i);
            jmVar.a(this.f606b);
            jmVar.b();
        }
        if (j()) {
            jmVar.a(j);
            jmVar.a(this.f599a);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f602a.set(1, z);
    }

    public boolean b() {
        return this.f601a != null;
    }

    public ik c(String str) {
        this.f607c = str;
        return this;
    }

    public void c(boolean z) {
        this.f602a.set(2, z);
    }

    public boolean c() {
        return this.f605b != null;
    }

    public ik d(String str) {
        this.f608d = str;
        return this;
    }

    public boolean d() {
        return this.f607c != null;
    }

    public ik e(String str) {
        this.f609e = str;
        return this;
    }

    public boolean e() {
        return this.f603a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ik)) {
            return m1013a((ik) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f608d != null;
    }

    public boolean g() {
        return this.f609e != null;
    }

    public boolean h() {
        return this.f602a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f602a.get(1);
    }

    public boolean j() {
        return this.f602a.get(2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m1012a()) {
            sb.append("target:");
            Cif cif = this.f600a;
            if (cif == null) {
                sb.append("null");
            } else {
                sb.append(cif);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f601a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f605b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f607c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f603a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f608d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f609e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f604a);
        }
        if (i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f606b);
        }
        if (j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f599a);
        }
        sb.append(")");
        return sb.toString();
    }
}
