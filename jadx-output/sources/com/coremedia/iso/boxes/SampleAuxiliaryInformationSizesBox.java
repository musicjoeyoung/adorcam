package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import com.gsls.gt.GT;
import com.xm.sdk.struct.APPToDevS;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class SampleAuxiliaryInformationSizesBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1043q;
    private List<Short> r;
    private int s;
    private String t;
    private String u;

    static {
        l();
    }

    public SampleAuxiliaryInformationSizesBox() {
        super("saiz");
        this.r = new LinkedList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SampleAuxiliaryInformationSizesBox.java", SampleAuxiliaryInformationSizesBox.class);
        v = factory.a("method-execution", factory.a("1", "getAuxInfoType", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"), 98);
        w = factory.a("method-execution", factory.a("1", "setAuxInfoType", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "java.lang.String", "auxInfoType", "", "void"), 102);
        F = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"), 140);
        x = factory.a("method-execution", factory.a("1", "getAuxInfoTypeParameter", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"), 106);
        y = factory.a("method-execution", factory.a("1", "setAuxInfoTypeParameter", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "java.lang.String", "auxInfoTypeParameter", "", "void"), 110);
        z = factory.a("method-execution", factory.a("1", "getDefaultSampleInfoSize", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 114);
        A = factory.a("method-execution", factory.a("1", "setDefaultSampleInfoSize", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", GT.Annotations.GT_Object.TYPE.INT, "defaultSampleInfoSize", "", "void"), 118);
        B = factory.a("method-execution", factory.a("1", "getSampleInfoSizes", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "", "", "", "java.util.List"), 123);
        C = factory.a("method-execution", factory.a("1", "setSampleInfoSizes", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "java.util.List", "sampleInfoSizes", "", "void"), 127);
        D = factory.a("method-execution", factory.a("1", "getSampleCount", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), APPToDevS.xMP2P_CMD_SET_CHARGE_MODE);
        E = factory.a("method-execution", factory.a("1", "setSampleCount", "com.coremedia.iso.boxes.SampleAuxiliaryInformationSizesBox", GT.Annotations.GT_Object.TYPE.INT, "sampleCount", "", "void"), 135);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        if ((b() & 1) == 1) {
            this.t = IsoTypeReader.a(byteBuffer);
            this.u = IsoTypeReader.a(byteBuffer);
        }
        this.f1043q = (short) IsoTypeReader.m(byteBuffer);
        this.s = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.r.clear();
        if (this.f1043q == 0) {
            for (int i = 0; i < this.s; i++) {
                this.r.add(Short.valueOf((short) IsoTypeReader.m(byteBuffer)));
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if ((b() & 1) == 1) {
            byteBuffer.put(IsoFile.a(this.t));
            byteBuffer.put(IsoFile.a(this.u));
        }
        IsoTypeWriter.d(byteBuffer, this.f1043q);
        if (this.f1043q != 0) {
            IsoTypeWriter.a(byteBuffer, this.s);
            return;
        }
        IsoTypeWriter.a(byteBuffer, this.r.size());
        Iterator<Short> it = this.r.iterator();
        while (it.hasNext()) {
            IsoTypeWriter.d(byteBuffer, it.next().shortValue());
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return ((b() & 1) == 1 ? 12 : 4) + 5 + (this.f1043q == 0 ? this.r.size() : 0);
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(F, this, this));
        return "SampleAuxiliaryInformationSizesBox{defaultSampleInfoSize=" + this.f1043q + ", sampleCount=" + this.s + ", auxInfoType='" + this.t + "', auxInfoTypeParameter='" + this.u + "'}";
    }
}
