package com.coremedia.iso.boxes;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.DateHelper;
import com.gsls.gt.GT;
import com.xm.adorcam.common.Constants;
import java.nio.ByteBuffer;
import java.util.Date;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.Conversions;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class MediaHeaderBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Date f1034q;
    private Date r;
    private long s;
    private long t;
    private String u;

    static {
        l();
    }

    public MediaHeaderBox() {
        super("mdhd");
        this.f1034q = new Date();
        this.r = new Date();
        this.u = "eng";
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("MediaHeaderBox.java", MediaHeaderBox.class);
        v = factory.a("method-execution", factory.a("1", "getCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "", "java.util.Date"), 46);
        w = factory.a("method-execution", factory.a("1", "getModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "", "java.util.Date"), 50);
        F = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "", "java.lang.String"), 118);
        x = factory.a("method-execution", factory.a("1", "getTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 54);
        y = factory.a("method-execution", factory.a("1", "getDuration", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 58);
        z = factory.a("method-execution", factory.a("1", "getLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "", "", "", "java.lang.String"), 62);
        A = factory.a("method-execution", factory.a("1", "setCreationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "creationTime", "", "void"), 79);
        B = factory.a("method-execution", factory.a("1", "setModificationTime", "com.coremedia.iso.boxes.MediaHeaderBox", "java.util.Date", "modificationTime", "", "void"), 83);
        C = factory.a("method-execution", factory.a("1", "setTimescale", "com.coremedia.iso.boxes.MediaHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "timescale", "", "void"), 87);
        D = factory.a("method-execution", factory.a("1", "setDuration", "com.coremedia.iso.boxes.MediaHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, TypedValues.TransitionType.S_DURATION, "", "void"), 91);
        E = factory.a("method-execution", factory.a("1", "setLanguage", "com.coremedia.iso.boxes.MediaHeaderBox", "java.lang.String", Constants.Intent.LANGUAGE_JSON_KEY, "", "void"), 95);
    }

    public void a(long j) {
        RequiresParseDetailAspect.b().a(Factory.a(D, this, this, Conversions.a(j)));
        this.t = j;
    }

    public void a(String str) {
        RequiresParseDetailAspect.b().a(Factory.a(E, this, this, str));
        this.u = str;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        long j;
        e(byteBuffer);
        if (d() == 1) {
            this.f1034q = DateHelper.a(IsoTypeReader.l(byteBuffer));
            this.r = DateHelper.a(IsoTypeReader.l(byteBuffer));
            this.s = IsoTypeReader.j(byteBuffer);
            j = IsoTypeReader.l(byteBuffer);
        } else {
            this.f1034q = DateHelper.a(IsoTypeReader.j(byteBuffer));
            this.r = DateHelper.a(IsoTypeReader.j(byteBuffer));
            this.s = IsoTypeReader.j(byteBuffer);
            j = IsoTypeReader.j(byteBuffer);
        }
        this.t = j;
        this.u = IsoTypeReader.e(byteBuffer);
        IsoTypeReader.g(byteBuffer);
    }

    public void a(Date date) {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this, date));
        this.f1034q = date;
    }

    public void b(long j) {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this, Conversions.a(j)));
        this.s = j;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (d() == 1) {
            IsoTypeWriter.c(byteBuffer, DateHelper.a(this.f1034q));
            IsoTypeWriter.c(byteBuffer, DateHelper.a(this.r));
            IsoTypeWriter.a(byteBuffer, this.s);
            IsoTypeWriter.c(byteBuffer, this.t);
        } else {
            IsoTypeWriter.a(byteBuffer, DateHelper.a(this.f1034q));
            IsoTypeWriter.a(byteBuffer, DateHelper.a(this.r));
            IsoTypeWriter.a(byteBuffer, this.s);
            IsoTypeWriter.a(byteBuffer, this.t);
        }
        IsoTypeWriter.a(byteBuffer, this.u);
        IsoTypeWriter.a(byteBuffer, 0);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (d() == 1 ? 32L : 20L) + 4;
    }

    public Date m() {
        RequiresParseDetailAspect.b().a(Factory.a(v, this, this));
        return this.f1034q;
    }

    public long n() {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this));
        return this.t;
    }

    public String o() {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this));
        return this.u;
    }

    public Date p() {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this));
        return this.r;
    }

    public long q() {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this));
        return this.s;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(F, this, this));
        return "MediaHeaderBox[creationTime=" + m() + ";modificationTime=" + p() + ";timescale=" + q() + ";duration=" + n() + ";language=" + o() + "]";
    }
}
