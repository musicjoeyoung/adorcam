package com.coremedia.iso.boxes.fragment;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeReaderVariable;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.IsoTypeWriterVariable;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class TrackFragmentRandomAccessBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart G = null;
    private static final /* synthetic */ JoinPoint.StaticPart H = null;
    private static final /* synthetic */ JoinPoint.StaticPart I = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1068q;
    private int r;
    private int s;
    private int t;
    private int u;
    private List<Entry> v;

    public static class Entry {
        private long a;
        private long b;
        private long c;
        private long d;
        private long e;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.b == entry.b && this.e == entry.e && this.a == entry.a && this.c == entry.c && this.d == entry.d;
        }

        public int hashCode() {
            long j = this.a;
            long j2 = this.b;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.c;
            int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.d;
            int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.e;
            return i3 + ((int) (j5 ^ (j5 >>> 32)));
        }

        public String toString() {
            return "Entry{time=" + this.a + ", moofOffset=" + this.b + ", trafNumber=" + this.c + ", trunNumber=" + this.d + ", sampleNumber=" + this.e + '}';
        }
    }

    static {
        l();
    }

    public TrackFragmentRandomAccessBox() {
        super("tfra");
        this.s = 2;
        this.t = 2;
        this.u = 2;
        this.v = Collections.emptyList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrackFragmentRandomAccessBox.java", TrackFragmentRandomAccessBox.class);
        w = factory.a("method-execution", factory.a("1", "setTrackId", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", GT.Annotations.GT_Object.TYPE.LONG, "trackId", "", "void"), 145);
        x = factory.a("method-execution", factory.a("1", "setLengthSizeOfTrafNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", GT.Annotations.GT_Object.TYPE.INT, "lengthSizeOfTrafNum", "", "void"), Opcodes.FCMPL);
        G = factory.a("method-execution", factory.a("1", "getEntries", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "java.util.List"), Opcodes.INVOKEINTERFACE);
        H = factory.a("method-execution", factory.a("1", "setEntries", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "java.util.List", "entries", "", "void"), 189);
        I = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", "java.lang.String"), 290);
        y = factory.a("method-execution", factory.a("1", "setLengthSizeOfTrunNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", GT.Annotations.GT_Object.TYPE.INT, "lengthSizeOfTrunNum", "", "void"), Opcodes.IFEQ);
        z = factory.a("method-execution", factory.a("1", "setLengthSizeOfSampleNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", GT.Annotations.GT_Object.TYPE.INT, "lengthSizeOfSampleNum", "", "void"), 157);
        A = factory.a("method-execution", factory.a("1", "getTrackId", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), Opcodes.IF_ICMPLT);
        B = factory.a("method-execution", factory.a("1", "getReserved", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), Opcodes.IF_ACMPEQ);
        C = factory.a("method-execution", factory.a("1", "getLengthSizeOfTrafNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), Opcodes.RET);
        D = factory.a("method-execution", factory.a("1", "getLengthSizeOfTrunNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 173);
        E = factory.a("method-execution", factory.a("1", "getLengthSizeOfSampleNum", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), Opcodes.RETURN);
        F = factory.a("method-execution", factory.a("1", "getNumberOfEntries", "com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), Opcodes.PUTFIELD);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        long j;
        e(byteBuffer);
        this.f1068q = IsoTypeReader.j(byteBuffer);
        long j2 = IsoTypeReader.j(byteBuffer);
        this.r = (int) (j2 >> 6);
        this.s = (((int) (63 & j2)) >> 4) + 1;
        this.t = (((int) (12 & j2)) >> 2) + 1;
        this.u = ((int) (j2 & 3)) + 1;
        long j3 = IsoTypeReader.j(byteBuffer);
        this.v = new ArrayList();
        for (int i = 0; i < j3; i++) {
            Entry entry = new Entry();
            if (d() == 1) {
                entry.a = IsoTypeReader.l(byteBuffer);
                j = IsoTypeReader.l(byteBuffer);
            } else {
                entry.a = IsoTypeReader.j(byteBuffer);
                j = IsoTypeReader.j(byteBuffer);
            }
            entry.b = j;
            entry.c = IsoTypeReaderVariable.a(byteBuffer, this.s);
            entry.d = IsoTypeReaderVariable.a(byteBuffer, this.t);
            entry.e = IsoTypeReaderVariable.a(byteBuffer, this.u);
            this.v.add(entry);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1068q);
        IsoTypeWriter.a(byteBuffer, ((long) (this.r << 6)) | ((long) (((this.s - 1) & 3) << 4)) | ((long) (((this.t - 1) & 3) << 2)) | ((long) ((this.u - 1) & 3)));
        IsoTypeWriter.a(byteBuffer, this.v.size());
        for (Entry entry : this.v) {
            int iD = d();
            long j = entry.a;
            if (iD == 1) {
                IsoTypeWriter.c(byteBuffer, j);
                IsoTypeWriter.c(byteBuffer, entry.b);
            } else {
                IsoTypeWriter.a(byteBuffer, j);
                IsoTypeWriter.a(byteBuffer, entry.b);
            }
            IsoTypeWriterVariable.a(entry.c, byteBuffer, this.s);
            IsoTypeWriterVariable.a(entry.d, byteBuffer, this.t);
            IsoTypeWriterVariable.a(entry.e, byteBuffer, this.u);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return ((long) (d() == 1 ? this.v.size() * 16 : this.v.size() * 8)) + 16 + ((long) (this.s * this.v.size())) + ((long) (this.t * this.v.size())) + ((long) (this.u * this.v.size()));
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(I, this, this));
        return "TrackFragmentRandomAccessBox{trackId=" + this.f1068q + ", entries=" + this.v + '}';
    }
}
