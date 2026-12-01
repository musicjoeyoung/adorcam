package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class jh {
    private jm a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final jt f795a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ByteArrayOutputStream f796a;

    public jh() {
        this(new ji.a());
    }

    public jh(jo joVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f796a = byteArrayOutputStream;
        jt jtVar = new jt(byteArrayOutputStream);
        this.f795a = jtVar;
        this.a = joVar.a(jtVar);
    }

    public byte[] a(jb jbVar) {
        this.f796a.reset();
        jbVar.b(this.a);
        return this.f796a.toByteArray();
    }
}
