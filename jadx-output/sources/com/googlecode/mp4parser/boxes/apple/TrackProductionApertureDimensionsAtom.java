package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class TrackProductionApertureDimensionsAtom extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    double f1101q;
    double r;

    static {
        l();
    }

    public TrackProductionApertureDimensionsAtom() {
        super("prof");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrackProductionApertureDimensionsAtom.java", TrackProductionApertureDimensionsAtom.class);
        s = factory.a("method-execution", factory.a("1", "getWidth", "com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "", "", "", GT.Annotations.GT_Object.TYPE.DOUBLE), 44);
        t = factory.a("method-execution", factory.a("1", "setWidth", "com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", GT.Annotations.GT_Object.TYPE.DOUBLE, "width", "", "void"), 48);
        u = factory.a("method-execution", factory.a("1", "getHeight", "com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "", "", "", GT.Annotations.GT_Object.TYPE.DOUBLE), 52);
        v = factory.a("method-execution", factory.a("1", "setHeight", "com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", GT.Annotations.GT_Object.TYPE.DOUBLE, "height", "", "void"), 56);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1101q = IsoTypeReader.c(byteBuffer);
        this.r = IsoTypeReader.c(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.b(byteBuffer, this.f1101q);
        IsoTypeWriter.b(byteBuffer, this.r);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 12L;
    }
}
