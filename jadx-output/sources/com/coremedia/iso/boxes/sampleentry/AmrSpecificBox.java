package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class AmrSpecificBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private String m;
    private int n;
    private int o;
    private int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1072q;

    static {
        l();
    }

    public AmrSpecificBox() {
        super("damr");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AmrSpecificBox.java", AmrSpecificBox.class);
        r = factory.a("method-execution", factory.a("1", "getVendor", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", "java.lang.String"), 46);
        s = factory.a("method-execution", factory.a("1", "getDecoderVersion", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 50);
        t = factory.a("method-execution", factory.a("1", "getModeSet", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 54);
        u = factory.a("method-execution", factory.a("1", "getModeChangePeriod", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 58);
        v = factory.a("method-execution", factory.a("1", "getFramesPerSample", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 62);
        w = factory.a("method-execution", factory.a("1", "getContent", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"), 84);
        x = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", "java.lang.String"), 92);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        this.m = IsoFile.a(bArr);
        this.n = IsoTypeReader.m(byteBuffer);
        this.o = IsoTypeReader.g(byteBuffer);
        this.p = IsoTypeReader.m(byteBuffer);
        this.f1072q = IsoTypeReader.m(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void b(ByteBuffer byteBuffer) {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this, byteBuffer));
        byteBuffer.put(IsoFile.a(this.m));
        IsoTypeWriter.d(byteBuffer, this.n);
        IsoTypeWriter.a(byteBuffer, this.o);
        IsoTypeWriter.d(byteBuffer, this.p);
        IsoTypeWriter.d(byteBuffer, this.f1072q);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 9L;
    }

    public int m() {
        RequiresParseDetailAspect.b().a(Factory.a(s, this, this));
        return this.n;
    }

    public int n() {
        RequiresParseDetailAspect.b().a(Factory.a(v, this, this));
        return this.f1072q;
    }

    public int o() {
        RequiresParseDetailAspect.b().a(Factory.a(u, this, this));
        return this.p;
    }

    public int p() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return this.o;
    }

    public String q() {
        RequiresParseDetailAspect.b().a(Factory.a(r, this, this));
        return this.m;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this));
        return "AmrSpecificBox[vendor=" + q() + ";decoderVersion=" + m() + ";modeSet=" + p() + ";modeChangePeriod=" + o() + ";framesPerSample=" + n() + "]";
    }
}
