package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.xm.adorcam.common.Constants;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class RatingBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1040q;
    private String r;
    private String s;
    private String t;

    static {
        l();
    }

    public RatingBox() {
        super("rtng");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("RatingBox.java", RatingBox.class);
        u = factory.a("method-execution", factory.a("1", "setRatingEntity", "com.coremedia.iso.boxes.RatingBox", "java.lang.String", "ratingEntity", "", "void"), 46);
        v = factory.a("method-execution", factory.a("1", "setRatingCriteria", "com.coremedia.iso.boxes.RatingBox", "java.lang.String", "ratingCriteria", "", "void"), 50);
        w = factory.a("method-execution", factory.a("1", "setLanguage", "com.coremedia.iso.boxes.RatingBox", "java.lang.String", Constants.Intent.LANGUAGE_JSON_KEY, "", "void"), 54);
        x = factory.a("method-execution", factory.a("1", "setRatingInfo", "com.coremedia.iso.boxes.RatingBox", "java.lang.String", "ratingInfo", "", "void"), 58);
        y = factory.a("method-execution", factory.a("1", "getLanguage", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 62);
        z = factory.a("method-execution", factory.a("1", "getRatingEntity", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 73);
        A = factory.a("method-execution", factory.a("1", "getRatingCriteria", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 83);
        B = factory.a("method-execution", factory.a("1", "getRatingInfo", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 87);
        C = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 115);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1040q = IsoTypeReader.a(byteBuffer);
        this.r = IsoTypeReader.a(byteBuffer);
        this.s = IsoTypeReader.e(byteBuffer);
        this.t = IsoTypeReader.f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        byteBuffer.put(IsoFile.a(this.f1040q));
        byteBuffer.put(IsoFile.a(this.r));
        IsoTypeWriter.a(byteBuffer, this.s);
        byteBuffer.put(Utf8.a(this.t));
        byteBuffer.put((byte) 0);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return Utf8.b(this.t) + 15;
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this));
        return this.s;
    }

    public String n() {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this));
        return this.r;
    }

    public String o() {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this));
        return this.f1040q;
    }

    public String p() {
        RequiresParseDetailAspect.b().a(Factory.a(B, this, this));
        return this.t;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this));
        return "RatingBox[language=" + m() + "ratingEntity=" + o() + ";ratingCriteria=" + n() + ";language=" + m() + ";ratingInfo=" + p() + "]";
    }
}
