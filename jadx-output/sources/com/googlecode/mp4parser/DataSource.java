package com.googlecode.mp4parser;

import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public interface DataSource extends Closeable {
    long a(long j, long j2, WritableByteChannel writableByteChannel);

    void a(long j);

    ByteBuffer b(long j, long j2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long f();

    int read(ByteBuffer byteBuffer);

    long size();
}
