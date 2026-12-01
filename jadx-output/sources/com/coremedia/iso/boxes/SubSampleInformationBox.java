package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class SubSampleInformationBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1049q;
    private List<SampleEntry> r;

    public static class SampleEntry {
        private long a;
        private int b;
        private List<SubsampleEntry> c = new ArrayList();

        public static class SubsampleEntry {
            private long a;
            private int b;
            private int c;
            private long d;

            public int a() {
                return this.c;
            }

            public void a(int i) {
                this.c = i;
            }

            public void a(long j) {
                this.d = j;
            }

            public long b() {
                return this.d;
            }

            public void b(int i) {
                this.b = i;
            }

            public void b(long j) {
                this.a = j;
            }

            public int c() {
                return this.b;
            }

            public long d() {
                return this.a;
            }

            public String toString() {
                return "SubsampleEntry{subsampleSize=" + this.a + ", subsamplePriority=" + this.b + ", discardable=" + this.c + ", reserved=" + this.d + '}';
            }
        }

        public long a() {
            return this.a;
        }

        public void a(long j) {
            this.a = j;
        }

        public void a(SubsampleEntry subsampleEntry) {
            this.c.add(subsampleEntry);
            this.b++;
        }

        public int b() {
            return this.b;
        }

        public List<SubsampleEntry> c() {
            return this.c;
        }

        public String toString() {
            return "SampleEntry{sampleDelta=" + this.a + ", subsampleCount=" + this.b + ", subsampleEntries=" + this.c + '}';
        }
    }

    static {
        l();
    }

    public SubSampleInformationBox() {
        super("subs");
        this.r = new ArrayList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SubSampleInformationBox.java", SubSampleInformationBox.class);
        s = factory.a("method-execution", factory.a("1", "getEntries", "com.coremedia.iso.boxes.SubSampleInformationBox", "", "", "", "java.util.List"), 51);
        t = factory.a("method-execution", factory.a("1", "setEntries", "com.coremedia.iso.boxes.SubSampleInformationBox", "java.util.List", "entries", "", "void"), 55);
        u = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.SubSampleInformationBox", "", "", "", "java.lang.String"), 115);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1049q = IsoTypeReader.j(byteBuffer);
        for (int i = 0; i < this.f1049q; i++) {
            SampleEntry sampleEntry = new SampleEntry();
            sampleEntry.a(IsoTypeReader.j(byteBuffer));
            int iG = IsoTypeReader.g(byteBuffer);
            for (int i2 = 0; i2 < iG; i2++) {
                SampleEntry.SubsampleEntry subsampleEntry = new SampleEntry.SubsampleEntry();
                subsampleEntry.b(d() == 1 ? IsoTypeReader.j(byteBuffer) : IsoTypeReader.g(byteBuffer));
                subsampleEntry.b(IsoTypeReader.m(byteBuffer));
                subsampleEntry.a(IsoTypeReader.m(byteBuffer));
                subsampleEntry.a(IsoTypeReader.j(byteBuffer));
                sampleEntry.a(subsampleEntry);
            }
            this.r.add(sampleEntry);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.r.size());
        for (SampleEntry sampleEntry : this.r) {
            IsoTypeWriter.a(byteBuffer, sampleEntry.a());
            IsoTypeWriter.a(byteBuffer, sampleEntry.b());
            for (SampleEntry.SubsampleEntry subsampleEntry : sampleEntry.c()) {
                if (d() == 1) {
                    IsoTypeWriter.a(byteBuffer, subsampleEntry.d());
                } else {
                    IsoTypeWriter.a(byteBuffer, CastUtils.a(subsampleEntry.d()));
                }
                IsoTypeWriter.d(byteBuffer, subsampleEntry.c());
                IsoTypeWriter.d(byteBuffer, subsampleEntry.a());
                IsoTypeWriter.a(byteBuffer, subsampleEntry.b());
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        long j = (this.f1049q * 6) + 8;
        Iterator<SampleEntry> it = this.r.iterator();
        int iB = 0;
        while (it.hasNext()) {
            iB += it.next().b() * ((d() == 1 ? 4 : 2) + 6);
        }
        return j + ((long) iB);
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(u, this, this));
        return "SubSampleInformationBox{entryCount=" + this.f1049q + ", entries=" + this.r + '}';
    }
}
