package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class TextSampleEntry extends AbstractSampleEntry {
    private long o;
    private int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1075q;
    private int[] r;
    private BoxRecord s;
    private StyleRecord t;

    public static class BoxRecord {
        int a;
        int b;
        int c;
        int d;

        public void a(ByteBuffer byteBuffer) {
            IsoTypeWriter.a(byteBuffer, this.a);
            IsoTypeWriter.a(byteBuffer, this.b);
            IsoTypeWriter.a(byteBuffer, this.c);
            IsoTypeWriter.a(byteBuffer, this.d);
        }

        public void b(ByteBuffer byteBuffer) {
            this.a = IsoTypeReader.g(byteBuffer);
            this.b = IsoTypeReader.g(byteBuffer);
            this.c = IsoTypeReader.g(byteBuffer);
            this.d = IsoTypeReader.g(byteBuffer);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            BoxRecord boxRecord = (BoxRecord) obj;
            return this.c == boxRecord.c && this.b == boxRecord.b && this.d == boxRecord.d && this.a == boxRecord.a;
        }

        public int hashCode() {
            return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
        }
    }

    public static class StyleRecord {
        int a;
        int b;
        int c;
        int d;
        int e;
        int[] f = {255, 255, 255, 255};

        public void a(ByteBuffer byteBuffer) {
            IsoTypeWriter.a(byteBuffer, this.a);
            IsoTypeWriter.a(byteBuffer, this.b);
            IsoTypeWriter.a(byteBuffer, this.c);
            IsoTypeWriter.d(byteBuffer, this.d);
            IsoTypeWriter.d(byteBuffer, this.e);
            IsoTypeWriter.d(byteBuffer, this.f[0]);
            IsoTypeWriter.d(byteBuffer, this.f[1]);
            IsoTypeWriter.d(byteBuffer, this.f[2]);
            IsoTypeWriter.d(byteBuffer, this.f[3]);
        }

        public void b(ByteBuffer byteBuffer) {
            this.a = IsoTypeReader.g(byteBuffer);
            this.b = IsoTypeReader.g(byteBuffer);
            this.c = IsoTypeReader.g(byteBuffer);
            this.d = IsoTypeReader.m(byteBuffer);
            this.e = IsoTypeReader.m(byteBuffer);
            int[] iArr = new int[4];
            this.f = iArr;
            iArr[0] = IsoTypeReader.m(byteBuffer);
            this.f[1] = IsoTypeReader.m(byteBuffer);
            this.f[2] = IsoTypeReader.m(byteBuffer);
            this.f[3] = IsoTypeReader.m(byteBuffer);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            StyleRecord styleRecord = (StyleRecord) obj;
            return this.b == styleRecord.b && this.d == styleRecord.d && this.c == styleRecord.c && this.e == styleRecord.e && this.a == styleRecord.a && Arrays.equals(this.f, styleRecord.f);
        }

        public int hashCode() {
            int i = ((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31;
            int[] iArr = this.f;
            return i + (iArr != null ? Arrays.hashCode(iArr) : 0);
        }
    }

    public TextSampleEntry() {
        super("tx3g");
        this.r = new int[4];
        this.s = new BoxRecord();
        this.t = new StyleRecord();
    }

    public TextSampleEntry(String str) {
        super(str);
        this.r = new int[4];
        this.s = new BoxRecord();
        this.t = new StyleRecord();
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long a() {
        long jH = h() + 38;
        return jH + ((long) ((this.l || jH >= 4294967296L) ? 16 : 8));
    }

    public void a(BoxRecord boxRecord) {
        this.s = boxRecord;
    }

    public void a(StyleRecord styleRecord) {
        this.t = styleRecord;
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(38);
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.position(6);
        this.n = IsoTypeReader.g(byteBufferAllocate);
        this.o = IsoTypeReader.j(byteBufferAllocate);
        this.p = IsoTypeReader.m(byteBufferAllocate);
        this.f1075q = IsoTypeReader.m(byteBufferAllocate);
        int[] iArr = new int[4];
        this.r = iArr;
        iArr[0] = IsoTypeReader.m(byteBufferAllocate);
        this.r[1] = IsoTypeReader.m(byteBufferAllocate);
        this.r[2] = IsoTypeReader.m(byteBufferAllocate);
        this.r[3] = IsoTypeReader.m(byteBufferAllocate);
        BoxRecord boxRecord = new BoxRecord();
        this.s = boxRecord;
        boxRecord.b(byteBufferAllocate);
        StyleRecord styleRecord = new StyleRecord();
        this.t = styleRecord;
        styleRecord.b(byteBufferAllocate);
        a(dataSource, j - 38, boxParser);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(j());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(38);
        byteBufferAllocate.position(6);
        IsoTypeWriter.a(byteBufferAllocate, this.n);
        IsoTypeWriter.a(byteBufferAllocate, this.o);
        IsoTypeWriter.d(byteBufferAllocate, this.p);
        IsoTypeWriter.d(byteBufferAllocate, this.f1075q);
        IsoTypeWriter.d(byteBufferAllocate, this.r[0]);
        IsoTypeWriter.d(byteBufferAllocate, this.r[1]);
        IsoTypeWriter.d(byteBufferAllocate, this.r[2]);
        IsoTypeWriter.d(byteBufferAllocate, this.r[3]);
        this.s.a(byteBufferAllocate);
        this.t.a(byteBufferAllocate);
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        b(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.BasicContainer
    public String toString() {
        return "TextSampleEntry";
    }
}
