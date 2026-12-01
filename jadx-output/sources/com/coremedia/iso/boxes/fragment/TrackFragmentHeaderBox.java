package com.coremedia.iso.boxes.fragment;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import com.xm.sdk.struct.APPToDevS;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class TrackFragmentHeaderBox extends AbstractFullBox {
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
    private static final /* synthetic */ JoinPoint.StaticPart L = null;
    private static final /* synthetic */ JoinPoint.StaticPart M = null;
    private static final /* synthetic */ JoinPoint.StaticPart N = null;
    private static final /* synthetic */ JoinPoint.StaticPart O = null;
    private static final /* synthetic */ JoinPoint.StaticPart P = null;
    private static final /* synthetic */ JoinPoint.StaticPart Q = null;
    private static final /* synthetic */ JoinPoint.StaticPart R = null;
    private static final /* synthetic */ JoinPoint.StaticPart S = null;
    private static final /* synthetic */ JoinPoint.StaticPart T = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1067q;
    private long r;
    private long s;
    private long t;
    private long u;
    private SampleFlags v;
    private boolean w;
    private boolean x;

    static {
        l();
    }

    public TrackFragmentHeaderBox() {
        super("tfhd");
        this.r = -1L;
        this.t = -1L;
        this.u = -1L;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrackFragmentHeaderBox.java", TrackFragmentHeaderBox.class);
        y = factory.a("method-execution", factory.a("1", "hasBaseDataOffset", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "boolean"), 126);
        z = factory.a("method-execution", factory.a("1", "hasSampleDescriptionIndex", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "boolean"), APPToDevS.xMP2P_CMD_GET_DSP_STATUS);
        I = factory.a("method-execution", factory.a("1", "getDefaultSampleFlags", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "com.coremedia.iso.boxes.fragment.SampleFlags"), Opcodes.IF_ACMPNE);
        J = factory.a("method-execution", factory.a("1", "isDurationIsEmpty", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "boolean"), 170);
        K = factory.a("method-execution", factory.a("1", "isDefaultBaseIsMoof", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "boolean"), 174);
        L = factory.a("method-execution", factory.a("1", "setTrackId", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "trackId", "", "void"), Opcodes.GETSTATIC);
        M = factory.a("method-execution", factory.a("1", "setBaseDataOffset", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "baseDataOffset", "", "void"), Opcodes.INVOKEVIRTUAL);
        N = factory.a("method-execution", factory.a("1", "setSampleDescriptionIndex", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "sampleDescriptionIndex", "", "void"), 191);
        O = factory.a("method-execution", factory.a("1", "setDefaultSampleDuration", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "defaultSampleDuration", "", "void"), 200);
        P = factory.a("method-execution", factory.a("1", "setDefaultSampleSize", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "defaultSampleSize", "", "void"), 205);
        Q = factory.a("method-execution", factory.a("1", "setDefaultSampleFlags", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "com.coremedia.iso.boxes.fragment.SampleFlags", "defaultSampleFlags", "", "void"), 210);
        R = factory.a("method-execution", factory.a("1", "setDurationIsEmpty", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "boolean", "durationIsEmpty", "", "void"), 215);
        A = factory.a("method-execution", factory.a("1", "hasDefaultSampleDuration", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "boolean"), 134);
        S = factory.a("method-execution", factory.a("1", "setDefaultBaseIsMoof", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "boolean", "defaultBaseIsMoof", "", "void"), 220);
        T = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "java.lang.String"), 226);
        B = factory.a("method-execution", factory.a("1", "hasDefaultSampleSize", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "boolean"), 138);
        C = factory.a("method-execution", factory.a("1", "hasDefaultSampleFlags", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", "boolean"), 142);
        D = factory.a("method-execution", factory.a("1", "getTrackId", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 146);
        E = factory.a("method-execution", factory.a("1", "getBaseDataOffset", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 150);
        F = factory.a("method-execution", factory.a("1", "getSampleDescriptionIndex", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), Opcodes.IFNE);
        G = factory.a("method-execution", factory.a("1", "getDefaultSampleDuration", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), Opcodes.IFLE);
        H = factory.a("method-execution", factory.a("1", "getDefaultSampleSize", "com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), Opcodes.IF_ICMPGE);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1067q = IsoTypeReader.j(byteBuffer);
        if ((b() & 1) == 1) {
            this.r = IsoTypeReader.l(byteBuffer);
        }
        if ((b() & 2) == 2) {
            this.s = IsoTypeReader.j(byteBuffer);
        }
        if ((b() & 8) == 8) {
            this.t = IsoTypeReader.j(byteBuffer);
        }
        if ((b() & 16) == 16) {
            this.u = IsoTypeReader.j(byteBuffer);
        }
        if ((b() & 32) == 32) {
            this.v = new SampleFlags(byteBuffer);
        }
        if ((b() & 65536) == 65536) {
            this.w = true;
        }
        if ((b() & 131072) == 131072) {
            this.x = true;
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1067q);
        if ((b() & 1) == 1) {
            IsoTypeWriter.c(byteBuffer, m());
        }
        if ((b() & 2) == 2) {
            IsoTypeWriter.a(byteBuffer, q());
        }
        if ((b() & 8) == 8) {
            IsoTypeWriter.a(byteBuffer, n());
        }
        if ((b() & 16) == 16) {
            IsoTypeWriter.a(byteBuffer, p());
        }
        if ((b() & 32) == 32) {
            this.v.a(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        int iB = b();
        long j = (iB & 1) == 1 ? 16L : 8L;
        if ((iB & 2) == 2) {
            j += 4;
        }
        if ((iB & 8) == 8) {
            j += 4;
        }
        if ((iB & 16) == 16) {
            j += 4;
        }
        return (iB & 32) == 32 ? j + 4 : j;
    }

    public long m() {
        RequiresParseDetailAspect.b().a(Factory.a(E, this, this));
        return this.r;
    }

    public long n() {
        RequiresParseDetailAspect.b().a(Factory.a(G, this, this));
        return this.t;
    }

    public SampleFlags o() {
        RequiresParseDetailAspect.b().a(Factory.a(I, this, this));
        return this.v;
    }

    public long p() {
        RequiresParseDetailAspect.b().a(Factory.a(H, this, this));
        return this.u;
    }

    public long q() {
        RequiresParseDetailAspect.b().a(Factory.a(F, this, this));
        return this.s;
    }

    public long r() {
        RequiresParseDetailAspect.b().a(Factory.a(D, this, this));
        return this.f1067q;
    }

    public boolean s() {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this));
        return (b() & 1) != 0;
    }

    public boolean t() {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this));
        return (b() & 8) != 0;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(T, this, this));
        return "TrackFragmentHeaderBox{trackId=" + this.f1067q + ", baseDataOffset=" + this.r + ", sampleDescriptionIndex=" + this.s + ", defaultSampleDuration=" + this.t + ", defaultSampleSize=" + this.u + ", defaultSampleFlags=" + this.v + ", durationIsEmpty=" + this.w + ", defaultBaseIsMoof=" + this.x + '}';
    }

    public boolean u() {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this));
        return (b() & 32) != 0;
    }

    public boolean v() {
        RequiresParseDetailAspect.b().a(Factory.a(B, this, this));
        return (b() & 16) != 0;
    }
}
