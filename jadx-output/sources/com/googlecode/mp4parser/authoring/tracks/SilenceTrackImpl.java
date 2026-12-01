package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SilenceTrackImpl implements Track {
    Track a;
    List<Sample> b;
    long[] c;

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] b() {
        return this.c;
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
    public long e() {
        long j = 0;
        for (long j2 : this.c) {
            j += j2;
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public Box f() {
        return this.a.f();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.a.h();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        return null;
    }
}
