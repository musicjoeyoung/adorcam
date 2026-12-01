package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class SchemeTypeBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    String f1047q;
    long r;
    String s;

    static {
        l();
    }

    public SchemeTypeBox() {
        super("schm");
        this.f1047q = "    ";
        this.s = null;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SchemeTypeBox.java", SchemeTypeBox.class);
        t = factory.a("method-execution", factory.a("1", "getSchemeType", "com.coremedia.iso.boxes.SchemeTypeBox", "", "", "", "java.lang.String"), 44);
        u = factory.a("method-execution", factory.a("1", "getSchemeVersion", "com.coremedia.iso.boxes.SchemeTypeBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 48);
        v = factory.a("method-execution", factory.a("1", "getSchemeUri", "com.coremedia.iso.boxes.SchemeTypeBox", "", "", "", "java.lang.String"), 52);
        w = factory.a("method-execution", factory.a("1", "setSchemeType", "com.coremedia.iso.boxes.SchemeTypeBox", "java.lang.String", "schemeType", "", "void"), 56);
        x = factory.a("method-execution", factory.a("1", "setSchemeVersion", "com.coremedia.iso.boxes.SchemeTypeBox", GT.Annotations.GT_Object.TYPE.INT, "schemeVersion", "", "void"), 61);
        y = factory.a("method-execution", factory.a("1", "setSchemeUri", "com.coremedia.iso.boxes.SchemeTypeBox", "java.lang.String", "schemeUri", "", "void"), 65);
        z = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.SchemeTypeBox", "", "", "", "java.lang.String"), 93);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1047q = IsoTypeReader.a(byteBuffer);
        this.r = IsoTypeReader.j(byteBuffer);
        if ((b() & 1) == 1) {
            this.s = IsoTypeReader.f(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        byteBuffer.put(IsoFile.a(this.f1047q));
        IsoTypeWriter.a(byteBuffer, this.r);
        if ((b() & 1) == 1) {
            byteBuffer.put(Utf8.a(this.s));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return ((b() & 1) == 1 ? Utf8.b(this.s) + 1 : 0) + 12;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this));
        return "Schema Type Box[schemeUri=" + this.s + "; schemeType=" + this.f1047q + "; schemeVersion=" + this.s + "; ]";
    }
}
