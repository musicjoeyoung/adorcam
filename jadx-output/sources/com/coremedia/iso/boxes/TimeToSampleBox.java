package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class TimeToSampleBox extends AbstractFullBox {
    static Map<List<Entry>, SoftReference<long[]>> r;
    static final /* synthetic */ boolean s;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    List<Entry> f1052q;

    public static class Entry {
        long a;
        long b;

        public Entry(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public long a() {
            return this.a;
        }

        public void a(long j) {
            this.a = j;
        }

        public long b() {
            return this.b;
        }

        public String toString() {
            return "Entry{count=" + this.a + ", delta=" + this.b + '}';
        }
    }

    static {
        l();
        s = true;
        r = new WeakHashMap();
    }

    public TimeToSampleBox() {
        super("stts");
        this.f1052q = Collections.emptyList();
    }

    public static synchronized long[] a(List<Entry> list) {
        long[] jArr;
        SoftReference<long[]> softReference = r.get(list);
        if (softReference != null && (jArr = softReference.get()) != null) {
            return jArr;
        }
        Iterator<Entry> it = list.iterator();
        long jA = 0;
        while (it.hasNext()) {
            jA += it.next().a();
        }
        if (!s && jA > 2147483647L) {
            throw new AssertionError();
        }
        long[] jArr2 = new long[(int) jA];
        int i = 0;
        for (Entry entry : list) {
            int i2 = 0;
            while (i2 < entry.a()) {
                jArr2[i] = entry.b();
                i2++;
                i++;
            }
        }
        r.put(list, new SoftReference<>(jArr2));
        return jArr2;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TimeToSampleBox.java", TimeToSampleBox.class);
        t = factory.a("method-execution", factory.a("1", "getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "", "java.util.List"), 79);
        u = factory.a("method-execution", factory.a("1", "setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "", "void"), 83);
        v = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "", "java.lang.String"), 87);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        int iA = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.f1052q = new ArrayList(iA);
        for (int i = 0; i < iA; i++) {
            this.f1052q.add(new Entry(IsoTypeReader.j(byteBuffer), IsoTypeReader.j(byteBuffer)));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1052q.size());
        for (Entry entry : this.f1052q) {
            IsoTypeWriter.a(byteBuffer, entry.a());
            IsoTypeWriter.a(byteBuffer, entry.b());
        }
    }

    public void b(List<Entry> list) {
        RequiresParseDetailAspect.b().a(Factory.a(u, this, this, list));
        this.f1052q = list;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (this.f1052q.size() * 8) + 8;
    }

    public List<Entry> m() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return this.f1052q;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(v, this, this));
        return "TimeToSampleBox[entryCount=" + this.f1052q.size() + "]";
    }
}
