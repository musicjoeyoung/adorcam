package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class SoundMediaHeaderBox extends AbstractMediaHeaderBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f1048q;

    static {
        l();
    }

    public SoundMediaHeaderBox() {
        super("smhd");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SoundMediaHeaderBox.java", SoundMediaHeaderBox.class);
        r = factory.a("method-execution", factory.a("1", "getBalance", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "", "float"), 36);
        s = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.SoundMediaHeaderBox", "", "", "", "java.lang.String"), 58);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1048q = IsoTypeReader.d(byteBuffer);
        IsoTypeReader.g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.c(byteBuffer, this.f1048q);
        IsoTypeWriter.a(byteBuffer, 0);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 8L;
    }

    public float m() {
        RequiresParseDetailAspect.b().a(Factory.a(r, this, this));
        return this.f1048q;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(s, this, this));
        return "SoundMediaHeaderBox[balance=" + m() + "]";
    }
}
