package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ReplaceSampleTrack extends AbstractTrack {
    Track a;
    private long b;
    private Sample c;
    private List<Sample> d;

    private class ReplaceASingleEntryList extends AbstractList<Sample> {
        final /* synthetic */ ReplaceSampleTrack a;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Sample get(int i) {
            return this.a.b == ((long) i) ? this.a.c : this.a.a.a().get(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.a.a().size();
        }
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.d;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public synchronized long[] b() {
        return this.a.b();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String c() {
        return this.a.c();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox d() {
        return this.a.d();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public Box f() {
        return this.a.f();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return this.a.g();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.a.h();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return this.a.i();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public synchronized long[] j() {
        return this.a.j();
    }
}
