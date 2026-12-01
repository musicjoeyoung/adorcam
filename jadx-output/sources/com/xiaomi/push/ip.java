package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ip implements jb<ip, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f637a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f638a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f639a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f640a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f641a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f642a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f643a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f644b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f645b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f646c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f647d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f648e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f649f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f650g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f651h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f652i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f636a = new jr("XmPushActionNotification");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 12, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 11, 5);
    private static final jj f = new jj("", (byte) 2, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", (byte) 13, 8);
    private static final jj i = new jj("", (byte) 11, 9);
    private static final jj j = new jj("", (byte) 11, 10);
    private static final jj k = new jj("", (byte) 11, 12);
    private static final jj l = new jj("", (byte) 11, 13);
    private static final jj m = new jj("", (byte) 11, 14);
    private static final jj n = new jj("", (byte) 10, 15);
    private static final jj o = new jj("", (byte) 2, 20);

    public ip() {
        this.f641a = new BitSet(3);
        this.f643a = true;
        this.f645b = false;
    }

    public ip(String str, boolean z) {
        this();
        this.f644b = str;
        this.f643a = z;
        m1038a(true);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ip ipVar) {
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
        if (!getClass().equals(ipVar.getClass())) {
            return getClass().getName().compareTo(ipVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1039a()).compareTo(Boolean.valueOf(ipVar.m1039a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1039a() && (iA15 = jc.a(this.f639a, ipVar.f639a)) != 0) {
            return iA15;
        }
        int iCompareTo2 = Boolean.valueOf(m1042b()).compareTo(Boolean.valueOf(ipVar.m1042b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m1042b() && (iA14 = jc.a(this.f638a, ipVar.f638a)) != 0) {
            return iA14;
        }
        int iCompareTo3 = Boolean.valueOf(m1043c()).compareTo(Boolean.valueOf(ipVar.m1043c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m1043c() && (iA13 = jc.a(this.f644b, ipVar.f644b)) != 0) {
            return iA13;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ipVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA12 = jc.a(this.f646c, ipVar.f646c)) != 0) {
            return iA12;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ipVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA11 = jc.a(this.f647d, ipVar.f647d)) != 0) {
            return iA11;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ipVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA10 = jc.a(this.f643a, ipVar.f643a)) != 0) {
            return iA10;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ipVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA9 = jc.a(this.f648e, ipVar.f648e)) != 0) {
            return iA9;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ipVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA8 = jc.a(this.f642a, ipVar.f642a)) != 0) {
            return iA8;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ipVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA7 = jc.a(this.f649f, ipVar.f649f)) != 0) {
            return iA7;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ipVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA6 = jc.a(this.f650g, ipVar.f650g)) != 0) {
            return iA6;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(ipVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA5 = jc.a(this.f651h, ipVar.f651h)) != 0) {
            return iA5;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(ipVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA4 = jc.a(this.f652i, ipVar.f652i)) != 0) {
            return iA4;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(ipVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA3 = jc.a(this.f640a, ipVar.f640a)) != 0) {
            return iA3;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(ipVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA2 = jc.a(this.f637a, ipVar.f637a)) != 0) {
            return iA2;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(ipVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (!o() || (iA = jc.a(this.f645b, ipVar.f645b)) == 0) {
            return 0;
        }
        return iA;
    }

    public Cif a() {
        return this.f638a;
    }

    public ip a(String str) {
        this.f644b = str;
        return this;
    }

    public ip a(ByteBuffer byteBuffer) {
        this.f640a = byteBuffer;
        return this;
    }

    public ip a(Map<String, String> map) {
        this.f642a = map;
        return this;
    }

    public ip a(boolean z) {
        this.f643a = z;
        m1038a(true);
        return this;
    }

    public ip a(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m1035a() {
        return this.f644b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m1036a() {
        return this.f642a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1037a() throws jn {
        if (this.f644b != null) {
            return;
        }
        throw new jn("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                if (!f()) {
                    throw new jn("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
                }
                m1037a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a == 11) {
                        this.f639a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a == 12) {
                        Cif cif = new Cif();
                        this.f638a = cif;
                        cif.a(jmVar);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a == 11) {
                        this.f644b = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a == 11) {
                        this.f646c = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a == 11) {
                        this.f647d = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a == 2) {
                        this.f643a = jmVar.mo1110a();
                        m1038a(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a == 11) {
                        this.f648e = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a == 13) {
                        jl jlVarMo1102a = jmVar.mo1102a();
                        this.f642a = new HashMap(jlVarMo1102a.f806a * 2);
                        for (int i2 = 0; i2 < jlVarMo1102a.f806a; i2++) {
                            this.f642a.put(jmVar.mo1105a(), jmVar.mo1105a());
                        }
                        jmVar.h();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a == 11) {
                        this.f649f = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a == 11) {
                        this.f650g = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 11:
                case 16:
                case 17:
                case 18:
                case 19:
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
                case 12:
                    if (jjVarMo1100a.a == 11) {
                        this.f651h = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 13:
                    if (jjVarMo1100a.a == 11) {
                        this.f652i = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 14:
                    if (jjVarMo1100a.a == 11) {
                        this.f640a = jmVar.mo1106a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 15:
                    if (jjVarMo1100a.a == 10) {
                        this.f637a = jmVar.mo1099a();
                        b(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
                case 20:
                    if (jjVarMo1100a.a == 2) {
                        this.f645b = jmVar.mo1110a();
                        c(true);
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                    break;
            }
            jmVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f642a == null) {
            this.f642a = new HashMap();
        }
        this.f642a.put(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1038a(boolean z) {
        this.f641a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1039a() {
        return this.f639a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1040a(ip ipVar) {
        if (ipVar == null) {
            return false;
        }
        boolean zM1039a = m1039a();
        boolean zM1039a2 = ipVar.m1039a();
        if ((zM1039a || zM1039a2) && !(zM1039a && zM1039a2 && this.f639a.equals(ipVar.f639a))) {
            return false;
        }
        boolean zM1042b = m1042b();
        boolean zM1042b2 = ipVar.m1042b();
        if ((zM1042b || zM1042b2) && !(zM1042b && zM1042b2 && this.f638a.m998a(ipVar.f638a))) {
            return false;
        }
        boolean zM1043c = m1043c();
        boolean zM1043c2 = ipVar.m1043c();
        if ((zM1043c || zM1043c2) && !(zM1043c && zM1043c2 && this.f644b.equals(ipVar.f644b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ipVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f646c.equals(ipVar.f646c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ipVar.e();
        if (((zE || zE2) && !(zE && zE2 && this.f647d.equals(ipVar.f647d))) || this.f643a != ipVar.f643a) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ipVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f648e.equals(ipVar.f648e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ipVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f642a.equals(ipVar.f642a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ipVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f649f.equals(ipVar.f649f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ipVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f650g.equals(ipVar.f650g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = ipVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f651h.equals(ipVar.f651h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = ipVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f652i.equals(ipVar.f652i))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = ipVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f640a.equals(ipVar.f640a))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = ipVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f637a == ipVar.f637a)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = ipVar.o();
        if (zO || zO2) {
            return zO && zO2 && this.f645b == ipVar.f645b;
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m1041a() {
        a(jc.a(this.f640a));
        return this.f640a.array();
    }

    public ip b(String str) {
        this.f646c = str;
        return this;
    }

    public String b() {
        return this.f646c;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1037a();
        jmVar.a(f636a);
        if (this.f639a != null && m1039a()) {
            jmVar.a(a);
            jmVar.a(this.f639a);
            jmVar.b();
        }
        if (this.f638a != null && m1042b()) {
            jmVar.a(b);
            this.f638a.b(jmVar);
            jmVar.b();
        }
        if (this.f644b != null) {
            jmVar.a(c);
            jmVar.a(this.f644b);
            jmVar.b();
        }
        if (this.f646c != null && d()) {
            jmVar.a(d);
            jmVar.a(this.f646c);
            jmVar.b();
        }
        if (this.f647d != null && e()) {
            jmVar.a(e);
            jmVar.a(this.f647d);
            jmVar.b();
        }
        jmVar.a(f);
        jmVar.a(this.f643a);
        jmVar.b();
        if (this.f648e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f648e);
            jmVar.b();
        }
        if (this.f642a != null && h()) {
            jmVar.a(h);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f642a.size()));
            for (Map.Entry<String, String> entry : this.f642a.entrySet()) {
                jmVar.a(entry.getKey());
                jmVar.a(entry.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        if (this.f649f != null && i()) {
            jmVar.a(i);
            jmVar.a(this.f649f);
            jmVar.b();
        }
        if (this.f650g != null && j()) {
            jmVar.a(j);
            jmVar.a(this.f650g);
            jmVar.b();
        }
        if (this.f651h != null && k()) {
            jmVar.a(k);
            jmVar.a(this.f651h);
            jmVar.b();
        }
        if (this.f652i != null && l()) {
            jmVar.a(l);
            jmVar.a(this.f652i);
            jmVar.b();
        }
        if (this.f640a != null && m()) {
            jmVar.a(m);
            jmVar.a(this.f640a);
            jmVar.b();
        }
        if (n()) {
            jmVar.a(n);
            jmVar.a(this.f637a);
            jmVar.b();
        }
        if (o()) {
            jmVar.a(o);
            jmVar.a(this.f645b);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f641a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1042b() {
        return this.f638a != null;
    }

    public ip c(String str) {
        this.f647d = str;
        return this;
    }

    public String c() {
        return this.f649f;
    }

    public void c(boolean z) {
        this.f641a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m1043c() {
        return this.f644b != null;
    }

    public ip d(String str) {
        this.f649f = str;
        return this;
    }

    public boolean d() {
        return this.f646c != null;
    }

    public boolean e() {
        return this.f647d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ip)) {
            return m1040a((ip) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f641a.get(0);
    }

    public boolean g() {
        return this.f648e != null;
    }

    public boolean h() {
        return this.f642a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f649f != null;
    }

    public boolean j() {
        return this.f650g != null;
    }

    public boolean k() {
        return this.f651h != null;
    }

    public boolean l() {
        return this.f652i != null;
    }

    public boolean m() {
        return this.f640a != null;
    }

    public boolean n() {
        return this.f641a.get(1);
    }

    public boolean o() {
        return this.f641a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        boolean z2 = false;
        if (m1039a()) {
            sb.append("debug:");
            String str = this.f639a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m1042b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            Cif cif = this.f638a;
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
        String str2 = this.f644b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f646c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f647d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f643a);
        if (g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f648e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f642a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f649f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f650g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f651h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f652i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f640a;
            if (byteBuffer == null) {
                sb.append("null");
            } else {
                jc.a(byteBuffer, sb);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f637a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.f645b);
        }
        sb.append(")");
        return sb.toString();
    }
}
