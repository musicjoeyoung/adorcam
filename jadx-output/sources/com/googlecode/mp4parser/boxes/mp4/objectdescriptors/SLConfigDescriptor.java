package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@Descriptor(tags = {6})
public class SLConfigDescriptor extends BaseDescriptor {
    int e;

    public void a(int i) {
        this.e = i;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void a(ByteBuffer byteBuffer) {
        this.e = IsoTypeReader.m(byteBuffer);
    }

    public ByteBuffer d() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(3);
        IsoTypeWriter.d(byteBufferAllocate, 6);
        IsoTypeWriter.d(byteBufferAllocate, 1);
        IsoTypeWriter.d(byteBufferAllocate, this.e);
        return byteBufferAllocate;
    }

    public int e() {
        return 3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.e == ((SLConfigDescriptor) obj).e;
    }

    public int hashCode() {
        return this.e;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        return "SLConfigDescriptor{predefined=" + this.e + '}';
    }
}
