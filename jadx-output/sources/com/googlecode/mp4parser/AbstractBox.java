package com.googlecode.mp4parser;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Logger;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBox implements Box {
    private static Logger k = Logger.a(AbstractBox.class);
    static final /* synthetic */ boolean l = true;
    protected String a;
    private byte[] b;
    private Container c;
    private ByteBuffer f;
    long g;
    DataSource i;
    long h = -1;
    private ByteBuffer j = null;
    boolean e = true;
    boolean d = true;

    protected AbstractBox(String str) {
        this.a = str;
    }

    protected AbstractBox(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    private void c(ByteBuffer byteBuffer) {
        if (i()) {
            IsoTypeWriter.a(byteBuffer, a());
            byteBuffer.put(IsoFile.a(c()));
        } else {
            IsoTypeWriter.a(byteBuffer, 1L);
            byteBuffer.put(IsoFile.a(c()));
            IsoTypeWriter.c(byteBuffer, a());
        }
        if ("uuid".equals(c())) {
            byteBuffer.put(g());
        }
    }

    private boolean d(ByteBuffer byteBuffer) {
        long jF = f();
        ByteBuffer byteBuffer2 = this.j;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CastUtils.a(jF + ((long) (byteBuffer2 != null ? byteBuffer2.limit() : 0))));
        b(byteBufferAllocate);
        ByteBuffer byteBuffer3 = this.j;
        if (byteBuffer3 != null) {
            byteBuffer3.rewind();
            while (this.j.remaining() > 0) {
                byteBufferAllocate.put(this.j);
            }
        }
        byteBuffer.rewind();
        byteBufferAllocate.rewind();
        if (byteBuffer.remaining() != byteBufferAllocate.remaining()) {
            System.err.print(String.valueOf(c()) + ": remaining differs " + byteBuffer.remaining() + " vs. " + byteBufferAllocate.remaining());
            k.b(String.valueOf(c()) + ": remaining differs " + byteBuffer.remaining() + " vs. " + byteBufferAllocate.remaining());
            return false;
        }
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 1;
        int iLimit2 = byteBufferAllocate.limit() - 1;
        while (iLimit >= iPosition) {
            byte b = byteBuffer.get(iLimit);
            byte b2 = byteBufferAllocate.get(iLimit2);
            if (b != b2) {
                k.b(String.format("%s: buffers differ at %d: %2X/%2X", c(), Integer.valueOf(iLimit), Byte.valueOf(b), Byte.valueOf(b2)));
                byte[] bArr = new byte[byteBuffer.remaining()];
                byte[] bArr2 = new byte[byteBufferAllocate.remaining()];
                byteBuffer.get(bArr);
                byteBufferAllocate.get(bArr2);
                System.err.println("original      : " + Hex.a(bArr, 4));
                System.err.println("reconstructed : " + Hex.a(bArr2, 4));
                return false;
            }
            iLimit--;
            iLimit2--;
        }
        return true;
    }

    private boolean i() {
        int i = "uuid".equals(c()) ? 24 : 8;
        if (!this.e) {
            return this.h + ((long) i) < 4294967296L;
        }
        if (!this.d) {
            return ((long) (this.f.limit() + i)) < 4294967296L;
        }
        long jF = f();
        ByteBuffer byteBuffer = this.j;
        return (jF + ((long) (byteBuffer != null ? byteBuffer.limit() : 0))) + ((long) i) < 4294967296L;
    }

    private synchronized void k() {
        if (!this.e) {
            try {
                k.a("mem mapping " + c());
                this.f = this.i.b(this.g, this.h);
                this.e = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // com.coremedia.iso.boxes.Box
    public long a() {
        long jF;
        if (this.e) {
            jF = this.d ? f() : this.f.limit();
        } else {
            jF = this.h;
        }
        long j = jF + ((long) ((jF >= 4294967288L ? 8 : 0) + 8 + ("uuid".equals(c()) ? 16 : 0)));
        ByteBuffer byteBuffer = this.j;
        return j + ((long) (byteBuffer != null ? byteBuffer.limit() : 0));
    }

    @Override // com.coremedia.iso.boxes.Box
    @DoNotParseDetail
    public void a(Container container) {
        this.c = container;
    }

    @Override // com.coremedia.iso.boxes.Box
    @DoNotParseDetail
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        this.g = dataSource.f();
        byteBuffer.remaining();
        this.h = j;
        this.i = dataSource;
        dataSource.a(dataSource.f() + j);
        this.e = false;
        this.d = false;
    }

    protected abstract void a(ByteBuffer byteBuffer);

    @Override // com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        Buffer bufferPosition;
        if (!this.e) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((i() ? 8 : 16) + ("uuid".equals(c()) ? 16 : 0));
            c(byteBufferAllocate);
            writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
            this.i.a(this.g, this.h, writableByteChannel);
            return;
        }
        if (this.d) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(CastUtils.a(a()));
            c(byteBufferAllocate2);
            b(byteBufferAllocate2);
            ByteBuffer byteBuffer = this.j;
            if (byteBuffer != null) {
                byteBuffer.rewind();
                while (this.j.remaining() > 0) {
                    byteBufferAllocate2.put(this.j);
                }
            }
            bufferPosition = byteBufferAllocate2.rewind();
        } else {
            ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate((i() ? 8 : 16) + ("uuid".equals(c()) ? 16 : 0));
            c(byteBufferAllocate3);
            writableByteChannel.write((ByteBuffer) byteBufferAllocate3.rewind());
            bufferPosition = this.f.position(0);
        }
        writableByteChannel.write((ByteBuffer) bufferPosition);
    }

    protected abstract void b(ByteBuffer byteBuffer);

    @Override // com.coremedia.iso.boxes.Box
    @DoNotParseDetail
    public String c() {
        return this.a;
    }

    @Override // com.coremedia.iso.boxes.Box
    @DoNotParseDetail
    public Container e() {
        return this.c;
    }

    protected abstract long f();

    @DoNotParseDetail
    public byte[] g() {
        return this.b;
    }

    public boolean h() {
        return this.d;
    }

    public final synchronized void j() {
        k();
        k.a("parsing details of " + c());
        ByteBuffer byteBuffer = this.f;
        if (byteBuffer != null) {
            this.d = true;
            byteBuffer.rewind();
            a(byteBuffer);
            if (byteBuffer.remaining() > 0) {
                this.j = byteBuffer.slice();
            }
            this.f = null;
            if (!l && !d(byteBuffer)) {
                throw new AssertionError();
            }
        }
    }
}
