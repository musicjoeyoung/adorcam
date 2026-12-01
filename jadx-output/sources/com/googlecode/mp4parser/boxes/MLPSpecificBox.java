package com.googlecode.mp4parser.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class MLPSpecificBox extends AbstractBox {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1091q = null;
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    int m;
    int n;
    int o;
    int p;

    static {
        l();
    }

    public MLPSpecificBox() {
        super("dmlp");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("MLPSpecificBox.java", MLPSpecificBox.class);
        f1091q = factory.a("method-execution", factory.a("1", "getFormat_info", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 49);
        r = factory.a("method-execution", factory.a("1", "setFormat_info", "com.googlecode.mp4parser.boxes.MLPSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "format_info", "", "void"), 53);
        s = factory.a("method-execution", factory.a("1", "getPeak_data_rate", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 57);
        t = factory.a("method-execution", factory.a("1", "setPeak_data_rate", "com.googlecode.mp4parser.boxes.MLPSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "peak_data_rate", "", "void"), 61);
        u = factory.a("method-execution", factory.a("1", "getReserved", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 65);
        v = factory.a("method-execution", factory.a("1", "setReserved", "com.googlecode.mp4parser.boxes.MLPSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "reserved", "", "void"), 69);
        w = factory.a("method-execution", factory.a("1", "getReserved2", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 73);
        x = factory.a("method-execution", factory.a("1", "setReserved2", "com.googlecode.mp4parser.boxes.MLPSpecificBox", GT.Annotations.GT_Object.TYPE.INT, "reserved2", "", "void"), 77);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.m = bitReaderBuffer.a(32);
        this.n = bitReaderBuffer.a(15);
        this.o = bitReaderBuffer.a(1);
        this.p = bitReaderBuffer.a(32);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.a(this.m, 32);
        bitWriterBuffer.a(this.n, 15);
        bitWriterBuffer.a(this.o, 1);
        bitWriterBuffer.a(this.p, 32);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 10L;
    }
}
