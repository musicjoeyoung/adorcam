package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.Conversions;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class SampleSizeBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1045q;
    private long[] r;
    int s;

    static {
        l();
    }

    public SampleSizeBox() {
        super("stsz");
        this.r = new long[0];
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SampleSizeBox.java", SampleSizeBox.class);
        t = factory.a("method-execution", factory.a("1", "getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 50);
        u = factory.a("method-execution", factory.a("1", "setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", GT.Annotations.GT_Object.TYPE.LONG, "sampleSize", "", "void"), 54);
        v = factory.a("method-execution", factory.a("1", "getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", GT.Annotations.GT_Object.TYPE.INT, "index", "", GT.Annotations.GT_Object.TYPE.LONG), 59);
        w = factory.a("method-execution", factory.a("1", "getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 67);
        x = factory.a("method-execution", factory.a("1", "getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "", "[J"), 76);
        y = factory.a("method-execution", factory.a("1", "setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "", "void"), 80);
        z = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "", "java.lang.String"), 119);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1045q = IsoTypeReader.j(byteBuffer);
        int iA = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.s = iA;
        if (this.f1045q == 0) {
            this.r = new long[iA];
            for (int i = 0; i < this.s; i++) {
                this.r[i] = IsoTypeReader.j(byteBuffer);
            }
        }
    }

    public void a(long[] jArr) {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this, jArr));
        this.r = jArr;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1045q);
        if (this.f1045q != 0) {
            IsoTypeWriter.a(byteBuffer, this.s);
            return;
        }
        IsoTypeWriter.a(byteBuffer, this.r.length);
        for (long j : this.r) {
            IsoTypeWriter.a(byteBuffer, j);
        }
    }

    public long c(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(v, this, this, Conversions.a(i)));
        long j = this.f1045q;
        return j > 0 ? j : this.r[i];
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (this.f1045q == 0 ? this.r.length * 4 : 0) + 12;
    }

    public long m() {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this));
        return this.f1045q > 0 ? this.s : this.r.length;
    }

    public long n() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return this.f1045q;
    }

    public long[] o() {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this));
        return this.r;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this));
        return "SampleSizeBox[sampleSize=" + n() + ";sampleCount=" + m() + "]";
    }
}
