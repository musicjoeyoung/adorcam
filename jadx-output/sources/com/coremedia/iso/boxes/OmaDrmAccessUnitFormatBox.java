package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class OmaDrmAccessUnitFormatBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private byte f1037q;
    private int r;
    private int s;

    static {
        l();
    }

    public OmaDrmAccessUnitFormatBox() {
        super("odaf");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("OmaDrmAccessUnitFormatBox.java", OmaDrmAccessUnitFormatBox.class);
        t = factory.a("method-execution", factory.a("1", "isSelectiveEncryption", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "", "", "", "boolean"), 46);
        u = factory.a("method-execution", factory.a("1", "getKeyIndicatorLength", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 50);
        v = factory.a("method-execution", factory.a("1", "getInitVectorLength", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 54);
        w = factory.a("method-execution", factory.a("1", "setInitVectorLength", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", GT.Annotations.GT_Object.TYPE.INT, "initVectorLength", "", "void"), 58);
        x = factory.a("method-execution", factory.a("1", "setKeyIndicatorLength", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", GT.Annotations.GT_Object.TYPE.INT, "keyIndicatorLength", "", "void"), 62);
        y = factory.a("method-execution", factory.a("1", "setAllBits", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", GT.Annotations.GT_Object.TYPE.BYTE, "allBits", "", "void"), 66);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1037q = (byte) IsoTypeReader.m(byteBuffer);
        this.r = IsoTypeReader.m(byteBuffer);
        this.s = IsoTypeReader.m(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.d(byteBuffer, this.f1037q);
        IsoTypeWriter.d(byteBuffer, this.r);
        IsoTypeWriter.d(byteBuffer, this.s);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 7L;
    }
}
