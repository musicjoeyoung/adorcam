package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MultiplyTimeScaleTrack implements Track {
    Track a;
    private int b;

    static List<CompositionTimeToSample.Entry> a(List<CompositionTimeToSample.Entry> list, int i) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (CompositionTimeToSample.Entry entry : list) {
            arrayList.add(new CompositionTimeToSample.Entry(entry.a(), entry.b() * i));
        }
        return arrayList;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.a.a();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] b() {
        long[] jArr = new long[this.a.b().length];
        for (int i = 0; i < this.a.b().length; i++) {
            jArr[i] = this.a.b()[i] * ((long) this.b);
        }
        return jArr;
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
        return this.a.e() * ((long) this.b);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public Box f() {
        return this.a.f();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return a(this.a.g(), this.b);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        TrackMetaData trackMetaData = (TrackMetaData) this.a.h().clone();
        trackMetaData.a(this.a.h().g() * ((long) this.b));
        return trackMetaData;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return this.a.i();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        return this.a.j();
    }

    public String toString() {
        return "MultiplyTimeScaleTrack{source=" + this.a + '}';
    }
}
