package com.coremedia.iso.boxes.h264;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import com.gsls.gt.GT;
import com.xm.sdk.struct.APPToDevS;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.Conversions;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class AvcConfigurationBox extends AbstractBox {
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
    private static final /* synthetic */ JoinPoint.StaticPart N = null;
    private static final /* synthetic */ JoinPoint.StaticPart O = null;
    private static final /* synthetic */ JoinPoint.StaticPart P = null;
    private static final /* synthetic */ JoinPoint.StaticPart n = null;
    private static final /* synthetic */ JoinPoint.StaticPart o = null;
    private static final /* synthetic */ JoinPoint.StaticPart p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1070q = null;
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;
    public AVCDecoderConfigurationRecord m;

    public static class AVCDecoderConfigurationRecord {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public List<byte[]> f;
        public List<byte[]> g;
        public boolean h;
        public int i;
        public int j;
        public int k;
        public List<byte[]> l;
        public int m;
        public int n;
        public int o;
        public int p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1071q;

        public AVCDecoderConfigurationRecord() {
            this.f = new ArrayList();
            this.g = new ArrayList();
            this.h = true;
            this.i = 1;
            this.j = 0;
            this.k = 0;
            this.l = new ArrayList();
            this.m = 63;
            this.n = 7;
            this.o = 31;
            this.p = 31;
            this.f1071q = 31;
        }

        public AVCDecoderConfigurationRecord(ByteBuffer byteBuffer) {
            int i;
            this.f = new ArrayList();
            this.g = new ArrayList();
            this.h = true;
            this.i = 1;
            this.j = 0;
            this.k = 0;
            this.l = new ArrayList();
            this.m = 63;
            this.n = 7;
            this.o = 31;
            this.p = 31;
            this.f1071q = 31;
            this.a = IsoTypeReader.m(byteBuffer);
            this.b = IsoTypeReader.m(byteBuffer);
            this.c = IsoTypeReader.m(byteBuffer);
            this.d = IsoTypeReader.m(byteBuffer);
            BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
            this.m = bitReaderBuffer.a(6);
            this.e = bitReaderBuffer.a(2);
            this.n = bitReaderBuffer.a(3);
            int iA = bitReaderBuffer.a(5);
            for (int i2 = 0; i2 < iA; i2++) {
                byte[] bArr = new byte[IsoTypeReader.g(byteBuffer)];
                byteBuffer.get(bArr);
                this.f.add(bArr);
            }
            long jM = IsoTypeReader.m(byteBuffer);
            for (int i3 = 0; i3 < jM; i3++) {
                byte[] bArr2 = new byte[IsoTypeReader.g(byteBuffer)];
                byteBuffer.get(bArr2);
                this.g.add(bArr2);
            }
            if (byteBuffer.remaining() < 4) {
                this.h = false;
            }
            if (!this.h || ((i = this.b) != 100 && i != 110 && i != 122 && i != 144)) {
                this.i = -1;
                this.j = -1;
                this.k = -1;
                return;
            }
            BitReaderBuffer bitReaderBuffer2 = new BitReaderBuffer(byteBuffer);
            this.o = bitReaderBuffer2.a(6);
            this.i = bitReaderBuffer2.a(2);
            this.p = bitReaderBuffer2.a(5);
            this.j = bitReaderBuffer2.a(3);
            this.f1071q = bitReaderBuffer2.a(5);
            this.k = bitReaderBuffer2.a(3);
            long jM2 = IsoTypeReader.m(byteBuffer);
            for (int i4 = 0; i4 < jM2; i4++) {
                byte[] bArr3 = new byte[IsoTypeReader.g(byteBuffer)];
                byteBuffer.get(bArr3);
                this.l.add(bArr3);
            }
        }

        public long a() {
            int i;
            Iterator<byte[]> it = this.f.iterator();
            long length = 6;
            while (it.hasNext()) {
                length = length + 2 + ((long) it.next().length);
            }
            long length2 = length + 1;
            Iterator<byte[]> it2 = this.g.iterator();
            while (it2.hasNext()) {
                length2 = length2 + 2 + ((long) it2.next().length);
            }
            if (this.h && ((i = this.b) == 100 || i == 110 || i == 122 || i == 144)) {
                length2 += 4;
                Iterator<byte[]> it3 = this.l.iterator();
                while (it3.hasNext()) {
                    length2 = length2 + 2 + ((long) it3.next().length);
                }
            }
            return length2;
        }

        public void a(ByteBuffer byteBuffer) {
            IsoTypeWriter.d(byteBuffer, this.a);
            IsoTypeWriter.d(byteBuffer, this.b);
            IsoTypeWriter.d(byteBuffer, this.c);
            IsoTypeWriter.d(byteBuffer, this.d);
            BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
            bitWriterBuffer.a(this.m, 6);
            bitWriterBuffer.a(this.e, 2);
            bitWriterBuffer.a(this.n, 3);
            bitWriterBuffer.a(this.g.size(), 5);
            for (byte[] bArr : this.f) {
                IsoTypeWriter.a(byteBuffer, bArr.length);
                byteBuffer.put(bArr);
            }
            IsoTypeWriter.d(byteBuffer, this.g.size());
            for (byte[] bArr2 : this.g) {
                IsoTypeWriter.a(byteBuffer, bArr2.length);
                byteBuffer.put(bArr2);
            }
            if (this.h) {
                int i = this.b;
                if (i == 100 || i == 110 || i == 122 || i == 144) {
                    BitWriterBuffer bitWriterBuffer2 = new BitWriterBuffer(byteBuffer);
                    bitWriterBuffer2.a(this.o, 6);
                    bitWriterBuffer2.a(this.i, 2);
                    bitWriterBuffer2.a(this.p, 5);
                    bitWriterBuffer2.a(this.j, 3);
                    bitWriterBuffer2.a(this.f1071q, 5);
                    bitWriterBuffer2.a(this.k, 3);
                    for (byte[] bArr3 : this.l) {
                        IsoTypeWriter.a(byteBuffer, bArr3.length);
                        byteBuffer.put(bArr3);
                    }
                }
            }
        }

        public List<String> b() {
            ArrayList arrayList = new ArrayList(this.g.size());
            Iterator<byte[]> it = this.g.iterator();
            while (it.hasNext()) {
                arrayList.add(Hex.a(it.next()));
            }
            return arrayList;
        }

        public List<String> c() {
            ArrayList arrayList = new ArrayList(this.f.size());
            Iterator<byte[]> it = this.f.iterator();
            while (it.hasNext()) {
                arrayList.add(Hex.a(it.next()));
            }
            return arrayList;
        }
    }

    static {
        l();
    }

    public AvcConfigurationBox() {
        super("avcC");
        this.m = new AVCDecoderConfigurationRecord();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AvcConfigurationBox.java", AvcConfigurationBox.class);
        n = factory.a("method-execution", factory.a("1", "getConfigurationVersion", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 54);
        o = factory.a("method-execution", factory.a("1", "getAvcProfileIndication", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 58);
        x = factory.a("method-execution", factory.a("1", "setAvcLevelIndication", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", GT.Annotations.GT_Object.TYPE.INT, "avcLevelIndication", "", "void"), 94);
        y = factory.a("method-execution", factory.a("1", "setLengthSizeMinusOne", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", GT.Annotations.GT_Object.TYPE.INT, "lengthSizeMinusOne", "", "void"), 98);
        z = factory.a("method-execution", factory.a("1", "setSequenceParameterSets", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "", "void"), 102);
        A = factory.a("method-execution", factory.a("1", "setPictureParameterSets", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "", "void"), 106);
        B = factory.a("method-execution", factory.a("1", "getChromaFormat", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 110);
        C = factory.a("method-execution", factory.a("1", "setChromaFormat", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", GT.Annotations.GT_Object.TYPE.INT, "chromaFormat", "", "void"), 114);
        D = factory.a("method-execution", factory.a("1", "getBitDepthLumaMinus8", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 118);
        E = factory.a("method-execution", factory.a("1", "setBitDepthLumaMinus8", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", GT.Annotations.GT_Object.TYPE.INT, "bitDepthLumaMinus8", "", "void"), 122);
        F = factory.a("method-execution", factory.a("1", "getBitDepthChromaMinus8", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 126);
        G = factory.a("method-execution", factory.a("1", "setBitDepthChromaMinus8", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", GT.Annotations.GT_Object.TYPE.INT, "bitDepthChromaMinus8", "", "void"), APPToDevS.xMP2P_CMD_GET_DSP_STATUS);
        p = factory.a("method-execution", factory.a("1", "getProfileCompatibility", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 62);
        H = factory.a("method-execution", factory.a("1", "getSequenceParameterSetExts", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", "java.util.List"), 134);
        I = factory.a("method-execution", factory.a("1", "setSequenceParameterSetExts", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "", "void"), 138);
        J = factory.a("method-execution", factory.a("1", "hasExts", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", "boolean"), 142);
        K = factory.a("method-execution", factory.a("1", "setHasExts", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "boolean", "hasExts", "", "void"), 146);
        L = factory.a("method-execution", factory.a("1", "getContentSize", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 157);
        M = factory.a("method-execution", factory.a("1", "getContent", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"), Opcodes.IF_ICMPGT);
        N = factory.a("method-execution", factory.a("1", "getSPS", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", "[Ljava.lang.String;"), 168);
        O = factory.a("method-execution", factory.a("1", "getPPS", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", "[Ljava.lang.String;"), 172);
        P = factory.a("method-execution", factory.a("1", "getavcDecoderConfigurationRecord", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", "com.coremedia.iso.boxes.h264.AvcConfigurationBox$AVCDecoderConfigurationRecord"), Opcodes.RETURN);
        f1070q = factory.a("method-execution", factory.a("1", "getAvcLevelIndication", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 66);
        r = factory.a("method-execution", factory.a("1", "getLengthSizeMinusOne", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 70);
        s = factory.a("method-execution", factory.a("1", "getSequenceParameterSets", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", "java.util.List"), 74);
        t = factory.a("method-execution", factory.a("1", "getPictureParameterSets", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", "", "", "", "java.util.List"), 78);
        u = factory.a("method-execution", factory.a("1", "setConfigurationVersion", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", GT.Annotations.GT_Object.TYPE.INT, "configurationVersion", "", "void"), 82);
        v = factory.a("method-execution", factory.a("1", "setAvcProfileIndication", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", GT.Annotations.GT_Object.TYPE.INT, "avcProfileIndication", "", "void"), 86);
        w = factory.a("method-execution", factory.a("1", "setProfileCompatibility", "com.coremedia.iso.boxes.h264.AvcConfigurationBox", GT.Annotations.GT_Object.TYPE.INT, "profileCompatibility", "", "void"), 90);
    }

    public void a(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this, Conversions.a(i)));
        this.m.d = i;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        this.m = new AVCDecoderConfigurationRecord(byteBuffer);
    }

    public void a(List<byte[]> list) {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this, list));
        this.m.g = list;
    }

    public void b(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(v, this, this, Conversions.a(i)));
        this.m.b = i;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void b(ByteBuffer byteBuffer) {
        RequiresParseDetailAspect.b().a(Factory.a(M, this, this, byteBuffer));
        this.m.a(byteBuffer);
    }

    public void b(List<byte[]> list) {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this, list));
        this.m.f = list;
    }

    public void c(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(G, this, this, Conversions.a(i)));
        this.m.k = i;
    }

    public void d(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(E, this, this, Conversions.a(i)));
        this.m.j = i;
    }

    public void e(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this, Conversions.a(i)));
        this.m.i = i;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public long f() {
        RequiresParseDetailAspect.b().a(Factory.a(L, this, this));
        return this.m.a();
    }

    public void f(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(u, this, this, Conversions.a(i)));
        this.m.a = i;
    }

    public void g(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this, Conversions.a(i)));
        this.m.e = i;
    }

    public void h(int i) {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this, Conversions.a(i)));
        this.m.c = i;
    }
}
