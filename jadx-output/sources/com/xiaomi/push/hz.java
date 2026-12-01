package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class hz implements jb<hz, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f498a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hw f499a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f500a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<ib> f501a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f497a = new jr("NormalConfig");
    private static final jj a = new jj("", (byte) 8, 1);
    private static final jj b = new jj("", Ascii.SI, 2);
    private static final jj c = new jj("", (byte) 8, 3);

    public int a() {
        return this.f498a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hz hzVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(hzVar.getClass())) {
            return getClass().getName().compareTo(hzVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m969a()).compareTo(Boolean.valueOf(hzVar.m969a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m969a() && (iA3 = jc.a(this.f498a, hzVar.f498a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hzVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = jc.a(this.f501a, hzVar.f501a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hzVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = jc.a(this.f499a, hzVar.f499a)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public hw m967a() {
        return this.f499a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m968a() throws jn {
        if (this.f501a != null) {
            return;
        }
        throw new jn("Required field 'configItems' was not present! Struct: " + toString());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                break;
            }
            short s = jjVarMo1100a.f804a;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && jjVarMo1100a.a == 8) {
                        this.f499a = hw.a(jmVar.mo1098a());
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                } else if (jjVarMo1100a.a == 15) {
                    jk jkVarMo1101a = jmVar.mo1101a();
                    this.f501a = new ArrayList(jkVarMo1101a.f805a);
                    for (int i = 0; i < jkVarMo1101a.f805a; i++) {
                        ib ibVar = new ib();
                        ibVar.a(jmVar);
                        this.f501a.add(ibVar);
                    }
                    jmVar.i();
                } else {
                    jp.a(jmVar, jjVarMo1100a.a);
                }
            } else if (jjVarMo1100a.a == 8) {
                this.f498a = jmVar.mo1098a();
                a(true);
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
        jmVar.f();
        if (!m969a()) {
            throw new jn("Required field 'version' was not found in serialized data! Struct: " + toString());
        }
        m968a();
    }

    public void a(boolean z) {
        this.f500a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m969a() {
        return this.f500a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m970a(hz hzVar) {
        if (hzVar == null || this.f498a != hzVar.f498a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hzVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f501a.equals(hzVar.f501a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hzVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f499a.equals(hzVar.f499a);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m968a();
        jmVar.a(f497a);
        jmVar.a(a);
        jmVar.mo1109a(this.f498a);
        jmVar.b();
        if (this.f501a != null) {
            jmVar.a(b);
            jmVar.a(new jk((byte) 12, this.f501a.size()));
            Iterator<ib> it = this.f501a.iterator();
            while (it.hasNext()) {
                it.next().b(jmVar);
            }
            jmVar.e();
            jmVar.b();
        }
        if (this.f499a != null && c()) {
            jmVar.a(c);
            jmVar.mo1109a(this.f499a.a());
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public boolean b() {
        return this.f501a != null;
    }

    public boolean c() {
        return this.f499a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hz)) {
            return m970a((hz) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(version:");
        sb.append(this.f498a);
        sb.append(", ");
        sb.append("configItems:");
        List<ib> list = this.f501a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (c()) {
            sb.append(", ");
            sb.append("type:");
            hw hwVar = this.f499a;
            if (hwVar == null) {
                sb.append("null");
            } else {
                sb.append(hwVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
