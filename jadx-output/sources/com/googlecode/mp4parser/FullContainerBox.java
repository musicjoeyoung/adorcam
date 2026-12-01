package com.googlecode.mp4parser;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.FullBox;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FullContainerBox extends AbstractContainerBox implements FullBox {
    private int n;
    private int o;

    static {
        Logger.getLogger(FullContainerBox.class.getName());
    }

    protected final long a(ByteBuffer byteBuffer) {
        this.n = IsoTypeReader.m(byteBuffer);
        this.o = IsoTypeReader.i(byteBuffer);
        return 4L;
    }

    @Override // com.googlecode.mp4parser.BasicContainer, com.coremedia.iso.boxes.Container
    public <T extends Box> List<T> a(Class<T> cls) {
        return a((Class) cls, false);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        dataSource.read(byteBufferAllocate);
        a((ByteBuffer) byteBufferAllocate.rewind());
        super.a(dataSource, byteBuffer, j, boxParser);
    }

    @Override // com.coremedia.iso.boxes.FullBox
    public int b() {
        return this.o;
    }

    protected final void b(ByteBuffer byteBuffer) {
        IsoTypeWriter.d(byteBuffer, this.n);
        IsoTypeWriter.c(byteBuffer, this.o);
    }

    @Override // com.coremedia.iso.boxes.FullBox
    public int d() {
        return this.n;
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox
    protected ByteBuffer j() {
        ByteBuffer byteBufferWrap;
        if (this.l || a() >= 4294967296L) {
            byte[] bArr = new byte[20];
            bArr[3] = 1;
            bArr[4] = this.k.getBytes()[0];
            bArr[5] = this.k.getBytes()[1];
            bArr[6] = this.k.getBytes()[2];
            bArr[7] = this.k.getBytes()[3];
            byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.position(8);
            IsoTypeWriter.c(byteBufferWrap, a());
        } else {
            byte[] bArr2 = new byte[12];
            bArr2[4] = this.k.getBytes()[0];
            bArr2[5] = this.k.getBytes()[1];
            bArr2[6] = this.k.getBytes()[2];
            bArr2[7] = this.k.getBytes()[3];
            byteBufferWrap = ByteBuffer.wrap(bArr2);
            IsoTypeWriter.a(byteBufferWrap, a());
            byteBufferWrap.position(8);
        }
        b(byteBufferWrap);
        byteBufferWrap.rewind();
        return byteBufferWrap;
    }

    @Override // com.googlecode.mp4parser.BasicContainer
    public String toString() {
        return String.valueOf(getClass().getSimpleName()) + "[childBoxes]";
    }
}
