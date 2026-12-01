package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ht implements jb<ht, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hu> f472a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f471a = new jr("ClientUploadData");
    private static final jj a = new jj("", Ascii.SI, 1);

    public int a() {
        List<hu> list = this.f472a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ht htVar) {
        int iA;
        if (!getClass().equals(htVar.getClass())) {
            return getClass().getName().compareTo(htVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m952a()).compareTo(Boolean.valueOf(htVar.m952a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m952a() || (iA = jc.a(this.f472a, htVar.f472a)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m951a() throws jn {
        if (this.f472a != null) {
            return;
        }
        throw new jn("Required field 'uploadDataItems' was not present! Struct: " + toString());
    }

    public void a(hu huVar) {
        if (this.f472a == null) {
            this.f472a = new ArrayList();
        }
        this.f472a.add(huVar);
    }

    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                m951a();
                return;
            }
            if (jjVarMo1100a.f804a == 1 && jjVarMo1100a.a == 15) {
                jk jkVarMo1101a = jmVar.mo1101a();
                this.f472a = new ArrayList(jkVarMo1101a.f805a);
                for (int i = 0; i < jkVarMo1101a.f805a; i++) {
                    hu huVar = new hu();
                    huVar.a(jmVar);
                    this.f472a.add(huVar);
                }
                jmVar.i();
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m952a() {
        return this.f472a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m953a(ht htVar) {
        if (htVar == null) {
            return false;
        }
        boolean zM952a = m952a();
        boolean zM952a2 = htVar.m952a();
        if (zM952a || zM952a2) {
            return zM952a && zM952a2 && this.f472a.equals(htVar.f472a);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m951a();
        jmVar.a(f471a);
        if (this.f472a != null) {
            jmVar.a(a);
            jmVar.a(new jk((byte) 12, this.f472a.size()));
            Iterator<hu> it = this.f472a.iterator();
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
        if (obj != null && (obj instanceof ht)) {
            return m953a((ht) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(uploadDataItems:");
        List<hu> list = this.f472a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
