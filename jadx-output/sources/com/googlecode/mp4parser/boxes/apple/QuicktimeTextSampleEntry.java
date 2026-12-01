package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public class QuicktimeTextSampleEntry extends AbstractSampleEntry {
    int A;
    int B;
    String C;
    int D;
    int o;
    int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1097q;
    int r;
    int s;
    long t;
    long u;
    short v;
    short w;
    byte x;
    short y;
    int z;

    public QuicktimeTextSampleEntry() {
        super("text");
        this.z = 65535;
        this.A = 65535;
        this.B = 65535;
        this.C = "";
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long a() {
        long jH = h() + 52;
        String str = this.C;
        long length = jH + ((long) (str != null ? str.length() : 0));
        return length + ((long) ((this.l || 8 + length >= 4294967296L) ? 16 : 8));
    }

    @Override // com.googlecode.mp4parser.BasicContainer
    public void a(Box box) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CastUtils.a(j));
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.position(6);
        this.D = IsoTypeReader.g(byteBufferAllocate);
        this.o = byteBufferAllocate.getInt();
        this.p = byteBufferAllocate.getInt();
        this.f1097q = IsoTypeReader.g(byteBufferAllocate);
        this.r = IsoTypeReader.g(byteBufferAllocate);
        this.s = IsoTypeReader.g(byteBufferAllocate);
        this.t = IsoTypeReader.l(byteBufferAllocate);
        this.u = IsoTypeReader.l(byteBufferAllocate);
        this.v = byteBufferAllocate.getShort();
        this.w = byteBufferAllocate.getShort();
        this.x = byteBufferAllocate.get();
        this.y = byteBufferAllocate.getShort();
        this.z = IsoTypeReader.g(byteBufferAllocate);
        this.A = IsoTypeReader.g(byteBufferAllocate);
        this.B = IsoTypeReader.g(byteBufferAllocate);
        if (byteBufferAllocate.remaining() <= 0) {
            this.C = null;
            return;
        }
        byte[] bArr = new byte[IsoTypeReader.m(byteBufferAllocate)];
        byteBufferAllocate.get(bArr);
        this.C = new String(bArr);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(j());
        String str = this.C;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((str != null ? str.length() : 0) + 52);
        byteBufferAllocate.position(6);
        IsoTypeWriter.a(byteBufferAllocate, this.D);
        byteBufferAllocate.putInt(this.o);
        byteBufferAllocate.putInt(this.p);
        IsoTypeWriter.a(byteBufferAllocate, this.f1097q);
        IsoTypeWriter.a(byteBufferAllocate, this.r);
        IsoTypeWriter.a(byteBufferAllocate, this.s);
        IsoTypeWriter.c(byteBufferAllocate, this.t);
        IsoTypeWriter.c(byteBufferAllocate, this.u);
        byteBufferAllocate.putShort(this.v);
        byteBufferAllocate.putShort(this.w);
        byteBufferAllocate.put(this.x);
        byteBufferAllocate.putShort(this.y);
        IsoTypeWriter.a(byteBufferAllocate, this.z);
        IsoTypeWriter.a(byteBufferAllocate, this.A);
        IsoTypeWriter.a(byteBufferAllocate, this.B);
        String str2 = this.C;
        if (str2 != null) {
            IsoTypeWriter.d(byteBufferAllocate, str2.length());
            byteBufferAllocate.put(this.C.getBytes());
        }
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
    }
}
