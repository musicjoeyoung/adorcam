package com.coremedia.iso.boxes;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.DateHelper;
import com.googlecode.mp4parser.util.Matrix;
import com.gsls.gt.GT;
import com.xm.adorcam.common.Constants;
import java.nio.ByteBuffer;
import java.util.Date;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.Conversions;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class MovieHeaderBox extends AbstractFullBox {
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
    private int A;
    private int B;
    private int C;
    private int D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Date f1035q;
    private Date r;
    private long s;
    private long t;
    private double u;
    private float v;
    private Matrix w;
    private long x;
    private int y;
    private int z;

    static {
        l();
    }

    public MovieHeaderBox() {
        super("mvhd");
        this.u = 1.0d;
        this.v = 1.0f;
        this.w = Matrix.j;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("MovieHeaderBox.java", MovieHeaderBox.class);
        E = factory.a("method-execution", factory.a("1", "getCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", "java.util.Date"), 63);
        F = factory.a("method-execution", factory.a("1", "getModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", "java.util.Date"), 67);
        O = factory.a("method-execution", factory.a("1", "setModificationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "modificationTime", "", "void"), Constants.Config.ADD_FRAGMENT_TO_DEVICEINFO_ACTIVITY_RESULT_CODE_203);
        P = factory.a("method-execution", factory.a("1", "setTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "timescale", "", "void"), 211);
        Q = factory.a("method-execution", factory.a("1", "setDuration", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, TypedValues.TransitionType.S_DURATION, "", "void"), 215);
        R = factory.a("method-execution", factory.a("1", "setRate", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.DOUBLE, "rate", "", "void"), 222);
        S = factory.a("method-execution", factory.a("1", "setVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "float", "volume", "", "void"), 226);
        T = factory.a("method-execution", factory.a("1", "setMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "com.googlecode.mp4parser.util.Matrix", "matrix", "", "void"), 230);
        U = factory.a("method-execution", factory.a("1", "setNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "nextTrackId", "", "void"), 234);
        V = factory.a("method-execution", factory.a("1", "getPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 238);
        W = factory.a("method-execution", factory.a("1", "setPreviewTime", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "previewTime", "", "void"), 242);
        X = factory.a("method-execution", factory.a("1", "getPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 246);
        G = factory.a("method-execution", factory.a("1", "getTimescale", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 71);
        Y = factory.a("method-execution", factory.a("1", "setPreviewDuration", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "previewDuration", "", "void"), 250);
        Z = factory.a("method-execution", factory.a("1", "getPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 254);
        a0 = factory.a("method-execution", factory.a("1", "setPosterTime", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "posterTime", "", "void"), 258);
        b0 = factory.a("method-execution", factory.a("1", "getSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 262);
        c0 = factory.a("method-execution", factory.a("1", "setSelectionTime", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "selectionTime", "", "void"), 266);
        d0 = factory.a("method-execution", factory.a("1", "getSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 270);
        e0 = factory.a("method-execution", factory.a("1", "setSelectionDuration", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "selectionDuration", "", "void"), 274);
        f0 = factory.a("method-execution", factory.a("1", "getCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 278);
        g0 = factory.a("method-execution", factory.a("1", "setCurrentTime", "com.coremedia.iso.boxes.MovieHeaderBox", GT.Annotations.GT_Object.TYPE.INT, "currentTime", "", "void"), 282);
        H = factory.a("method-execution", factory.a("1", "getDuration", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 75);
        I = factory.a("method-execution", factory.a("1", "getRate", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.DOUBLE), 79);
        J = factory.a("method-execution", factory.a("1", "getVolume", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", "float"), 83);
        K = factory.a("method-execution", factory.a("1", "getMatrix", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", "com.googlecode.mp4parser.util.Matrix"), 87);
        L = factory.a("method-execution", factory.a("1", "getNextTrackId", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 91);
        M = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.MovieHeaderBox", "", "", "", "java.lang.String"), 139);
        N = factory.a("method-execution", factory.a("1", "setCreationTime", "com.coremedia.iso.boxes.MovieHeaderBox", "java.util.Date", "creationTime", "", "void"), 195);
    }

    public void a(long j) {
        RequiresParseDetailAspect.b().a(Factory.a(Q, this, this, Conversions.a(j)));
        this.t = j;
        if (j >= 4294967296L) {
            b(1);
        }
    }

    public void a(Matrix matrix) {
        RequiresParseDetailAspect.b().a(Factory.a(T, this, this, matrix));
        this.w = matrix;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        long j;
        e(byteBuffer);
        if (d() == 1) {
            this.f1035q = DateHelper.a(IsoTypeReader.l(byteBuffer));
            this.r = DateHelper.a(IsoTypeReader.l(byteBuffer));
            this.s = IsoTypeReader.j(byteBuffer);
            j = IsoTypeReader.l(byteBuffer);
        } else {
            this.f1035q = DateHelper.a(IsoTypeReader.j(byteBuffer));
            this.r = DateHelper.a(IsoTypeReader.j(byteBuffer));
            this.s = IsoTypeReader.j(byteBuffer);
            j = IsoTypeReader.j(byteBuffer);
        }
        this.t = j;
        this.u = IsoTypeReader.c(byteBuffer);
        this.v = IsoTypeReader.d(byteBuffer);
        IsoTypeReader.g(byteBuffer);
        IsoTypeReader.j(byteBuffer);
        IsoTypeReader.j(byteBuffer);
        this.w = Matrix.a(byteBuffer);
        this.y = byteBuffer.getInt();
        this.z = byteBuffer.getInt();
        this.A = byteBuffer.getInt();
        this.B = byteBuffer.getInt();
        this.C = byteBuffer.getInt();
        this.D = byteBuffer.getInt();
        this.x = IsoTypeReader.j(byteBuffer);
    }

    public void a(Date date) {
        RequiresParseDetailAspect.b().a(Factory.a(N, this, this, date));
        this.f1035q = date;
        if (DateHelper.a(date) >= 4294967296L) {
            b(1);
        }
    }

    public void b(long j) {
        RequiresParseDetailAspect.b().a(Factory.a(U, this, this, Conversions.a(j)));
        this.x = j;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (d() == 1) {
            IsoTypeWriter.c(byteBuffer, DateHelper.a(this.f1035q));
            IsoTypeWriter.c(byteBuffer, DateHelper.a(this.r));
            IsoTypeWriter.a(byteBuffer, this.s);
            IsoTypeWriter.c(byteBuffer, this.t);
        } else {
            IsoTypeWriter.a(byteBuffer, DateHelper.a(this.f1035q));
            IsoTypeWriter.a(byteBuffer, DateHelper.a(this.r));
            IsoTypeWriter.a(byteBuffer, this.s);
            IsoTypeWriter.a(byteBuffer, this.t);
        }
        IsoTypeWriter.b(byteBuffer, this.u);
        IsoTypeWriter.c(byteBuffer, this.v);
        IsoTypeWriter.a(byteBuffer, 0);
        IsoTypeWriter.a(byteBuffer, 0L);
        IsoTypeWriter.a(byteBuffer, 0L);
        this.w.b(byteBuffer);
        byteBuffer.putInt(this.y);
        byteBuffer.putInt(this.z);
        byteBuffer.putInt(this.A);
        byteBuffer.putInt(this.B);
        byteBuffer.putInt(this.C);
        byteBuffer.putInt(this.D);
        IsoTypeWriter.a(byteBuffer, this.x);
    }

    public void b(Date date) {
        RequiresParseDetailAspect.b().a(Factory.a(O, this, this, date));
        this.r = date;
        if (DateHelper.a(date) >= 4294967296L) {
            b(1);
        }
    }

    public void c(long j) {
        RequiresParseDetailAspect.b().a(Factory.a(P, this, this, Conversions.a(j)));
        this.s = j;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (d() == 1 ? 32L : 20L) + 80;
    }

    public Date m() {
        RequiresParseDetailAspect.b().a(Factory.a(E, this, this));
        return this.f1035q;
    }

    public long n() {
        RequiresParseDetailAspect.b().a(Factory.a(H, this, this));
        return this.t;
    }

    public Date o() {
        RequiresParseDetailAspect.b().a(Factory.a(F, this, this));
        return this.r;
    }

    public long p() {
        RequiresParseDetailAspect.b().a(Factory.a(L, this, this));
        return this.x;
    }

    public double q() {
        RequiresParseDetailAspect.b().a(Factory.a(I, this, this));
        return this.u;
    }

    public long r() {
        RequiresParseDetailAspect.b().a(Factory.a(G, this, this));
        return this.s;
    }

    public float s() {
        RequiresParseDetailAspect.b().a(Factory.a(J, this, this));
        return this.v;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(M, this, this));
        return "MovieHeaderBox[creationTime=" + m() + ";modificationTime=" + o() + ";timescale=" + r() + ";duration=" + n() + ";rate=" + q() + ";volume=" + s() + ";matrix=" + this.w + ";nextTrackId=" + p() + "]";
    }
}
