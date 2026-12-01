package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class im implements jb<im, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hq f623a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public id f624a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Cif f625a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f626a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f627a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f630b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jr f622a = new jr("XmPushActionContainer");
    private static final jj a = new jj("", (byte) 8, 1);
    private static final jj b = new jj("", (byte) 2, 2);
    private static final jj c = new jj("", (byte) 2, 3);
    private static final jj d = new jj("", (byte) 11, 4);
    private static final jj e = new jj("", (byte) 11, 5);
    private static final jj f = new jj("", (byte) 11, 6);
    private static final jj g = new jj("", (byte) 12, 7);
    private static final jj h = new jj("", (byte) 12, 8);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f628a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f629a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f631b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(im imVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(imVar.getClass())) {
            return getClass().getName().compareTo(imVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m1024a()).compareTo(Boolean.valueOf(imVar.m1024a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m1024a() && (iA8 = jc.a(this.f623a, imVar.f623a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(imVar.c()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (c() && (iA7 = jc.a(this.f629a, imVar.f629a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(imVar.d()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (d() && (iA6 = jc.a(this.f631b, imVar.f631b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(imVar.e()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (e() && (iA5 = jc.a(this.f627a, imVar.f627a)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(imVar.f()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (f() && (iA4 = jc.a(this.f626a, imVar.f626a)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(imVar.g()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (g() && (iA3 = jc.a(this.f630b, imVar.f630b)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(imVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (h() && (iA2 = jc.a(this.f625a, imVar.f625a)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(imVar.i()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!i() || (iA = jc.a(this.f624a, imVar.f624a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hq a() {
        return this.f623a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public id m1020a() {
        return this.f624a;
    }

    public im a(hq hqVar) {
        this.f623a = hqVar;
        return this;
    }

    public im a(id idVar) {
        this.f624a = idVar;
        return this;
    }

    public im a(Cif cif) {
        this.f625a = cif;
        return this;
    }

    public im a(String str) {
        this.f626a = str;
        return this;
    }

    public im a(ByteBuffer byteBuffer) {
        this.f627a = byteBuffer;
        return this;
    }

    public im a(boolean z) {
        this.f629a = z;
        m1023a(true);
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m1021a() {
        return this.f626a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1022a() throws jn {
        if (this.f623a == null) {
            throw new jn("Required field 'action' was not present! Struct: " + toString());
        }
        if (this.f627a == null) {
            throw new jn("Required field 'pushAction' was not present! Struct: " + toString());
        }
        if (this.f625a != null) {
            return;
        }
        throw new jn("Required field 'target' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    @Override // com.xiaomi.push.jb
    public void a(jm jmVar) throws jn {
        jmVar.mo1104a();
        while (true) {
            jj jjVarMo1100a = jmVar.mo1100a();
            if (jjVarMo1100a.a == 0) {
                jmVar.f();
                if (!c()) {
                    throw new jn("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                }
                if (!d()) {
                    throw new jn("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
                }
                m1022a();
                return;
            }
            switch (jjVarMo1100a.f804a) {
                case 1:
                    if (jjVarMo1100a.a != 8) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f623a = hq.a(jmVar.mo1098a());
                    }
                    break;
                case 2:
                    if (jjVarMo1100a.a != 2) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f629a = jmVar.mo1110a();
                        m1023a(true);
                    }
                    break;
                case 3:
                    if (jjVarMo1100a.a != 2) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f631b = jmVar.mo1110a();
                        m1027b(true);
                    }
                    break;
                case 4:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f627a = jmVar.mo1106a();
                    }
                    break;
                case 5:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f626a = jmVar.mo1105a();
                    }
                    break;
                case 6:
                    if (jjVarMo1100a.a != 11) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        this.f630b = jmVar.mo1105a();
                    }
                    break;
                case 7:
                    if (jjVarMo1100a.a != 12) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        Cif cif = new Cif();
                        this.f625a = cif;
                        cif.a(jmVar);
                    }
                    break;
                case 8:
                    if (jjVarMo1100a.a != 12) {
                        jp.a(jmVar, jjVarMo1100a.a);
                    } else {
                        id idVar = new id();
                        this.f624a = idVar;
                        idVar.a(jmVar);
                    }
                    break;
                default:
                    jp.a(jmVar, jjVarMo1100a.a);
                    break;
            }
            jmVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m1023a(boolean z) {
        this.f628a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1024a() {
        return this.f623a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m1025a(im imVar) {
        if (imVar == null) {
            return false;
        }
        boolean zM1024a = m1024a();
        boolean zM1024a2 = imVar.m1024a();
        if (((zM1024a || zM1024a2) && (!zM1024a || !zM1024a2 || !this.f623a.equals(imVar.f623a))) || this.f629a != imVar.f629a || this.f631b != imVar.f631b) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = imVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f627a.equals(imVar.f627a))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = imVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f626a.equals(imVar.f626a))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = imVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f630b.equals(imVar.f630b))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = imVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f625a.m998a(imVar.f625a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = imVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f624a.m990a(imVar.f624a);
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m1026a() {
        a(jc.a(this.f627a));
        return this.f627a.array();
    }

    public im b(String str) {
        this.f630b = str;
        return this;
    }

    public im b(boolean z) {
        this.f631b = z;
        m1027b(true);
        return this;
    }

    public String b() {
        return this.f630b;
    }

    @Override // com.xiaomi.push.jb
    public void b(jm jmVar) throws jn {
        m1022a();
        jmVar.a(f622a);
        if (this.f623a != null) {
            jmVar.a(a);
            jmVar.mo1109a(this.f623a.a());
            jmVar.b();
        }
        jmVar.a(b);
        jmVar.a(this.f629a);
        jmVar.b();
        jmVar.a(c);
        jmVar.a(this.f631b);
        jmVar.b();
        if (this.f627a != null) {
            jmVar.a(d);
            jmVar.a(this.f627a);
            jmVar.b();
        }
        if (this.f626a != null && f()) {
            jmVar.a(e);
            jmVar.a(this.f626a);
            jmVar.b();
        }
        if (this.f630b != null && g()) {
            jmVar.a(f);
            jmVar.a(this.f630b);
            jmVar.b();
        }
        if (this.f625a != null) {
            jmVar.a(g);
            this.f625a.b(jmVar);
            jmVar.b();
        }
        if (this.f624a != null && i()) {
            jmVar.a(h);
            this.f624a.b(jmVar);
            jmVar.b();
        }
        jmVar.c();
        jmVar.mo1108a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m1027b(boolean z) {
        this.f628a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m1028b() {
        return this.f629a;
    }

    public boolean c() {
        return this.f628a.get(0);
    }

    public boolean d() {
        return this.f628a.get(1);
    }

    public boolean e() {
        return this.f627a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof im)) {
            return m1025a((im) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f626a != null;
    }

    public boolean g() {
        return this.f630b != null;
    }

    public boolean h() {
        return this.f625a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f624a != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        hq hqVar = this.f623a;
        if (hqVar == null) {
            sb.append("null");
        } else {
            sb.append(hqVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f629a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f631b);
        sb.append(", ");
        sb.append("pushAction:");
        ByteBuffer byteBuffer = this.f627a;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            jc.a(byteBuffer, sb);
        }
        if (f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f626a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f630b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        Cif cif = this.f625a;
        if (cif == null) {
            sb.append("null");
        } else {
            sb.append(cif);
        }
        if (i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            id idVar = this.f624a;
            if (idVar == null) {
                sb.append("null");
            } else {
                sb.append(idVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
