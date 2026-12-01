package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class BitRateBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1018q = null;
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private long m;
    private long n;
    private long o;

    static {
        l();
    }

    public BitRateBox() {
        super("btrt");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("BitRateBox.java", BitRateBox.class);
        p = factory.a("method-execution", factory.a("1", "getBufferSizeDb", "com.coremedia.iso.boxes.BitRateBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 74);
        f1018q = factory.a("method-execution", factory.a("1", "setBufferSizeDb", "com.coremedia.iso.boxes.BitRateBox", GT.Annotations.GT_Object.TYPE.LONG, "bufferSizeDb", "", "void"), 82);
        r = factory.a("method-execution", factory.a("1", "getMaxBitrate", "com.coremedia.iso.boxes.BitRateBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 90);
        s = factory.a("method-execution", factory.a("1", "setMaxBitrate", "com.coremedia.iso.boxes.BitRateBox", GT.Annotations.GT_Object.TYPE.LONG, "maxBitrate", "", "void"), 98);
        t = factory.a("method-execution", factory.a("1", "getAvgBitrate", "com.coremedia.iso.boxes.BitRateBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 106);
        u = factory.a("method-execution", factory.a("1", "setAvgBitrate", "com.coremedia.iso.boxes.BitRateBox", GT.Annotations.GT_Object.TYPE.LONG, "avgBitrate", "", "void"), 114);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        this.m = IsoTypeReader.j(byteBuffer);
        this.n = IsoTypeReader.j(byteBuffer);
        this.o = IsoTypeReader.j(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        IsoTypeWriter.a(byteBuffer, this.m);
        IsoTypeWriter.a(byteBuffer, this.n);
        IsoTypeWriter.a(byteBuffer, this.o);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 12L;
    }
}
