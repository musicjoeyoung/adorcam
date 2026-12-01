package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class jt extends jw {
    protected InputStream a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected OutputStream f808a;

    protected jt() {
        this.a = null;
        this.f808a = null;
    }

    public jt(OutputStream outputStream) {
        this.a = null;
        this.f808a = outputStream;
    }

    @Override // com.xiaomi.push.jw
    public int a(byte[] bArr, int i, int i2) throws jx {
        InputStream inputStream = this.a;
        if (inputStream == null) {
            throw new jx(1, "Cannot read from null inputStream");
        }
        try {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 >= 0) {
                return i3;
            }
            throw new jx(4);
        } catch (IOException e) {
            throw new jx(0, e);
        }
    }

    @Override // com.xiaomi.push.jw
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo1111a(byte[] bArr, int i, int i2) throws jx {
        OutputStream outputStream = this.f808a;
        if (outputStream == null) {
            throw new jx(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e) {
            throw new jx(0, e);
        }
    }
}
