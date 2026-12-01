package com.coremedia.iso.boxes.vodafone;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class LyricsUriBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1081q;

    static {
        l();
    }

    public LyricsUriBox() {
        super("lrcu");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("LyricsUriBox.java", LyricsUriBox.class);
        r = factory.a("method-execution", factory.a("1", "getLyricsUri", "com.coremedia.iso.boxes.vodafone.LyricsUriBox", "", "", "", "java.lang.String"), 39);
        s = factory.a("method-execution", factory.a("1", "setLyricsUri", "com.coremedia.iso.boxes.vodafone.LyricsUriBox", "java.lang.String", "lyricsUri", "", "void"), 43);
        t = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.vodafone.LyricsUriBox", "", "", "", "java.lang.String"), 64);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1081q = IsoTypeReader.f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        byteBuffer.put(Utf8.a(this.f1081q));
        byteBuffer.put((byte) 0);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return Utf8.b(this.f1081q) + 5;
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(r, this, this));
        return this.f1081q;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return "LyricsUriBox[lyricsUri=" + m() + "]";
    }
}
