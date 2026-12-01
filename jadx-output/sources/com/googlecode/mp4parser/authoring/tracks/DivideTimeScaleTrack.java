package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DivideTimeScaleTrack implements Track {
    Track a;
    private int b;

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.a.a();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] b() {
        long[] jArr = new long[this.a.b().length];
        new LinkedList();
        for (int i = 0; i < this.a.b().length; i++) {
            jArr[i] = this.a.b()[i] / ((long) this.b);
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
        long j = 0;
        for (long j2 : b()) {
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
        return k();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        TrackMetaData trackMetaData = (TrackMetaData) this.a.h().clone();
        trackMetaData.a(this.a.h().g() / ((long) this.b));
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

    List<CompositionTimeToSample.Entry> k() {
        List<CompositionTimeToSample.Entry> listG = this.a.g();
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listG.size());
        for (CompositionTimeToSample.Entry entry : listG) {
            arrayList.add(new CompositionTimeToSample.Entry(entry.a(), entry.b() / this.b));
        }
        return arrayList;
    }

    public String toString() {
        return "MultiplyTimeScaleTrack{source=" + this.a + '}';
    }
}
