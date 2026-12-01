package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class id implements jb<id, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f534a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f535a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f536a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f537a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f538a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f539a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f540b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f541b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Map<String, String> f542b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f543c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f544c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public Map<String, String> f545c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f546d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f547e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f533a = new jr("PushMetaInfo");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 10, 2);
    private static final jj c = new jj("", (byte) 11, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 11, 5);
    private static final jj f = new jj("", (byte) 8, 6);
    private static final jj g = new jj("", (byte) 11, 7);
    private static final jj h = new jj("", (byte) 8, 8);
    private static final jj i = new jj("", (byte) 8, 9);
    private static final jj j = new jj("", (byte) 13, 10);
    private static final jj k = new jj("", (byte) 13, 11);
    private static final jj l = new jj("", (byte) 2, 12);
    private static final jj m = new jj("", (byte) 13, 13);

    public id() {
        this.f537a = new BitSet(5);
        this.f539a = false;
    }

    public id(id idVar) {
        BitSet bitSet = new BitSet(5);
        this.f537a = bitSet;
        bitSet.clear();
        this.f537a.or(idVar.f537a);
        if (idVar.m989a()) {
            this.f536a = idVar.f536a;
        }
        this.f535a = idVar.f535a;
        if (idVar.m995c()) {
            this.f541b = idVar.f541b;
        }
        if (idVar.m996d()) {
            this.f544c = idVar.f544c;
        }
        if (idVar.e()) {
            this.f546d = idVar.f546d;
        }
        this.f534a = idVar.f534a;
        if (idVar.g()) {
            this.f547e = idVar.f547e;
        }
        this.f540b = idVar.f540b;
        this.f543c = idVar.f543c;
        if (idVar.j()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : idVar.f538a.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            this.f538a = map;
        }
        if (idVar.k()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry2 : idVar.f542b.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue());
            }
            this.f542b = map2;
        }
        this.f539a = idVar.f539a;
        if (idVar.n()) {
            HashMap map3 = new HashMap();
            for (Map.Entry<String, String> entry3 : idVar.f545c.entrySet()) {
                map3.put(entry3.getKey(), entry3.getValue());
            }
            this.f545c = map3;
        }
    }

    public int a() {
        return this.f534a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(id idVar) {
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
        if (!getClass().equals(idVar.getClass())) {
            return getClass().getName().compareTo(idVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m989a()).compareTo(Boolean.valueOf(idVar.m989a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m989a() && (iA13 = jc.a(this.f536a, idVar.f536a)) != 0) {
            return iA13;
        }
        int iCompareTo2 = Boolean.valueOf(m993b()).compareTo(Boolean.valueOf(idVar.m993b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m993b() && (iA12 = jc.a(this.f535a, idVar.f535a)) != 0) {
            return iA12;
        }
        int iCompareTo3 = Boolean.valueOf(m995c()).compareTo(Boolean.valueOf(idVar.m995c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m995c() && (iA11 = jc.a(this.f541b, idVar.f541b)) != 0) {
            return iA11;
        }
        int iCompareTo4 = Boolean.valueOf(m996d()).compareTo(Boolean.valueOf(idVar.m996d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m996d() && (iA10 = jc.a(this.f544c, idVar.f544c)) != 0) {
            return iA10;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(idVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA9 = jc.a(this.f546d, idVar.f546d)) != 0) {
            return iA9;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(idVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA8 = jc.a(this.f534a, idVar.f534a)) != 0) {
            return iA8;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(idVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA7 = jc.a(this.f547e, idVar.f547e)) != 0) {
            return iA7;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(idVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA6 = jc.a(this.f540b, idVar.f540b)) != 0) {
            return iA6;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(idVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA5 = jc.a(this.f543c, idVar.f543c)) != 0) {
            return iA5;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(idVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA4 = jc.a(this.f538a, idVar.f538a)) != 0) {
            return iA4;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(idVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA3 = jc.a(this.f542b, idVar.f542b)) != 0) {
            return iA3;
        }
        int iCompareTo12 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(idVar.m()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m() && (iA2 = jc.a(this.f539a, idVar.f539a)) != 0) {
            return iA2;
        }
        int iCompareTo13 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(idVar.n()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (!n() || (iA = jc.a(this.f545c, idVar.f545c)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m984a() {
        return this.f535a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public id m985a() {
        return new id(this);
    }

    public id a(int i2) {
        this.f534a = i2;
        b(true);
        return this;
    }

    public id a(String str) {
        this.f536a = str;
        return this;
    }

    public id a(Map<String, String> map) {
        this.f538a = map;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m986a() {
        return this.f536a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m987a() {
        return this.f538a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m988a() throws jn {
        if (this.f536a != null) {
            return;
        }
        throw new jn("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                if (!m993b()) {
                    throw new jn("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
                }
                m988a();
                return;
            }
            int i2 = 0;
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f536a = jmVar.mo1105a();
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 10) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f535a = jmVar.mo1099a();
                        a(true);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f541b = jmVar.mo1105a();
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f544c = jmVar.mo1105a();
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f546d = jmVar.mo1105a();
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f534a = jmVar.mo1098a();
                        b(true);
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f547e = jmVar.mo1105a();
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f540b = jmVar.mo1098a();
                        c(true);
                    }
                    break;
                case 9:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f543c = jmVar.mo1098a();
                        d(true);
                    }
                    break;
                case 10:
                    if (jjVarMo1100a.a != 13) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        jl jlVarMo1102a = jmVar.mo1102a();
                        this.f538a = new HashMap(jlVarMo1102a.f806a * 2);
                        while (i2 < jlVarMo1102a.f806a) {
                            this.f538a.put(jmVar.mo1105a(), jmVar.mo1105a());
                            i2++;
                        }
                        jmVar.h();
                    }
                    break;
                case 11:
                    if (jjVarMo1100a.a != 13) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        jl jlVarMo1102a2 = jmVar.mo1102a();
                        this.f542b = new HashMap(jlVarMo1102a2.f806a * 2);
                        while (i2 < jlVarMo1102a2.f806a) {
                            this.f542b.put(jmVar.mo1105a(), jmVar.mo1105a());
                            i2++;
                        }
                        jmVar.h();
                    }
                    break;
                case 12:
                    if (jjVarMo1100a.a != 2) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f539a = jmVar.mo1110a();
                        e(true);
                    }
                    break;
                case 13:
                    if (jjVarMo1100a.a != 13) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        jl jlVarMo1102a3 = jmVar.mo1102a();
                        this.f545c = new HashMap(jlVarMo1102a3.f806a * 2);
                        while (i2 < jlVarMo1102a3.f806a) {
                            this.f545c.put(jmVar.mo1105a(), jmVar.mo1105a());
                            i2++;
                        }
                        jmVar.h();
                    }
                    break;
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
            }
            jmVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f538a == null) {
            this.f538a = new HashMap();
        }
        this.f538a.put(str, str2);
    }

    public void a(boolean z) {
        this.f537a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m989a() {
        return this.f536a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m990a(id idVar) {
        if (idVar == null) {
            return false;
        }
        boolean zM989a = m989a();
        boolean zM989a2 = idVar.m989a();
        if (((zM989a || zM989a2) && !(zM989a && zM989a2 && this.f536a.equals(idVar.f536a))) || this.f535a != idVar.f535a) {
            return false;
        }
        boolean zM995c = m995c();
        boolean zM995c2 = idVar.m995c();
        if ((zM995c || zM995c2) && !(zM995c && zM995c2 && this.f541b.equals(idVar.f541b))) {
            return false;
        }
        boolean zM996d = m996d();
        boolean zM996d2 = idVar.m996d();
        if ((zM996d || zM996d2) && !(zM996d && zM996d2 && this.f544c.equals(idVar.f544c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = idVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f546d.equals(idVar.f546d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = idVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f534a == idVar.f534a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = idVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f547e.equals(idVar.f547e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = idVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f540b == idVar.f540b)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = idVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f543c == idVar.f543c)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = idVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f538a.equals(idVar.f538a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = idVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f542b.equals(idVar.f542b))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = idVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f539a == idVar.f539a)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = idVar.n();
        if (zN || zN2) {
            return zN && zN2 && this.f545c.equals(idVar.f545c);
        }
        return true;
    }

    public int b() {
        return this.f540b;
    }

    public id b(int i2) {
        this.f540b = i2;
        c(true);
        return this;
    }

    public id b(String str) {
        this.f541b = str;
        return this;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m991b() {
        return this.f541b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public Map<String, String> m992b() {
        return this.f542b;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m988a();
        jmVar.a(f533a);
        if (this.f536a != null) {
            jmVar.a(a);
            jmVar.a(this.f536a);
            jmVar.b();
        }
        jmVar.a(b);
        jmVar.a(this.f535a);
        jmVar.b();
        if (this.f541b != null && m995c()) {
            jmVar.a(c);
            jmVar.a(this.f541b);
            jmVar.b();
        }
        if (this.f544c != null && m996d()) {
            jmVar.a(d);
            jmVar.a(this.f544c);
            jmVar.b();
        }
        if (this.f546d != null && e()) {
            jmVar.a(e);
            jmVar.a(this.f546d);
            jmVar.b();
        }
        if (f()) {
            jmVar.a(f);
            jmVar.mo1109a(this.f534a);
            jmVar.b();
        }
        if (this.f547e != null && g()) {
            jmVar.a(g);
            jmVar.a(this.f547e);
            jmVar.b();
        }
        if (h()) {
            jmVar.a(h);
            jmVar.mo1109a(this.f540b);
            jmVar.b();
        }
        if (i()) {
            jmVar.a(i);
            jmVar.mo1109a(this.f543c);
            jmVar.b();
        }
        if (this.f538a != null && j()) {
            jmVar.a(j);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f538a.size()));
            for (Map.Entry<String, String> entry : this.f538a.entrySet()) {
                jmVar.a(entry.getKey());
                jmVar.a(entry.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        if (this.f542b != null && k()) {
            jmVar.a(k);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f542b.size()));
            for (Map.Entry<String, String> entry2 : this.f542b.entrySet()) {
                jmVar.a(entry2.getKey());
                jmVar.a(entry2.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        if (m()) {
            jmVar.a(l);
            jmVar.a(this.f539a);
            jmVar.b();
        }
        if (this.f545c != null && n()) {
            jmVar.a(m);
            jmVar.a(new jl((byte) 11, (byte) 11, this.f545c.size()));
            for (Map.Entry<String, String> entry3 : this.f545c.entrySet()) {
                jmVar.a(entry3.getKey());
                jmVar.a(entry3.getValue());
            }
            jmVar.d();
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(String str, String str2) {
        if (this.f542b == null) {
            this.f542b = new HashMap();
        }
        this.f542b.put(str, str2);
    }

    public void b(boolean z) {
        this.f537a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m993b() {
        return this.f537a.get(0);
    }

    public int c() {
        return this.f543c;
    }

    public id c(int i2) {
        this.f543c = i2;
        d(true);
        return this;
    }

    public id c(String str) {
        this.f544c = str;
        return this;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m994c() {
        return this.f544c;
    }

    public void c(boolean z) {
        this.f537a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m995c() {
        return this.f541b != null;
    }

    public id d(String str) {
        this.f546d = str;
        return this;
    }

    public String d() {
        return this.f546d;
    }

    public void d(boolean z) {
        this.f537a.set(3, z);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m996d() {
        return this.f544c != null;
    }

    public void e(boolean z) {
        this.f537a.set(4, z);
    }

    public boolean e() {
        return this.f546d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof id)) {
            return m990a((id) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f537a.get(1);
    }

    public boolean g() {
        return this.f547e != null;
    }

    public boolean h() {
        return this.f537a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f537a.get(3);
    }

    public boolean j() {
        return this.f538a != null;
    }

    public boolean k() {
        return this.f542b != null;
    }

    public boolean l() {
        return this.f539a;
    }

    public boolean m() {
        return this.f537a.get(4);
    }

    public boolean n() {
        return this.f545c != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(id:");
        String str = this.f536a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f535a);
        if (m995c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f541b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m996d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f544c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f546d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f534a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f547e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f540b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f543c);
        }
        if (j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f538a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f542b;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f539a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f545c;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
