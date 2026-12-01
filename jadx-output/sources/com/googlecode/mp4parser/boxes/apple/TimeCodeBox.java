package com.googlecode.mp4parser.boxes.apple;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.sampleentry.SampleEntry;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import com.xm.sdk.struct.APPToDevS;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class TimeCodeBox extends AbstractBox implements SampleEntry {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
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
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;
    int m;
    int n;
    int o;
    int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1098q;
    long r;
    int s;
    byte[] t;

    static {
        l();
    }

    public TimeCodeBox() {
        super("tmcd");
        this.t = new byte[0];
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TimeCodeBox.java", TimeCodeBox.class);
        u = factory.a("method-execution", factory.a("1", "getDataReferenceIndex", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 81);
        v = factory.a("method-execution", factory.a("1", "setDataReferenceIndex", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", GT.Annotations.GT_Object.TYPE.INT, "dataReferenceIndex", "", "void"), 85);
        E = factory.a("method-execution", factory.a("1", "setReserved1", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", GT.Annotations.GT_Object.TYPE.INT, "reserved1", "", "void"), APPToDevS.xMP2P_CMD_GET_DSP_STATUS);
        F = factory.a("method-execution", factory.a("1", "getReserved2", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 134);
        G = factory.a("method-execution", factory.a("1", "setReserved2", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", GT.Annotations.GT_Object.TYPE.INT, "reserved2", "", "void"), 138);
        H = factory.a("method-execution", factory.a("1", "getFlags", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 142);
        I = factory.a("method-execution", factory.a("1", "setFlags", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", GT.Annotations.GT_Object.TYPE.LONG, "flags", "", "void"), 146);
        J = factory.a("method-execution", factory.a("1", "getRest", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "[B"), 150);
        K = factory.a("method-execution", factory.a("1", "setRest", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "[B", "rest", "", "void"), Opcodes.IFNE);
        w = factory.a("method-execution", factory.a("1", "toString", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", "java.lang.String"), 91);
        x = factory.a("method-execution", factory.a("1", "getTimeScale", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 102);
        y = factory.a("method-execution", factory.a("1", "setTimeScale", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", GT.Annotations.GT_Object.TYPE.INT, "timeScale", "", "void"), 106);
        z = factory.a("method-execution", factory.a("1", "getFrameDuration", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 110);
        A = factory.a("method-execution", factory.a("1", "setFrameDuration", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", GT.Annotations.GT_Object.TYPE.INT, "frameDuration", "", "void"), 114);
        B = factory.a("method-execution", factory.a("1", "getNumberOfFrames", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 118);
        C = factory.a("method-execution", factory.a("1", "setNumberOfFrames", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", GT.Annotations.GT_Object.TYPE.INT, "numberOfFrames", "", "void"), 122);
        D = factory.a("method-execution", factory.a("1", "getReserved1", "com.googlecode.mp4parser.boxes.apple.TimeCodeBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 126);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void a(ByteBuffer byteBuffer) {
        byteBuffer.position(6);
        this.s = IsoTypeReader.g(byteBuffer);
        this.p = byteBuffer.getInt();
        this.r = IsoTypeReader.j(byteBuffer);
        this.m = byteBuffer.getInt();
        this.n = byteBuffer.getInt();
        this.o = IsoTypeReader.m(byteBuffer);
        this.f1098q = IsoTypeReader.i(byteBuffer);
        byte[] bArr = new byte[byteBuffer.remaining()];
        this.t = bArr;
        byteBuffer.get(bArr);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.put(new byte[6]);
        IsoTypeWriter.a(byteBuffer, this.s);
        byteBuffer.putInt(this.p);
        IsoTypeWriter.a(byteBuffer, this.r);
        byteBuffer.putInt(this.m);
        byteBuffer.putInt(this.n);
        IsoTypeWriter.d(byteBuffer, this.o);
        IsoTypeWriter.c(byteBuffer, this.f1098q);
        byteBuffer.put(this.t);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return this.t.length + 28;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this));
        return "TimeCodeBox{timeScale=" + this.m + ", frameDuration=" + this.n + ", numberOfFrames=" + this.o + ", reserved1=" + this.p + ", reserved2=" + this.f1098q + ", flags=" + this.r + '}';
    }
}
