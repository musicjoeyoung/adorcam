package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@Descriptor(tags = {0})
public abstract class BaseDescriptor {
    static final /* synthetic */ boolean d = true;
    int a;
    int b;
    int c;

    public int a() {
        return this.b + 1 + this.c;
    }

    public final void a(int i, ByteBuffer byteBuffer) {
        this.a = i;
        int iM = IsoTypeReader.m(byteBuffer);
        this.b = iM & 127;
        int i2 = 1;
        while ((iM >>> 7) == 1) {
            iM = IsoTypeReader.m(byteBuffer);
            i2++;
            this.b = (this.b << 7) | (iM & 127);
        }
        this.c = i2;
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.limit(this.b);
        a(byteBufferSlice);
        if (d || byteBufferSlice.remaining() == 0) {
            byteBuffer.position(byteBuffer.position() + this.b);
        } else {
            throw new AssertionError(String.valueOf(getClass().getSimpleName()) + " has not been fully parsed");
        }
    }

    public abstract void a(ByteBuffer byteBuffer);

    public int b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public String toString() {
        return "BaseDescriptor{tag=" + this.a + ", sizeOfInstance=" + this.b + '}';
    }
}
