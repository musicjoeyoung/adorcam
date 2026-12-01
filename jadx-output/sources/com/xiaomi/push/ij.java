package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ij implements jb<ij, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hy> f597a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f596a = new jr("XmPushActionCollectData");
    private static final jj a = new jj("", Ascii.SI, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ij ijVar) {
        int iA;
        if (!getClass().equals(ijVar.getClass())) {
            return getClass().getName().compareTo(ijVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1008a()).compareTo(Boolean.valueOf(ijVar.m1008a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m1008a() || (iA = jc.a(this.f597a, ijVar.f597a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ij a(List<hy> list) {
        this.f597a = list;
        return this;
    }

    public void a() throws jn {
        if (this.f597a != null) {
            return;
        }
        throw new jn("Required field 'dataCollectionItems' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                a();
                return;
            }
            if (jjVarMo1100a.f804a == 1 && jjVarMo1100a.a == 15) {
                jk jkVarMo1101a = jmVar.mo1101a();
                this.f597a = new ArrayList(jkVarMo1101a.f805a);
                for (int i = 0; i < jkVarMo1101a.f805a; i++) {
                    hy hyVar = new hy();
                    hyVar.a(jmVar);
                    this.f597a.add(hyVar);
                }
                jmVar.i();
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1008a() {
        return this.f597a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1009a(ij ijVar) {
        if (ijVar == null) {
            return false;
        }
        boolean zM1008a = m1008a();
        boolean zM1008a2 = ijVar.m1008a();
        if (zM1008a || zM1008a2) {
            return zM1008a && zM1008a2 && this.f597a.equals(ijVar.f597a);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        a();
        jmVar.a(f596a);
        if (this.f597a != null) {
            jmVar.a(a);
            jmVar.a(new jk((byte) 12, this.f597a.size()));
            Iterator<hy> it = this.f597a.iterator();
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
        if (obj != null && (obj instanceof ij)) {
            return m1009a((ij) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(dataCollectionItems:");
        List<hy> list = this.f597a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
