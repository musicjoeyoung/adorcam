package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class fj implements jb<fj, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f349a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<fi> f350a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f351b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f348a = new jr("StatsEvents");
    private static final jj a = new jj("", (byte) 11, 1);
    private static final jj b = new jj("", (byte) 11, 2);
    private static final jj c = new jj("", Ascii.SI, 3);

    public fj() {
    }

    public fj(String str, List<fi> list) {
        this();
        this.f349a = str;
        this.f350a = list;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(fj fjVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(fjVar.getClass())) {
            return getClass().getName().compareTo(fjVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m839a()).compareTo(Boolean.valueOf(fjVar.m839a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m839a() && (iA3 = jc.a(this.f349a, fjVar.f349a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(fjVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = jc.a(this.f351b, fjVar.f351b)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(fjVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = jc.a(this.f350a, fjVar.f350a)) == 0) {
            return 0;
        }
        return iA;
    }

    public fj a(String str) {
        this.f351b = str;
        return this;
    }

    public void a() throws jn {
        if (this.f349a == null) {
            throw new jn("Required field 'uuid' was not present! Struct: " + toString());
        }
        if (this.f350a != null) {
            return;
        }
        throw new jn("Required field 'events' was not present! Struct: " + toString());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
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
            short s = jjVarMo1100a.f804a;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && jjVarMo1100a.a == 15) {
                        jk jkVarMo1101a = jmVar.mo1101a();
                        this.f350a = new ArrayList(jkVarMo1101a.f805a);
                        for (int i = 0; i < jkVarMo1101a.f805a; i++) {
                            fi fiVar = new fi();
                            fiVar.a(jmVar);
                            this.f350a.add(fiVar);
                        }
                        jmVar.i();
                    } else {
                        jp.a(jmVar, jjVarMo1100a.a);
                    }
                } else if (jjVarMo1100a.a == 11) {
                    this.f351b = jmVar.mo1105a();
                } else {
                    jp.a(jmVar, jjVarMo1100a.a);
                }
            } else if (jjVarMo1100a.a == 11) {
                this.f349a = jmVar.mo1105a();
            } else {
                jp.a(jmVar, jjVarMo1100a.a);
            }
            jmVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m839a() {
        return this.f349a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m840a(fj fjVar) {
        if (fjVar == null) {
            return false;
        }
        boolean zM839a = m839a();
        boolean zM839a2 = fjVar.m839a();
        if ((zM839a || zM839a2) && !(zM839a && zM839a2 && this.f349a.equals(fjVar.f349a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = fjVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f351b.equals(fjVar.f351b))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = fjVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f350a.equals(fjVar.f350a);
        }
        return true;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) {
        a();
        jmVar.a(f348a);
        if (this.f349a != null) {
            jmVar.a(a);
            jmVar.a(this.f349a);
            jmVar.b();
        }
        if (this.f351b != null && b()) {
            jmVar.a(b);
            jmVar.a(this.f351b);
            jmVar.b();
        }
        if (this.f350a != null) {
            jmVar.a(c);
            jmVar.a(new jk((byte) 12, this.f350a.size()));
            Iterator<fi> it = this.f350a.iterator();
            while (it.hasNext()) {
                it.next().b(jmVar);
            }
            jmVar.e();
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    public boolean b() {
        return this.f351b != null;
    }

    public boolean c() {
        return this.f350a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof fj)) {
            return m840a((fj) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(uuid:");
        String str = this.f349a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f351b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("events:");
        List<fi> list = this.f350a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
