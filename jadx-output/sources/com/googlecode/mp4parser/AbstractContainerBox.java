package com.googlecode.mp4parser;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public class AbstractContainerBox extends BasicContainer implements Box {
    Container j;
    protected String k;
    protected boolean l;
    private long m;

    public AbstractContainerBox(String str) {
        this.k = str;
    }

    public long a() {
        long jH = h();
        return jH + ((long) ((this.l || 8 + jH >= 4294967296L) ? 16 : 8));
    }

    @Override // com.coremedia.iso.boxes.Box
    public void a(Container container) {
        this.j = container;
    }

    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        this.m = dataSource.f() - ((long) byteBuffer.remaining());
        this.l = byteBuffer.remaining() == 16;
        a(dataSource, j, boxParser);
    }

    public void a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(j());
        b(writableByteChannel);
    }

    @Override // com.coremedia.iso.boxes.Box
    public String c() {
        return this.k;
    }

    @Override // com.coremedia.iso.boxes.Box
    public Container e() {
        return this.j;
    }

    protected ByteBuffer j() {
        ByteBuffer byteBufferWrap;
        if (this.l || a() >= 4294967296L) {
            byte[] bArr = new byte[16];
            bArr[3] = 1;
            bArr[4] = this.k.getBytes()[0];
            bArr[5] = this.k.getBytes()[1];
            bArr[6] = this.k.getBytes()[2];
            bArr[7] = this.k.getBytes()[3];
            byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.position(8);
            IsoTypeWriter.c(byteBufferWrap, a());
        } else {
            byteBufferWrap = ByteBuffer.wrap(new byte[]{0, 0, 0, 0, this.k.getBytes()[0], this.k.getBytes()[1], this.k.getBytes()[2], this.k.getBytes()[3]});
            IsoTypeWriter.a(byteBufferWrap, a());
        }
        byteBufferWrap.rewind();
        return byteBufferWrap;
    }

    public long k() {
        return this.m;
    }
}
