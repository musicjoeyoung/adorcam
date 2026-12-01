package com.coremedia.iso.boxes;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.DateHelper;
import com.googlecode.mp4parser.util.Matrix;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import java.util.Date;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.Conversions;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class TrackHeaderBox extends AbstractFullBox {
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

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Date f1054q;
    private Date r;
    private long s;
    private long t;
    private int u;
    private int v;
    private float w;
    private Matrix x;
    private double y;
    private double z;

    static {
        l();
    }

    public TrackHeaderBox() {
        super("tkhd");
        this.x = Matrix.j;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrackHeaderBox.java", TrackHeaderBox.class);
        A = factory.a("method-execution", factory.a("1", "getCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "java.util.Date"), 60);
        B = factory.a("method-execution", factory.a("1", "getModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "java.util.Date"), 64);
        K = factory.a("method-execution", factory.a("1", "getContent", "com.coremedia.iso.boxes.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"), 138);
        L = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "java.lang.String"), Opcodes.IF_ACMPNE);
        M = factory.a("method-execution", factory.a("1", "setCreationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "creationTime", "", "void"), Opcodes.CHECKCAST);
        N = factory.a("method-execution", factory.a("1", "setModificationTime", "com.coremedia.iso.boxes.TrackHeaderBox", "java.util.Date", "modificationTime", "", "void"), Opcodes.IFNONNULL);
        O = factory.a("method-execution", factory.a("1", "setTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "trackId", "", "void"), 207);
        P = factory.a("method-execution", factory.a("1", "setDuration", "com.coremedia.iso.boxes.TrackHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, TypedValues.TransitionType.S_DURATION, "", "void"), 211);
        Q = factory.a("method-execution", factory.a("1", "setLayer", "com.coremedia.iso.boxes.TrackHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "layer", "", "void"), 218);
        R = factory.a("method-execution", factory.a("1", "setAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "alternateGroup", "", "void"), 222);
        S = factory.a("method-execution", factory.a("1", "setVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "float", "volume", "", "void"), 226);
        T = factory.a("method-execution", factory.a("1", "setMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "", "void"), 230);
        C = factory.a("method-execution", factory.a("1", "getTrackId", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 68);
        U = factory.a("method-execution", factory.a("1", "setWidth", "com.coremedia.iso.boxes.TrackHeaderBox", GT.Annotations.GT_Object.TYPE.DOUBLE, "width", "", "void"), 234);
        V = factory.a("method-execution", factory.a("1", "setHeight", "com.coremedia.iso.boxes.TrackHeaderBox", GT.Annotations.GT_Object.TYPE.DOUBLE, "height", "", "void"), 238);
        W = factory.a("method-execution", factory.a("1", "isEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "boolean"), 243);
        X = factory.a("method-execution", factory.a("1", "isInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "boolean"), 247);
        Y = factory.a("method-execution", factory.a("1", "isInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "boolean"), 251);
        Z = factory.a("method-execution", factory.a("1", "isInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "boolean"), 255);
        a0 = factory.a("method-execution", factory.a("1", "setEnabled", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "enabled", "", "void"), 259);
        b0 = factory.a("method-execution", factory.a("1", "setInMovie", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inMovie", "", "void"), 267);
        c0 = factory.a("method-execution", factory.a("1", "setInPreview", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPreview", "", "void"), 275);
        d0 = factory.a("method-execution", factory.a("1", "setInPoster", "com.coremedia.iso.boxes.TrackHeaderBox", "boolean", "inPoster", "", "void"), 283);
        D = factory.a("method-execution", factory.a("1", "getDuration", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 72);
        E = factory.a("method-execution", factory.a("1", "getLayer", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 76);
        F = factory.a("method-execution", factory.a("1", "getAlternateGroup", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 80);
        G = factory.a("method-execution", factory.a("1", "getVolume", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "float"), 84);
        H = factory.a("method-execution", factory.a("1", "getMatrix", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", "com.googlecode.mp4parser.util.Matrix"), 88);
        I = factory.a("method-execution", factory.a("1", "getWidth", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.DOUBLE), 92);
        J = factory.a("method-execution", factory.a("1", "getHeight", "com.coremedia.iso.boxes.TrackHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.DOUBLE), 96);
    }

    public void a(double d) {
        RequiresParseDetailAspect.b().a(Factory.a(V, this, this, Conversions.a(d)));
        this.z = d;
    }

    public void a(float f) {
        RequiresParseDetailAspect.b().a(Factory.a(S, this, this, Conversions.a(f)));
        this.w = f;
    }

    public void a(long j) {
        RequiresParseDetailAspect.b().a(Factory.a(P, this, this, Conversions.a(j)));
        this.t = j;
        if (j >= 4294967296L) {
            a(1);
        }
    }

    public void a(Matrix matrix) {
        RequiresParseDetailAspect.b().a(Factory.a(T, this, this, matrix));
        this.x = matrix;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        long j;
        e(byteBuffer);
        if (d() == 1) {
            this.f1054q = DateHelper.a(IsoTypeReader.l(byteBuffer));
            this.r = DateHelper.a(IsoTypeReader.l(byteBuffer));
            this.s = IsoTypeReader.j(byteBuffer);
            IsoTypeReader.j(byteBuffer);
            j = IsoTypeReader.l(byteBuffer);
        } else {
            this.f1054q = DateHelper.a(IsoTypeReader.j(byteBuffer));
            this.r = DateHelper.a(IsoTypeReader.j(byteBuffer));
            this.s = IsoTypeReader.j(byteBuffer);
            IsoTypeReader.j(byteBuffer);
            j = IsoTypeReader.j(byteBuffer);
        }
        this.t = j;
        IsoTypeReader.j(byteBuffer);
        IsoTypeReader.j(byteBuffer);
        this.u = IsoTypeReader.g(byteBuffer);
        this.v = IsoTypeReader.g(byteBuffer);
        this.w = IsoTypeReader.d(byteBuffer);
        IsoTypeReader.g(byteBuffer);
        this.x = Matrix.a(byteBuffer);
        this.y = IsoTypeReader.c(byteBuffer);
        this.z = IsoTypeReader.c(byteBuffer);
    }

    public void a(Date date) {
        RequiresParseDetailAspect.b().a(Factory.a(M, this, this, date));
        this.f1054q = date;
        if (DateHelper.a(date) >= 4294967296L) {
            b(1);
        }
    }

    public void a(boolean z) {
        RequiresParseDetailAspect.b().a(Factory.a(a0, this, this, Conversions.a(z)));
        a(z ? b() | 1 : b() & (-2));
    }

    public void b(double d) {
        RequiresParseDetailAspect.b().a(Factory.a(U, this, this, Conversions.a(d)));
        this.y = d;
    }

    public void b(long j) {
        RequiresParseDetailAspect.b().a(Factory.a(O, this, this, Conversions.a(j)));
        this.s = j;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void b(ByteBuffer byteBuffer) {
        RequiresParseDetailAspect.b().a(Factory.a(K, this, this, byteBuffer));
        f(byteBuffer);
        if (d() == 1) {
            IsoTypeWriter.c(byteBuffer, DateHelper.a(this.f1054q));
            IsoTypeWriter.c(byteBuffer, DateHelper.a(this.r));
            IsoTypeWriter.a(byteBuffer, this.s);
            IsoTypeWriter.a(byteBuffer, 0L);
            IsoTypeWriter.c(byteBuffer, this.t);
        } else {
            IsoTypeWriter.a(byteBuffer, DateHelper.a(this.f1054q));
            IsoTypeWriter.a(byteBuffer, DateHelper.a(this.r));
            IsoTypeWriter.a(byteBuffer, this.s);
            IsoTypeWriter.a(byteBuffer, 0L);
            IsoTypeWriter.a(byteBuffer, this.t);
        }
        IsoTypeWriter.a(byteBuffer, 0L);
        IsoTypeWriter.a(byteBuffer, 0L);
        IsoTypeWriter.a(byteBuffer, this.u);
        IsoTypeWriter.a(byteBuffer, this.v);
        IsoTypeWriter.c(byteBuffer, this.w);
        IsoTypeWriter.a(byteBuffer, 0);
        this.x.b(byteBuffer);
        IsoTypeWriter.b(byteBuffer, this.y);
        IsoTypeWriter.b(byteBuffer, this.z);
    }

    public void b(Date date) {
        RequiresParseDetailAspect.b().a(Factory.a(N, this, this, date));
        this.r = date;
        if (DateHelper.a(date) >= 4294967296L) {
            b(1);
        }
    }

    public void b(boolean z) {
        RequiresParseDetailAspect.b().a(Factory.a(b0, this, this, Conversions.a(z)));
        a(z ? b() | 2 : b() & (-3));
    }

    public void c(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(R, this, this, Conversions.a(i)));
        this.v = i;
    }

    public void c(boolean z) {
        RequiresParseDetailAspect.b().a(Factory.a(d0, this, this, Conversions.a(z)));
        a(z ? b() | 8 : b() & (-9));
    }

    public void d(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(Q, this, this, Conversions.a(i)));
        this.u = i;
    }

    public void d(boolean z) {
        RequiresParseDetailAspect.b().a(Factory.a(c0, this, this, Conversions.a(z)));
        a(z ? b() | 4 : b() & (-5));
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (d() == 1 ? 36L : 24L) + 60;
    }

    public int m() {
        RequiresParseDetailAspect.b().a(Factory.a(F, this, this));
        return this.v;
    }

    public Date n() {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this));
        return this.f1054q;
    }

    public long o() {
        RequiresParseDetailAspect.b().a(Factory.a(D, this, this));
        return this.t;
    }

    public double p() {
        RequiresParseDetailAspect.b().a(Factory.a(J, this, this));
        return this.z;
    }

    public int q() {
        RequiresParseDetailAspect.b().a(Factory.a(E, this, this));
        return this.u;
    }

    public Matrix r() {
        RequiresParseDetailAspect.b().a(Factory.a(H, this, this));
        return this.x;
    }

    public Date s() {
        RequiresParseDetailAspect.b().a(Factory.a(B, this, this));
        return this.r;
    }

    public long t() {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this));
        return this.s;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(L, this, this));
        return "TrackHeaderBox[creationTime=" + n() + ";modificationTime=" + s() + ";trackId=" + t() + ";duration=" + o() + ";layer=" + q() + ";alternateGroup=" + m() + ";volume=" + u() + ";matrix=" + this.x + ";width=" + v() + ";height=" + p() + "]";
    }

    public float u() {
        RequiresParseDetailAspect.b().a(Factory.a(G, this, this));
        return this.w;
    }

    public double v() {
        RequiresParseDetailAspect.b().a(Factory.a(I, this, this));
        return this.y;
    }
}
