package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class BaseMediaInfoAtom extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart G = null;
    private static final /* synthetic */ JoinPoint.StaticPart H = null;
    private static final /* synthetic */ JoinPoint.StaticPart I = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    short f1093q;
    int r;
    int s;
    int t;
    short u;
    short v;

    static {
        l();
    }

    public BaseMediaInfoAtom() {
        super("gmin");
        this.f1093q = (short) 64;
        this.r = 32768;
        this.s = 32768;
        this.t = 32768;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("BaseMediaInfoAtom.java", BaseMediaInfoAtom.class);
        w = factory.a("method-execution", factory.a("1", "getGraphicsMode", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", GT.Annotations.GT_Object.TYPE.SHORT), 54);
        x = factory.a("method-execution", factory.a("1", "setGraphicsMode", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", GT.Annotations.GT_Object.TYPE.SHORT, "graphicsMode", "", "void"), 58);
        G = factory.a("method-execution", factory.a("1", "getReserved", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", GT.Annotations.GT_Object.TYPE.SHORT), 94);
        H = factory.a("method-execution", factory.a("1", "setReserved", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", GT.Annotations.GT_Object.TYPE.SHORT, "reserved", "", "void"), 98);
        I = factory.a("method-execution", factory.a("1", "toString", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "java.lang.String"), 103);
        y = factory.a("method-execution", factory.a("1", "getOpColorR", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 62);
        z = factory.a("method-execution", factory.a("1", "setOpColorR", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", GT.Annotations.GT_Object.TYPE.INT, "opColorR", "", "void"), 66);
        A = factory.a("method-execution", factory.a("1", "getOpColorG", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 70);
        B = factory.a("method-execution", factory.a("1", "setOpColorG", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", GT.Annotations.GT_Object.TYPE.INT, "opColorG", "", "void"), 74);
        C = factory.a("method-execution", factory.a("1", "getOpColorB", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 78);
        D = factory.a("method-execution", factory.a("1", "setOpColorB", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", GT.Annotations.GT_Object.TYPE.INT, "opColorB", "", "void"), 82);
        E = factory.a("method-execution", factory.a("1", "getBalance", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", GT.Annotations.GT_Object.TYPE.SHORT), 86);
        F = factory.a("method-execution", factory.a("1", "setBalance", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", GT.Annotations.GT_Object.TYPE.SHORT, "balance", "", "void"), 90);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1093q = byteBuffer.getShort();
        this.r = IsoTypeReader.g(byteBuffer);
        this.s = IsoTypeReader.g(byteBuffer);
        this.t = IsoTypeReader.g(byteBuffer);
        this.u = byteBuffer.getShort();
        this.v = byteBuffer.getShort();
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        byteBuffer.putShort(this.f1093q);
        IsoTypeWriter.a(byteBuffer, this.r);
        IsoTypeWriter.a(byteBuffer, this.s);
        IsoTypeWriter.a(byteBuffer, this.t);
        byteBuffer.putShort(this.u);
        byteBuffer.putShort(this.v);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 16L;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(I, this, this));
        return "BaseMediaInfoAtom{graphicsMode=" + ((int) this.f1093q) + ", opColorR=" + this.r + ", opColorG=" + this.s + ", opColorB=" + this.t + ", balance=" + ((int) this.u) + ", reserved=" + ((int) this.v) + '}';
    }
}
