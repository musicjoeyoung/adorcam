package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public class SubtitleSampleEntry extends AbstractSampleEntry {
    private String o;
    private String p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1074q;

    public SubtitleSampleEntry() {
        super("stpp");
        this.o = "";
        this.p = "";
        this.f1074q = "";
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long a() {
        long jH = h() + ((long) (this.o.length() + 8 + this.p.length() + this.f1074q.length() + 3));
        return jH + ((long) ((this.l || 8 + jH >= 4294967296L) ? 16 : 8));
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        dataSource.read((ByteBuffer) byteBufferAllocate.rewind());
        byteBufferAllocate.position(6);
        this.n = IsoTypeReader.g(byteBufferAllocate);
        long jF = dataSource.f();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(1024);
        dataSource.read((ByteBuffer) byteBufferAllocate2.rewind());
        String strF = IsoTypeReader.f((ByteBuffer) byteBufferAllocate2.rewind());
        this.o = strF;
        dataSource.a(((long) strF.length()) + jF + 1);
        dataSource.read((ByteBuffer) byteBufferAllocate2.rewind());
        this.p = IsoTypeReader.f((ByteBuffer) byteBufferAllocate2.rewind());
        dataSource.a(((long) this.o.length()) + jF + ((long) this.p.length()) + 2);
        dataSource.read((ByteBuffer) byteBufferAllocate2.rewind());
        this.f1074q = IsoTypeReader.f((ByteBuffer) byteBufferAllocate2.rewind());
        dataSource.a(jF + ((long) this.o.length()) + ((long) this.p.length()) + ((long) this.f1074q.length()) + 3);
        a(dataSource, j - ((long) ((((byteBuffer.remaining() + this.o.length()) + this.p.length()) + this.f1074q.length()) + 3)), boxParser);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(j());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.o.length() + 8 + this.p.length() + this.f1074q.length() + 3);
        byteBufferAllocate.position(6);
        IsoTypeWriter.a(byteBufferAllocate, this.n);
        IsoTypeWriter.c(byteBufferAllocate, this.o);
        IsoTypeWriter.c(byteBufferAllocate, this.p);
        IsoTypeWriter.c(byteBufferAllocate, this.f1074q);
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        b(writableByteChannel);
    }
}
