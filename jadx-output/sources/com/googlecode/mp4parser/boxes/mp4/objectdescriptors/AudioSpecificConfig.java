package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Descriptor(objectTypeIndication = 64, tags = {5})
public class AudioSpecificConfig extends BaseDescriptor {
    public static Map<Integer, Integer> V = new HashMap();
    public static Map<Integer, String> W = new HashMap();
    int A;
    int B;
    int C;
    int D;
    int E;
    boolean F;
    int G;
    int H;
    int I;
    int J;
    int K;
    int L;
    int M;
    int N;
    int O;
    int P;
    int Q;
    int R;
    int S;
    int T;
    boolean U;
    byte[] e;
    int f;
    int g;
    int h;
    int i;
    int j;
    int k;
    int l;
    int m;
    int n;
    int o;
    int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1105q;
    int r;
    int s;
    int t;
    int u;
    int v;
    int w;
    int x;
    int y;
    int z;

    static {
        V.put(0, 96000);
        V.put(1, 88200);
        V.put(2, 64000);
        V.put(3, 48000);
        V.put(4, 44100);
        V.put(5, 32000);
        V.put(6, 24000);
        V.put(7, 22050);
        V.put(8, 16000);
        V.put(9, 12000);
        V.put(10, 11025);
        V.put(11, 8000);
        W.put(1, "AAC main");
        W.put(2, "AAC LC");
        W.put(3, "AAC SSR");
        W.put(4, "AAC LTP");
        W.put(5, "SBR");
        W.put(6, "AAC Scalable");
        W.put(7, "TwinVQ");
        W.put(8, "CELP");
        W.put(9, "HVXC");
        W.put(10, "(reserved)");
        W.put(11, "(reserved)");
        W.put(12, "TTSI");
        W.put(13, "Main synthetic");
        W.put(14, "Wavetable synthesis");
        W.put(15, "General MIDI");
        W.put(16, "Algorithmic Synthesis and Audio FX");
        W.put(17, "ER AAC LC");
        W.put(18, "(reserved)");
        W.put(19, "ER AAC LTP");
        W.put(20, "ER AAC Scalable");
        W.put(21, "ER TwinVQ");
        W.put(22, "ER BSAC");
        W.put(23, "ER AAC LD");
        W.put(24, "ER CELP");
        W.put(25, "ER HVXC");
        W.put(26, "ER HILN");
        W.put(27, "ER Parametric");
        W.put(28, "SSC");
        W.put(29, "PS");
        W.put(30, "MPEG Surround");
        W.put(31, "(escape)");
        W.put(32, "Layer-1");
        W.put(33, "Layer-2");
        W.put(34, "Layer-3");
        W.put(35, "DST");
        W.put(36, "ALS");
        W.put(37, "SLS");
        W.put(38, "SLS non-core");
        W.put(39, "ER AAC ELD");
        W.put(40, "SMR Simple");
        W.put(41, "SMR Main");
    }

    private int a(BitReaderBuffer bitReaderBuffer) {
        int iA = bitReaderBuffer.a(5);
        return iA == 31 ? bitReaderBuffer.a(6) + 32 : iA;
    }

    private void a(int i, int i2, int i3, BitReaderBuffer bitReaderBuffer) {
        this.J = bitReaderBuffer.a(1);
        this.K = bitReaderBuffer.a(2);
        int iA = bitReaderBuffer.a(1);
        this.L = iA;
        if (iA == 1) {
            this.M = bitReaderBuffer.a(1);
        }
    }

    private void b(int i, int i2, int i3, BitReaderBuffer bitReaderBuffer) {
        this.u = bitReaderBuffer.a(1);
        int iA = bitReaderBuffer.a(1);
        this.v = iA;
        if (iA == 1) {
            this.w = bitReaderBuffer.a(14);
        }
        this.x = bitReaderBuffer.a(1);
        if (i2 == 0) {
            throw new UnsupportedOperationException("can't parse program_config_element yet");
        }
        if (i3 == 6 || i3 == 20) {
            this.y = bitReaderBuffer.a(3);
        }
        if (this.x == 1) {
            if (i3 == 22) {
                this.z = bitReaderBuffer.a(5);
                this.A = bitReaderBuffer.a(11);
            }
            if (i3 == 17 || i3 == 19 || i3 == 20 || i3 == 23) {
                this.B = bitReaderBuffer.a(1);
                this.C = bitReaderBuffer.a(1);
                this.D = bitReaderBuffer.a(1);
            }
            this.E = bitReaderBuffer.a(1);
        }
        this.F = true;
    }

    private void c(int i, int i2, int i3, BitReaderBuffer bitReaderBuffer) {
        this.N = bitReaderBuffer.a(1);
        this.O = bitReaderBuffer.a(8);
        this.P = bitReaderBuffer.a(4);
        this.Q = bitReaderBuffer.a(12);
        this.R = bitReaderBuffer.a(2);
    }

    private int d() {
        return 0;
    }

    private void d(int i, int i2, int i3, BitReaderBuffer bitReaderBuffer) {
        int iA = bitReaderBuffer.a(1);
        this.S = iA;
        if (iA == 1) {
            this.T = bitReaderBuffer.a(2);
        }
    }

    private void e(int i, int i2, int i3, BitReaderBuffer bitReaderBuffer) {
        int iA = bitReaderBuffer.a(2);
        this.H = iA;
        if (iA != 1) {
            a(i, i2, i3, bitReaderBuffer);
        }
        if (this.H != 0) {
            c(i, i2, i3, bitReaderBuffer);
        }
        this.I = bitReaderBuffer.a(1);
        this.U = true;
    }

    private void f(int i, int i2, int i3, BitReaderBuffer bitReaderBuffer) {
        int iA = bitReaderBuffer.a(1);
        this.G = iA;
        if (iA == 1) {
            e(i, i2, i3, bitReaderBuffer);
        } else {
            d(i, i2, i3, bitReaderBuffer);
        }
    }

    public void a(int i) {
        this.f = i;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0118  */
    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void a(ByteBuffer byteBuffer) {
        int iA;
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.limit(this.b);
        byteBuffer.position(byteBuffer.position() + this.b);
        byte[] bArr = new byte[this.b];
        this.e = bArr;
        byteBufferSlice.get(bArr);
        byteBufferSlice.rewind();
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBufferSlice);
        this.f = a(bitReaderBuffer);
        int iA2 = bitReaderBuffer.a(4);
        this.g = iA2;
        if (iA2 == 15) {
            this.h = bitReaderBuffer.a(24);
        }
        this.i = bitReaderBuffer.a(4);
        int i = this.f;
        if (i == 5 || i == 29) {
            this.j = 5;
            this.k = 1;
            if (i == 29) {
                this.l = 1;
            }
            int iA3 = bitReaderBuffer.a(4);
            this.m = iA3;
            if (iA3 == 15) {
                this.n = bitReaderBuffer.a(24);
            }
            int iA4 = a(bitReaderBuffer);
            this.f = iA4;
            if (iA4 == 22) {
                this.o = bitReaderBuffer.a(4);
            }
        } else {
            this.j = 0;
        }
        int i2 = this.f;
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                b(this.g, this.i, i2, bitReaderBuffer);
                break;
            case 8:
                throw new UnsupportedOperationException("can't parse CelpSpecificConfig yet");
            case 9:
                throw new UnsupportedOperationException("can't parse HvxcSpecificConfig yet");
            case 12:
                throw new UnsupportedOperationException("can't parse TTSSpecificConfig yet");
            case 13:
            case 14:
            case 15:
            case 16:
                throw new UnsupportedOperationException("can't parse StructuredAudioSpecificConfig yet");
            case 24:
                throw new UnsupportedOperationException("can't parse ErrorResilientCelpSpecificConfig yet");
            case 25:
                throw new UnsupportedOperationException("can't parse ErrorResilientHvxcSpecificConfig yet");
            case 26:
            case 27:
                f(this.g, this.i, i2, bitReaderBuffer);
                break;
            case 28:
                throw new UnsupportedOperationException("can't parse SSCSpecificConfig yet");
            case 30:
                this.p = bitReaderBuffer.a(1);
                throw new UnsupportedOperationException("can't parse SpatialSpecificConfig yet");
            case 32:
            case 33:
            case 34:
                throw new UnsupportedOperationException("can't parse MPEG_1_2_SpecificConfig yet");
            case 35:
                throw new UnsupportedOperationException("can't parse DSTSpecificConfig yet");
            case 36:
                this.f1105q = bitReaderBuffer.a(5);
                throw new UnsupportedOperationException("can't parse ALSSpecificConfig yet");
            case 37:
            case 38:
                throw new UnsupportedOperationException("can't parse SLSSpecificConfig yet");
            case 39:
                throw new UnsupportedOperationException("can't parse ELDSpecificConfig yet");
            case 40:
            case 41:
                throw new UnsupportedOperationException("can't parse SymbolicMusicSpecificConfig yet");
        }
        int i3 = this.f;
        if (i3 != 17 && i3 != 39) {
            switch (i3) {
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                    iA = bitReaderBuffer.a(2);
                    this.r = iA;
                    if (iA != 2) {
                        break;
                    }
                    throw new UnsupportedOperationException("can't parse ErrorProtectionSpecificConfig yet");
            }
        }
        iA = bitReaderBuffer.a(2);
        this.r = iA;
        if (iA != 2 || iA == 3) {
            throw new UnsupportedOperationException("can't parse ErrorProtectionSpecificConfig yet");
        }
        if (iA == 3) {
            int iA5 = bitReaderBuffer.a(1);
            this.s = iA5;
            if (iA5 == 0) {
                throw new RuntimeException("not implemented");
            }
        }
        if (this.j == 5 || bitReaderBuffer.a() < 16) {
            return;
        }
        int iA6 = bitReaderBuffer.a(11);
        this.t = iA6;
        if (iA6 == 695) {
            int iA7 = a(bitReaderBuffer);
            this.j = iA7;
            if (iA7 == 5) {
                int iA8 = bitReaderBuffer.a(1);
                this.k = iA8;
                if (iA8 == 1) {
                    int iA9 = bitReaderBuffer.a(4);
                    this.m = iA9;
                    if (iA9 == 15) {
                        this.n = bitReaderBuffer.a(24);
                    }
                    if (bitReaderBuffer.a() >= 12) {
                        int iA10 = bitReaderBuffer.a(11);
                        this.t = iA10;
                        if (iA10 == 1352) {
                            this.l = bitReaderBuffer.a(1);
                        }
                    }
                }
            }
            if (this.j == 22) {
                int iA11 = bitReaderBuffer.a(1);
                this.k = iA11;
                if (iA11 == 1) {
                    int iA12 = bitReaderBuffer.a(4);
                    this.m = iA12;
                    if (iA12 == 15) {
                        this.n = bitReaderBuffer.a(24);
                    }
                }
                this.o = bitReaderBuffer.a(4);
            }
        }
    }

    public void b(int i) {
        this.i = i;
    }

    public void c(int i) {
        this.g = i;
    }

    public ByteBuffer e() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(f());
        IsoTypeWriter.d(byteBufferAllocate, 5);
        IsoTypeWriter.d(byteBufferAllocate, f() - 2);
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBufferAllocate);
        bitWriterBuffer.a(this.f, 5);
        bitWriterBuffer.a(this.g, 4);
        if (this.g == 15) {
            throw new UnsupportedOperationException("can't serialize that yet");
        }
        bitWriterBuffer.a(this.i, 4);
        return byteBufferAllocate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AudioSpecificConfig audioSpecificConfig = (AudioSpecificConfig) obj;
        return this.C == audioSpecificConfig.C && this.B == audioSpecificConfig.B && this.D == audioSpecificConfig.D && this.f == audioSpecificConfig.f && this.i == audioSpecificConfig.i && this.w == audioSpecificConfig.w && this.v == audioSpecificConfig.v && this.s == audioSpecificConfig.s && this.r == audioSpecificConfig.r && this.L == audioSpecificConfig.L && this.j == audioSpecificConfig.j && this.o == audioSpecificConfig.o && this.x == audioSpecificConfig.x && this.E == audioSpecificConfig.E && this.n == audioSpecificConfig.n && this.m == audioSpecificConfig.m && this.f1105q == audioSpecificConfig.f1105q && this.u == audioSpecificConfig.u && this.F == audioSpecificConfig.F && this.R == audioSpecificConfig.R && this.S == audioSpecificConfig.S && this.T == audioSpecificConfig.T && this.Q == audioSpecificConfig.Q && this.O == audioSpecificConfig.O && this.N == audioSpecificConfig.N && this.P == audioSpecificConfig.P && this.K == audioSpecificConfig.K && this.J == audioSpecificConfig.J && this.G == audioSpecificConfig.G && this.y == audioSpecificConfig.y && this.A == audioSpecificConfig.A && this.z == audioSpecificConfig.z && this.I == audioSpecificConfig.I && this.H == audioSpecificConfig.H && this.U == audioSpecificConfig.U && this.l == audioSpecificConfig.l && this.p == audioSpecificConfig.p && this.h == audioSpecificConfig.h && this.g == audioSpecificConfig.g && this.k == audioSpecificConfig.k && this.t == audioSpecificConfig.t && this.M == audioSpecificConfig.M && Arrays.equals(this.e, audioSpecificConfig.e);
    }

    public int f() {
        if (this.f == 2) {
            return d() + 4;
        }
        throw new UnsupportedOperationException("can't serialize that yet");
    }

    public int hashCode() {
        byte[] bArr = this.e;
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((bArr != null ? Arrays.hashCode(bArr) : 0) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31) + this.m) * 31) + this.n) * 31) + this.o) * 31) + this.p) * 31) + this.f1105q) * 31) + this.r) * 31) + this.s) * 31) + this.t) * 31) + this.u) * 31) + this.v) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + (this.F ? 1 : 0)) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.P) * 31) + this.Q) * 31) + this.R) * 31) + this.S) * 31) + this.T) * 31) + (this.U ? 1 : 0);
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        StringBuilder sb = new StringBuilder("AudioSpecificConfig{configBytes=");
        sb.append(Hex.a(this.e));
        sb.append(", audioObjectType=");
        sb.append(this.f);
        sb.append(" (");
        sb.append(W.get(Integer.valueOf(this.f)));
        sb.append("), samplingFrequencyIndex=");
        sb.append(this.g);
        sb.append(" (");
        sb.append(V.get(Integer.valueOf(this.g)));
        sb.append("), samplingFrequency=");
        sb.append(this.h);
        sb.append(", channelConfiguration=");
        sb.append(this.i);
        if (this.j > 0) {
            sb.append(", extensionAudioObjectType=");
            sb.append(this.j);
            sb.append(" (");
            sb.append(W.get(Integer.valueOf(this.j)));
            sb.append("), sbrPresentFlag=");
            sb.append(this.k);
            sb.append(", psPresentFlag=");
            sb.append(this.l);
            sb.append(", extensionSamplingFrequencyIndex=");
            sb.append(this.m);
            sb.append(" (");
            sb.append(V.get(Integer.valueOf(this.m)));
            sb.append("), extensionSamplingFrequency=");
            sb.append(this.n);
            sb.append(", extensionChannelConfiguration=");
            sb.append(this.o);
        }
        sb.append(", syncExtensionType=");
        sb.append(this.t);
        if (this.F) {
            sb.append(", frameLengthFlag=");
            sb.append(this.u);
            sb.append(", dependsOnCoreCoder=");
            sb.append(this.v);
            sb.append(", coreCoderDelay=");
            sb.append(this.w);
            sb.append(", extensionFlag=");
            sb.append(this.x);
            sb.append(", layerNr=");
            sb.append(this.y);
            sb.append(", numOfSubFrame=");
            sb.append(this.z);
            sb.append(", layer_length=");
            sb.append(this.A);
            sb.append(", aacSectionDataResilienceFlag=");
            sb.append(this.B);
            sb.append(", aacScalefactorDataResilienceFlag=");
            sb.append(this.C);
            sb.append(", aacSpectralDataResilienceFlag=");
            sb.append(this.D);
            sb.append(", extensionFlag3=");
            sb.append(this.E);
        }
        if (this.U) {
            sb.append(", isBaseLayer=");
            sb.append(this.G);
            sb.append(", paraMode=");
            sb.append(this.H);
            sb.append(", paraExtensionFlag=");
            sb.append(this.I);
            sb.append(", hvxcVarMode=");
            sb.append(this.J);
            sb.append(", hvxcRateMode=");
            sb.append(this.K);
            sb.append(", erHvxcExtensionFlag=");
            sb.append(this.L);
            sb.append(", var_ScalableFlag=");
            sb.append(this.M);
            sb.append(", hilnQuantMode=");
            sb.append(this.N);
            sb.append(", hilnMaxNumLine=");
            sb.append(this.O);
            sb.append(", hilnSampleRateCode=");
            sb.append(this.P);
            sb.append(", hilnFrameLength=");
            sb.append(this.Q);
            sb.append(", hilnContMode=");
            sb.append(this.R);
            sb.append(", hilnEnhaLayer=");
            sb.append(this.S);
            sb.append(", hilnEnhaQuantMode=");
            sb.append(this.T);
        }
        sb.append('}');
        return sb.toString();
    }
}
