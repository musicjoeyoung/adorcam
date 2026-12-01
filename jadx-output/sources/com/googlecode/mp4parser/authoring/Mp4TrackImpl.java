package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.AbstractMediaHeaderBox;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.EditListBox;
import com.coremedia.iso.boxes.MediaHeaderBox;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.SampleFlags;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.coremedia.iso.boxes.mdat.SampleList;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Mp4TrackImpl extends AbstractTrack {
    private List<Sample> a;
    private SampleDescriptionBox b;
    private long[] c;
    private List<CompositionTimeToSample.Entry> d;
    private long[] e;
    private List<SampleDependencyTypeBox.Entry> f;
    private TrackMetaData g = new TrackMetaData();
    private String h;
    private AbstractMediaHeaderBox i;

    /* JADX WARN: Code duplicated, block: B:62:0x0221  */
    /* JADX WARN: Code duplicated, block: B:64:0x0229  */
    /* JADX WARN: Code duplicated, block: B:67:0x0244  */
    /* JADX WARN: Code duplicated, block: B:68:0x025a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0272  */
    /* JADX WARN: Code duplicated, block: B:72:0x0277  */
    /* JADX WARN: Code duplicated, block: B:76:0x0284  */
    /* JADX WARN: Code duplicated, block: B:78:0x028a  */
    /* JADX WARN: Code duplicated, block: B:79:0x028f  */
    public Mp4TrackImpl(TrackBox trackBox, IsoFile... isoFileArr) {
        long j;
        Iterator it;
        Iterator it2;
        Iterator it3;
        TimeToSampleBox.Entry entry;
        SampleFlags sampleFlagsN;
        List<CompositionTimeToSample.Entry> list;
        int i = 0;
        this.e = new long[0];
        long jT = trackBox.n().t();
        this.a = new SampleList(trackBox, isoFileArr);
        SampleTableBox sampleTableBoxM = trackBox.l().n().m();
        this.h = trackBox.l().l().m();
        this.i = trackBox.l().n().l();
        ArrayList arrayList = new ArrayList();
        this.d = new ArrayList();
        this.f = new ArrayList();
        arrayList.addAll(sampleTableBoxM.s().m());
        if (sampleTableBoxM.m() != null) {
            this.d.addAll(sampleTableBoxM.m().m());
        }
        if (sampleTableBoxM.n() != null) {
            this.f.addAll(sampleTableBoxM.n().m());
        }
        if (sampleTableBoxM.r() != null) {
            this.e = sampleTableBoxM.r().m();
        }
        this.b = sampleTableBoxM.o();
        List listA = trackBox.e().a(MovieExtendsBox.class);
        if (listA.size() > 0) {
            Iterator it4 = listA.iterator();
            while (it4.hasNext()) {
                for (TrackExtendsBox trackExtendsBox : ((MovieExtendsBox) it4.next()).a(TrackExtendsBox.class)) {
                    if (trackExtendsBox.p() == jT) {
                        LinkedList linkedList = new LinkedList();
                        Iterator it5 = ((Box) trackBox.e()).e().a(MovieFragmentBox.class).iterator();
                        long j2 = 1;
                        while (it5.hasNext()) {
                            Iterator it6 = ((MovieFragmentBox) it5.next()).a(TrackFragmentBox.class).iterator();
                            while (it6.hasNext()) {
                                TrackFragmentBox trackFragmentBox = (TrackFragmentBox) it6.next();
                                if (trackFragmentBox.l().r() == jT) {
                                    Iterator it7 = trackFragmentBox.a(TrackRunBox.class).iterator();
                                    while (it7.hasNext()) {
                                        TrackRunBox trackRunBox = (TrackRunBox) it7.next();
                                        TrackFragmentHeaderBox trackFragmentHeaderBoxL = ((TrackFragmentBox) trackRunBox.e()).l();
                                        Iterator it8 = it6;
                                        boolean z = true;
                                        for (TrackRunBox.Entry entry2 : trackRunBox.n()) {
                                            if (trackRunBox.t()) {
                                                if (arrayList.size() != 0) {
                                                    j = jT;
                                                    if (((TimeToSampleBox.Entry) arrayList.get(arrayList.size() - 1)).b() == entry2.b()) {
                                                        TimeToSampleBox.Entry entry3 = (TimeToSampleBox.Entry) arrayList.get(arrayList.size() - 1);
                                                        it = it4;
                                                        it2 = it5;
                                                        it3 = it7;
                                                        entry3.a(entry3.a() + 1);
                                                    }
                                                    if (trackRunBox.s()) {
                                                        if (this.d.size() != 0) {
                                                            list = this.d;
                                                            if (list.get(list.size() - 1).b() != entry2.a()) {
                                                                this.d.add(new CompositionTimeToSample.Entry(1, CastUtils.a(entry2.a())));
                                                            } else {
                                                                List<CompositionTimeToSample.Entry> list2 = this.d;
                                                                CompositionTimeToSample.Entry entry4 = list2.get(list2.size() - 1);
                                                                entry4.a(entry4.a() + 1);
                                                            }
                                                        } else {
                                                            this.d.add(new CompositionTimeToSample.Entry(1, CastUtils.a(entry2.a())));
                                                        }
                                                    }
                                                    if (trackRunBox.u()) {
                                                        sampleFlagsN = entry2.c();
                                                    } else if (!z && trackRunBox.r()) {
                                                        sampleFlagsN = trackRunBox.o();
                                                    } else if (trackFragmentHeaderBoxL.u()) {
                                                        sampleFlagsN = trackFragmentHeaderBoxL.o();
                                                    } else {
                                                        sampleFlagsN = trackExtendsBox.n();
                                                    }
                                                    if (sampleFlagsN == null && !sampleFlagsN.a()) {
                                                        linkedList.add(Long.valueOf(j2));
                                                    }
                                                    j2++;
                                                    it4 = it;
                                                    jT = j;
                                                    it5 = it2;
                                                    it7 = it3;
                                                    z = false;
                                                } else {
                                                    j = jT;
                                                }
                                                it = it4;
                                                it2 = it5;
                                                it3 = it7;
                                                entry = new TimeToSampleBox.Entry(1L, entry2.b());
                                            } else {
                                                j = jT;
                                                it = it4;
                                                it2 = it5;
                                                it3 = it7;
                                                entry = trackFragmentHeaderBoxL.t() ? new TimeToSampleBox.Entry(1L, trackFragmentHeaderBoxL.n()) : new TimeToSampleBox.Entry(1L, trackExtendsBox.m());
                                            }
                                            arrayList.add(entry);
                                            if (trackRunBox.s()) {
                                                if (this.d.size() != 0) {
                                                    list = this.d;
                                                    if (list.get(list.size() - 1).b() != entry2.a()) {
                                                        this.d.add(new CompositionTimeToSample.Entry(1, CastUtils.a(entry2.a())));
                                                    } else {
                                                        List<CompositionTimeToSample.Entry> list3 = this.d;
                                                        CompositionTimeToSample.Entry entry5 = list3.get(list3.size() - 1);
                                                        entry5.a(entry5.a() + 1);
                                                    }
                                                } else {
                                                    this.d.add(new CompositionTimeToSample.Entry(1, CastUtils.a(entry2.a())));
                                                }
                                            }
                                            if (trackRunBox.u()) {
                                                sampleFlagsN = entry2.c();
                                            } else if (!z) {
                                                if (trackFragmentHeaderBoxL.u()) {
                                                    sampleFlagsN = trackFragmentHeaderBoxL.o();
                                                } else {
                                                    sampleFlagsN = trackExtendsBox.n();
                                                }
                                            } else if (trackFragmentHeaderBoxL.u()) {
                                                sampleFlagsN = trackFragmentHeaderBoxL.o();
                                            } else {
                                                sampleFlagsN = trackExtendsBox.n();
                                            }
                                            if (sampleFlagsN == null) {
                                            }
                                            j2++;
                                            it4 = it;
                                            jT = j;
                                            it5 = it2;
                                            it7 = it3;
                                            z = false;
                                        }
                                        it6 = it8;
                                    }
                                }
                            }
                            i = 0;
                        }
                        long[] jArr = this.e;
                        long[] jArr2 = new long[jArr.length + linkedList.size()];
                        this.e = jArr2;
                        System.arraycopy(jArr, i, jArr2, i, jArr.length);
                        Iterator it9 = linkedList.iterator();
                        int length = jArr.length;
                        while (it9.hasNext()) {
                            this.e[length] = ((Long) it9.next()).longValue();
                            length++;
                        }
                    }
                }
            }
        }
        this.c = TimeToSampleBox.a(arrayList);
        MediaHeaderBox mediaHeaderBoxM = trackBox.l().m();
        TrackHeaderBox trackHeaderBoxN = trackBox.n();
        this.g.b(trackHeaderBoxN.t());
        this.g.a(mediaHeaderBoxM.m());
        this.g.a(mediaHeaderBoxM.o());
        this.g.b(mediaHeaderBoxM.p());
        this.g.a(mediaHeaderBoxM.q());
        this.g.a(trackHeaderBoxN.p());
        this.g.b(trackHeaderBoxN.v());
        this.g.a(trackHeaderBoxN.q());
        this.g.a(trackHeaderBoxN.r());
        this.g.a((EditListBox) Path.a((AbstractContainerBox) trackBox, "edts/elst"));
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        return this.a;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public synchronized long[] b() {
        return this.c;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String c() {
        return this.h;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox d() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return this.d;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.g;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return this.f;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        return this.e;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractMediaHeaderBox f() {
        return this.i;
    }

    public String toString() {
        return "Mp4TrackImpl{handler='" + this.h + "'}";
    }
}
