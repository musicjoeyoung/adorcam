package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public final class AudioSampleEntry extends AbstractSampleEntry {
    static final /* synthetic */ boolean B = true;
    private byte[] A;
    private int o;
    private int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1073q;
    private int r;
    private int s;
    private int t;
    private long u;
    private long v;
    private long w;
    private long x;
    private int y;
    private long z;

    public AudioSampleEntry(String str) {
        super(str);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long a() {
        int i = this.r;
        int i2 = 16;
        long jH = ((long) ((i == 1 ? 16 : 0) + 28 + (i == 2 ? 36 : 0))) + h();
        if (!this.l && 8 + jH < 4294967296L) {
            i2 = 8;
        }
        return jH + ((long) i2);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(28);
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.position(6);
        this.n = IsoTypeReader.g(byteBufferAllocate);
        this.r = IsoTypeReader.g(byteBufferAllocate);
        this.y = IsoTypeReader.g(byteBufferAllocate);
        this.z = IsoTypeReader.j(byteBufferAllocate);
        this.o = IsoTypeReader.g(byteBufferAllocate);
        this.p = IsoTypeReader.g(byteBufferAllocate);
        this.s = IsoTypeReader.g(byteBufferAllocate);
        this.t = IsoTypeReader.g(byteBufferAllocate);
        this.f1073q = IsoTypeReader.j(byteBufferAllocate);
        if (!this.k.equals("mlpa")) {
            this.f1073q >>>= 16;
        }
        if (this.r == 1) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(16);
            dataSource.read(byteBufferAllocate2);
            byteBufferAllocate2.rewind();
            this.u = IsoTypeReader.j(byteBufferAllocate2);
            this.v = IsoTypeReader.j(byteBufferAllocate2);
            this.w = IsoTypeReader.j(byteBufferAllocate2);
            this.x = IsoTypeReader.j(byteBufferAllocate2);
        }
        if (this.r == 2) {
            ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(36);
            dataSource.read(byteBufferAllocate3);
            byteBufferAllocate3.rewind();
            this.u = IsoTypeReader.j(byteBufferAllocate3);
            this.v = IsoTypeReader.j(byteBufferAllocate3);
            this.w = IsoTypeReader.j(byteBufferAllocate3);
            this.x = IsoTypeReader.j(byteBufferAllocate3);
            byte[] bArr = new byte[20];
            this.A = bArr;
            byteBufferAllocate3.get(bArr);
        }
        if (!"owma".equals(this.k)) {
            long j2 = j - 28;
            int i = this.r;
            a(dataSource, (j2 - ((long) (i != 1 ? 0 : 16))) - ((long) (i != 2 ? 0 : 36)), boxParser);
            return;
        }
        System.err.println("owma");
        long j3 = j - 28;
        int i2 = this.r;
        final long j4 = (j3 - ((long) (i2 != 1 ? 0 : 16))) - ((long) (i2 != 2 ? 0 : 36));
        final ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(CastUtils.a(j4));
        dataSource.read(byteBufferAllocate4);
        a(new Box() { // from class: com.coremedia.iso.boxes.sampleentry.AudioSampleEntry.1
            @Override // com.coremedia.iso.boxes.Box
            public long a() {
                return j4;
            }

            @Override // com.coremedia.iso.boxes.Box
            public void a(Container container) {
                if (!AudioSampleEntry.B && container != AudioSampleEntry.this) {
                    throw new AssertionError("you cannot diswown this special box");
                }
            }

            @Override // com.coremedia.iso.boxes.Box
            public void a(DataSource dataSource2, ByteBuffer byteBuffer2, long j5, BoxParser boxParser2) {
                throw new RuntimeException("NotImplemented");
            }

            @Override // com.coremedia.iso.boxes.Box
            public void a(WritableByteChannel writableByteChannel) throws IOException {
                byteBufferAllocate4.rewind();
                writableByteChannel.write(byteBufferAllocate4);
            }

            @Override // com.coremedia.iso.boxes.Box
            public String c() {
                return "----";
            }

            @Override // com.coremedia.iso.boxes.Box
            public Container e() {
                return AudioSampleEntry.this;
            }
        });
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(j());
        int i = this.r;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((i == 1 ? 16 : 0) + 28 + (i == 2 ? 36 : 0));
        byteBufferAllocate.position(6);
        IsoTypeWriter.a(byteBufferAllocate, this.n);
        IsoTypeWriter.a(byteBufferAllocate, this.r);
        IsoTypeWriter.a(byteBufferAllocate, this.y);
        IsoTypeWriter.a(byteBufferAllocate, this.z);
        IsoTypeWriter.a(byteBufferAllocate, this.o);
        IsoTypeWriter.a(byteBufferAllocate, this.p);
        IsoTypeWriter.a(byteBufferAllocate, this.s);
        IsoTypeWriter.a(byteBufferAllocate, this.t);
        IsoTypeWriter.a(byteBufferAllocate, this.k.equals("mlpa") ? l() : l() << 16);
        if (this.r == 1) {
            IsoTypeWriter.a(byteBufferAllocate, this.u);
            IsoTypeWriter.a(byteBufferAllocate, this.v);
            IsoTypeWriter.a(byteBufferAllocate, this.w);
            IsoTypeWriter.a(byteBufferAllocate, this.x);
        }
        if (this.r == 2) {
            IsoTypeWriter.a(byteBufferAllocate, this.u);
            IsoTypeWriter.a(byteBufferAllocate, this.v);
            IsoTypeWriter.a(byteBufferAllocate, this.w);
            IsoTypeWriter.a(byteBufferAllocate, this.x);
            byteBufferAllocate.put(this.A);
        }
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        b(writableByteChannel);
    }

    public void b(int i) {
        this.o = i;
    }

    public void b(long j) {
        this.f1073q = j;
    }

    public void c(int i) {
        this.p = i;
    }

    public long l() {
        return this.f1073q;
    }

    @Override // com.googlecode.mp4parser.BasicContainer
    public String toString() {
        return "AudioSampleEntry{bytesPerSample=" + this.x + ", bytesPerFrame=" + this.w + ", bytesPerPacket=" + this.v + ", samplesPerPacket=" + this.u + ", packetSize=" + this.t + ", compressionId=" + this.s + ", soundVersion=" + this.r + ", sampleRate=" + this.f1073q + ", sampleSize=" + this.p + ", channelCount=" + this.o + ", boxes=" + g() + '}';
    }
}
