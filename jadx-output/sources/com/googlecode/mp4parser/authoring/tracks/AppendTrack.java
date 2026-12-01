package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.util.Logger;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AppendTrack extends AbstractTrack {
    Track[] a;
    SampleDescriptionBox b;

    static {
        Logger.a(AppendTrack.class);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        ArrayList arrayList = new ArrayList();
        for (Track track : this.a) {
            arrayList.addAll(track.a());
        }
        return arrayList;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public synchronized long[] b() {
        long[] jArr;
        int length = 0;
        for (Track track : this.a) {
            length += track.b().length;
        }
        jArr = new long[length];
        for (Track track2 : this.a) {
            for (long j : track2.b()) {
                jArr[0] = j;
            }
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String c() {
        return this.a[0].c();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox d() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public Box f() {
        return this.a[0].f();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        if (this.a[0].g() == null || this.a[0].g().isEmpty()) {
            return null;
        }
        LinkedList<int[]> linkedList = new LinkedList();
        for (Track track : this.a) {
            linkedList.add(CompositionTimeToSample.a(track.g()));
        }
        LinkedList linkedList2 = new LinkedList();
        for (int[] iArr : linkedList) {
            for (int i : iArr) {
                if (linkedList2.isEmpty() || ((CompositionTimeToSample.Entry) linkedList2.getLast()).b() != i) {
                    linkedList2.add(new CompositionTimeToSample.Entry(1, i));
                } else {
                    CompositionTimeToSample.Entry entry = (CompositionTimeToSample.Entry) linkedList2.getLast();
                    entry.a(entry.a() + 1);
                }
            }
        }
        return linkedList2;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.a[0].h();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        if (this.a[0].i() == null || this.a[0].i().isEmpty()) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (Track track : this.a) {
            linkedList.addAll(track.i());
        }
        return linkedList;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        if (this.a[0].j() == null || this.a[0].j().length <= 0) {
            return null;
        }
        int length = 0;
        for (Track track : this.a) {
            length += track.j().length;
        }
        long[] jArr = new long[length];
        long size = 0;
        int i = 0;
        for (Track track2 : this.a) {
            long[] jArrJ = track2.j();
            int length2 = jArrJ.length;
            int i2 = 0;
            while (i2 < length2) {
                jArr[i] = jArrJ[i2] + size;
                i2++;
                i++;
            }
            size += (long) track2.a().size();
        }
        return jArr;
    }
}
