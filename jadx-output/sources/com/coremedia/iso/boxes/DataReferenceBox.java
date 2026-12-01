package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public class DataReferenceBox extends AbstractContainerBox implements FullBox {
    private int n;
    private int o;

    public DataReferenceBox() {
        super("dref");
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long a() {
        long jH = h();
        return 8 + jH + ((long) ((this.l || jH + 16 >= 4294967296L) ? 16 : 8));
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.rewind();
        this.n = IsoTypeReader.m(byteBufferAllocate);
        this.o = IsoTypeReader.i(byteBufferAllocate);
        a(dataSource, j - 8, boxParser);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(j());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        IsoTypeWriter.d(byteBufferAllocate, this.n);
        IsoTypeWriter.c(byteBufferAllocate, this.o);
        IsoTypeWriter.a(byteBufferAllocate, g().size());
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        b(writableByteChannel);
    }

    @Override // com.coremedia.iso.boxes.FullBox
    public int b() {
        return this.o;
    }

    @Override // com.coremedia.iso.boxes.FullBox
    public int d() {
        return this.n;
    }
}
