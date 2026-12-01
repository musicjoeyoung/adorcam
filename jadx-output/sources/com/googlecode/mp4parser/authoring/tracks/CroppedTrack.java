package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public class CroppedTrack extends AbstractTrack {
    Track a;
    private int b;
    private int c;

    static List<CompositionTimeToSample.Entry> a(List<CompositionTimeToSample.Entry> list, long j, long j2) {
        CompositionTimeToSample.Entry next;
        CompositionTimeToSample.Entry entry;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ListIterator<CompositionTimeToSample.Entry> listIterator = list.listIterator();
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        while (true) {
            next = listIterator.next();
            if (((long) next.a()) + jA > j) {
                break;
            }
            jA += (long) next.a();
        }
        if (((long) next.a()) + jA >= j2) {
            entry = new CompositionTimeToSample.Entry((int) (j2 - j), next.b());
        } else {
            arrayList.add(new CompositionTimeToSample.Entry((int) ((((long) next.a()) + jA) - j), next.b()));
            while (true) {
                jA += (long) next.a();
                if (!listIterator.hasNext()) {
                    break;
                }
                next = listIterator.next();
                if (((long) next.a()) + jA >= j2) {
                    break;
                }
                arrayList.add(next);
            }
            entry = new CompositionTimeToSample.Entry((int) (j2 - jA), next.b());
        }
        arrayList.add(entry);
        return arrayList;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.a.a().subList(this.b, this.c);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public synchronized long[] b() {
        long[] jArr;
        int i = this.c - this.b;
        jArr = new long[i];
        System.arraycopy(this.a.b(), this.b, jArr, 0, i);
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
    public Box f() {
        return this.a.f();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return a(this.a.g(), this.b, this.c);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.a.h();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        if (this.a.i() == null || this.a.i().isEmpty()) {
            return null;
        }
        return this.a.i().subList(this.b, this.c);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public synchronized long[] j() {
        if (this.a.j() == null) {
            return null;
        }
        long[] jArrJ = this.a.j();
        int length = jArrJ.length;
        int i = 0;
        while (i < jArrJ.length && jArrJ[i] < this.b) {
            i++;
        }
        while (length > 0 && this.c < jArrJ[length - 1]) {
            length--;
        }
        long[] jArrCopyOfRange = Arrays.copyOfRange(this.a.j(), i, length);
        for (int i2 = 0; i2 < jArrCopyOfRange.length; i2++) {
            jArrCopyOfRange[i2] = jArrCopyOfRange[i2] - ((long) this.b);
        }
        return jArrCopyOfRange;
    }
}
