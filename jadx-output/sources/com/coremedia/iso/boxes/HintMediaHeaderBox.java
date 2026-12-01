package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class HintMediaHeaderBox extends AbstractMediaHeaderBox {
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1031q;
    private int r;
    private long s;
    private long t;

    static {
        l();
    }

    public HintMediaHeaderBox() {
        super("hmhd");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("HintMediaHeaderBox.java", HintMediaHeaderBox.class);
        u = factory.a("method-execution", factory.a("1", "getMaxPduSize", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 42);
        v = factory.a("method-execution", factory.a("1", "getAvgPduSize", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 46);
        w = factory.a("method-execution", factory.a("1", "getMaxBitrate", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 50);
        x = factory.a("method-execution", factory.a("1", "getAvgBitrate", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 54);
        y = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", "java.lang.String"), 84);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1031q = IsoTypeReader.g(byteBuffer);
        this.r = IsoTypeReader.g(byteBuffer);
        this.s = IsoTypeReader.j(byteBuffer);
        this.t = IsoTypeReader.j(byteBuffer);
        IsoTypeReader.j(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1031q);
        IsoTypeWriter.a(byteBuffer, this.r);
        IsoTypeWriter.a(byteBuffer, this.s);
        IsoTypeWriter.a(byteBuffer, this.t);
        IsoTypeWriter.a(byteBuffer, 0L);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 20L;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this));
        return "HintMediaHeaderBox{maxPduSize=" + this.f1031q + ", avgPduSize=" + this.r + ", maxBitrate=" + this.s + ", avgBitrate=" + this.t + '}';
    }
}
