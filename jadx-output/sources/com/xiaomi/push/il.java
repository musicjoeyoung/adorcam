package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class il implements jb<il, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f611a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f612a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f613a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f615a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f617b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f618c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f619d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f620e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f621f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f610a = new jr("XmPushActionCommandResult");
    private static final jj a = new jj("", (byte) 12, 2);
    private static final jj b = new jj("", (byte) 11, 3);
    private static final jj c = new jj("", (byte) 11, 4);
    private static final jj d = new jj("", (byte) 11, 5);
    private static final jj e = new jj("", (byte) 10, 7);
    private static final jj f = new jj("", (byte) 11, 8);
    private static final jj g = new jj("", (byte) 11, 9);
    private static final jj h = new jj("", Ascii.SI, 10);
    private static final jj i = new jj("", (byte) 11, 12);
    private static final jj j = new jj("", (byte) 2, 13);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f614a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f616a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(il ilVar) {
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
        if (!getClass().equals(ilVar.getClass())) {
            return getClass().getName().compareTo(ilVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1016a()).compareTo(Boolean.valueOf(ilVar.m1016a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1016a() && (iA10 = jc.a(this.f612a, ilVar.f612a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m1018b()).compareTo(Boolean.valueOf(ilVar.m1018b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1018b() && (iA9 = jc.a(this.f613a, ilVar.f613a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(m1019c()).compareTo(Boolean.valueOf(ilVar.m1019c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1019c() && (iA8 = jc.a(this.f617b, ilVar.f617b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ilVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = jc.a(this.f618c, ilVar.f618c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ilVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = jc.a(this.f611a, ilVar.f611a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ilVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = jc.a(this.f619d, ilVar.f619d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ilVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = jc.a(this.f620e, ilVar.f620e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ilVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = jc.a(this.f615a, ilVar.f615a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ilVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = jc.a(this.f621f, ilVar.f621f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ilVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = jc.a(this.f616a, ilVar.f616a)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f613a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public List<String> m1014a() {
        return this.f615a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1015a() throws jn {
        if (this.f613a == null) {
            throw new jn("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f617b == null) {
            throw new jn("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f618c != null) {
            return;
        }
        throw new jn("Required field 'cmdName' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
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
                m1015a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f612a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f613a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f617b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 11) {
                        this.f618c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                case 11:
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
                case 7:
                    if (jjVarMo1100a.a == 10) {
                        this.f611a = jmVar.mo1099a();
                        a(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 11) {
                        this.f619d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a == 11) {
                        this.f620e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a == 15) {
                        jk jkVarMo1101a = jmVar.mo1101a();
                        this.f615a = new ArrayList(jkVarMo1101a.f805a);
                        for (int i2 = 0; i2 < jkVarMo1101a.f805a; i2++) {
                            this.f615a.add(jmVar.mo1105a());
                        }
                        jmVar.i();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 12:
                    if (jjVarMo1100a.a == 11) {
                        this.f621f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 13:
                    if (jjVarMo1100a.a == 2) {
                        this.f616a = jmVar.mo1110a();
                        b(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(boolean z) {
        this.f614a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1016a() {
        return this.f612a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1017a(il ilVar) {
        if (ilVar == null) {
            return false;
        }
        boolean zM1016a = m1016a();
        boolean zM1016a2 = ilVar.m1016a();
        if ((zM1016a || zM1016a2) && !(zM1016a && zM1016a2 && this.f612a.m998a(ilVar.f612a))) {
            return false;
        }
        boolean zM1018b = m1018b();
        boolean zM1018b2 = ilVar.m1018b();
        if ((zM1018b || zM1018b2) && !(zM1018b && zM1018b2 && this.f613a.equals(ilVar.f613a))) {
            return false;
        }
        boolean zM1019c = m1019c();
        boolean zM1019c2 = ilVar.m1019c();
        if ((zM1019c || zM1019c2) && !(zM1019c && zM1019c2 && this.f617b.equals(ilVar.f617b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ilVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f618c.equals(ilVar.f618c))) || this.f611a != ilVar.f611a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ilVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f619d.equals(ilVar.f619d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ilVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f620e.equals(ilVar.f620e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ilVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f615a.equals(ilVar.f615a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ilVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f621f.equals(ilVar.f621f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ilVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f616a == ilVar.f616a;
        }
        return true;
    }

    public String b() {
        return this.f618c;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1015a();
        jmVar.a(f610a);
        if (this.f612a != null && m1016a()) {
            jmVar.a(a);
            this.f612a.b(jmVar);
            jmVar.b();
        }
        if (this.f613a != null) {
            jmVar.a(b);
            jmVar.a(this.f613a);
            jmVar.b();
        }
        if (this.f617b != null) {
            jmVar.a(c);
            jmVar.a(this.f617b);
            jmVar.b();
        }
        if (this.f618c != null) {
            jmVar.a(d);
            jmVar.a(this.f618c);
            jmVar.b();
        }
        jmVar.a(e);
        jmVar.a(this.f611a);
        jmVar.b();
        if (this.f619d != null && f()) {
            jmVar.a(f);
            jmVar.a(this.f619d);
            jmVar.b();
        }
        if (this.f620e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f620e);
            jmVar.b();
        }
        if (this.f615a != null && h()) {
            jmVar.a(h);
            jmVar.a(new jk((byte) 11, this.f615a.size()));
            Iterator<String> it = this.f615a.iterator();
            while (it.hasNext()) {
                jmVar.a(it.next());
            }
            jmVar.e();
            jmVar.b();
        }
        if (this.f621f != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f621f);
            jmVar.b();
        }
        if (j()) {
            jmVar.a(j);
            jmVar.a(this.f616a);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f614a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1018b() {
        return this.f613a != null;
    }

    public String c() {
        return this.f621f;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m1019c() {
        return this.f617b != null;
    }

    public boolean d() {
        return this.f618c != null;
    }

    public boolean e() {
        return this.f614a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof il)) {
            return m1017a((il) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f619d != null;
    }

    public boolean g() {
        return this.f620e != null;
    }

    public boolean h() {
        return this.f615a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f621f != null;
    }

    public boolean j() {
        return this.f614a.get(1);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m1016a()) {
            sb.append("target:");
            Cif cif = this.f612a;
            if (cif == null) {
                sb.append("null");
            } else {
                sb.append(cif);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f613a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f617b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f618c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f611a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f619d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f620e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f615a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f621f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f616a);
        }
        sb.append(")");
        return sb.toString();
    }
}
