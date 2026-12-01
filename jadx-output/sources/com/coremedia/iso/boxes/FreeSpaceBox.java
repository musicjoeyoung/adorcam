package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class FreeSpaceBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart n = null;
    private static final /* synthetic */ JoinPoint.StaticPart o = null;
    private static final /* synthetic */ JoinPoint.StaticPart p = null;
    byte[] m;

    static {
        l();
    }

    public FreeSpaceBox() {
        super("skip");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("FreeSpaceBox.java", FreeSpaceBox.class);
        n = factory.a("method-execution", factory.a("1", "setData", "com.coremedia.iso.boxes.FreeSpaceBox", "[B", "data", "", "void"), 42);
        o = factory.a("method-execution", factory.a("1", "getData", "com.coremedia.iso.boxes.FreeSpaceBox", "", "", "", "[B"), 46);
        p = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.FreeSpaceBox", "", "", "", "java.lang.String"), 61);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        this.m = bArr;
        byteBuffer.get(bArr);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.put(this.m);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return this.m.length;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(p, this, this));
        return "FreeSpaceBox[size=" + this.m.length + ";type=" + c() + "]";
    }
}
