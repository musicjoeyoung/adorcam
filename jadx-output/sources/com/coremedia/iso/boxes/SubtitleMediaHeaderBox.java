package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class SubtitleMediaHeaderBox extends AbstractMediaHeaderBox {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1050q = null;

    static {
        l();
    }

    public SubtitleMediaHeaderBox() {
        super("sthd");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SubtitleMediaHeaderBox.java", SubtitleMediaHeaderBox.class);
        f1050q = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.SubtitleMediaHeaderBox", "", "", "", "java.lang.String"), 30);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 4L;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(f1050q, this, this));
        return "SubtitleMediaHeaderBox";
    }
}
