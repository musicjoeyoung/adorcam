package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class in implements jb<in, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<ib> f633a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f632a = new jr("XmPushActionCustomConfig");
    private static final jj a = new jj("", Ascii.SI, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(in inVar) {
        int iA;
        if (!getClass().equals(inVar.getClass())) {
            return getClass().getName().compareTo(inVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1030a()).compareTo(Boolean.valueOf(inVar.m1030a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m1030a() || (iA = jc.a(this.f633a, inVar.f633a)) == 0) {
            return 0;
        }
        return iA;
    }

    public List<ib> a() {
        return this.f633a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1029a() throws jn {
        if (this.f633a != null) {
            return;
        }
        throw new jn("Required field 'customConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m1029a();
                return;
            }
            if (jjVarMo1100a.f804a == 1 && jjVarMo1100a.a == 15) {
                jk jkVarMo1101a = jmVar.mo1101a();
                this.f633a = new ArrayList(jkVarMo1101a.f805a);
                for (int i = 0; i < jkVarMo1101a.f805a; i++) {
                    ib ibVar = new ib();
                    ibVar.a(jmVar);
                    this.f633a.add(ibVar);
                }
                jmVar.i();
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1030a() {
        return this.f633a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1031a(in inVar) {
        if (inVar == null) {
            return false;
        }
        boolean zM1030a = m1030a();
        boolean zM1030a2 = inVar.m1030a();
        if (zM1030a || zM1030a2) {
            return zM1030a && zM1030a2 && this.f633a.equals(inVar.f633a);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1029a();
        jmVar.a(f632a);
        if (this.f633a != null) {
            jmVar.a(a);
            jmVar.a(new jk((byte) 12, this.f633a.size()));
            Iterator<ib> it = this.f633a.iterator();
            while (it.hasNext()) {
                it.next().b(jmVar);
            }
            jmVar.e();
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof in)) {
            return m1031a((in) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(customConfigs:");
        List<ib> list = this.f633a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
