package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import androidx.core.view.InputDeviceCompat;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class BitWriterBuffer {
    static final /* synthetic */ boolean d = true;
    private ByteBuffer a;
    int b;
    int c = 0;

    public BitWriterBuffer(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
        this.b = byteBuffer.position();
    }

    public void a(int i, int i2) {
        int i3;
        if (!d && i > (i3 = (1 << i2) - 1)) {
            throw new AssertionError(String.format("Trying to write a value bigger (%s) than the number bits (%s) allows. Please mask the value before writing it and make your code is really working as intended.", Integer.valueOf(i), Integer.valueOf(i3)));
        }
        int i4 = this.c;
        int i5 = 8 - (i4 % 8);
        if (i2 <= i5) {
            int i6 = this.a.get(this.b + (i4 / 8));
            if (i6 < 0) {
                i6 += 256;
            }
            int i7 = i6 + (i << (i5 - i2));
            ByteBuffer byteBuffer = this.a;
            int i8 = this.b + (this.c / 8);
            if (i7 > 127) {
                i7 += InputDeviceCompat.SOURCE_ANY;
            }
            byteBuffer.put(i8, (byte) i7);
            this.c += i2;
        } else {
            int i9 = i2 - i5;
            a(i >> i9, i5);
            a(i & ((1 << i9) - 1), i9);
        }
        ByteBuffer byteBuffer2 = this.a;
        int i10 = this.b;
        int i11 = this.c;
        byteBuffer2.position(i10 + (i11 / 8) + (i11 % 8 > 0 ? 1 : 0));
    }
}
