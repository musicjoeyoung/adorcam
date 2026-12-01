package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class SampleGroupDescriptionBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1108q;
    private int r;
    private List<GroupEntry> s;
    private int t;

    static {
        l();
    }

    public SampleGroupDescriptionBox() {
        super("sgpd");
        this.s = new LinkedList();
    }

    private GroupEntry a(ByteBuffer byteBuffer, String str) {
        GroupEntry temporalLevelEntry;
        if ("roll".equals(str)) {
            temporalLevelEntry = new RollRecoveryEntry();
        } else if ("rash".equals(str)) {
            temporalLevelEntry = new RateShareEntry();
        } else if ("seig".equals(str)) {
            temporalLevelEntry = new CencSampleEncryptionInformationGroupEntry();
        } else if ("rap ".equals(str)) {
            temporalLevelEntry = new VisualRandomAccessEntry();
        } else {
            temporalLevelEntry = "tele".equals(str) ? new TemporalLevelEntry() : new UnknownEntry();
        }
        temporalLevelEntry.a(byteBuffer);
        return temporalLevelEntry;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("SampleGroupDescriptionBox.java", SampleGroupDescriptionBox.class);
        u = factory.a("method-execution", factory.a("1", "getGroupingType", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", "java.lang.String"), 135);
        v = factory.a("method-execution", factory.a("1", "setGroupingType", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "java.lang.String", "groupingType", "", "void"), 139);
        w = factory.a("method-execution", factory.a("1", "getDefaultLength", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 143);
        x = factory.a("method-execution", factory.a("1", "setDefaultLength", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", GT.Annotations.GT_Object.TYPE.INT, "defaultLength", "", "void"), 147);
        y = factory.a("method-execution", factory.a("1", "getGroupEntries", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", "java.util.List"), 151);
        z = factory.a("method-execution", factory.a("1", "setGroupEntries", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "java.util.List", "groupEntries", "", "void"), 155);
        A = factory.a("method-execution", factory.a("1", "equals", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "java.lang.Object", "o", "", "boolean"), Opcodes.IF_ICMPNE);
        B = factory.a("method-execution", factory.a("1", "hashCode", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), Opcodes.INVOKESTATIC);
        C = factory.a("method-execution", factory.a("1", "toString", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", "java.lang.String"), Opcodes.CHECKCAST);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        if (d() != 1) {
            throw new RuntimeException("SampleGroupDescriptionBox are only supported in version 1");
        }
        this.f1108q = IsoTypeReader.a(byteBuffer);
        if (d() == 1) {
            this.r = CastUtils.a(IsoTypeReader.j(byteBuffer));
        }
        long j = IsoTypeReader.j(byteBuffer);
        while (true) {
            long j2 = j - 1;
            if (j <= 0) {
                return;
            }
            int iA = this.r;
            if (d() != 1) {
                throw new RuntimeException("This should be implemented");
            }
            if (this.r == 0) {
                iA = CastUtils.a(IsoTypeReader.j(byteBuffer));
                this.t = iA;
            }
            int iPosition = byteBuffer.position() + iA;
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.limit(iA);
            this.s.add(a(byteBufferSlice, this.f1108q));
            byteBuffer.position(iPosition);
            j = j2;
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        byteBuffer.put(this.f1108q.getBytes());
        if (d() == 1) {
            IsoTypeWriter.a(byteBuffer, this.r);
        }
        IsoTypeWriter.a(byteBuffer, this.s.size());
        for (GroupEntry groupEntry : this.s) {
            if (d() == 1 && this.r == 0) {
                IsoTypeWriter.a(byteBuffer, groupEntry.a().limit());
            }
            byteBuffer.put(groupEntry.a());
        }
    }

    public boolean equals(Object obj) {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this, obj));
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SampleGroupDescriptionBox sampleGroupDescriptionBox = (SampleGroupDescriptionBox) obj;
        if (this.r != sampleGroupDescriptionBox.r) {
            return false;
        }
        List<GroupEntry> list = this.s;
        if (list == null ? sampleGroupDescriptionBox.s != null : !list.equals(sampleGroupDescriptionBox.s)) {
            return false;
        }
        String str = this.f1108q;
        String str2 = sampleGroupDescriptionBox.f1108q;
        return str == null ? str2 == null : str.equals(str2);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        long jB = (d() == 1 ? 12L : 8L) + 4;
        for (GroupEntry groupEntry : this.s) {
            if (d() == 1 && this.r == 0) {
                jB += 4;
            }
            jB += (long) groupEntry.b();
        }
        return jB;
    }

    public int hashCode() {
        RequiresParseDetailAspect.b().a(Factory.a(B, this, this));
        String str = this.f1108q;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.r) * 31;
        List<GroupEntry> list = this.s;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this));
        return "SampleGroupDescriptionBox{groupingType='" + this.f1108q + "', defaultLength=" + this.r + ", groupEntries=" + this.s + '}';
    }
}
