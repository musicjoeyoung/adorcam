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
public class KeywordsBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1033q;
    private String[] r;

    static {
        l();
    }

    public KeywordsBox() {
        super("kywd");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("KeywordsBox.java", KeywordsBox.class);
        s = factory.a("method-execution", factory.a("1", "getLanguage", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "java.lang.String"), 40);
        t = factory.a("method-execution", factory.a("1", "getKeywords", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "[Ljava.lang.String;"), 44);
        u = factory.a("method-execution", factory.a("1", "setLanguage", "com.coremedia.iso.boxes.KeywordsBox", "java.lang.String", Constants.Intent.LANGUAGE_JSON_KEY, "", "void"), 48);
        v = factory.a("method-execution", factory.a("1", "setKeywords", "com.coremedia.iso.boxes.KeywordsBox", "[Ljava.lang.String;", "keywords", "", "void"), 52);
        w = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "java.lang.String"), 87);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1033q = IsoTypeReader.e(byteBuffer);
        int iM = IsoTypeReader.m(byteBuffer);
        this.r = new String[iM];
        for (int i = 0; i < iM; i++) {
            IsoTypeReader.m(byteBuffer);
            this.r[i] = IsoTypeReader.f(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1033q);
        IsoTypeWriter.d(byteBuffer, this.r.length);
        for (String str : this.r) {
            IsoTypeWriter.d(byteBuffer, Utf8.b(str) + 1);
            byteBuffer.put(Utf8.a(str));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        long jB = 7;
        for (String str : this.r) {
            jB += (long) (Utf8.b(str) + 2);
        }
        return jB;
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(s, this, this));
        return this.f1033q;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this));
        StringBuffer stringBuffer = new StringBuffer("KeywordsBox[language=");
        stringBuffer.append(m());
        for (int i = 0; i < this.r.length; i++) {
            stringBuffer.append(";keyword").append(i).append("=").append(this.r[i]);
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
