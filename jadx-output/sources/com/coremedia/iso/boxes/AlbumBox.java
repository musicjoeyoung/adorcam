package com.coremedia.iso.boxes;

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
public class AlbumBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1016q;
    private String r;
    private int s;

    static {
        l();
    }

    public AlbumBox() {
        super("albm");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AlbumBox.java", AlbumBox.class);
        t = factory.a("method-execution", factory.a("1", "getLanguage", "com.coremedia.iso.boxes.AlbumBox", "", "", "", "java.lang.String"), 51);
        u = factory.a("method-execution", factory.a("1", "getAlbumTitle", "com.coremedia.iso.boxes.AlbumBox", "", "", "", "java.lang.String"), 55);
        v = factory.a("method-execution", factory.a("1", "getTrackNumber", "com.coremedia.iso.boxes.AlbumBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 59);
        w = factory.a("method-execution", factory.a("1", "setLanguage", "com.coremedia.iso.boxes.AlbumBox", "java.lang.String", Constants.Intent.LANGUAGE_JSON_KEY, "", "void"), 63);
        x = factory.a("method-execution", factory.a("1", "setAlbumTitle", "com.coremedia.iso.boxes.AlbumBox", "java.lang.String", "albumTitle", "", "void"), 67);
        y = factory.a("method-execution", factory.a("1", "setTrackNumber", "com.coremedia.iso.boxes.AlbumBox", GT.Annotations.GT_Object.TYPE.INT, "trackNumber", "", "void"), 71);
        z = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.AlbumBox", "", "", "", "java.lang.String"), 103);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1016q = IsoTypeReader.e(byteBuffer);
        this.r = IsoTypeReader.f(byteBuffer);
        this.s = byteBuffer.remaining() > 0 ? IsoTypeReader.m(byteBuffer) : -1;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1016q);
        byteBuffer.put(Utf8.a(this.r));
        byteBuffer.put((byte) 0);
        int i = this.s;
        if (i != -1) {
            IsoTypeWriter.d(byteBuffer, i);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return Utf8.b(this.r) + 7 + (this.s == -1 ? 0 : 1);
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(u, this, this));
        return this.r;
    }

    public String n() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return this.f1016q;
    }

    public int o() {
        RequiresParseDetailAspect.b().a(Factory.a(v, this, this));
        return this.s;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this));
        StringBuilder sb = new StringBuilder("AlbumBox[language=");
        sb.append(n());
        sb.append(";albumTitle=");
        sb.append(m());
        if (this.s >= 0) {
            sb.append(";trackNumber=");
            sb.append(o());
        }
        sb.append("]");
        return sb.toString();
    }
}
