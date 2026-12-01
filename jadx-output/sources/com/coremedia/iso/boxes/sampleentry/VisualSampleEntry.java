package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class VisualSampleEntry extends AbstractSampleEntry implements Container {
    static final /* synthetic */ boolean w = true;
    private int o;
    private int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f1076q;
    private double r;
    private int s;
    private String t;
    private int u;
    private long[] v;

    public VisualSampleEntry() {
        super("avc1");
        this.f1076q = 72.0d;
        this.r = 72.0d;
        this.s = 1;
        this.t = "";
        this.u = 24;
        this.v = new long[3];
    }

    public VisualSampleEntry(String str) {
        super(str);
        this.f1076q = 72.0d;
        this.r = 72.0d;
        this.s = 1;
        this.t = "";
        this.u = 24;
        this.v = new long[3];
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long a() {
        long jH = h();
        return 78 + jH + ((long) ((this.l || jH + 86 >= 4294967296L) ? 16 : 8));
    }

    public void a(double d) {
        this.f1076q = d;
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(78);
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.position(6);
        this.n = IsoTypeReader.g(byteBufferAllocate);
        long jG = IsoTypeReader.g(byteBufferAllocate);
        boolean z = w;
        if (!z && 0 != jG) {
            throw new AssertionError("reserved byte not 0");
        }
        long jG2 = IsoTypeReader.g(byteBufferAllocate);
        if (!z && 0 != jG2) {
            throw new AssertionError("reserved byte not 0");
        }
        this.v[0] = IsoTypeReader.j(byteBufferAllocate);
        this.v[1] = IsoTypeReader.j(byteBufferAllocate);
        this.v[2] = IsoTypeReader.j(byteBufferAllocate);
        this.o = IsoTypeReader.g(byteBufferAllocate);
        this.p = IsoTypeReader.g(byteBufferAllocate);
        this.f1076q = IsoTypeReader.c(byteBufferAllocate);
        this.r = IsoTypeReader.c(byteBufferAllocate);
        long j2 = IsoTypeReader.j(byteBufferAllocate);
        if (!z && 0 != j2) {
            throw new AssertionError("reserved byte not 0");
        }
        this.s = IsoTypeReader.g(byteBufferAllocate);
        int iM = IsoTypeReader.m(byteBufferAllocate);
        if (iM > 31) {
            System.out.println("invalid compressor name displayable data: " + iM);
            iM = 31;
        }
        byte[] bArr = new byte[iM];
        byteBufferAllocate.get(bArr);
        this.t = Utf8.a(bArr);
        if (iM < 31) {
            byteBufferAllocate.get(new byte[31 - iM]);
        }
        this.u = IsoTypeReader.g(byteBufferAllocate);
        long jG3 = IsoTypeReader.g(byteBufferAllocate);
        if (!z && WebSocketProtocol.PAYLOAD_SHORT_MAX != jG3) {
            throw new AssertionError();
        }
        a(dataSource, j - 78, boxParser);
    }

    public void a(String str) {
        this.t = str;
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(j());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(78);
        byteBufferAllocate.position(6);
        IsoTypeWriter.a(byteBufferAllocate, this.n);
        IsoTypeWriter.a(byteBufferAllocate, 0);
        IsoTypeWriter.a(byteBufferAllocate, 0);
        IsoTypeWriter.a(byteBufferAllocate, this.v[0]);
        IsoTypeWriter.a(byteBufferAllocate, this.v[1]);
        IsoTypeWriter.a(byteBufferAllocate, this.v[2]);
        IsoTypeWriter.a(byteBufferAllocate, r());
        IsoTypeWriter.a(byteBufferAllocate, o());
        IsoTypeWriter.b(byteBufferAllocate, p());
        IsoTypeWriter.b(byteBufferAllocate, q());
        IsoTypeWriter.a(byteBufferAllocate, 0L);
        IsoTypeWriter.a(byteBufferAllocate, n());
        IsoTypeWriter.d(byteBufferAllocate, Utf8.b(l()));
        byteBufferAllocate.put(Utf8.a(l()));
        int iB = Utf8.b(l());
        while (iB < 31) {
            iB++;
            byteBufferAllocate.put((byte) 0);
        }
        IsoTypeWriter.a(byteBufferAllocate, m());
        IsoTypeWriter.a(byteBufferAllocate, 65535);
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        b(writableByteChannel);
    }

    public void b(double d) {
        this.r = d;
    }

    public void b(int i) {
        this.u = i;
    }

    public void c(int i) {
        this.s = i;
    }

    public void d(int i) {
        this.p = i;
    }

    public void e(int i) {
        this.o = i;
    }

    public String l() {
        return this.t;
    }

    public int m() {
        return this.u;
    }

    public int n() {
        return this.s;
    }

    public int o() {
        return this.p;
    }

    public double p() {
        return this.f1076q;
    }

    public double q() {
        return this.r;
    }

    public int r() {
        return this.o;
    }
}
