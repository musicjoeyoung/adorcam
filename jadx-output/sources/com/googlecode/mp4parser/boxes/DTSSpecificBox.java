package com.googlecode.mp4parser.boxes;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.flyco.tablayout.BuildConfig;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class DTSSpecificBox extends AbstractBox {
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
    private static final /* synthetic */ JoinPoint.StaticPart X = null;
    private static final /* synthetic */ JoinPoint.StaticPart Y = null;
    private static final /* synthetic */ JoinPoint.StaticPart Z = null;
    private static final /* synthetic */ JoinPoint.StaticPart a0 = null;
    private static final /* synthetic */ JoinPoint.StaticPart b0 = null;
    private static final /* synthetic */ JoinPoint.StaticPart c0 = null;
    private static final /* synthetic */ JoinPoint.StaticPart d0 = null;
    private static final /* synthetic */ JoinPoint.StaticPart e0 = null;
    private static final /* synthetic */ JoinPoint.StaticPart f0 = null;
    private static final /* synthetic */ JoinPoint.StaticPart g0 = null;
    private static final /* synthetic */ JoinPoint.StaticPart h0 = null;
    int A;
    int B;
    long m;
    long n;
    long o;
    int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1089q;
    int r;
    int s;
    int t;
    int u;
    int v;
    int w;
    int x;
    int y;
    int z;

    static {
        l();
    }

    public DTSSpecificBox() {
        super("ddts");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("DTSSpecificBox.java", DTSSpecificBox.class);
        C = factory.a("method-execution", factory.a("1", "getAvgBitRate", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 88);
        D = factory.a("method-execution", factory.a("1", "setAvgBitRate", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.LONG, "avgBitRate", "", "void"), 92);
        M = factory.a("method-execution", factory.a("1", "getStreamConstruction", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 128);
        N = factory.a("method-execution", factory.a("1", "setStreamConstruction", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "streamConstruction", "", "void"), 132);
        O = factory.a("method-execution", factory.a("1", "getCoreLFEPresent", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 136);
        P = factory.a("method-execution", factory.a("1", "setCoreLFEPresent", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "coreLFEPresent", "", "void"), 140);
        Q = factory.a("method-execution", factory.a("1", "getCoreLayout", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 144);
        R = factory.a("method-execution", factory.a("1", "setCoreLayout", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "coreLayout", "", "void"), Opcodes.LCMP);
        S = factory.a("method-execution", factory.a("1", "getCoreSize", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 152);
        T = factory.a("method-execution", factory.a("1", "setCoreSize", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "coreSize", "", "void"), 156);
        U = factory.a("method-execution", factory.a("1", "getStereoDownmix", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), Opcodes.IF_ICMPNE);
        V = factory.a("method-execution", factory.a("1", "setStereoDownmix", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "stereoDownmix", "", "void"), 164);
        E = factory.a("method-execution", factory.a("1", "getDTSSamplingFrequency", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 96);
        W = factory.a("method-execution", factory.a("1", "getRepresentationType", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 168);
        X = factory.a("method-execution", factory.a("1", "setRepresentationType", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "representationType", "", "void"), 172);
        Y = factory.a("method-execution", factory.a("1", "getChannelLayout", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), Opcodes.ARETURN);
        Z = factory.a("method-execution", factory.a("1", "setChannelLayout", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "channelLayout", "", "void"), Opcodes.GETFIELD);
        a0 = factory.a("method-execution", factory.a("1", "getMultiAssetFlag", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), Opcodes.INVOKESTATIC);
        b0 = factory.a("method-execution", factory.a("1", "setMultiAssetFlag", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "multiAssetFlag", "", "void"), Opcodes.NEWARRAY);
        c0 = factory.a("method-execution", factory.a("1", "getLBRDurationMod", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), Opcodes.CHECKCAST);
        d0 = factory.a("method-execution", factory.a("1", "setLBRDurationMod", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "LBRDurationMod", "", "void"), 196);
        e0 = factory.a("method-execution", factory.a("1", "getReserved", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 200);
        f0 = factory.a("method-execution", factory.a("1", "setReserved", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "reserved", "", "void"), 204);
        F = factory.a("method-execution", factory.a("1", "setDTSSamplingFrequency", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.LONG, "DTSSamplingFrequency", "", "void"), 100);
        g0 = factory.a("method-execution", factory.a("1", "getReservedBoxPresent", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 208);
        h0 = factory.a("method-execution", factory.a("1", "setReservedBoxPresent", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "reservedBoxPresent", "", "void"), BuildConfig.VERSION_CODE);
        G = factory.a("method-execution", factory.a("1", "getMaxBitRate", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 104);
        H = factory.a("method-execution", factory.a("1", "setMaxBitRate", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.LONG, "maxBitRate", "", "void"), 108);
        I = factory.a("method-execution", factory.a("1", "getPcmSampleDepth", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 112);
        J = factory.a("method-execution", factory.a("1", "setPcmSampleDepth", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "pcmSampleDepth", "", "void"), 116);
        K = factory.a("method-execution", factory.a("1", "getFrameDuration", "com.googlecode.mp4parser.boxes.DTSSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 120);
        L = factory.a("method-execution", factory.a("1", "setFrameDuration", "com.googlecode.mp4parser.boxes.DTSSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "frameDuration", "", "void"), 124);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        this.m = IsoTypeReader.j(byteBuffer);
        this.n = IsoTypeReader.j(byteBuffer);
        this.o = IsoTypeReader.j(byteBuffer);
        this.p = IsoTypeReader.m(byteBuffer);
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.f1089q = bitReaderBuffer.a(2);
        this.r = bitReaderBuffer.a(5);
        this.s = bitReaderBuffer.a(1);
        this.t = bitReaderBuffer.a(6);
        this.u = bitReaderBuffer.a(14);
        this.v = bitReaderBuffer.a(1);
        this.w = bitReaderBuffer.a(3);
        this.x = bitReaderBuffer.a(16);
        this.y = bitReaderBuffer.a(1);
        this.z = bitReaderBuffer.a(1);
        this.A = bitReaderBuffer.a(1);
        this.B = bitReaderBuffer.a(5);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        IsoTypeWriter.a(byteBuffer, this.m);
        IsoTypeWriter.a(byteBuffer, this.n);
        IsoTypeWriter.a(byteBuffer, this.o);
        IsoTypeWriter.d(byteBuffer, this.p);
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.a(this.f1089q, 2);
        bitWriterBuffer.a(this.r, 5);
        bitWriterBuffer.a(this.s, 1);
        bitWriterBuffer.a(this.t, 6);
        bitWriterBuffer.a(this.u, 14);
        bitWriterBuffer.a(this.v, 1);
        bitWriterBuffer.a(this.w, 3);
        bitWriterBuffer.a(this.x, 16);
        bitWriterBuffer.a(this.y, 1);
        bitWriterBuffer.a(this.z, 1);
        bitWriterBuffer.a(this.A, 1);
        bitWriterBuffer.a(this.B, 5);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 20L;
    }
}
