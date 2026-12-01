package com.coremedia.iso.boxes.mdat;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDataBox implements Box {
    Container a;
    private DataSource b;
    private long c;
    private long d;

    static {
        Logger.getLogger(MediaDataBox.class.getName());
    }

    private static void a(DataSource dataSource, long j, long j2, WritableByteChannel writableByteChannel) {
        long jA = 0;
        while (jA < j2) {
            jA += dataSource.a(j + jA, Math.min(67076096L, j2 - jA), writableByteChannel);
        }
    }

    @Override // com.coremedia.iso.boxes.Box
    public long a() {
        return this.d;
    }

    @Override // com.coremedia.iso.boxes.Box
    public void a(Container container) {
        this.a = container;
    }

    @Override // com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        this.c = dataSource.f() - ((long) byteBuffer.remaining());
        this.b = dataSource;
        this.d = ((long) byteBuffer.remaining()) + j;
        dataSource.a(dataSource.f() + j);
    }

    @Override // com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) {
        a(this.b, this.c, this.d, writableByteChannel);
    }

    @Override // com.coremedia.iso.boxes.Box
    public String c() {
        return "mdat";
    }

    @Override // com.coremedia.iso.boxes.Box
    public Container e() {
        return this.a;
    }

    public String toString() {
        return "MediaDataBox{size=" + this.d + '}';
    }
}
