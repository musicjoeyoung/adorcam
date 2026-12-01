package com.googlecode.mp4parser.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class AC3SpecificBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart G = null;
    private static final /* synthetic */ JoinPoint.StaticPart H = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;
    int m;
    int n;
    int o;
    int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1086q;
    int r;
    int s;

    static {
        l();
    }

    public AC3SpecificBox() {
        super("dac3");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AC3SpecificBox.java", AC3SpecificBox.class);
        t = factory.a("method-execution", factory.a("1", "getFscod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 55);
        u = factory.a("method-execution", factory.a("1", "setFscod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "fscod", "", "void"), 59);
        D = factory.a("method-execution", factory.a("1", "getBitRateCode", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 95);
        E = factory.a("method-execution", factory.a("1", "setBitRateCode", "com.googlecode.mp4parser.boxes.AC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "bitRateCode", "", "void"), 99);
        F = factory.a("method-execution", factory.a("1", "getReserved", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 103);
        G = factory.a("method-execution", factory.a("1", "setReserved", "com.googlecode.mp4parser.boxes.AC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "reserved", "", "void"), 107);
        H = factory.a("method-execution", factory.a("1", "toString", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "java.lang.String"), 112);
        v = factory.a("method-execution", factory.a("1", "getBsid", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 63);
        w = factory.a("method-execution", factory.a("1", "setBsid", "com.googlecode.mp4parser.boxes.AC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "bsid", "", "void"), 67);
        x = factory.a("method-execution", factory.a("1", "getBsmod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 71);
        y = factory.a("method-execution", factory.a("1", "setBsmod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "bsmod", "", "void"), 75);
        z = factory.a("method-execution", factory.a("1", "getAcmod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 79);
        A = factory.a("method-execution", factory.a("1", "setAcmod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "acmod", "", "void"), 83);
        B = factory.a("method-execution", factory.a("1", "getLfeon", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 87);
        C = factory.a("method-execution", factory.a("1", "setLfeon", "com.googlecode.mp4parser.boxes.AC3SpecificBox", GT.Annotations.GT_Object.TYPE.INT, "lfeon", "", "void"), 91);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.m = bitReaderBuffer.a(2);
        this.n = bitReaderBuffer.a(5);
        this.o = bitReaderBuffer.a(3);
        this.p = bitReaderBuffer.a(3);
        this.f1086q = bitReaderBuffer.a(1);
        this.r = bitReaderBuffer.a(5);
        this.s = bitReaderBuffer.a(5);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.a(this.m, 2);
        bitWriterBuffer.a(this.n, 5);
        bitWriterBuffer.a(this.o, 3);
        bitWriterBuffer.a(this.p, 3);
        bitWriterBuffer.a(this.f1086q, 1);
        bitWriterBuffer.a(this.r, 5);
        bitWriterBuffer.a(this.s, 5);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 3L;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(H, this, this));
        return "AC3SpecificBox{fscod=" + this.m + ", bsid=" + this.n + ", bsmod=" + this.o + ", acmod=" + this.p + ", lfeon=" + this.f1086q + ", bitRateCode=" + this.r + ", reserved=" + this.s + '}';
    }
}
