package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class je extends ByteArrayOutputStream {
    public je() {
    }

    public je(int i) {
        super(i);
    }

    public int a() {
        return this.count;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m1096a() {
        return this.buf;
    }
}
