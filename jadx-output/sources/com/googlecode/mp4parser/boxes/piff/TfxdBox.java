package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.google.common.base.Ascii;
import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class TfxdBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f1111q;
    public long r;

    static {
        l();
    }

    public TfxdBox() {
        super("uuid");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TfxdBox.java", TfxdBox.class);
        s = factory.a("method-execution", factory.a("1", "getFragmentAbsoluteTime", "com.googlecode.mp4parser.boxes.piff.TfxdBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 79);
        t = factory.a("method-execution", factory.a("1", "getFragmentAbsoluteDuration", "com.googlecode.mp4parser.boxes.piff.TfxdBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 83);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        long j;
        e(byteBuffer);
        if (d() == 1) {
            this.f1111q = IsoTypeReader.l(byteBuffer);
            j = IsoTypeReader.l(byteBuffer);
        } else {
            this.f1111q = IsoTypeReader.j(byteBuffer);
            j = IsoTypeReader.j(byteBuffer);
        }
        this.r = j;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (d() == 1) {
            IsoTypeWriter.c(byteBuffer, this.f1111q);
            IsoTypeWriter.c(byteBuffer, this.r);
        } else {
            IsoTypeWriter.a(byteBuffer, this.f1111q);
            IsoTypeWriter.a(byteBuffer, this.r);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return d() == 1 ? 20 : 12;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public byte[] g() {
        return new byte[]{109, Ascii.GS, -101, 5, 66, -43, 68, -26, -128, -30, Ascii.DC4, Ascii.GS, -81, -9, 87, -78};
    }
}
