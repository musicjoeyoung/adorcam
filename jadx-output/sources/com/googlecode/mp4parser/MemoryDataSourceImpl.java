package com.googlecode.mp4parser;

import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public class MemoryDataSourceImpl implements DataSource {
    ByteBuffer a;

    @Override // com.googlecode.mp4parser.DataSource
    public long a(long j, long j2, WritableByteChannel writableByteChannel) {
        return writableByteChannel.write((ByteBuffer) ((ByteBuffer) this.a.position(CastUtils.a(j))).slice().limit(CastUtils.a(j2)));
    }

    @Override // com.googlecode.mp4parser.DataSource
    public void a(long j) {
        this.a.position(CastUtils.a(j));
    }

    @Override // com.googlecode.mp4parser.DataSource
    public ByteBuffer b(long j, long j2) {
        return (ByteBuffer) ((ByteBuffer) this.a.position(CastUtils.a(j))).slice().limit(CastUtils.a(j2));
    }

    @Override // com.googlecode.mp4parser.DataSource, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long f() {
        return this.a.position();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public int read(ByteBuffer byteBuffer) {
        int iMin = Math.min(byteBuffer.remaining(), this.a.remaining());
        byte[] bArr = new byte[iMin];
        this.a.get(bArr);
        byteBuffer.put(bArr);
        return iMin;
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long size() {
        return this.a.capacity();
    }
}
