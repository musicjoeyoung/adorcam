package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.AbstractMediaHeaderBox;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SoundMediaHeaderBox;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class EC3TrackImpl extends AbstractTrack {
    private final DataSource a;
    TrackMetaData b;
    SampleDescriptionBox c;
    private int d;
    private int e;
    private List<BitStreamInfo> f;
    private List<Sample> g;
    private long[] h;

    /* JADX INFO: renamed from: com.googlecode.mp4parser.authoring.tracks.EC3TrackImpl$1, reason: invalid class name */
    class AnonymousClass1 implements Sample {
        final /* synthetic */ EC3TrackImpl a;
        private final /* synthetic */ int b;

        @Override // com.googlecode.mp4parser.authoring.Sample
        public long a() {
            return this.a.e;
        }

        @Override // com.googlecode.mp4parser.authoring.Sample
        public void a(WritableByteChannel writableByteChannel) {
            this.a.a.a(this.b, this.a.e, writableByteChannel);
        }

        @Override // com.googlecode.mp4parser.authoring.Sample
        public ByteBuffer b() {
            try {
                return this.a.a.b(this.b, this.a.e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static class BitStreamInfo extends EC3SpecificBox.Entry {
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;

        @Override // com.googlecode.mp4parser.boxes.EC3SpecificBox.Entry
        public String toString() {
            return "BitStreamInfo{frameSize=" + this.j + ", substreamid=" + this.k + ", bitrate=" + this.l + ", samplerate=" + this.m + ", strmtyp=" + this.n + ", chanmap=" + this.o + '}';
        }
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.g;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] b() {
        return this.h;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String c() {
        return "soun";
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox d() {
        return this.c;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractMediaHeaderBox f() {
        return new SoundMediaHeaderBox();
    }

    public String toString() {
        return "EC3TrackImpl{bitrate=" + this.d + ", bitStreamInfos=" + this.f + '}';
    }
}
