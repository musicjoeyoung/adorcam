package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class io implements jb<io, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hz> f635a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f634a = new jr("XmPushActionNormalConfig");
    private static final jj a = new jj("", Ascii.SI, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(io ioVar) {
        int iA;
        if (!getClass().equals(ioVar.getClass())) {
            return getClass().getName().compareTo(ioVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1033a()).compareTo(Boolean.valueOf(ioVar.m1033a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m1033a() || (iA = jc.a(this.f635a, ioVar.f635a)) == 0) {
            return 0;
        }
        return iA;
    }

    public List<hz> a() {
        return this.f635a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1032a() throws jn {
        if (this.f635a != null) {
            return;
        }
        throw new jn("Required field 'normalConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m1032a();
                return;
            }
            if (jjVarMo1100a.f804a == 1 && jjVarMo1100a.a == 15) {
                jk jkVarMo1101a = jmVar.mo1101a();
                this.f635a = new ArrayList(jkVarMo1101a.f805a);
                for (int i = 0; i < jkVarMo1101a.f805a; i++) {
                    hz hzVar = new hz();
                    hzVar.a(jmVar);
                    this.f635a.add(hzVar);
                }
                jmVar.i();
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1033a() {
        return this.f635a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1034a(io ioVar) {
        if (ioVar == null) {
            return false;
        }
        boolean zM1033a = m1033a();
        boolean zM1033a2 = ioVar.m1033a();
        if (zM1033a || zM1033a2) {
            return zM1033a && zM1033a2 && this.f635a.equals(ioVar.f635a);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1032a();
        jmVar.a(f634a);
        if (this.f635a != null) {
            jmVar.a(a);
            jmVar.a(new jk((byte) 12, this.f635a.size()));
            Iterator<hz> it = this.f635a.iterator();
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
        if (obj != null && (obj instanceof io)) {
            return m1034a((io) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(normalConfigs:");
        List<hz> list = this.f635a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
