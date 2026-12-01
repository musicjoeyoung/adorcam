package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class SyncSampleBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long[] f1051q;

    static {
        l();
    }

    public SyncSampleBox() {
        super("stss");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SyncSampleBox.java", SyncSampleBox.class);
        r = factory.a("method-execution", factory.a("1", "getSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "", "[J"), 46);
        s = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.SyncSampleBox", "", "", "", "java.lang.String"), 77);
        t = factory.a("method-execution", factory.a("1", "setSampleNumber", "com.coremedia.iso.boxes.SyncSampleBox", "[J", "sampleNumber", "", "void"), 81);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        int iA = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.f1051q = new long[iA];
        for (int i = 0; i < iA; i++) {
            this.f1051q[i] = IsoTypeReader.j(byteBuffer);
        }
    }

    public void a(long[] jArr) {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this, jArr));
        this.f1051q = jArr;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1051q.length);
        for (long j : this.f1051q) {
            IsoTypeWriter.a(byteBuffer, j);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (this.f1051q.length * 4) + 8;
    }

    public long[] m() {
        RequiresParseDetailAspect.b().a(Factory.a(r, this, this));
        return this.f1051q;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(s, this, this));
        return "SyncSampleBox[entryCount=" + this.f1051q.length + "]";
    }
}
