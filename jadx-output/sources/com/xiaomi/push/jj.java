package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class jj {
    public final byte a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f803a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final short f804a;

    public jj() {
        this("", (byte) 0, (short) 0);
    }

    public jj(String str, byte b, short s) {
        this.f803a = str;
        this.a = b;
        this.f804a = s;
    }

    public String toString() {
        return "<TField name:'" + this.f803a + "' type:" + ((int) this.a) + " field-id:" + ((int) this.f804a) + ">";
    }
}
