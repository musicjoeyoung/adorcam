package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import com.xm.adorcam.common.Constants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FreeBox implements Box {
    static final /* synthetic */ boolean d = true;
    private Container c;
    List<Box> b = new LinkedList();
    ByteBuffer a = ByteBuffer.wrap(new byte[0]);

    @Override // com.coremedia.iso.boxes.Box
    public long a() {
        Iterator<Box> it = this.b.iterator();
        long jA = 8;
        while (it.hasNext()) {
            jA += it.next().a();
        }
        return jA + ((long) this.a.limit());
    }

    @Override // com.coremedia.iso.boxes.Box
    public void a(Container container) {
        this.c = container;
    }

    @Override // com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        dataSource.f();
        byteBuffer.remaining();
        if (j > 1048576) {
            this.a = dataSource.b(dataSource.f(), j);
            dataSource.a(dataSource.f() + j);
        } else {
            if (!d && j >= 2147483647L) {
                throw new AssertionError();
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CastUtils.a(j));
            this.a = byteBufferAllocate;
            dataSource.read(byteBufferAllocate);
        }
    }

    @Override // com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        Iterator<Box> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(writableByteChannel);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        IsoTypeWriter.a(byteBufferAllocate, this.a.limit() + 8);
        byteBufferAllocate.put(Constants.JsonKey.JSON_FREE_KEY.getBytes());
        byteBufferAllocate.rewind();
        writableByteChannel.write(byteBufferAllocate);
        byteBufferAllocate.rewind();
        this.a.rewind();
        writableByteChannel.write(this.a);
        this.a.rewind();
    }

    @Override // com.coremedia.iso.boxes.Box
    public String c() {
        return Constants.JsonKey.JSON_FREE_KEY;
    }

    @Override // com.coremedia.iso.boxes.Box
    public Container e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FreeBox freeBox = (FreeBox) obj;
        return f() == null ? freeBox.f() == null : f().equals(freeBox.f());
    }

    public ByteBuffer f() {
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer != null) {
            return (ByteBuffer) byteBuffer.duplicate().rewind();
        }
        return null;
    }

    public int hashCode() {
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer != null) {
            return byteBuffer.hashCode();
        }
        return 0;
    }
}
