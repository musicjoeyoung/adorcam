package com.coremedia.iso.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class AppleDataRateBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1057q;

    static {
        l();
    }

    public AppleDataRateBox() {
        super("rmdr");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AppleDataRateBox.java", AppleDataRateBox.class);
        r = factory.a("method-execution", factory.a("1", "getDataRate", "com.coremedia.iso.boxes.apple.AppleDataRateBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 53);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1057q = IsoTypeReader.j(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1057q);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 8L;
    }
}
