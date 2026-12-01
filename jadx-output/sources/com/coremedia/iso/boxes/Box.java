package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.googlecode.mp4parser.DataSource;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public interface Box {
    long a();

    void a(Container container);

    void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser);

    void a(WritableByteChannel writableByteChannel);

    String c();

    Container e();
}
