package com.googlecode.mp4parser;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.FullBox;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import com.gsls.gt.GT;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.Conversions;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractFullBox extends AbstractBox implements FullBox {
    private static final /* synthetic */ JoinPoint.StaticPart o = null;
    private static final /* synthetic */ JoinPoint.StaticPart p = null;
    private int m;
    private int n;

    static {
        l();
    }

    protected AbstractFullBox(String str) {
        super(str);
    }

    protected AbstractFullBox(String str, byte[] bArr) {
        super(str, bArr);
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AbstractFullBox.java", AbstractFullBox.class);
        o = factory.a("method-execution", factory.a("1", "setVersion", "com.googlecode.mp4parser.AbstractFullBox", GT.Annotations.GT_Object.TYPE.INT, Constants.VERSION, "", "void"), 51);
        p = factory.a("method-execution", factory.a("1", "setFlags", "com.googlecode.mp4parser.AbstractFullBox", GT.Annotations.GT_Object.TYPE.INT, "flags", "", "void"), 64);
    }

    public void a(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(p, this, this, Conversions.a(i)));
        this.n = i;
    }

    @Override // com.coremedia.iso.boxes.FullBox
    @DoNotParseDetail
    public int b() {
        if (!this.d) {
            j();
        }
        return this.n;
    }

    public void b(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(o, this, this, Conversions.a(i)));
        this.m = i;
    }

    @Override // com.coremedia.iso.boxes.FullBox
    @DoNotParseDetail
    public int d() {
        if (!this.d) {
            j();
        }
        return this.m;
    }

    protected final long e(ByteBuffer byteBuffer) {
        this.m = IsoTypeReader.m(byteBuffer);
        this.n = IsoTypeReader.i(byteBuffer);
        return 4L;
    }

    protected final void f(ByteBuffer byteBuffer) {
        IsoTypeWriter.d(byteBuffer, this.m);
        IsoTypeWriter.c(byteBuffer, this.n);
    }
}
