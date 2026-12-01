package com.googlecode.mp4parser.boxes.threegpp26244;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.google.common.base.Ascii;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class SegmentIndexBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart G = null;
    private static final /* synthetic */ JoinPoint.StaticPart H = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    List<Entry> f1113q;
    long r;
    long s;
    long t;
    long u;
    int v;

    public static class Entry {
        byte a;
        int b;
        long c;
        byte d;
        byte e;
        int f;

        public byte a() {
            return this.a;
        }

        public void a(byte b) {
            this.a = b;
        }

        public void a(int i) {
            this.b = i;
        }

        public void a(long j) {
            this.c = j;
        }

        public int b() {
            return this.b;
        }

        public void b(byte b) {
            this.e = b;
        }

        public void b(int i) {
            this.f = i;
        }

        public int c() {
            return this.f;
        }

        public void c(byte b) {
            this.d = b;
        }

        public byte d() {
            return this.e;
        }

        public byte e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.a == entry.a && this.b == entry.b && this.f == entry.f && this.e == entry.e && this.d == entry.d && this.c == entry.c;
        }

        public long f() {
            return this.c;
        }

        public int hashCode() {
            int i = ((this.a * Ascii.US) + this.b) * 31;
            long j = this.c;
            return ((((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.d) * 31) + this.e) * 31) + this.f;
        }

        public String toString() {
            return "Entry{referenceType=" + ((int) this.a) + ", referencedSize=" + this.b + ", subsegmentDuration=" + this.c + ", startsWithSap=" + ((int) this.d) + ", sapType=" + ((int) this.e) + ", sapDeltaTime=" + this.f + '}';
        }
    }

    static {
        l();
    }

    public SegmentIndexBox() {
        super("sidx");
        this.f1113q = new ArrayList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SegmentIndexBox.java", SegmentIndexBox.class);
        w = factory.a("method-execution", factory.a("1", "getEntries", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", "java.util.List"), 128);
        x = factory.a("method-execution", factory.a("1", "setEntries", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "java.util.List", "entries", "", "void"), 132);
        G = factory.a("method-execution", factory.a("1", "getReserved", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 168);
        H = factory.a("method-execution", factory.a("1", "setReserved", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", GT.Annotations.GT_Object.TYPE.INT, "reserved", "", "void"), 172);
        y = factory.a("method-execution", factory.a("1", "getReferenceId", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 136);
        z = factory.a("method-execution", factory.a("1", "setReferenceId", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", GT.Annotations.GT_Object.TYPE.LONG, "referenceId", "", "void"), 140);
        A = factory.a("method-execution", factory.a("1", "getTimeScale", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 144);
        B = factory.a("method-execution", factory.a("1", "setTimeScale", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", GT.Annotations.GT_Object.TYPE.LONG, "timeScale", "", "void"), Opcodes.LCMP);
        C = factory.a("method-execution", factory.a("1", "getEarliestPresentationTime", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 152);
        D = factory.a("method-execution", factory.a("1", "setEarliestPresentationTime", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", GT.Annotations.GT_Object.TYPE.LONG, "earliestPresentationTime", "", "void"), 156);
        E = factory.a("method-execution", factory.a("1", "getFirstOffset", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), Opcodes.IF_ICMPNE);
        F = factory.a("method-execution", factory.a("1", "setFirstOffset", "com.googlecode.mp4parser.boxes.threegpp26244.SegmentIndexBox", GT.Annotations.GT_Object.TYPE.LONG, "firstOffset", "", "void"), 164);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void a(ByteBuffer byteBuffer) {
        long jL;
        e(byteBuffer);
        this.r = IsoTypeReader.j(byteBuffer);
        this.s = IsoTypeReader.j(byteBuffer);
        if (d() == 0) {
            this.t = IsoTypeReader.j(byteBuffer);
            jL = IsoTypeReader.j(byteBuffer);
        } else {
            this.t = IsoTypeReader.l(byteBuffer);
            jL = IsoTypeReader.l(byteBuffer);
        }
        this.u = jL;
        this.v = IsoTypeReader.g(byteBuffer);
        int iG = IsoTypeReader.g(byteBuffer);
        for (int i = 0; i < iG; i++) {
            BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
            Entry entry = new Entry();
            entry.a((byte) bitReaderBuffer.a(1));
            entry.a(bitReaderBuffer.a(31));
            entry.a(IsoTypeReader.j(byteBuffer));
            BitReaderBuffer bitReaderBuffer2 = new BitReaderBuffer(byteBuffer);
            entry.c((byte) bitReaderBuffer2.a(1));
            entry.b((byte) bitReaderBuffer2.a(3));
            entry.b(bitReaderBuffer2.a(28));
            this.f1113q.add(entry);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.r);
        IsoTypeWriter.a(byteBuffer, this.s);
        if (d() == 0) {
            IsoTypeWriter.a(byteBuffer, this.t);
            IsoTypeWriter.a(byteBuffer, this.u);
        } else {
            IsoTypeWriter.c(byteBuffer, this.t);
            IsoTypeWriter.c(byteBuffer, this.u);
        }
        IsoTypeWriter.a(byteBuffer, this.v);
        IsoTypeWriter.a(byteBuffer, this.f1113q.size());
        for (Entry entry : this.f1113q) {
            BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
            bitWriterBuffer.a(entry.a(), 1);
            bitWriterBuffer.a(entry.b(), 31);
            IsoTypeWriter.a(byteBuffer, entry.f());
            BitWriterBuffer bitWriterBuffer2 = new BitWriterBuffer(byteBuffer);
            bitWriterBuffer2.a(entry.e(), 1);
            bitWriterBuffer2.a(entry.d(), 3);
            bitWriterBuffer2.a(entry.c(), 28);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return ((long) (d() == 0 ? 8 : 16)) + 16 + ((long) (this.f1113q.size() * 12));
    }
}
