package com.googlecode.mp4parser.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class EC3SpecificBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1090q = null;
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    List<Entry> m;
    int n;
    int o;

    public static class Entry {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        public String toString() {
            return "Entry{fscod=" + this.a + ", bsid=" + this.b + ", bsmod=" + this.c + ", acmod=" + this.d + ", lfeon=" + this.e + ", reserved=" + this.f + ", num_dep_sub=" + this.g + ", chan_loc=" + this.h + ", reserved2=" + this.i + '}';
        }
    }

    static {
        l();
    }

    public EC3SpecificBox() {
        super("dec3");
        this.m = new LinkedList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("EC3SpecificBox.java", EC3SpecificBox.class);
        p = factory.a("method-execution", factory.a("1", "getContentSize", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 25);
        f1090q = factory.a("method-execution", factory.a("1", "getContent", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"), 65);
        r = factory.a("method-execution", factory.a("1", "getEntries", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "", "", "", "java.util.List"), 86);
        s = factory.a("method-execution", factory.a("1", "setEntries", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "java.util.List", "entries", "", "void"), 90);
        t = factory.a("method-execution", factory.a("1", "addEntry", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "com.googlecode.mp4parser.boxes.EC3SpecificBox$Entry", "entry", "", "void"), 94);
        u = factory.a("method-execution", factory.a("1", "getDataRate", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 98);
        v = factory.a("method-execution", factory.a("1", "setDataRate", "com.googlecode.mp4parser.boxes.EC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "dataRate", "", "void"), 102);
        w = factory.a("method-execution", factory.a("1", "getNumIndSub", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 106);
        x = factory.a("method-execution", factory.a("1", "setNumIndSub", "com.googlecode.mp4parser.boxes.EC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "numIndSub", "", "void"), 110);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.n = bitReaderBuffer.a(13);
        this.o = bitReaderBuffer.a(3) + 1;
        for (int i = 0; i < this.o; i++) {
            Entry entry = new Entry();
            entry.a = bitReaderBuffer.a(2);
            entry.b = bitReaderBuffer.a(5);
            entry.c = bitReaderBuffer.a(5);
            entry.d = bitReaderBuffer.a(3);
            entry.e = bitReaderBuffer.a(1);
            entry.f = bitReaderBuffer.a(3);
            int iA = bitReaderBuffer.a(4);
            entry.g = iA;
            if (iA > 0) {
                entry.h = bitReaderBuffer.a(9);
            } else {
                entry.i = bitReaderBuffer.a(1);
            }
            this.m.add(entry);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void b(ByteBuffer byteBuffer) {
        RequiresParseDetailAspect.b().a(Factory.a(f1090q, this, this, byteBuffer));
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.a(this.n, 13);
        bitWriterBuffer.a(this.m.size() - 1, 3);
        for (Entry entry : this.m) {
            bitWriterBuffer.a(entry.a, 2);
            bitWriterBuffer.a(entry.b, 5);
            bitWriterBuffer.a(entry.c, 5);
            bitWriterBuffer.a(entry.d, 3);
            bitWriterBuffer.a(entry.e, 1);
            bitWriterBuffer.a(entry.f, 3);
            bitWriterBuffer.a(entry.g, 4);
            if (entry.g > 0) {
                bitWriterBuffer.a(entry.h, 9);
            } else {
                bitWriterBuffer.a(entry.i, 1);
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public long f() {
        RequiresParseDetailAspect.b().a(Factory.a(p, this, this));
        Iterator<Entry> it = this.m.iterator();
        long j = 2;
        while (it.hasNext()) {
            j += it.next().g > 0 ? 4L : 3L;
        }
        return j;
    }
}
