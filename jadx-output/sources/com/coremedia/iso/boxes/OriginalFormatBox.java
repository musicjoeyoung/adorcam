package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class OriginalFormatBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart n = null;
    private static final /* synthetic */ JoinPoint.StaticPart o = null;
    private static final /* synthetic */ JoinPoint.StaticPart p = null;
    private String m;

    static {
        l();
    }

    public OriginalFormatBox() {
        super("frma");
        this.m = "    ";
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("OriginalFormatBox.java", OriginalFormatBox.class);
        n = factory.a("method-execution", factory.a("1", "getDataFormat", "com.coremedia.iso.boxes.OriginalFormatBox", "", "", "", "java.lang.String"), 42);
        o = factory.a("method-execution", factory.a("1", "setDataFormat", "com.coremedia.iso.boxes.OriginalFormatBox", "java.lang.String", "dataFormat", "", "void"), 47);
        p = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.OriginalFormatBox", "", "", "", "java.lang.String"), 67);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        this.m = IsoTypeReader.a(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.put(IsoFile.a(this.m));
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 4L;
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(n, this, this));
        return this.m;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(p, this, this));
        return "OriginalFormatBox[dataFormat=" + m() + "]";
    }
}
