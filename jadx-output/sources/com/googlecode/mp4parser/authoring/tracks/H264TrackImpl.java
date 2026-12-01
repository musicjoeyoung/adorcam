package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.AbstractMediaHeaderBox;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.VideoMediaHeaderBox;
import com.coremedia.iso.boxes.h264.AvcConfigurationBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.google.common.base.Ascii;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.h264.model.HRDParameters;
import com.googlecode.mp4parser.h264.model.PictureParameterSet;
import com.googlecode.mp4parser.h264.model.SeqParameterSet;
import com.googlecode.mp4parser.h264.model.VUIParameters;
import com.googlecode.mp4parser.h264.read.CAVLCReader;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class H264TrackImpl extends AbstractTrack {
    private static final Logger x = Logger.getLogger(H264TrackImpl.class.getName());
    private static /* synthetic */ int[] y;
    SampleDescriptionBox b;
    private ReaderWrapper c;
    private List<Sample> d;
    List<CompositionTimeToSample.Entry> f;
    List<SampleDependencyTypeBox.Entry> g;
    List<Integer> h;
    private int m;
    private int n;
    private long o;
    private int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1084q;
    private int r;
    private SEIMessage s;
    private boolean u;
    private String v;
    private long[] w;
    TrackMetaData a = new TrackMetaData();
    boolean e = false;
    SeqParameterSet i = null;
    PictureParameterSet j = null;
    LinkedList<byte[]> k = new LinkedList<>();
    LinkedList<byte[]> l = new LinkedList<>();
    int t = 0;

    /* JADX INFO: renamed from: com.googlecode.mp4parser.authoring.tracks.H264TrackImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NALActions.valuesCustom().length];
            a = iArr;
            try {
                iArr[NALActions.IGNORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NALActions.BUFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NALActions.STORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[NALActions.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class ByteBufferBackedInputStream extends InputStream {
        private final ByteBuffer a;

        public ByteBufferBackedInputStream(H264TrackImpl h264TrackImpl, ByteBuffer byteBuffer) {
            this.a = byteBuffer.duplicate();
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.a.hasRemaining()) {
                return this.a.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (!this.a.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i2, this.a.remaining());
            this.a.get(bArr, i, iMin);
            return iMin;
        }
    }

    protected class CleanInputStream extends FilterInputStream {
        int a;
        int b;

        CleanInputStream(H264TrackImpl h264TrackImpl, InputStream inputStream) {
            super(inputStream);
            this.a = -1;
            this.b = -1;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i == 3 && this.a == 0 && this.b == 0) {
                this.a = -1;
                this.b = -1;
                i = super.read();
            }
            this.a = this.b;
            this.b = i;
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            bArr.getClass();
            if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            if (i2 == 0) {
                return 0;
            }
            int i3 = read();
            if (i3 == -1) {
                return -1;
            }
            bArr[i] = (byte) i3;
            int i4 = 1;
            while (i4 < i2) {
                try {
                    int i5 = read();
                    if (i5 == -1) {
                        break;
                    }
                    bArr[i + i4] = (byte) i5;
                    i4++;
                } catch (IOException unused) {
                }
            }
            return i4;
        }
    }

    private enum NALActions {
        IGNORE,
        BUFFER,
        STORE,
        END;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static NALActions[] valuesCustom() {
            NALActions[] nALActionsArrValuesCustom = values();
            int length = nALActionsArrValuesCustom.length;
            NALActions[] nALActionsArr = new NALActions[length];
            System.arraycopy(nALActionsArrValuesCustom, 0, nALActionsArr, 0, length);
            return nALActionsArr;
        }
    }

    private class ReaderWrapper {
        final ByteBuffer a;

        private ReaderWrapper(H264TrackImpl h264TrackImpl, DataSource dataSource) {
            this.a = dataSource.b(dataSource.f(), dataSource.size() - dataSource.f());
        }

        /* synthetic */ ReaderWrapper(H264TrackImpl h264TrackImpl, DataSource dataSource, ReaderWrapper readerWrapper) {
            this(h264TrackImpl, dataSource);
        }

        int a() {
            return this.a.get();
        }

        ByteBuffer a(int i) {
            ByteBuffer byteBufferDuplicate = this.a.duplicate();
            byteBufferDuplicate.position(this.a.position());
            byteBufferDuplicate.limit(byteBufferDuplicate.position() + i);
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.position() + i);
            return byteBufferDuplicate;
        }

        public long b() {
            return this.a.position();
        }

        void b(int i) {
            ByteBuffer byteBuffer = this.a;
            byteBuffer.position(byteBuffer.position() + i);
        }

        boolean c() {
            return this.a.hasRemaining();
        }

        public void d() {
            this.a.mark();
        }

        public void e() {
            this.a.reset();
        }
    }

    public class SEIMessage {
        int a;
        int b;
        boolean c;
        int d;
        int e;
        boolean f;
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
        int f1085q;
        int r;
        int s;
        SeqParameterSet t;

        /* JADX WARN: Code duplicated, block: B:54:0x014e  */
        /* JADX WARN: Code duplicated, block: B:56:0x0153  */
        /* JADX WARN: Code duplicated, block: B:58:0x0157  */
        /* JADX WARN: Code duplicated, block: B:59:0x015a  */
        public SEIMessage(H264TrackImpl h264TrackImpl, InputStream inputStream, SeqParameterSet seqParameterSet) throws IOException {
            int i;
            VUIParameters vUIParameters;
            HRDParameters hRDParameters;
            HRDParameters hRDParameters2;
            int i2;
            boolean z = false;
            this.a = 0;
            this.b = 0;
            this.t = seqParameterSet;
            inputStream.read();
            int iAvailable = inputStream.available();
            int i3 = 0;
            while (i3 < iAvailable) {
                this.a = z ? 1 : 0;
                this.b = z ? 1 : 0;
                int i4 = inputStream.read();
                int i5 = i3 + 1;
                while (i4 == 255) {
                    this.a += i4;
                    i4 = inputStream.read();
                    i5++;
                    z = false;
                }
                this.a += i4;
                int i6 = inputStream.read();
                i3 = i5 + 1;
                while (i6 == 255) {
                    this.b += i6;
                    i6 = inputStream.read();
                    i3++;
                    z = false;
                }
                int i7 = this.b + i6;
                this.b = i7;
                if (iAvailable - i3 < i7) {
                    i3 = iAvailable;
                } else if (this.a == 1) {
                    VUIParameters vUIParameters2 = seqParameterSet.L;
                    if (vUIParameters2 == null || (vUIParameters2.v == null && vUIParameters2.w == null && !vUIParameters2.u)) {
                        for (int i8 = 0; i8 < this.b; i8++) {
                            inputStream.read();
                            i3++;
                        }
                    } else {
                        byte[] bArr = new byte[i7];
                        inputStream.read(bArr);
                        i3 += this.b;
                        CAVLCReader cAVLCReader = new CAVLCReader(new ByteArrayInputStream(bArr));
                        VUIParameters vUIParameters3 = seqParameterSet.L;
                        HRDParameters hRDParameters3 = vUIParameters3.v;
                        if (hRDParameters3 == null && vUIParameters3.w == null) {
                            this.c = z;
                        } else {
                            this.c = true;
                            this.d = cAVLCReader.b(hRDParameters3.h + 1, "SEI: cpb_removal_delay");
                            this.e = cAVLCReader.b(seqParameterSet.L.v.i + 1, "SEI: dpb_removal_delay");
                        }
                        if (seqParameterSet.L.u) {
                            int iB = cAVLCReader.b(4, "SEI: pic_struct");
                            this.g = iB;
                            switch (iB) {
                                case 3:
                                case 4:
                                case 7:
                                    i = 2;
                                    break;
                                case 5:
                                case 6:
                                case 8:
                                    i = 3;
                                    break;
                                default:
                                    i = 1;
                                    break;
                            }
                            for (int i9 = 0; i9 < i; i9++) {
                                boolean zA = cAVLCReader.a("pic_timing SEI: clock_timestamp_flag[" + i9 + "]");
                                this.f = zA;
                                if (zA) {
                                    this.h = cAVLCReader.b(2, "pic_timing SEI: ct_type");
                                    this.i = cAVLCReader.b(1, "pic_timing SEI: nuit_field_based_flag");
                                    this.j = cAVLCReader.b(5, "pic_timing SEI: counting_type");
                                    this.k = cAVLCReader.b(1, "pic_timing SEI: full_timestamp_flag");
                                    this.l = cAVLCReader.b(1, "pic_timing SEI: discontinuity_flag");
                                    this.m = cAVLCReader.b(1, "pic_timing SEI: cnt_dropped_flag");
                                    this.n = cAVLCReader.b(8, "pic_timing SEI: n_frames");
                                    if (this.k == 1) {
                                        this.o = cAVLCReader.b(6, "pic_timing SEI: seconds_value");
                                        this.p = cAVLCReader.b(6, "pic_timing SEI: minutes_value");
                                    } else {
                                        if (cAVLCReader.a("pic_timing SEI: seconds_flag")) {
                                            this.o = cAVLCReader.b(6, "pic_timing SEI: seconds_value");
                                            if (cAVLCReader.a("pic_timing SEI: minutes_flag")) {
                                                this.p = cAVLCReader.b(6, "pic_timing SEI: minutes_value");
                                                if (cAVLCReader.a("pic_timing SEI: hours_flag")) {
                                                }
                                            }
                                        }
                                        vUIParameters = seqParameterSet.L;
                                        hRDParameters = vUIParameters.v;
                                        if (hRDParameters != null) {
                                            i2 = hRDParameters.j;
                                        } else {
                                            hRDParameters2 = vUIParameters.w;
                                            if (hRDParameters2 != null) {
                                                i2 = hRDParameters2.j;
                                            } else {
                                                this.r = 24;
                                            }
                                            this.s = cAVLCReader.b(24, "pic_timing SEI: time_offset");
                                        }
                                        this.r = i2;
                                        this.s = cAVLCReader.b(24, "pic_timing SEI: time_offset");
                                    }
                                    this.f1085q = cAVLCReader.b(5, "pic_timing SEI: hours_value");
                                    vUIParameters = seqParameterSet.L;
                                    hRDParameters = vUIParameters.v;
                                    if (hRDParameters != null) {
                                        i2 = hRDParameters.j;
                                    } else {
                                        hRDParameters2 = vUIParameters.w;
                                        if (hRDParameters2 != null) {
                                            i2 = hRDParameters2.j;
                                        } else {
                                            this.r = 24;
                                        }
                                        this.s = cAVLCReader.b(24, "pic_timing SEI: time_offset");
                                    }
                                    this.r = i2;
                                    this.s = cAVLCReader.b(24, "pic_timing SEI: time_offset");
                                }
                            }
                        }
                    }
                } else {
                    for (int i10 = 0; i10 < this.b; i10++) {
                        inputStream.read();
                        i3++;
                    }
                }
                H264TrackImpl.x.fine(toString());
                z = false;
            }
        }

        public String toString() {
            String str = "SEIMessage{payloadType=" + this.a + ", payloadSize=" + this.b;
            if (this.a == 1) {
                VUIParameters vUIParameters = this.t.L;
                if (vUIParameters.v != null || vUIParameters.w != null) {
                    str = String.valueOf(str) + ", cpb_removal_delay=" + this.d + ", dpb_removal_delay=" + this.e;
                }
                if (this.t.L.u) {
                    str = String.valueOf(str) + ", pic_struct=" + this.g;
                    if (this.f) {
                        str = String.valueOf(str) + ", ct_type=" + this.h + ", nuit_field_based_flag=" + this.i + ", counting_type=" + this.j + ", full_timestamp_flag=" + this.k + ", discontinuity_flag=" + this.l + ", cnt_dropped_flag=" + this.m + ", n_frames=" + this.n + ", seconds_value=" + this.o + ", minutes_value=" + this.p + ", hours_value=" + this.f1085q + ", time_offset_length=" + this.r + ", time_offset=" + this.s;
                    }
                }
            }
            return String.valueOf(str) + '}';
        }
    }

    public static class SliceHeader {
        public int a;
        public SliceType b;
        public int c;
        public int d;
        public int e;
        public boolean f;
        public boolean g;
        public int h;
        public int i;
        public int j;

        public enum SliceType {
            P,
            B,
            I,
            SP,
            SI;

            /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
            public static SliceType[] valuesCustom() {
                SliceType[] sliceTypeArrValuesCustom = values();
                int length = sliceTypeArrValuesCustom.length;
                SliceType[] sliceTypeArr = new SliceType[length];
                System.arraycopy(sliceTypeArrValuesCustom, 0, sliceTypeArr, 0, length);
                return sliceTypeArr;
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003e  */
        /* JADX WARN: Code duplicated, block: B:16:0x0057  */
        /* JADX WARN: Code duplicated, block: B:18:0x0061  */
        /* JADX WARN: Code duplicated, block: B:20:0x006b  */
        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
        public SliceHeader(InputStream inputStream, SeqParameterSet seqParameterSet, PictureParameterSet pictureParameterSet, boolean z) throws IOException {
            boolean zA;
            SliceType sliceType;
            this.f = false;
            this.g = false;
            inputStream.read();
            CAVLCReader cAVLCReader = new CAVLCReader(inputStream);
            this.a = cAVLCReader.c("SliceHeader: first_mb_in_slice");
            switch (cAVLCReader.c("SliceHeader: slice_type")) {
                case 0:
                case 5:
                    sliceType = SliceType.P;
                    break;
                case 1:
                case 6:
                    sliceType = SliceType.B;
                    break;
                case 2:
                case 7:
                    sliceType = SliceType.I;
                    break;
                case 3:
                case 8:
                    sliceType = SliceType.SP;
                    break;
                case 4:
                case 9:
                    sliceType = SliceType.SI;
                    break;
                default:
                    this.c = cAVLCReader.c("SliceHeader: pic_parameter_set_id");
                    if (seqParameterSet.z) {
                        this.d = cAVLCReader.b(2, "SliceHeader: colour_plane_id");
                    }
                    this.e = cAVLCReader.b(seqParameterSet.j + 4, "SliceHeader: frame_num");
                    if (!seqParameterSet.E) {
                        zA = cAVLCReader.a("SliceHeader: field_pic_flag");
                        this.f = zA;
                        if (zA) {
                            this.g = cAVLCReader.a("SliceHeader: bottom_field_flag");
                        }
                    }
                    if (z) {
                        this.h = cAVLCReader.c("SliceHeader: idr_pic_id");
                        if (seqParameterSet.a == 0) {
                            this.i = cAVLCReader.b(seqParameterSet.k + 4, "SliceHeader: pic_order_cnt_lsb");
                            if (pictureParameterSet.g || this.f) {
                            }
                            this.j = cAVLCReader.b("SliceHeader: delta_pic_order_cnt_bottom");
                            return;
                        }
                    }
            }
            this.b = sliceType;
            this.c = cAVLCReader.c("SliceHeader: pic_parameter_set_id");
            if (seqParameterSet.z) {
                this.d = cAVLCReader.b(2, "SliceHeader: colour_plane_id");
            }
            this.e = cAVLCReader.b(seqParameterSet.j + 4, "SliceHeader: frame_num");
            if (!seqParameterSet.E) {
                zA = cAVLCReader.a("SliceHeader: field_pic_flag");
                this.f = zA;
                if (zA) {
                    this.g = cAVLCReader.a("SliceHeader: bottom_field_flag");
                }
            }
            if (z) {
                this.h = cAVLCReader.c("SliceHeader: idr_pic_id");
                if (seqParameterSet.a == 0) {
                    this.i = cAVLCReader.b(seqParameterSet.k + 4, "SliceHeader: pic_order_cnt_lsb");
                    if (pictureParameterSet.g) {
                    }
                }
            }
        }

        public String toString() {
            return "SliceHeader{first_mb_in_slice=" + this.a + ", slice_type=" + this.b + ", pic_parameter_set_id=" + this.c + ", colour_plane_id=" + this.d + ", frame_num=" + this.e + ", field_pic_flag=" + this.f + ", bottom_field_flag=" + this.g + ", idr_pic_id=" + this.h + ", pic_order_cnt_lsb=" + this.i + ", delta_pic_order_cnt_bottom=" + this.j + '}';
        }
    }

    public H264TrackImpl(DataSource dataSource, String str, long j, int i) throws IOException {
        this.u = true;
        this.v = str;
        this.o = j;
        this.p = i;
        if (j > 0 && i > 0) {
            this.u = false;
        }
        a(dataSource);
    }

    private NALActions a(int i, int i2, ByteBuffer byteBuffer) throws IOException {
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return NALActions.STORE;
            case 6:
                this.s = new SEIMessage(this, a(new ByteBufferBackedInputStream(this, byteBuffer)), this.i);
                return NALActions.BUFFER;
            case 7:
                if (this.i == null) {
                    InputStream inputStreamA = a(new ByteBufferBackedInputStream(this, byteBuffer));
                    inputStreamA.read();
                    this.i = SeqParameterSet.a(inputStreamA);
                    this.k.add(a(byteBuffer));
                    m();
                }
                return NALActions.IGNORE;
            case 8:
                if (this.j == null) {
                    ByteBufferBackedInputStream byteBufferBackedInputStream = new ByteBufferBackedInputStream(this, byteBuffer);
                    byteBufferBackedInputStream.read();
                    this.j = PictureParameterSet.a(byteBufferBackedInputStream);
                    this.l.add(a(byteBuffer));
                }
                return NALActions.IGNORE;
            case 9:
                int i3 = byteBuffer.get(byteBuffer.position() + 1) >> 5;
                x.fine("Access unit delimiter type: " + i3);
                return NALActions.BUFFER;
            case 10:
            case 11:
                return NALActions.END;
            default:
                System.err.println("Unknown NAL unit type: " + i2);
                return NALActions.IGNORE;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void a(DataSource dataSource) throws IOException {
        this.c = new ReaderWrapper(this, dataSource, null);
        this.f = new LinkedList();
        this.g = new LinkedList();
        this.h = new LinkedList();
        this.d = new LinkedList();
        if (!p()) {
            throw new IOException();
        }
        if (!q()) {
            throw new IOException();
        }
        this.b = new SampleDescriptionBox();
        VisualSampleEntry visualSampleEntry = new VisualSampleEntry("avc1");
        visualSampleEntry.a(1);
        visualSampleEntry.b(24);
        visualSampleEntry.c(1);
        visualSampleEntry.a(72.0d);
        visualSampleEntry.b(72.0d);
        visualSampleEntry.e(this.m);
        visualSampleEntry.d(this.n);
        visualSampleEntry.a("AVC Coding");
        AvcConfigurationBox avcConfigurationBox = new AvcConfigurationBox();
        avcConfigurationBox.b(this.k);
        avcConfigurationBox.a(this.l);
        avcConfigurationBox.a(this.i.x);
        avcConfigurationBox.b(this.i.f1117q);
        avcConfigurationBox.d(this.i.n);
        avcConfigurationBox.c(this.i.o);
        avcConfigurationBox.e(this.i.i.a());
        avcConfigurationBox.f(1);
        avcConfigurationBox.g(3);
        avcConfigurationBox.h(this.k.get(0)[1]);
        visualSampleEntry.a(avcConfigurationBox);
        this.b.a((Box) visualSampleEntry);
        this.a.a(new Date());
        this.a.b(new Date());
        this.a.a(this.v);
        this.a.a(this.o);
        this.a.b(this.m);
        this.a.a(this.n);
    }

    static byte[] a(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        int iRemaining = byteBufferDuplicate.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBufferDuplicate.get(bArr, 0, iRemaining);
        return bArr;
    }

    static /* synthetic */ int[] k() {
        int[] iArr = y;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[NALActions.valuesCustom().length];
        try {
            iArr2[NALActions.BUFFER.ordinal()] = 2;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[NALActions.END.ordinal()] = 4;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[NALActions.IGNORE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[NALActions.STORE.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        y = iArr2;
        return iArr2;
    }

    private void m() {
        PrintStream printStream;
        String str;
        if (this.u) {
            VUIParameters vUIParameters = this.i.L;
            if (vUIParameters != null) {
                long j = vUIParameters.r >> 1;
                this.o = j;
                int i = vUIParameters.f1118q;
                this.p = i;
                if (j != 0 && i != 0) {
                    return;
                }
                printStream = System.err;
                str = "Warning: vuiParams contain invalid values: time_scale: " + this.o + " and frame_tick: " + this.p + ". Setting frame rate to 25fps";
            } else {
                printStream = System.err;
                str = "Warning: Can't determine frame rate. Guessing 25 fps";
            }
            printStream.println(str);
            this.o = 90000L;
            this.p = 3600;
        }
    }

    private boolean n() {
        byte[] bArr = {-1, -1, -1, -1};
        while (this.c.c()) {
            bArr[0] = bArr[1];
            bArr[1] = bArr[2];
            bArr[2] = bArr[3];
            byte bA = (byte) this.c.a();
            bArr[3] = bA;
            byte b = bArr[0];
            if (b == 0 && bArr[1] == 0 && bArr[2] == 0 && bA == 1) {
                this.r = this.f1084q;
                this.f1084q = 4;
                return true;
            }
            if (b == 0 && bArr[1] == 0 && bArr[2] == 1) {
                this.r = this.f1084q;
                this.f1084q = 3;
                return true;
            }
        }
        if (bArr[0] == -1 && bArr[1] == -1 && bArr[2] == -1 && bArr[3] == -1) {
            return false;
        }
        this.r = 0;
        this.f1084q = 0;
        return true;
    }

    private boolean p() {
        int i;
        boolean z;
        int i2;
        if (this.e) {
            return true;
        }
        this.e = true;
        n();
        this.c.d();
        long jB = this.c.b();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (n()) {
            long jB2 = this.c.b();
            int i4 = (int) ((jB2 - jB) - ((long) this.r));
            this.c.e();
            ByteBuffer byteBufferA = this.c.a(i4);
            byte b = byteBufferA.get(byteBufferA.position());
            int i5 = (b >> 5) & 3;
            int i6 = b & Ascii.US;
            int i7 = k()[a(i5, i6, byteBufferA).ordinal()];
            if (i7 == 2) {
                arrayList.add(byteBufferA);
            } else if (i7 == 3) {
                i3++;
                arrayList.add(byteBufferA);
                if (i6 == 5) {
                    i = 38;
                    z = true;
                } else {
                    i = 22;
                    z = false;
                }
                if (new SliceHeader(a(new ByteBufferBackedInputStream(this, (ByteBuffer) arrayList.get(arrayList.size() - 1))), this.i, this.j, z).b == SliceHeader.SliceType.B) {
                    i += 4;
                }
                Sample sampleA = a(arrayList);
                ArrayList arrayList2 = new ArrayList();
                this.d.add(sampleA);
                if (i6 == 5) {
                    this.h.add(Integer.valueOf(i3));
                }
                SEIMessage sEIMessage = this.s;
                if (sEIMessage == null || sEIMessage.n == 0) {
                    this.t = 0;
                }
                if (sEIMessage == null || !sEIMessage.f) {
                    i2 = (sEIMessage == null || !sEIMessage.c) ? 0 : sEIMessage.e / 2;
                } else {
                    i2 = sEIMessage.n - this.t;
                }
                this.f.add(new CompositionTimeToSample.Entry(1, i2 * this.p));
                this.g.add(new SampleDependencyTypeBox.Entry(i));
                this.t++;
                arrayList = arrayList2;
            } else if (i7 == 4) {
                return true;
            }
            this.c.b(this.f1084q);
            this.c.d();
            jB = jB2;
        }
        long[] jArr = new long[this.d.size()];
        this.w = jArr;
        Arrays.fill(jArr, this.p);
        return true;
    }

    private boolean q() {
        int iC;
        SeqParameterSet seqParameterSet = this.i;
        this.m = (seqParameterSet.m + 1) * 16;
        int iB = seqParameterSet.E ? 1 : 2;
        this.n = (seqParameterSet.l + 1) * 16 * iB;
        if (seqParameterSet.F) {
            if ((!seqParameterSet.z ? seqParameterSet.i.a() : 0) != 0) {
                iC = this.i.i.c();
                iB *= this.i.i.b();
            } else {
                iC = 1;
            }
            int i = this.m;
            SeqParameterSet seqParameterSet2 = this.i;
            this.m = i - (iC * (seqParameterSet2.G + seqParameterSet2.H));
            this.n -= iB * (seqParameterSet2.I + seqParameterSet2.J);
        }
        return true;
    }

    protected Sample a(List<? extends ByteBuffer> list) {
        byte[] bArr = new byte[list.size() * 4];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Iterator<? extends ByteBuffer> it = list.iterator();
        while (it.hasNext()) {
            byteBufferWrap.putInt(it.next().remaining());
        }
        ByteBuffer[] byteBufferArr = new ByteBuffer[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            int i2 = i * 2;
            byteBufferArr[i2] = ByteBuffer.wrap(bArr, i * 4, 4);
            byteBufferArr[i2 + 1] = list.get(i);
        }
        return new SampleImpl(byteBufferArr);
    }

    protected InputStream a(InputStream inputStream) {
        return new CleanInputStream(this, inputStream);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.d;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] b() {
        return this.w;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String c() {
        return "vide";
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox d() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return this.f;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.a;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return this.g;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        long[] jArr = new long[this.h.size()];
        for (int i = 0; i < this.h.size(); i++) {
            jArr[i] = this.h.get(i).intValue();
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractMediaHeaderBox f() {
        return new VideoMediaHeaderBox();
    }
}
