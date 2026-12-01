package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import com.gsls.gt.GT;
import com.xm.sdk.struct.APPToDevS;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class TrackRunBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart G = null;
    private static final /* synthetic */ JoinPoint.StaticPart H = null;
    private static final /* synthetic */ JoinPoint.StaticPart I = null;
    private static final /* synthetic */ JoinPoint.StaticPart J = null;
    private static final /* synthetic */ JoinPoint.StaticPart K = null;
    private static final /* synthetic */ JoinPoint.StaticPart L = null;
    private static final /* synthetic */ JoinPoint.StaticPart M = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1069q;
    private SampleFlags r;
    private List<Entry> s;

    public static class Entry {
        private long a;
        private long b;
        private SampleFlags c;
        private long d;

        public long a() {
            return this.d;
        }

        public long b() {
            return this.a;
        }

        public SampleFlags c() {
            return this.c;
        }

        public long d() {
            return this.b;
        }

        public String toString() {
            return "Entry{sampleDuration=" + this.a + ", sampleSize=" + this.b + ", sampleFlags=" + this.c + ", sampleCompositionTimeOffset=" + this.d + '}';
        }
    }

    static {
        l();
    }

    public TrackRunBox() {
        super("trun");
        this.s = new ArrayList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrackRunBox.java", TrackRunBox.class);
        t = factory.a("method-execution", factory.a("1", "getEntries", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "java.util.List"), 57);
        u = factory.a("method-execution", factory.a("1", "setDataOffset", "com.coremedia.iso.boxes.fragment.TrackRunBox", GT.Annotations.GT_Object.TYPE.INT, "dataOffset", "", "void"), 120);
        D = factory.a("method-execution", factory.a("1", "setDataOffsetPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 271);
        E = factory.a("method-execution", factory.a("1", "setSampleSizePresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 279);
        F = factory.a("method-execution", factory.a("1", "setSampleDurationPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 287);
        G = factory.a("method-execution", factory.a("1", "setSampleFlagsPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 296);
        H = factory.a("method-execution", factory.a("1", "setSampleCompositionTimeOffsetPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "boolean", "v", "", "void"), 304);
        I = factory.a("method-execution", factory.a("1", "getDataOffset", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 313);
        J = factory.a("method-execution", factory.a("1", "getFirstSampleFlags", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "com.coremedia.iso.boxes.fragment.SampleFlags"), 317);
        K = factory.a("method-execution", factory.a("1", "setFirstSampleFlags", "com.coremedia.iso.boxes.fragment.TrackRunBox", "com.coremedia.iso.boxes.fragment.SampleFlags", "firstSampleFlags", "", "void"), APPToDevS.xMP2P_CMD_SET_VIDEORATE);
        L = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "java.lang.String"), APPToDevS.xMP2P_CMD_SET_ALARMTIME);
        M = factory.a("method-execution", factory.a("1", "setEntries", "com.coremedia.iso.boxes.fragment.TrackRunBox", "java.util.List", "entries", "", "void"), APPToDevS.xMP2P_CMD_GET_IFOSDDISPLAY);
        v = factory.a("method-execution", factory.a("1", "getSampleCompositionTimeOffsets", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "[J"), APPToDevS.xMP2P_CMD_SET_VOICE_CODE);
        w = factory.a("method-execution", factory.a("1", "getSampleCount", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 242);
        x = factory.a("method-execution", factory.a("1", "isDataOffsetPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 246);
        y = factory.a("method-execution", factory.a("1", "isFirstSampleFlagsPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 250);
        z = factory.a("method-execution", factory.a("1", "isSampleSizePresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 255);
        A = factory.a("method-execution", factory.a("1", "isSampleDurationPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 259);
        B = factory.a("method-execution", factory.a("1", "isSampleFlagsPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 263);
        C = factory.a("method-execution", factory.a("1", "isSampleCompositionTimeOffsetPresent", "com.coremedia.iso.boxes.fragment.TrackRunBox", "", "", "", "boolean"), 267);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        long j = IsoTypeReader.j(byteBuffer);
        this.f1069q = (b() & 1) == 1 ? CastUtils.a(IsoTypeReader.j(byteBuffer)) : -1;
        if ((b() & 4) == 4) {
            this.r = new SampleFlags(byteBuffer);
        }
        for (int i = 0; i < j; i++) {
            Entry entry = new Entry();
            if ((b() & 256) == 256) {
                entry.a = IsoTypeReader.j(byteBuffer);
            }
            if ((b() & 512) == 512) {
                entry.b = IsoTypeReader.j(byteBuffer);
            }
            if ((b() & 1024) == 1024) {
                entry.c = new SampleFlags(byteBuffer);
            }
            if ((b() & 2048) == 2048) {
                entry.d = d() == 0 ? IsoTypeReader.j(byteBuffer) : byteBuffer.getInt();
            }
            this.s.add(entry);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.s.size());
        int iB = b();
        if ((iB & 1) == 1) {
            IsoTypeWriter.a(byteBuffer, this.f1069q);
        }
        if ((iB & 4) == 4) {
            this.r.a(byteBuffer);
        }
        for (Entry entry : this.s) {
            if ((iB & 256) == 256) {
                IsoTypeWriter.a(byteBuffer, entry.a);
            }
            if ((iB & 512) == 512) {
                IsoTypeWriter.a(byteBuffer, entry.b);
            }
            if ((iB & 1024) == 1024) {
                entry.c.a(byteBuffer);
            }
            if ((iB & 2048) == 2048) {
                if (d() == 0) {
                    IsoTypeWriter.a(byteBuffer, entry.d);
                } else {
                    byteBuffer.putInt((int) entry.d);
                }
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        int iB = b();
        long j = (iB & 1) == 1 ? 12L : 8L;
        if ((iB & 4) == 4) {
            j += 4;
        }
        long j2 = (iB & 256) == 256 ? 4L : 0L;
        if ((iB & 512) == 512) {
            j2 += 4;
        }
        if ((iB & 1024) == 1024) {
            j2 += 4;
        }
        if ((iB & 2048) == 2048) {
            j2 += 4;
        }
        return j + (j2 * ((long) this.s.size()));
    }

    public int m() {
        RequiresParseDetailAspect.b().a(Factory.a(I, this, this));
        return this.f1069q;
    }

    public List<Entry> n() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return this.s;
    }

    public SampleFlags o() {
        RequiresParseDetailAspect.b().a(Factory.a(J, this, this));
        return this.r;
    }

    public long p() {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this));
        return this.s.size();
    }

    public boolean q() {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this));
        return (b() & 1) == 1;
    }

    public boolean r() {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this));
        return (b() & 4) == 4;
    }

    public boolean s() {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this));
        return (b() & 2048) == 2048;
    }

    public boolean t() {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this));
        return (b() & 256) == 256;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(L, this, this));
        return "TrackRunBox{sampleCount=" + this.s.size() + ", dataOffset=" + this.f1069q + ", dataOffsetPresent=" + q() + ", sampleSizePresent=" + v() + ", sampleDurationPresent=" + t() + ", sampleFlagsPresentPresent=" + u() + ", sampleCompositionTimeOffsetPresent=" + s() + ", firstSampleFlags=" + this.r + '}';
    }

    public boolean u() {
        RequiresParseDetailAspect.b().a(Factory.a(B, this, this));
        return (b() & 1024) == 1024;
    }

    public boolean v() {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this));
        return (b() & 512) == 512;
    }
}
