package com.coremedia.iso.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class AppleLosslessSpecificBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart G = null;
    private static final /* synthetic */ JoinPoint.StaticPart H = null;
    private static final /* synthetic */ JoinPoint.StaticPart I = null;
    private static final /* synthetic */ JoinPoint.StaticPart J = null;
    private static final /* synthetic */ JoinPoint.StaticPart K = null;
    private static final /* synthetic */ JoinPoint.StaticPart L = null;
    private static final /* synthetic */ JoinPoint.StaticPart M = null;
    private static final /* synthetic */ JoinPoint.StaticPart N = null;
    private static final /* synthetic */ JoinPoint.StaticPart O = null;
    private static final /* synthetic */ JoinPoint.StaticPart P = null;
    private static final /* synthetic */ JoinPoint.StaticPart Q = null;
    private static final /* synthetic */ JoinPoint.StaticPart R = null;
    private static final /* synthetic */ JoinPoint.StaticPart S = null;
    private static final /* synthetic */ JoinPoint.StaticPart T = null;
    private static final /* synthetic */ JoinPoint.StaticPart U = null;
    private static final /* synthetic */ JoinPoint.StaticPart V = null;
    private static final /* synthetic */ JoinPoint.StaticPart W = null;
    private long A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1059q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private long y;
    private long z;

    static {
        l();
    }

    public AppleLosslessSpecificBox() {
        super("alac");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AppleLosslessSpecificBox.java", AppleLosslessSpecificBox.class);
        B = factory.a("method-execution", factory.a("1", "getMaxSamplePerFrame", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 34);
        C = factory.a("method-execution", factory.a("1", "setMaxSamplePerFrame", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "maxSamplePerFrame", "", "void"), 38);
        L = factory.a("method-execution", factory.a("1", "getKModifier", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 74);
        M = factory.a("method-execution", factory.a("1", "setKModifier", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "kModifier", "", "void"), 78);
        N = factory.a("method-execution", factory.a("1", "getChannels", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 82);
        O = factory.a("method-execution", factory.a("1", "setChannels", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "channels", "", "void"), 86);
        P = factory.a("method-execution", factory.a("1", "getUnknown2", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 90);
        Q = factory.a("method-execution", factory.a("1", "setUnknown2", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "unknown2", "", "void"), 94);
        R = factory.a("method-execution", factory.a("1", "getMaxCodedFrameSize", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 98);
        S = factory.a("method-execution", factory.a("1", "setMaxCodedFrameSize", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "maxCodedFrameSize", "", "void"), 102);
        T = factory.a("method-execution", factory.a("1", "getBitRate", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 106);
        U = factory.a("method-execution", factory.a("1", "setBitRate", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "bitRate", "", "void"), 110);
        D = factory.a("method-execution", factory.a("1", "getUnknown1", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 42);
        V = factory.a("method-execution", factory.a("1", "getSampleRate", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 114);
        W = factory.a("method-execution", factory.a("1", "setSampleRate", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "sampleRate", "", "void"), 118);
        E = factory.a("method-execution", factory.a("1", "setUnknown1", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "unknown1", "", "void"), 46);
        F = factory.a("method-execution", factory.a("1", "getSampleSize", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 50);
        G = factory.a("method-execution", factory.a("1", "setSampleSize", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "sampleSize", "", "void"), 54);
        H = factory.a("method-execution", factory.a("1", "getHistoryMult", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 58);
        I = factory.a("method-execution", factory.a("1", "setHistoryMult", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "historyMult", "", "void"), 62);
        J = factory.a("method-execution", factory.a("1", "getInitialHistory", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 66);
        K = factory.a("method-execution", factory.a("1", "setInitialHistory", "com.coremedia.iso.boxes.apple.AppleLosslessSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "initialHistory", "", "void"), 70);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1059q = IsoTypeReader.j(byteBuffer);
        this.r = IsoTypeReader.m(byteBuffer);
        this.s = IsoTypeReader.m(byteBuffer);
        this.t = IsoTypeReader.m(byteBuffer);
        this.u = IsoTypeReader.m(byteBuffer);
        this.v = IsoTypeReader.m(byteBuffer);
        this.w = IsoTypeReader.m(byteBuffer);
        this.x = IsoTypeReader.g(byteBuffer);
        this.y = IsoTypeReader.j(byteBuffer);
        this.z = IsoTypeReader.j(byteBuffer);
        this.A = IsoTypeReader.j(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1059q);
        IsoTypeWriter.d(byteBuffer, this.r);
        IsoTypeWriter.d(byteBuffer, this.s);
        IsoTypeWriter.d(byteBuffer, this.t);
        IsoTypeWriter.d(byteBuffer, this.u);
        IsoTypeWriter.d(byteBuffer, this.v);
        IsoTypeWriter.d(byteBuffer, this.w);
        IsoTypeWriter.a(byteBuffer, this.x);
        IsoTypeWriter.a(byteBuffer, this.y);
        IsoTypeWriter.a(byteBuffer, this.z);
        IsoTypeWriter.a(byteBuffer, this.A);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 28L;
    }
}
