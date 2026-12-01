package com.coremedia.iso.boxes.dece;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class TrickPlayBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<Entry> f1060q;

    public static class Entry {
        private int a;

        public Entry() {
        }

        public Entry(int i) {
            this.a = i;
        }

        public int a() {
            return this.a & 63;
        }

        public int b() {
            return (this.a >> 6) & 3;
        }

        public String toString() {
            return "Entry{picType=" + b() + ",dependencyLevel=" + a() + '}';
        }
    }

    static {
        l();
    }

    public TrickPlayBox() {
        super("trik");
        this.f1060q = new ArrayList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrickPlayBox.java", TrickPlayBox.class);
        r = factory.a("method-execution", factory.a("1", "setEntries", "com.coremedia.iso.boxes.dece.TrickPlayBox", "java.util.List", "entries", "", "void"), 32);
        s = factory.a("method-execution", factory.a("1", "getEntries", "com.coremedia.iso.boxes.dece.TrickPlayBox", "", "", "", "java.util.List"), 36);
        t = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.dece.TrickPlayBox", "", "", "", "java.lang.String"), 103);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        while (byteBuffer.remaining() > 0) {
            this.f1060q.add(new Entry(IsoTypeReader.m(byteBuffer)));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        Iterator<Entry> it = this.f1060q.iterator();
        while (it.hasNext()) {
            IsoTypeWriter.d(byteBuffer, it.next().a);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return this.f1060q.size() + 4;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return "TrickPlayBox{entries=" + this.f1060q + '}';
    }
}
