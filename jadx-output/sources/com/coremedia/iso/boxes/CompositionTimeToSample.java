package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class CompositionTimeToSample extends AbstractFullBox {
    static final /* synthetic */ boolean r;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    List<Entry> f1022q;

    public static class Entry {
        int a;
        int b;

        public Entry(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int a() {
            return this.a;
        }

        public void a(int i) {
            this.a = i;
        }

        public int b() {
            return this.b;
        }

        public String toString() {
            return "Entry{count=" + this.a + ", offset=" + this.b + '}';
        }
    }

    static {
        l();
        r = true;
    }

    public CompositionTimeToSample() {
        super("ctts");
        this.f1022q = Collections.emptyList();
    }

    public static int[] a(List<Entry> list) {
        Iterator<Entry> it = list.iterator();
        long jA = 0;
        while (it.hasNext()) {
            jA += (long) it.next().a();
        }
        if (!r && jA > 2147483647L) {
            throw new AssertionError();
        }
        int[] iArr = new int[(int) jA];
        int i = 0;
        for (Entry entry : list) {
            int i2 = 0;
            while (i2 < entry.a()) {
                iArr[i] = entry.b();
                i2++;
                i++;
            }
        }
        return iArr;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("CompositionTimeToSample.java", CompositionTimeToSample.class);
        s = factory.a("method-execution", factory.a("1", "getEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "", "", "", "java.util.List"), 57);
        t = factory.a("method-execution", factory.a("1", "setEntries", "com.coremedia.iso.boxes.CompositionTimeToSample", "java.util.List", "entries", "", "void"), 61);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        int iA = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.f1022q = new ArrayList(iA);
        for (int i = 0; i < iA; i++) {
            this.f1022q.add(new Entry(CastUtils.a(IsoTypeReader.j(byteBuffer)), byteBuffer.getInt()));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1022q.size());
        for (Entry entry : this.f1022q) {
            IsoTypeWriter.a(byteBuffer, entry.a());
            byteBuffer.putInt(entry.b());
        }
    }

    public void b(List<Entry> list) {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this, list));
        this.f1022q = list;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (this.f1022q.size() * 8) + 8;
    }

    public List<Entry> m() {
        RequiresParseDetailAspect.b().a(Factory.a(s, this, this));
        return this.f1022q;
    }
}
