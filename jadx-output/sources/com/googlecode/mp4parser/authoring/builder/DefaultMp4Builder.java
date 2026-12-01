package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.DataEntryUrlBox;
import com.coremedia.iso.boxes.DataInformationBox;
import com.coremedia.iso.boxes.DataReferenceBox;
import com.coremedia.iso.boxes.FileTypeBox;
import com.coremedia.iso.boxes.HandlerBox;
import com.coremedia.iso.boxes.MediaBox;
import com.coremedia.iso.boxes.MediaHeaderBox;
import com.coremedia.iso.boxes.MediaInformationBox;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.MovieHeaderBox;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.StaticChunkOffsetBox;
import com.coremedia.iso.boxes.SyncSampleBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultMp4Builder implements Mp4Builder {
    private static Logger e = Logger.getLogger(DefaultMp4Builder.class.getName());
    static final /* synthetic */ boolean f = true;
    Set<StaticChunkOffsetBox> a = new HashSet();
    HashMap<Track, List<Sample>> b = new HashMap<>();
    HashMap<Track, long[]> c = new HashMap<>();
    private FragmentIntersectionFinder d;

    private class InterleaveChunkMdat implements Box {
        List<Track> a;
        List<List<Sample>> b;
        Container c;
        long d;

        private InterleaveChunkMdat(DefaultMp4Builder defaultMp4Builder, Movie movie, Map<Track, int[]> map, long j) {
            this.b = new ArrayList();
            this.d = j;
            this.a = movie.c();
            for (int i = 0; i < map.values().iterator().next().length; i++) {
                for (Track track : this.a) {
                    int[] iArr = map.get(track);
                    long j2 = 0;
                    for (int i2 = 0; i2 < i; i2++) {
                        j2 += (long) iArr[i2];
                    }
                    this.b.add(defaultMp4Builder.b.get(track).subList(CastUtils.a(j2), CastUtils.a(j2 + ((long) iArr[i]))));
                }
            }
        }

        /* synthetic */ InterleaveChunkMdat(DefaultMp4Builder defaultMp4Builder, Movie movie, Map map, long j, InterleaveChunkMdat interleaveChunkMdat) {
            this(defaultMp4Builder, movie, map, j);
        }

        private boolean a(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // com.coremedia.iso.boxes.Box
        public long a() {
            return this.d + 16;
        }

        @Override // com.coremedia.iso.boxes.Box
        public void a(Container container) {
            this.c = container;
        }

        @Override // com.coremedia.iso.boxes.Box
        public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        }

        @Override // com.coremedia.iso.boxes.Box
        public void a(WritableByteChannel writableByteChannel) throws IOException {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            long jA = a();
            if (a(jA)) {
                IsoTypeWriter.a(byteBufferAllocate, jA);
            } else {
                IsoTypeWriter.a(byteBufferAllocate, 1L);
            }
            byteBufferAllocate.put(IsoFile.a("mdat"));
            if (a(jA)) {
                byteBufferAllocate.put(new byte[8]);
            } else {
                IsoTypeWriter.c(byteBufferAllocate, jA);
            }
            byteBufferAllocate.rewind();
            writableByteChannel.write(byteBufferAllocate);
            Iterator<List<Sample>> it = this.b.iterator();
            while (it.hasNext()) {
                Iterator<Sample> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    it2.next().a(writableByteChannel);
                }
            }
        }

        @Override // com.coremedia.iso.boxes.Box
        public String c() {
            return "mdat";
        }

        @Override // com.coremedia.iso.boxes.Box
        public Container e() {
            return this.c;
        }

        public long f() {
            Box next;
            long jA = 16;
            Object objE = this;
            while (objE instanceof Box) {
                Box box = (Box) objE;
                Iterator<Box> it = box.e().g().iterator();
                while (it.hasNext() && objE != (next = it.next())) {
                    jA += next.a();
                }
                objE = box.e();
            }
            return jA;
        }
    }

    public static long a(long j, long j2) {
        return j2 == 0 ? j : a(j2, j % j2);
    }

    private static long a(int[] iArr) {
        long j = 0;
        for (int i : iArr) {
            j += (long) i;
        }
        return j;
    }

    private static long a(long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        return j;
    }

    protected Box a(Track track, Movie movie, Map<Track, int[]> map) {
        SampleTableBox sampleTableBox = new SampleTableBox();
        c(track, sampleTableBox);
        f(track, sampleTableBox);
        a(track, sampleTableBox);
        d(track, sampleTableBox);
        b(track, sampleTableBox);
        a(track, map, sampleTableBox);
        e(track, sampleTableBox);
        a(track, movie, map, sampleTableBox);
        return sampleTableBox;
    }

    public Container a(Movie movie) {
        if (this.d == null) {
            this.d = new TwoSecondIntersectionFinder(movie, 2);
        }
        e.fine("Creating movie " + movie);
        Iterator<Track> it = movie.c().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Track next = it.next();
            List<Sample> listA = next.a();
            a(next, listA);
            int size = listA.size();
            long[] jArr = new long[size];
            for (int i = 0; i < size; i++) {
                jArr[i] = listA.get(i).a();
            }
            this.c.put(next, jArr);
        }
        BasicContainer basicContainer = new BasicContainer();
        basicContainer.a(b(movie));
        HashMap map = new HashMap();
        for (Track track : movie.c()) {
            map.put(track, a(track, movie));
        }
        MovieBox movieBoxA = a(movie, map);
        basicContainer.a(movieBoxA);
        Iterator<Box> it2 = Path.c(movieBoxA, "trak/mdia/minf/stbl/stsz").iterator();
        long jA = 0;
        while (it2.hasNext()) {
            jA += a(((SampleSizeBox) it2.next()).o());
        }
        InterleaveChunkMdat interleaveChunkMdat = new InterleaveChunkMdat(this, movie, map, jA, null);
        basicContainer.a(interleaveChunkMdat);
        long jF = interleaveChunkMdat.f();
        Iterator<StaticChunkOffsetBox> it3 = this.a.iterator();
        while (it3.hasNext()) {
            long[] jArrM = it3.next().m();
            for (int i2 = 0; i2 < jArrM.length; i2++) {
                jArrM[i2] = jArrM[i2] + jF;
            }
        }
        return basicContainer;
    }

    protected MovieBox a(Movie movie, Map<Track, int[]> map) {
        MovieBox movieBox = new MovieBox();
        MovieHeaderBox movieHeaderBox = new MovieHeaderBox();
        movieHeaderBox.a(new Date());
        movieHeaderBox.b(new Date());
        movieHeaderBox.a(movie.a());
        long jD = d(movie);
        long jH = 0;
        long j = 0;
        for (Track track : movie.c()) {
            long jE = (track.e() * jD) / track.h().g();
            if (jE > j) {
                j = jE;
            }
        }
        movieHeaderBox.a(j);
        movieHeaderBox.c(jD);
        for (Track track2 : movie.c()) {
            if (jH < track2.h().h()) {
                jH = track2.h().h();
            }
        }
        movieHeaderBox.b(jH + 1);
        movieBox.a(movieHeaderBox);
        Iterator<Track> it = movie.c().iterator();
        while (it.hasNext()) {
            movieBox.a((Box) b(it.next(), movie, map));
        }
        Box boxC = c(movie);
        if (boxC != null) {
            movieBox.a(boxC);
        }
        return movieBox;
    }

    protected List<Sample> a(Track track, List<Sample> list) {
        return this.b.put(track, list);
    }

    protected void a(Track track, SampleTableBox sampleTableBox) {
        List<CompositionTimeToSample.Entry> listG = track.g();
        if (listG == null || listG.isEmpty()) {
            return;
        }
        CompositionTimeToSample compositionTimeToSample = new CompositionTimeToSample();
        compositionTimeToSample.b(listG);
        sampleTableBox.a(compositionTimeToSample);
    }

    protected void a(Track track, Movie movie, Map<Track, int[]> map, SampleTableBox sampleTableBox) {
        int[] iArr;
        StaticChunkOffsetBox staticChunkOffsetBox;
        Track track2 = track;
        Map<Track, int[]> map2 = map;
        int[] iArr2 = map2.get(track2);
        StaticChunkOffsetBox staticChunkOffsetBox2 = new StaticChunkOffsetBox();
        this.a.add(staticChunkOffsetBox2);
        long[] jArr = new long[iArr2.length];
        String str = "Calculating chunk offsets for track_";
        if (e.isLoggable(Level.FINE)) {
            e.fine("Calculating chunk offsets for track_" + track.h().h());
        }
        int i = 0;
        long j = 0;
        while (i < iArr2.length) {
            if (e.isLoggable(Level.FINER)) {
                e.finer(str + track.h().h() + " chunk " + i);
            }
            for (Track track3 : movie.c()) {
                if (e.isLoggable(Level.FINEST)) {
                    e.finest("Adding offsets of track_" + track3.h().h());
                }
                int[] iArr3 = map2.get(track3);
                int i2 = 0;
                long j2 = 0;
                while (i2 < i) {
                    j2 += (long) iArr3[i2];
                    i2++;
                    track2 = track;
                }
                if (track3 == track2) {
                    jArr[i] = j;
                }
                int iA = CastUtils.a(j2);
                while (true) {
                    iArr = iArr2;
                    staticChunkOffsetBox = staticChunkOffsetBox2;
                    if (iA >= ((long) iArr3[i]) + j2) {
                        break;
                    }
                    j += this.c.get(track3)[iA];
                    iA++;
                    iArr2 = iArr;
                    staticChunkOffsetBox2 = staticChunkOffsetBox;
                }
                track2 = track;
                map2 = map;
                iArr2 = iArr;
                staticChunkOffsetBox2 = staticChunkOffsetBox;
            }
            i++;
            str = str;
        }
        staticChunkOffsetBox2.a(jArr);
        sampleTableBox.a(staticChunkOffsetBox2);
    }

    protected void a(Track track, Map<Track, int[]> map, SampleTableBox sampleTableBox) {
        int[] iArr = map.get(track);
        SampleToChunkBox sampleToChunkBox = new SampleToChunkBox();
        sampleToChunkBox.a(new LinkedList());
        long j = -2147483648L;
        for (int i = 0; i < iArr.length; i++) {
            if (j != iArr[i]) {
                sampleToChunkBox.m().add(new SampleToChunkBox.Entry(i + 1, iArr[i], 1L));
                j = iArr[i];
            }
        }
        sampleTableBox.a(sampleToChunkBox);
    }

    int[] a(Track track, Movie movie) {
        long[] jArrA = this.d.a(track);
        int[] iArr = new int[jArrA.length];
        int i = 0;
        while (i < jArrA.length) {
            int i2 = i + 1;
            iArr[i] = CastUtils.a((jArrA.length == i2 ? track.a().size() : jArrA[i2] - 1) - (jArrA[i] - 1));
            i = i2;
        }
        if (f || this.b.get(track).size() == a(iArr)) {
            return iArr;
        }
        throw new AssertionError("The number of samples and the sum of all chunk lengths must be equal");
    }

    protected FileTypeBox b(Movie movie) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add("avc1");
        return new FileTypeBox("isom", 0L, linkedList);
    }

    protected TrackBox b(Track track, Movie movie, Map<Track, int[]> map) {
        TrackBox trackBox = new TrackBox();
        TrackHeaderBox trackHeaderBox = new TrackHeaderBox();
        trackHeaderBox.a(true);
        trackHeaderBox.b(true);
        trackHeaderBox.d(true);
        trackHeaderBox.c(true);
        trackHeaderBox.a(track.h().f());
        trackHeaderBox.c(track.h().b());
        trackHeaderBox.a(track.h().a());
        trackHeaderBox.a((track.e() * d(movie)) / track.h().g());
        trackHeaderBox.a(track.h().c());
        trackHeaderBox.b(track.h().j());
        trackHeaderBox.d(track.h().e());
        trackHeaderBox.b(new Date());
        trackHeaderBox.b(track.h().h());
        trackHeaderBox.a(track.h().i());
        trackBox.a(trackHeaderBox);
        MediaBox mediaBox = new MediaBox();
        trackBox.a((Box) mediaBox);
        MediaHeaderBox mediaHeaderBox = new MediaHeaderBox();
        mediaHeaderBox.a(track.h().a());
        mediaHeaderBox.a(track.e());
        mediaHeaderBox.b(track.h().g());
        mediaHeaderBox.a(track.h().d());
        mediaBox.a(mediaHeaderBox);
        HandlerBox handlerBox = new HandlerBox();
        mediaBox.a(handlerBox);
        handlerBox.a(track.c());
        MediaInformationBox mediaInformationBox = new MediaInformationBox();
        mediaInformationBox.a(track.f());
        DataInformationBox dataInformationBox = new DataInformationBox();
        DataReferenceBox dataReferenceBox = new DataReferenceBox();
        dataInformationBox.a((Box) dataReferenceBox);
        DataEntryUrlBox dataEntryUrlBox = new DataEntryUrlBox();
        dataEntryUrlBox.a(1);
        dataReferenceBox.a(dataEntryUrlBox);
        mediaInformationBox.a((Box) dataInformationBox);
        mediaInformationBox.a(a(track, movie, map));
        mediaBox.a((Box) mediaInformationBox);
        return trackBox;
    }

    protected void b(Track track, SampleTableBox sampleTableBox) {
        if (track.i() == null || track.i().isEmpty()) {
            return;
        }
        SampleDependencyTypeBox sampleDependencyTypeBox = new SampleDependencyTypeBox();
        sampleDependencyTypeBox.a(track.i());
        sampleTableBox.a(sampleDependencyTypeBox);
    }

    protected Box c(Movie movie) {
        return null;
    }

    protected void c(Track track, SampleTableBox sampleTableBox) {
        sampleTableBox.a((Box) track.d());
    }

    public long d(Movie movie) {
        long jG = movie.c().iterator().next().h().g();
        Iterator<Track> it = movie.c().iterator();
        while (it.hasNext()) {
            jG = a(it.next().h().g(), jG);
        }
        return jG;
    }

    protected void d(Track track, SampleTableBox sampleTableBox) {
        long[] jArrJ = track.j();
        if (jArrJ == null || jArrJ.length <= 0) {
            return;
        }
        SyncSampleBox syncSampleBox = new SyncSampleBox();
        syncSampleBox.a(jArrJ);
        sampleTableBox.a(syncSampleBox);
    }

    protected void e(Track track, SampleTableBox sampleTableBox) {
        SampleSizeBox sampleSizeBox = new SampleSizeBox();
        sampleSizeBox.a(this.c.get(track));
        sampleTableBox.a(sampleSizeBox);
    }

    protected void f(Track track, SampleTableBox sampleTableBox) {
        ArrayList arrayList = new ArrayList();
        TimeToSampleBox.Entry entry = null;
        for (long j : track.b()) {
            if (entry == null || entry.b() != j) {
                entry = new TimeToSampleBox.Entry(1L, j);
                arrayList.add(entry);
            } else {
                entry.a(entry.a() + 1);
            }
        }
        TimeToSampleBox timeToSampleBox = new TimeToSampleBox();
        timeToSampleBox.b(arrayList);
        sampleTableBox.a(timeToSampleBox);
    }
}
