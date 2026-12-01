package com.googlecode.mp4parser;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public class FileDataSourceImpl implements DataSource {
    FileChannel a;

    public FileDataSourceImpl(File file) {
        this.a = new FileInputStream(file).getChannel();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long a(long j, long j2, WritableByteChannel writableByteChannel) {
        return this.a.transferTo(j, j2, writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public void a(long j) throws IOException {
        this.a.position(j);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public ByteBuffer b(long j, long j2) {
        return this.a.map(FileChannel.MapMode.READ_ONLY, j, j2);
    }

    @Override // com.googlecode.mp4parser.DataSource, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long f() {
        return this.a.position();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public int read(ByteBuffer byteBuffer) {
        return this.a.read(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long size() {
        return this.a.size();
    }
}
