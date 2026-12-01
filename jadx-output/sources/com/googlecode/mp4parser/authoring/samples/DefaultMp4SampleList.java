package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.TrackBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.util.CastUtils;
import java.lang.ref.SoftReference;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultMp4SampleList extends AbstractList<Sample> {
    Container a;
    TrackBox b;
    SoftReference<Sample>[] c;
    int[] d;
    long[] e;
    SampleSizeBox f;
    int g = 0;

    public DefaultMp4SampleList(long j, Container container) {
        this.b = null;
        this.c = null;
        int i = 0;
        this.a = container;
        for (TrackBox trackBox : ((MovieBox) container.a(MovieBox.class).get(0)).a(TrackBox.class)) {
            if (trackBox.n().t() == j) {
                this.b = trackBox;
            }
        }
        TrackBox trackBox2 = this.b;
        if (trackBox2 == null) {
            throw new RuntimeException("This MP4 does not contain track " + j);
        }
        this.e = trackBox2.m().l().m();
        this.c = (SoftReference[]) Array.newInstance((Class<?>) SoftReference.class, size());
        this.f = this.b.m().p();
        List<SampleToChunkBox.Entry> listM = this.b.m().q().m();
        SampleToChunkBox.Entry[] entryArr = (SampleToChunkBox.Entry[]) listM.toArray(new SampleToChunkBox.Entry[listM.size()]);
        SampleToChunkBox.Entry entry = entryArr[0];
        long jA = entry.a();
        int iA = CastUtils.a(entry.c());
        int size = size();
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        int i6 = 1;
        while (true) {
            int i7 = i3 + 1;
            if (i7 == jA) {
                if (entryArr.length > i5) {
                    SampleToChunkBox.Entry entry2 = entryArr[i5];
                    int iA2 = CastUtils.a(entry2.c());
                    i5++;
                    jA = entry2.a();
                    i4 = iA;
                    iA = iA2;
                } else {
                    i4 = iA;
                    jA = Long.MAX_VALUE;
                    iA = -1;
                }
            }
            i6 += i4;
            if (i6 > size) {
                break;
            } else {
                i3 = i7;
            }
        }
        this.d = new int[i3 + 2];
        SampleToChunkBox.Entry entry3 = entryArr[0];
        long jA2 = entry3.a();
        int iA3 = CastUtils.a(entry3.c());
        int i8 = 0;
        int i9 = 1;
        while (true) {
            int i10 = i + 1;
            this.d[i] = i2;
            if (i10 == jA2) {
                if (entryArr.length > i9) {
                    SampleToChunkBox.Entry entry4 = entryArr[i9];
                    i8 = iA3;
                    iA3 = CastUtils.a(entry4.c());
                    jA2 = entry4.a();
                    i9++;
                } else {
                    i8 = iA3;
                    jA2 = Long.MAX_VALUE;
                    iA3 = -1;
                }
            }
            i2 += i8;
            if (i2 > size) {
                this.d[i10] = Integer.MAX_VALUE;
                return;
            }
            i = i10;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Sample get(int i) {
        SoftReference<Sample>[] softReferenceArr = this.c;
        if (i >= softReferenceArr.length) {
            throw new IndexOutOfBoundsException();
        }
        SoftReference<Sample> softReference = softReferenceArr[i];
        if (softReference != null && softReference.get() != null) {
            return this.c[i].get();
        }
        int iB = b(i);
        int i2 = this.d[iB];
        long jC = this.e[CastUtils.a(iB)];
        while (i2 < i + 1) {
            jC += this.f.c(i2 - 1);
            i2++;
        }
        SampleImpl sampleImpl = new SampleImpl(jC, this.f.c(i2 - 1), this.a);
        this.c[i] = new SoftReference<>(sampleImpl);
        return sampleImpl;
    }

    synchronized int b(int i) {
        int i2 = i + 1;
        int[] iArr = this.d;
        int i3 = this.g;
        int i4 = iArr[i3];
        if (i2 >= i4 && i2 < iArr[i3 + 1]) {
            return i3;
        }
        if (i2 < i4) {
            this.g = 0;
            while (true) {
                int[] iArr2 = this.d;
                int i5 = this.g;
                int i6 = i5 + 1;
                if (iArr2[i6] > i2) {
                    return i5;
                }
                this.g = i6;
            }
        } else {
            this.g = i3 + 1;
            while (true) {
                int[] iArr3 = this.d;
                int i7 = this.g;
                int i8 = i7 + 1;
                if (iArr3[i8] > i2) {
                    return i7;
                }
                this.g = i8;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return CastUtils.a(this.b.m().p().m());
    }
}
