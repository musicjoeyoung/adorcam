package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class jf {
    private final jm a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final jv f794a;

    public jf() {
        this(new ji.a());
    }

    public jf(jo joVar) {
        jv jvVar = new jv();
        this.f794a = jvVar;
        this.a = joVar.a(jvVar);
    }

    public void a(jb jbVar, byte[] bArr) {
        try {
            this.f794a.a(bArr);
            jbVar.a(this.a);
        } finally {
            this.a.k();
        }
    }
}
