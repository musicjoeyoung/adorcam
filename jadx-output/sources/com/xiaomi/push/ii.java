package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class ii implements jb<ii, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f593a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f594a = new BitSet(2);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f595b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f592a = new jr("XmPushActionCheckClientInfo");
    private static final jj a = new jj("", (byte) 8, 1);
    private static final jj b = new jj("", (byte) 8, 2);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ii iiVar) {
        int iA;
        int iA2;
        if (!getClass().equals(iiVar.getClass())) {
            return getClass().getName().compareTo(iiVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1006a()).compareTo(Boolean.valueOf(iiVar.m1006a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1006a() && (iA2 = jc.a(this.f593a, iiVar.f593a)) != 0) {
            return iA2;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(iiVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (!b() || (iA = jc.a(this.f595b, iiVar.f595b)) == 0) {
            return 0;
        }
        return iA;
    }

    public ii a(int i) {
        this.f593a = i;
        a(true);
        return this;
    }

    public void a() {
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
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
                if (s == 2 && jjVarMo1100a.a == 8) {
                    this.f595b = jmVar.mo1098a();
                    b(true);
                } else {
                    jp.a(jmVar, jjVarMo1100a.a);
                }
            } else if (jjVarMo1100a.a == 8) {
                this.f593a = jmVar.mo1098a();
                a(true);
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
        jmVar.f();
        if (!m1006a()) {
            throw new jn("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
        }
        if (b()) {
            a();
        } else {
            throw new jn("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
        }
    }

    public void a(boolean z) {
        this.f594a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1006a() {
        return this.f594a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1007a(ii iiVar) {
        return iiVar != null && this.f593a == iiVar.f593a && this.f595b == iiVar.f595b;
    }

    public ii b(int i) {
        this.f595b = i;
        b(true);
        return this;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) {
        a();
        jmVar.a(f592a);
        jmVar.a(a);
        jmVar.mo1109a(this.f593a);
        jmVar.b();
        jmVar.a(b);
        jmVar.mo1109a(this.f595b);
        jmVar.b();
        jmVar.c();
        jmVar.mo1108a();
    }

    public void b(boolean z) {
        this.f594a.set(1, z);
    }

    public boolean b() {
        return this.f594a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ii)) {
            return m1007a((ii) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f593a + ", pluginConfigVersion:" + this.f595b + ")";
    }
}
