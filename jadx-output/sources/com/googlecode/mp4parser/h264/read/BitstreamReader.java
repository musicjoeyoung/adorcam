package com.googlecode.mp4parser.h264.read;

import com.googlecode.mp4parser.h264.CharCache;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class BitstreamReader {
    protected static int f;
    private InputStream a;
    private int b;
    private int c;
    int d;
    protected CharCache e = new CharCache(50);

    public BitstreamReader(InputStream inputStream) {
        this.a = inputStream;
        this.b = inputStream.read();
        this.c = inputStream.read();
    }

    private void a() {
        this.b = this.c;
        this.c = this.a.read();
        this.d = 0;
    }

    public long a(int i) {
        if (i > 64) {
            throw new IllegalArgumentException("Can not readByte more then 64 bit");
        }
        long jC = 0;
        for (int i2 = 0; i2 < i; i2++) {
            jC = (jC << 1) | ((long) c());
        }
        return jC;
    }

    public boolean b() {
        if (this.d == 8) {
            a();
        }
        int i = 1 << (7 - this.d);
        int i2 = this.b;
        return (i2 == -1 || (this.c == -1 && ((((i << 1) - 1) & i2) == i))) ? false : true;
    }

    public int c() {
        if (this.d == 8) {
            a();
            if (this.b == -1) {
                return -1;
            }
        }
        int i = this.b;
        int i2 = this.d;
        int i3 = (i >> (7 - i2)) & 1;
        this.d = i2 + 1;
        this.e.a(i3 == 0 ? '0' : '1');
        f++;
        return i3;
    }

    public long d() {
        return a(8 - this.d);
    }
}
