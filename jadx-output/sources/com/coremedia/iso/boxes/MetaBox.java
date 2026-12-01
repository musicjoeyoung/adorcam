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
public class MetaBox extends AbstractContainerBox {
    private int n;
    private int o;

    public MetaBox() {
        super("meta");
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long a() {
        long jH = h() + 4;
        return jH + ((long) ((this.l || jH >= 4294967296L) ? 16 : 8));
    }

    protected final long a(ByteBuffer byteBuffer) {
        this.n = IsoTypeReader.m(byteBuffer);
        this.o = IsoTypeReader.i(byteBuffer);
        return 4L;
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        dataSource.read(byteBufferAllocate);
        a((ByteBuffer) byteBufferAllocate.rewind());
        a(dataSource, j - 4, boxParser);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(j());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        b(byteBufferAllocate);
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        b(writableByteChannel);
    }

    protected final void b(ByteBuffer byteBuffer) {
        IsoTypeWriter.d(byteBuffer, this.n);
        IsoTypeWriter.c(byteBuffer, this.o);
    }
}
