package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.util.CastUtils;
import com.xm.sdk.struct.APPToDevS;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class SampleAuxiliaryInformationOffsetsBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<Long> f1042q;
    private String r;
    private String s;

    static {
        l();
    }

    public SampleAuxiliaryInformationOffsetsBox() {
        super("saio");
        this.f1042q = new LinkedList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SampleAuxiliaryInformationOffsetsBox.java", SampleAuxiliaryInformationOffsetsBox.class);
        t = factory.a("method-execution", factory.a("1", "getAuxInfoType", "com.coremedia.iso.boxes.SampleAuxiliaryInformationOffsetsBox", "", "", "", "java.lang.String"), 109);
        u = factory.a("method-execution", factory.a("1", "setAuxInfoType", "com.coremedia.iso.boxes.SampleAuxiliaryInformationOffsetsBox", "java.lang.String", "auxInfoType", "", "void"), 113);
        v = factory.a("method-execution", factory.a("1", "getAuxInfoTypeParameter", "com.coremedia.iso.boxes.SampleAuxiliaryInformationOffsetsBox", "", "", "", "java.lang.String"), 117);
        w = factory.a("method-execution", factory.a("1", "setAuxInfoTypeParameter", "com.coremedia.iso.boxes.SampleAuxiliaryInformationOffsetsBox", "java.lang.String", "auxInfoTypeParameter", "", "void"), 121);
        x = factory.a("method-execution", factory.a("1", "getOffsets", "com.coremedia.iso.boxes.SampleAuxiliaryInformationOffsetsBox", "", "", "", "java.util.List"), 125);
        y = factory.a("method-execution", factory.a("1", "setOffsets", "com.coremedia.iso.boxes.SampleAuxiliaryInformationOffsetsBox", "java.util.List", "offsets", "", "void"), APPToDevS.xMP2P_CMD_SET_VOICE_CODE);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        List<Long> list;
        long jL;
        e(byteBuffer);
        if ((b() & 1) == 1) {
            this.r = IsoTypeReader.a(byteBuffer);
            this.s = IsoTypeReader.a(byteBuffer);
        }
        int iA = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.f1042q.clear();
        for (int i = 0; i < iA; i++) {
            if (d() == 0) {
                list = this.f1042q;
                jL = IsoTypeReader.j(byteBuffer);
            } else {
                list = this.f1042q;
                jL = IsoTypeReader.l(byteBuffer);
            }
            list.add(Long.valueOf(jL));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if ((b() & 1) == 1) {
            byteBuffer.put(IsoFile.a(this.r));
            byteBuffer.put(IsoFile.a(this.s));
        }
        IsoTypeWriter.a(byteBuffer, this.f1042q.size());
        for (Long l : this.f1042q) {
            if (d() == 0) {
                IsoTypeWriter.a(byteBuffer, l.longValue());
            } else {
                IsoTypeWriter.c(byteBuffer, l.longValue());
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (d() == 0 ? this.f1042q.size() * 4 : this.f1042q.size() * 8) + 8 + ((b() & 1) != 1 ? 0 : 8);
    }
}
