package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class TfrfBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List<Entry> f1110q;

    public class Entry {
        long a;
        long b;

        public Entry(TfrfBox tfrfBox) {
        }

        public String toString() {
            return "Entry{fragmentAbsoluteTime=" + this.a + ", fragmentAbsoluteDuration=" + this.b + '}';
        }
    }

    static {
        l();
    }

    public TfrfBox() {
        super("uuid");
        this.f1110q = new ArrayList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TfrfBox.java", TfrfBox.class);
        r = factory.a("method-execution", factory.a("1", "getFragmentCount", "com.googlecode.mp4parser.boxes.piff.TfrfBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 91);
        s = factory.a("method-execution", factory.a("1", "getEntries", "com.googlecode.mp4parser.boxes.piff.TfrfBox", "", "", "", "java.util.List"), 95);
        t = factory.a("method-execution", factory.a("1", "toString", "com.googlecode.mp4parser.boxes.piff.TfrfBox", "", "", "", "java.lang.String"), 100);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        long j;
        e(byteBuffer);
        int iM = IsoTypeReader.m(byteBuffer);
        for (int i = 0; i < iM; i++) {
            Entry entry = new Entry(this);
            if (d() == 1) {
                entry.a = IsoTypeReader.l(byteBuffer);
                j = IsoTypeReader.l(byteBuffer);
            } else {
                entry.a = IsoTypeReader.j(byteBuffer);
                j = IsoTypeReader.j(byteBuffer);
            }
            entry.b = j;
            this.f1110q.add(entry);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.d(byteBuffer, this.f1110q.size());
        for (Entry entry : this.f1110q) {
            if (d() == 1) {
                IsoTypeWriter.c(byteBuffer, entry.a);
                IsoTypeWriter.c(byteBuffer, entry.b);
            } else {
                IsoTypeWriter.a(byteBuffer, entry.a);
                IsoTypeWriter.a(byteBuffer, entry.b);
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (this.f1110q.size() * (d() == 1 ? 16 : 8)) + 5;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public byte[] g() {
        return new byte[]{-44, -128, 126, -14, -54, 57, 70, -107, -114, 84, 38, -53, -98, 70, -89, -97};
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return "TfrfBox{entries=" + this.f1110q + '}';
    }
}
