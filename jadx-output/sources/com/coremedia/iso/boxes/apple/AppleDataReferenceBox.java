package com.coremedia.iso.boxes.apple;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.util.CastUtils;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class AppleDataReferenceBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1058q;
    private String r;
    private String s;

    static {
        l();
    }

    public AppleDataReferenceBox() {
        super("rdrf");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AppleDataReferenceBox.java", AppleDataReferenceBox.class);
        t = factory.a("method-execution", factory.a("1", "getDataReferenceSize", "com.coremedia.iso.boxes.apple.AppleDataReferenceBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 63);
        u = factory.a("method-execution", factory.a("1", "getDataReferenceType", "com.coremedia.iso.boxes.apple.AppleDataReferenceBox", "", "", "", "java.lang.String"), 67);
        v = factory.a("method-execution", factory.a("1", "getDataReference", "com.coremedia.iso.boxes.apple.AppleDataReferenceBox", "", "", "", "java.lang.String"), 71);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.r = IsoTypeReader.a(byteBuffer);
        int iA = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.f1058q = iA;
        this.s = IsoTypeReader.a(byteBuffer, iA);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        byteBuffer.put(IsoFile.a(this.r));
        IsoTypeWriter.a(byteBuffer, this.f1058q);
        byteBuffer.put(Utf8.a(this.s));
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return this.f1058q + 12;
    }
}
