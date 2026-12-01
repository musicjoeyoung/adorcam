package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class TrackExtendsBox extends AbstractFullBox {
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
    private long f1065q;
    private long r;
    private long s;
    private long t;
    private SampleFlags u;

    static {
        l();
    }

    public TrackExtendsBox() {
        super("trex");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrackExtendsBox.java", TrackExtendsBox.class);
        v = factory.a("method-execution", factory.a("1", "getTrackId", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 72);
        w = factory.a("method-execution", factory.a("1", "getDefaultSampleDescriptionIndex", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 76);
        F = factory.a("method-execution", factory.a("1", "setDefaultSampleFlags", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "com.coremedia.iso.boxes.fragment.SampleFlags", "defaultSampleFlags", "", "void"), 112);
        x = factory.a("method-execution", factory.a("1", "getDefaultSampleDuration", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 80);
        y = factory.a("method-execution", factory.a("1", "getDefaultSampleSize", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 84);
        z = factory.a("method-execution", factory.a("1", "getDefaultSampleFlags", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", "com.coremedia.iso.boxes.fragment.SampleFlags"), 88);
        A = factory.a("method-execution", factory.a("1", "getDefaultSampleFlagsStr", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", "java.lang.String"), 92);
        B = factory.a("method-execution", factory.a("1", "setTrackId", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", GT.Annotations.GT_Object.TYPE.LONG, "trackId", "", "void"), 96);
        C = factory.a("method-execution", factory.a("1", "setDefaultSampleDescriptionIndex", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", GT.Annotations.GT_Object.TYPE.LONG, "defaultSampleDescriptionIndex", "", "void"), 100);
        D = factory.a("method-execution", factory.a("1", "setDefaultSampleDuration", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", GT.Annotations.GT_Object.TYPE.LONG, "defaultSampleDuration", "", "void"), 104);
        E = factory.a("method-execution", factory.a("1", "setDefaultSampleSize", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", GT.Annotations.GT_Object.TYPE.LONG, "defaultSampleSize", "", "void"), 108);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1065q = IsoTypeReader.j(byteBuffer);
        this.r = IsoTypeReader.j(byteBuffer);
        this.s = IsoTypeReader.j(byteBuffer);
        this.t = IsoTypeReader.j(byteBuffer);
        this.u = new SampleFlags(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1065q);
        IsoTypeWriter.a(byteBuffer, this.r);
        IsoTypeWriter.a(byteBuffer, this.s);
        IsoTypeWriter.a(byteBuffer, this.t);
        this.u.a(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 24L;
    }

    public long m() {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this));
        return this.s;
    }

    public SampleFlags n() {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this));
        return this.u;
    }

    public long o() {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this));
        return this.t;
    }

    public long p() {
        RequiresParseDetailAspect.b().a(Factory.a(v, this, this));
        return this.f1065q;
    }
}
