package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class VideoMediaHeaderBox extends AbstractMediaHeaderBox {
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1055q;
    private int[] r;

    static {
        l();
    }

    public VideoMediaHeaderBox() {
        super("vmhd");
        this.f1055q = 0;
        this.r = new int[3];
        a(1);
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("VideoMediaHeaderBox.java", VideoMediaHeaderBox.class);
        s = factory.a("method-execution", factory.a("1", "getGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 39);
        t = factory.a("method-execution", factory.a("1", "getOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "", "[I"), 43);
        u = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "", "", "", "java.lang.String"), 71);
        v = factory.a("method-execution", factory.a("1", "setOpcolor", "com.coremedia.iso.boxes.VideoMediaHeaderBox", "[I", "opcolor", "", "void"), 75);
        w = factory.a("method-execution", factory.a("1", "setGraphicsmode", "com.coremedia.iso.boxes.VideoMediaHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "graphicsmode", "", "void"), 79);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1055q = IsoTypeReader.g(byteBuffer);
        this.r = new int[3];
        for (int i = 0; i < 3; i++) {
            this.r[i] = IsoTypeReader.g(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1055q);
        for (int i : this.r) {
            IsoTypeWriter.a(byteBuffer, i);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 12L;
    }

    public int m() {
        RequiresParseDetailAspect.b().a(Factory.a(s, this, this));
        return this.f1055q;
    }

    public int[] n() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return this.r;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(u, this, this));
        return "VideoMediaHeaderBox[graphicsmode=" + m() + ";opcolor0=" + n()[0] + ";opcolor1=" + n()[1] + ";opcolor2=" + n()[2] + "]";
    }
}
