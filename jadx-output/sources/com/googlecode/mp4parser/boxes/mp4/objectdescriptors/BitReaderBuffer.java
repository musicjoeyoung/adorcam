package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class BitReaderBuffer {
    private ByteBuffer a;
    int b;
    int c;

    public BitReaderBuffer(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
        this.b = byteBuffer.position();
    }

    public int a() {
        return (this.a.limit() * 8) - this.c;
    }

    public int a(int i) {
        int iA;
        int i2 = this.a.get(this.b + (this.c / 8));
        if (i2 < 0) {
            i2 += 256;
        }
        int i3 = this.c;
        int i4 = i3 % 8;
        int i5 = 8 - i4;
        if (i <= i5) {
            iA = ((i2 << i4) & 255) >> (i4 + (i5 - i));
            this.c = i3 + i;
        } else {
            int i6 = i - i5;
            iA = (a(i5) << i6) + a(i6);
        }
        this.a.position(this.b + ((int) Math.ceil(((double) this.c) / 8.0d)));
        return iA;
    }
}
