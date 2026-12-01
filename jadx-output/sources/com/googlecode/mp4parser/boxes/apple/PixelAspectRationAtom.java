package com.googlecode.mp4parser.boxes.apple;

import com.googlecode.mp4parser.AbstractBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class PixelAspectRationAtom extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart o = null;
    private static final /* synthetic */ JoinPoint.StaticPart p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1096q = null;
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private int m;
    private int n;

    static {
        l();
    }

    public PixelAspectRationAtom() {
        super("pasp");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("PixelAspectRationAtom.java", PixelAspectRationAtom.class);
        o = factory.a("method-execution", factory.a("1", "gethSpacing", "com.googlecode.mp4parser.boxes.apple.PixelAspectRationAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 35);
        p = factory.a("method-execution", factory.a("1", "sethSpacing", "com.googlecode.mp4parser.boxes.apple.PixelAspectRationAtom", GT.Annotations.GT_Object.TYPE.INT, "hSpacing", "", "void"), 39);
        f1096q = factory.a("method-execution", factory.a("1", "getvSpacing", "com.googlecode.mp4parser.boxes.apple.PixelAspectRationAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 43);
        r = factory.a("method-execution", factory.a("1", "setvSpacing", "com.googlecode.mp4parser.boxes.apple.PixelAspectRationAtom", GT.Annotations.GT_Object.TYPE.INT, "vSpacing", "", "void"), 47);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void a(ByteBuffer byteBuffer) {
        this.m = byteBuffer.getInt();
        this.n = byteBuffer.getInt();
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.m);
        byteBuffer.putInt(this.n);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 8L;
    }
}
