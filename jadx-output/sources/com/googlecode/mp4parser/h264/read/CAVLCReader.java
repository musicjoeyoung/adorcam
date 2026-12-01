package com.googlecode.mp4parser.h264.read;

import com.googlecode.mp4parser.h264.Debug;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class CAVLCReader extends BitstreamReader {
    public CAVLCReader(InputStream inputStream) {
        super(inputStream);
    }

    private void a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(BitstreamReader.f - this.e.b());
        int length = 8 - strValueOf.length();
        sb.append("@" + strValueOf);
        for (int i = 0; i < length; i++) {
            sb.append(' ');
        }
        sb.append(str);
        int length2 = (100 - sb.length()) - this.e.b();
        for (int i2 = 0; i2 < length2; i2++) {
            sb.append(' ');
        }
        sb.append(this.e);
        sb.append(" (" + str2 + ")");
        this.e.a();
        Debug.a(sb.toString());
    }

    private int f() {
        int i = 0;
        while (c() == 0) {
            i++;
        }
        if (i <= 0) {
            return 0;
        }
        return (int) (((long) ((1 << i) - 1)) + a(i));
    }

    public long a(int i, String str) {
        long jA = a(i);
        a(str, String.valueOf(jA));
        return jA;
    }

    public boolean a(String str) {
        boolean z = c() != 0;
        a(str, z ? "1" : "0");
        return z;
    }

    public int b(int i, String str) {
        return (int) a(i, str);
    }

    public int b(String str) {
        int iF = f();
        int i = iF & 1;
        int i2 = ((iF >> 1) + i) * ((i << 1) - 1);
        a(str, String.valueOf(i2));
        return i2;
    }

    public int c(String str) {
        int iF = f();
        a(str, String.valueOf(iF));
        return iF;
    }

    public void e() {
        c();
        d();
    }
}
