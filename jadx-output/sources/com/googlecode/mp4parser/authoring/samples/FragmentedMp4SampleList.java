package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import java.lang.ref.SoftReference;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentedMp4SampleList extends AbstractList<Sample> {
    Container a;
    IsoFile[] b;
    TrackBox c;
    TrackExtendsBox d;
    private SoftReference<Sample>[] e;
    private List<TrackFragmentBox> f;
    private int g = -1;

    public FragmentedMp4SampleList(long j, Container container, IsoFile... isoFileArr) {
        this.c = null;
        this.d = null;
        this.a = container;
        this.b = isoFileArr;
        for (TrackBox trackBox : ((MovieBox) container.a(MovieBox.class).get(0)).a(TrackBox.class)) {
            if (trackBox.n().t() == j) {
                this.c = trackBox;
            }
        }
        if (this.c == null) {
            throw new RuntimeException("This MP4 does not contain track " + j);
        }
        Iterator<Box> it = Path.b(container, "moov/mvex/trex").iterator();
        while (it.hasNext()) {
            TrackExtendsBox trackExtendsBox = (TrackExtendsBox) it.next();
            if (trackExtendsBox.p() == this.c.n().t()) {
                this.d = trackExtendsBox;
            }
        }
        this.e = (SoftReference[]) Array.newInstance((Class<?>) SoftReference.class, size());
    }

    private int a(TrackFragmentBox trackFragmentBox) {
        return CastUtils.a(((TrackRunBox) trackFragmentBox.a(TrackRunBox.class).get(0)).p());
    }

    private List<TrackFragmentBox> a() {
        List<TrackFragmentBox> list = this.f;
        if (list != null) {
            return list;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = this.a.a(MovieFragmentBox.class).iterator();
        while (it.hasNext()) {
            for (TrackFragmentBox trackFragmentBox : ((MovieFragmentBox) it.next()).a(TrackFragmentBox.class)) {
                if (trackFragmentBox.l().r() == this.c.n().t()) {
                    linkedList.add(trackFragmentBox);
                }
            }
        }
        IsoFile[] isoFileArr = this.b;
        if (isoFileArr != null) {
            for (IsoFile isoFile : isoFileArr) {
                Iterator it2 = isoFile.a(MovieFragmentBox.class).iterator();
                while (it2.hasNext()) {
                    for (TrackFragmentBox trackFragmentBox2 : ((MovieFragmentBox) it2.next()).a(TrackFragmentBox.class)) {
                        if (trackFragmentBox2.l().r() == this.c.n().t()) {
                            linkedList.add(trackFragmentBox2);
                        }
                    }
                }
            }
        }
        this.f = linkedList;
        return linkedList;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Sample get(int i) {
        long jO;
        long jO2;
        Sample sample;
        SoftReference<Sample> softReference = this.e[i];
        if (softReference != null && (sample = softReference.get()) != null) {
            return sample;
        }
        int i2 = i + 1;
        int i3 = 1;
        for (TrackFragmentBox trackFragmentBox : a()) {
            int iA = a(trackFragmentBox);
            if (i2 >= i3 && i2 < i3 + iA) {
                int i4 = i2 - i3;
                MovieFragmentBox movieFragmentBox = (MovieFragmentBox) trackFragmentBox.e();
                TrackRunBox trackRunBox = (TrackRunBox) trackFragmentBox.a(TrackRunBox.class).get(0);
                long jM = trackRunBox.q() ? trackRunBox.m() : 0L;
                List<TrackRunBox.Entry> listN = trackRunBox.n();
                long jM2 = jM + (trackFragmentBox.l().s() ? trackFragmentBox.l().m() : movieFragmentBox.k());
                for (int i5 = 0; i5 < i4; i5++) {
                    if (trackRunBox.v()) {
                        jO2 = listN.get(i5).d();
                    } else if (trackFragmentBox.l().v()) {
                        jO2 = trackFragmentBox.l().p();
                    } else {
                        TrackExtendsBox trackExtendsBox = this.d;
                        if (trackExtendsBox == null) {
                            throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                        }
                        jO2 = trackExtendsBox.o();
                    }
                    jM2 += jO2;
                }
                if (trackRunBox.v()) {
                    jO = listN.get(i4).d();
                } else if (trackFragmentBox.l().v()) {
                    jO = trackFragmentBox.l().p();
                } else {
                    TrackExtendsBox trackExtendsBox2 = this.d;
                    if (trackExtendsBox2 == null) {
                        throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                    }
                    jO = trackExtendsBox2.o();
                }
                SampleImpl sampleImpl = new SampleImpl(jM2, jO, movieFragmentBox.e());
                this.e[i] = new SoftReference<>(sampleImpl);
                return sampleImpl;
            }
            i3 += iA;
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int i = this.g;
        if (i != -1) {
            return i;
        }
        Iterator it = this.a.a(MovieFragmentBox.class).iterator();
        int iP = 0;
        while (it.hasNext()) {
            for (TrackFragmentBox trackFragmentBox : ((MovieFragmentBox) it.next()).a(TrackFragmentBox.class)) {
                if (trackFragmentBox.l().r() == this.c.n().t()) {
                    iP = (int) (((long) iP) + ((TrackRunBox) trackFragmentBox.a(TrackRunBox.class).get(0)).p());
                }
            }
        }
        for (IsoFile isoFile : this.b) {
            Iterator it2 = isoFile.a(MovieFragmentBox.class).iterator();
            while (it2.hasNext()) {
                for (TrackFragmentBox trackFragmentBox2 : ((MovieFragmentBox) it2.next()).a(TrackFragmentBox.class)) {
                    if (trackFragmentBox2.l().r() == this.c.n().t()) {
                        iP = (int) (((long) iP) + ((TrackRunBox) trackFragmentBox2.a(TrackRunBox.class).get(0)).p());
                    }
                }
            }
        }
        this.g = iP;
        return iP;
    }
}
