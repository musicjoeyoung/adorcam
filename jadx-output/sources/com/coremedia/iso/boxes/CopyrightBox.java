package com.coremedia.iso.boxes;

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
public class CopyrightBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1023q;
    private String r;

    static {
        l();
    }

    public CopyrightBox() {
        super("cprt");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("CopyrightBox.java", CopyrightBox.class);
        s = factory.a("method-execution", factory.a("1", "getLanguage", "com.coremedia.iso.boxes.CopyrightBox", "", "", "", "java.lang.String"), 46);
        t = factory.a("method-execution", factory.a("1", "getCopyright", "com.coremedia.iso.boxes.CopyrightBox", "", "", "", "java.lang.String"), 50);
        u = factory.a("method-execution", factory.a("1", "setLanguage", "com.coremedia.iso.boxes.CopyrightBox", "java.lang.String", Constants.Intent.LANGUAGE_JSON_KEY, "", "void"), 54);
        v = factory.a("method-execution", factory.a("1", "setCopyright", "com.coremedia.iso.boxes.CopyrightBox", "java.lang.String", "copyright", "", "void"), 58);
        w = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.CopyrightBox", "", "", "", "java.lang.String"), 81);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1023q = IsoTypeReader.e(byteBuffer);
        this.r = IsoTypeReader.f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1023q);
        byteBuffer.put(Utf8.a(this.r));
        byteBuffer.put((byte) 0);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return Utf8.b(this.r) + 7;
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return this.r;
    }

    public String n() {
        RequiresParseDetailAspect.b().a(Factory.a(s, this, this));
        return this.f1023q;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this));
        return "CopyrightBox[language=" + n() + ";copyright=" + m() + "]";
    }
}
