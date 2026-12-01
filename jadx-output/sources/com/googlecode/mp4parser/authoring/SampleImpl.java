package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public class SampleImpl implements Sample {
    private final long a;
    private final long b;
    private ByteBuffer[] c;
    private final Container d;

    public SampleImpl(long j, long j2, Container container) {
        this.a = j;
        this.b = j2;
        this.c = null;
        this.d = container;
    }

    public SampleImpl(ByteBuffer byteBuffer) {
        this.a = -1L;
        this.b = byteBuffer.limit();
        this.c = new ByteBuffer[]{byteBuffer};
        this.d = null;
    }

    public SampleImpl(ByteBuffer[] byteBufferArr) {
        this.a = -1L;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : byteBufferArr) {
            iRemaining += byteBuffer.remaining();
        }
        this.b = iRemaining;
        this.c = byteBufferArr;
        this.d = null;
    }

    @Override // com.googlecode.mp4parser.authoring.Sample
    public long a() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.authoring.Sample
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        c();
        for (ByteBuffer byteBuffer : this.c) {
            writableByteChannel.write(byteBuffer.duplicate());
        }
    }

    @Override // com.googlecode.mp4parser.authoring.Sample
    public ByteBuffer b() {
        c();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[CastUtils.a(this.b)]);
        for (ByteBuffer byteBuffer : this.c) {
            byteBufferWrap.put(byteBuffer.duplicate());
        }
        byteBufferWrap.rewind();
        return byteBufferWrap;
    }

    protected void c() {
        if (this.c != null) {
            return;
        }
        Container container = this.d;
        if (container == null) {
            throw new RuntimeException("Missing parent container, can't read sample " + this);
        }
        try {
            this.c = new ByteBuffer[]{container.a(this.a, this.b)};
        } catch (IOException e) {
            throw new RuntimeException("couldn't read sample " + this, e);
        }
    }

    public String toString() {
        return "SampleImpl{offset=" + this.a + "{size=" + this.b + '}';
    }
}
