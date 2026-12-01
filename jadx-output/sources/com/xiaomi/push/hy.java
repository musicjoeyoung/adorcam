package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class hy implements jb<hy, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f493a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hs f494a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f495a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f496a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f492a = new jr("DataCollectionItem");
    private static final jj a = new jj("", (byte) 10, 1);
    private static final jj b = new jj("", (byte) 8, 2);
    private static final jj c = new jj("", (byte) 11, 3);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hy hyVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(hyVar.getClass())) {
            return getClass().getName().compareTo(hyVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m965a()).compareTo(Boolean.valueOf(hyVar.m965a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m965a() && (iA3 = jc.a(this.f493a, hyVar.f493a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hyVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = jc.a(this.f494a, hyVar.f494a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hyVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = jc.a(this.f495a, hyVar.f495a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hy a(long j) {
        this.f493a = j;
        a(true);
        return this;
    }

    public hy a(hs hsVar) {
        this.f494a = hsVar;
        return this;
    }

    public hy a(String str) {
        this.f495a = str;
        return this;
    }

    public String a() {
        return this.f495a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m964a() throws jn {
        if (this.f494a == null) {
            throw new jn("Required field 'collectionType' was not present! Struct: " + toString());
        }
        if (this.f495a != null) {
            return;
        }
        throw new jn("Required field 'content' was not present! Struct: " + toString());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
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
                    if (s == 3 && jjVarMo1100a.a == 11) {
                        this.f495a = jmVar.mo1105a();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                } else if (jjVarMo1100a.a == 8) {
                    this.f494a = hs.a(jmVar.mo1098a());
                } else {
                    jp.a(jmVar, jjVarMo1100a.a);
                }
            } else if (jjVarMo1100a.a == 10) {
                this.f493a = jmVar.mo1099a();
                a(true);
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
        jmVar.f();
        if (m965a()) {
            m964a();
        } else {
            throw new jn("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
        }
    }

    public void a(boolean z) {
        this.f496a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m965a() {
        return this.f496a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m966a(hy hyVar) {
        if (hyVar == null || this.f493a != hyVar.f493a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hyVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f494a.equals(hyVar.f494a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hyVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f495a.equals(hyVar.f495a);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m964a();
        jmVar.a(f492a);
        jmVar.a(a);
        jmVar.a(this.f493a);
        jmVar.b();
        if (this.f494a != null) {
            jmVar.a(b);
            jmVar.mo1109a(this.f494a.a());
            jmVar.b();
        }
        if (this.f495a != null) {
            jmVar.a(c);
            jmVar.a(this.f495a);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public boolean b() {
        return this.f494a != null;
    }

    public boolean c() {
        return this.f495a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hy)) {
            return m966a((hy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(collectedAt:");
        sb.append(this.f493a);
        sb.append(", ");
        sb.append("collectionType:");
        hs hsVar = this.f494a;
        if (hsVar == null) {
            sb.append("null");
        } else {
            sb.append(hsVar);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f495a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }
}
