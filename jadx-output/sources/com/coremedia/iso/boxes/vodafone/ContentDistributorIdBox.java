package com.coremedia.iso.boxes.vodafone;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class ContentDistributorIdBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1079q;
    private String r;

    static {
        l();
    }

    public ContentDistributorIdBox() {
        super("cdis");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("ContentDistributorIdBox.java", ContentDistributorIdBox.class);
        s = factory.a("method-execution", factory.a("1", "getLanguage", "com.coremedia.iso.boxes.vodafone.ContentDistributorIdBox", "", "", "", "java.lang.String"), 40);
        t = factory.a("method-execution", factory.a("1", "getContentDistributorId", "com.coremedia.iso.boxes.vodafone.ContentDistributorIdBox", "", "", "", "java.lang.String"), 44);
        u = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.vodafone.ContentDistributorIdBox", "", "", "", "java.lang.String"), 68);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1079q = IsoTypeReader.e(byteBuffer);
        this.r = IsoTypeReader.f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1079q);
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
        return this.f1079q;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(u, this, this));
        return "ContentDistributorIdBox[language=" + n() + ";contentDistributorId=" + m() + "]";
    }
}
