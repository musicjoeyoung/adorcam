package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import com.xm.adorcam.common.Constants;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class ClassificationBox extends AbstractFullBox {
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
    private String f1020q;
    private int r;
    private String s;
    private String t;

    static {
        l();
    }

    public ClassificationBox() {
        super("clsf");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("ClassificationBox.java", ClassificationBox.class);
        u = factory.a("method-execution", factory.a("1", "getLanguage", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "java.lang.String"), 44);
        v = factory.a("method-execution", factory.a("1", "getClassificationEntity", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "java.lang.String"), 48);
        w = factory.a("method-execution", factory.a("1", "getClassificationTableIndex", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 52);
        x = factory.a("method-execution", factory.a("1", "getClassificationInfo", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "java.lang.String"), 56);
        y = factory.a("method-execution", factory.a("1", "setClassificationEntity", "com.coremedia.iso.boxes.ClassificationBox", "java.lang.String", "classificationEntity", "", "void"), 60);
        z = factory.a("method-execution", factory.a("1", "setClassificationTableIndex", "com.coremedia.iso.boxes.ClassificationBox", GT.Annotations.GT_Object.TYPE.INT, "classificationTableIndex", "", "void"), 64);
        A = factory.a("method-execution", factory.a("1", "setLanguage", "com.coremedia.iso.boxes.ClassificationBox", "java.lang.String", Constants.Intent.LANGUAGE_JSON_KEY, "", "void"), 68);
        B = factory.a("method-execution", factory.a("1", "setClassificationInfo", "com.coremedia.iso.boxes.ClassificationBox", "java.lang.String", "classificationInfo", "", "void"), 72);
        C = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "java.lang.String"), 101);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        this.f1020q = IsoFile.a(bArr);
        this.r = IsoTypeReader.g(byteBuffer);
        this.s = IsoTypeReader.e(byteBuffer);
        this.t = IsoTypeReader.f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.put(IsoFile.a(this.f1020q));
        IsoTypeWriter.a(byteBuffer, this.r);
        IsoTypeWriter.a(byteBuffer, this.s);
        byteBuffer.put(Utf8.a(this.t));
        byteBuffer.put((byte) 0);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return Utf8.b(this.t) + 9;
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(v, this, this));
        return this.f1020q;
    }

    public String n() {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this));
        return this.t;
    }

    public int o() {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this));
        return this.r;
    }

    public String p() {
        RequiresParseDetailAspect.b().a(Factory.a(u, this, this));
        return this.s;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this));
        return "ClassificationBox[language=" + p() + "classificationEntity=" + m() + ";classificationTableIndex=" + o() + ";language=" + p() + ";classificationInfo=" + n() + "]";
    }
}
