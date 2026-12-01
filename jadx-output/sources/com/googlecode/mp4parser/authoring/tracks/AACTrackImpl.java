package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SoundMediaHeaderBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.AudioSpecificConfig;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderConfigDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.SLConfigDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AACTrackImpl extends AbstractTrack {
    static Map<Integer, String> j;
    public static Map<Integer, Integer> k;
    SampleDescriptionBox b;
    long[] c;
    AdtsHeader d;
    int e;
    long f;
    long g;
    private List<Sample> h;
    TrackMetaData a = new TrackMetaData();
    private String i = "eng";

    class AdtsHeader {
        int a;
        int b;
        int c;
        int d;
        int e;
        int f;

        AdtsHeader(AACTrackImpl aACTrackImpl) {
        }

        int a() {
            return (this.b == 0 ? 2 : 0) + 7;
        }
    }

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(1, "AAC Main");
        j.put(2, "AAC LC (Low Complexity)");
        j.put(3, "AAC SSR (Scalable Sample Rate)");
        j.put(4, "AAC LTP (Long Term Prediction)");
        j.put(5, "SBR (Spectral Band Replication)");
        j.put(6, "AAC Scalable");
        j.put(7, "TwinVQ");
        j.put(8, "CELP (Code Excited Linear Prediction)");
        j.put(9, "HXVC (Harmonic Vector eXcitation Coding)");
        j.put(10, "Reserved");
        j.put(11, "Reserved");
        j.put(12, "TTSI (Text-To-Speech Interface)");
        j.put(13, "Main Synthesis");
        j.put(14, "Wavetable Synthesis");
        j.put(15, "General MIDI");
        j.put(16, "Algorithmic Synthesis and Audio Effects");
        j.put(17, "ER (Error Resilient) AAC LC");
        j.put(18, "Reserved");
        j.put(19, "ER AAC LTP");
        j.put(20, "ER AAC Scalable");
        j.put(21, "ER TwinVQ");
        j.put(22, "ER BSAC (Bit-Sliced Arithmetic Coding)");
        j.put(23, "ER AAC LD (Low Delay)");
        j.put(24, "ER CELP");
        j.put(25, "ER HVXC");
        j.put(26, "ER HILN (Harmonic and Individual Lines plus Noise)");
        j.put(27, "ER Parametric");
        j.put(28, "SSC (SinuSoidal Coding)");
        j.put(29, "PS (Parametric Stereo)");
        j.put(30, "MPEG Surround");
        j.put(31, "(Escape value)");
        j.put(32, "Layer-1");
        j.put(33, "Layer-2");
        j.put(34, "Layer-3");
        j.put(35, "DST (Direct Stream Transfer)");
        j.put(36, "ALS (Audio Lossless)");
        j.put(37, "SLS (Scalable LosslesS)");
        j.put(38, "SLS non-core");
        j.put(39, "ER AAC ELD (Enhanced Low Delay)");
        j.put(40, "SMR (Symbolic Music Representation) Simple");
        j.put(41, "SMR Main");
        j.put(42, "USAC (Unified Speech and Audio Coding) (no SBR)");
        j.put(43, "SAOC (Spatial Audio Object Coding)");
        j.put(44, "LD MPEG Surround");
        j.put(45, "USAC");
        HashMap map2 = new HashMap();
        k = map2;
        map2.put(96000, 0);
        k.put(88200, 1);
        k.put(64000, 2);
        k.put(48000, 3);
        k.put(44100, 4);
        k.put(32000, 5);
        k.put(24000, 6);
        k.put(22050, 7);
        k.put(16000, 8);
        k.put(12000, 9);
        k.put(11025, 10);
        k.put(8000, 11);
        k.put(0, 96000);
        k.put(1, 88200);
        k.put(2, 64000);
        k.put(3, 48000);
        k.put(4, 44100);
        k.put(5, 32000);
        k.put(6, 24000);
        k.put(7, 22050);
        k.put(8, 16000);
        k.put(9, 12000);
        k.put(10, 11025);
        k.put(11, 8000);
    }

    public AACTrackImpl(DataSource dataSource) throws IOException {
        a(dataSource);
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
        this.h = new ArrayList();
        AdtsHeader adtsHeaderC = c(dataSource);
        this.d = adtsHeaderC;
        double d = ((double) adtsHeaderC.c) / 1024.0d;
        double size = ((double) this.h.size()) / d;
        LinkedList linkedList = new LinkedList();
        Iterator<Sample> it = this.h.iterator();
        long j2 = 0;
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            int iA = (int) it.next().a();
            j2 += (long) iA;
            linkedList.add(Integer.valueOf(iA));
            while (linkedList.size() > d) {
                linkedList.pop();
            }
            if (linkedList.size() == ((int) d)) {
                Iterator it2 = linkedList.iterator();
                while (it2.hasNext()) {
                    iIntValue += ((Integer) it2.next()).intValue();
                }
                double size2 = ((((double) iIntValue) * 8.0d) / ((double) linkedList.size())) * d;
                if (size2 > this.f) {
                    this.f = (int) size2;
                }
            }
        }
        this.g = (int) ((j2 * 8) / size);
        this.e = 1536;
        this.b = new SampleDescriptionBox();
        AudioSampleEntry audioSampleEntry = new AudioSampleEntry("mp4a");
        int i = this.d.d;
        if (i == 7) {
            i = 8;
        }
        audioSampleEntry.b(i);
        audioSampleEntry.b(2);
        audioSampleEntry.b(this.d.c);
        audioSampleEntry.a(1);
        audioSampleEntry.c(16);
        ESDescriptorBox eSDescriptorBox = new ESDescriptorBox();
        ESDescriptor eSDescriptor = new ESDescriptor();
        eSDescriptor.a(0);
        SLConfigDescriptor sLConfigDescriptor = new SLConfigDescriptor();
        sLConfigDescriptor.a(2);
        eSDescriptor.a(sLConfigDescriptor);
        DecoderConfigDescriptor decoderConfigDescriptor = new DecoderConfigDescriptor();
        decoderConfigDescriptor.b(64);
        decoderConfigDescriptor.c(5);
        decoderConfigDescriptor.a(this.e);
        decoderConfigDescriptor.b(this.f);
        decoderConfigDescriptor.a(this.g);
        AudioSpecificConfig audioSpecificConfig = new AudioSpecificConfig();
        audioSpecificConfig.a(2);
        audioSpecificConfig.c(this.d.a);
        audioSpecificConfig.b(this.d.d);
        decoderConfigDescriptor.a(audioSpecificConfig);
        eSDescriptor.a(decoderConfigDescriptor);
        ByteBuffer byteBufferD = eSDescriptor.d();
        eSDescriptorBox.a(eSDescriptor);
        eSDescriptorBox.g(byteBufferD);
        audioSampleEntry.a(eSDescriptorBox);
        this.b.a((Box) audioSampleEntry);
        this.a.a(new Date());
        this.a.b(new Date());
        this.a.a(this.i);
        this.a.a(1.0f);
        this.a.a(this.d.c);
        long[] jArr = new long[this.h.size()];
        this.c = jArr;
        Arrays.fill(jArr, 1024L);
    }

    private AdtsHeader b(DataSource dataSource) throws IOException {
        AdtsHeader adtsHeader = new AdtsHeader(this);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(7);
        while (byteBufferAllocate.position() < 7) {
            if (dataSource.read(byteBufferAllocate) == -1) {
                return null;
            }
        }
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer((ByteBuffer) byteBufferAllocate.rewind());
        if (bitReaderBuffer.a(12) != 4095) {
            throw new IOException("Expected Start Word 0xfff");
        }
        bitReaderBuffer.a(1);
        bitReaderBuffer.a(2);
        adtsHeader.b = bitReaderBuffer.a(1);
        bitReaderBuffer.a(2);
        int iA = bitReaderBuffer.a(4);
        adtsHeader.a = iA;
        adtsHeader.c = k.get(Integer.valueOf(iA)).intValue();
        bitReaderBuffer.a(1);
        adtsHeader.d = bitReaderBuffer.a(3);
        bitReaderBuffer.a(1);
        bitReaderBuffer.a(1);
        bitReaderBuffer.a(1);
        bitReaderBuffer.a(1);
        adtsHeader.e = bitReaderBuffer.a(13);
        bitReaderBuffer.a(11);
        int iA2 = bitReaderBuffer.a(2) + 1;
        adtsHeader.f = iA2;
        if (iA2 != 1) {
            throw new IOException("This muxer can only work with 1 AAC frame per ADTS frame");
        }
        if (adtsHeader.b == 0) {
            dataSource.read(ByteBuffer.allocate(2));
        }
        return adtsHeader;
    }

    private AdtsHeader c(DataSource dataSource) throws IOException {
        AdtsHeader adtsHeader = null;
        while (true) {
            AdtsHeader adtsHeaderB = b(dataSource);
            if (adtsHeaderB == null) {
                return adtsHeader;
            }
            if (adtsHeader == null) {
                adtsHeader = adtsHeaderB;
            }
            ByteBuffer byteBufferB = dataSource.b(dataSource.f(), adtsHeaderB.e - adtsHeaderB.a());
            this.h.add(new SampleImpl(byteBufferB));
            dataSource.a((dataSource.f() + ((long) adtsHeaderB.e)) - ((long) adtsHeaderB.a()));
            byteBufferB.rewind();
        }
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.h;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] b() {
        return this.c;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String c() {
        return "soun";
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox d() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public Box f() {
        return new SoundMediaHeaderBox();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.a;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        return null;
    }

    public String toString() {
        return "AACTrackImpl{sampleRate=" + this.d.c + ", channelconfig=" + this.d.d + '}';
    }
}
