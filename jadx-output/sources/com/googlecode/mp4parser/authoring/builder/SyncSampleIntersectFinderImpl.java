package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.Math;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class SyncSampleIntersectFinderImpl implements FragmentIntersectionFinder {
    private static Logger d = Logger.getLogger(SyncSampleIntersectFinderImpl.class.getName());
    private static Map<CacheTuple, long[]> e;
    private final int a;
    private Movie b;
    private Track c;

    public static class CacheTuple {
        Track a;
        Movie b;

        public CacheTuple(Track track, Movie movie) {
            this.a = track;
            this.b = movie;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            CacheTuple cacheTuple = (CacheTuple) obj;
            Movie movie = this.b;
            if (movie == null ? cacheTuple.b != null : !movie.equals(cacheTuple.b)) {
                return false;
            }
            Track track = this.a;
            Track track2 = cacheTuple.a;
            return track == null ? track2 == null : track.equals(track2);
        }

        public int hashCode() {
            Track track = this.a;
            int iHashCode = (track != null ? track.hashCode() : 0) * 31;
            Movie movie = this.b;
            return iHashCode + (movie != null ? movie.hashCode() : 0);
        }
    }

    static {
        new ConcurrentHashMap();
        e = new ConcurrentHashMap();
    }

    private static long a(Movie movie, Track track) {
        long jB = 1;
        for (Track track2 : movie.c()) {
            if (track2.c().equals(track.c()) && track2.h().g() != track.h().g()) {
                jB = Math.b(jB, track2.h().g());
            }
        }
        return jB;
    }

    private static long[] a(Track track, Movie movie) {
        long[] jArrJ = track.j();
        long[] jArr = new long[jArrJ.length];
        long jA = a(movie, track);
        long j = 0;
        int i = 0;
        int i2 = 1;
        while (true) {
            long j2 = i2;
            if (j2 >= jArrJ[jArrJ.length - 1]) {
                return jArr;
            }
            if (j2 == jArrJ[i]) {
                jArr[i] = j * jA;
                i++;
            }
            j += track.b()[i2];
            i2++;
        }
    }

    public static List<long[]> b(Movie movie, Track track) {
        long[] jArrJ;
        LinkedList linkedList = new LinkedList();
        for (Track track2 : movie.c()) {
            if (track2.c().equals(track.c()) && (jArrJ = track2.j()) != null && jArrJ.length > 0) {
                linkedList.add(a(track2, movie));
            }
        }
        return linkedList;
    }

    @Override // com.googlecode.mp4parser.authoring.builder.FragmentIntersectionFinder
    public long[] a(Track track) {
        long jL;
        CacheTuple cacheTuple = new CacheTuple(track, this.b);
        long[] jArr = e.get(cacheTuple);
        if (jArr != null) {
            return jArr;
        }
        if ("vide".equals(track.c())) {
            if (track.j() == null || track.j().length <= 0) {
                throw new RuntimeException("Video Tracks need sync samples. Only tracks other than video may have no sync samples.");
            }
            List<long[]> listB = b(this.b, track);
            long[] jArrA = a(track.j(), a(track, this.b), track.h().g(), (long[][]) listB.toArray(new long[listB.size()][]));
            e.put(cacheTuple, jArrA);
            return jArrA;
        }
        int i = 0;
        if (!"soun".equals(track.c())) {
            for (Track track2 : this.b.c()) {
                if (track2.j() != null && track2.j().length > 0) {
                    long[] jArrA2 = a(track2);
                    int size = track2.a().size();
                    int length = jArrA2.length;
                    long[] jArr2 = new long[length];
                    double size2 = ((double) track.a().size()) / ((double) size);
                    for (int i2 = 0; i2 < length; i2++) {
                        jArr2[i2] = ((long) Math.ceil((jArrA2[i2] - 1) * size2)) + 1;
                    }
                    e.put(cacheTuple, jArr2);
                    return jArr2;
                }
            }
            throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
        }
        if (this.c == null) {
            for (Track track3 : this.b.c()) {
                if (track3.j() != null && "vide".equals(track3.c()) && track3.j().length > 0) {
                    this.c = track3;
                }
            }
        }
        Track track4 = this.c;
        if (track4 == null) {
            throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
        }
        long[] jArrA3 = a(track4);
        int size3 = this.c.a().size();
        int length2 = jArrA3.length;
        long[] jArr3 = new long[length2];
        Iterator<Track> it = this.b.c().iterator();
        while (true) {
            jL = 192000;
            if (!it.hasNext()) {
                break;
            }
            Track next = it.next();
            if (track.d().l().c().equals(next.d().l().c())) {
                AudioSampleEntry audioSampleEntry = (AudioSampleEntry) next.d().l();
                if (audioSampleEntry.l() < 192000) {
                    jL = audioSampleEntry.l();
                    double size4 = ((double) next.a().size()) / ((double) size3);
                    long j = next.b()[0];
                    int i3 = 0;
                    while (i3 < length2) {
                        jArr3[i3] = (long) Math.ceil((jArrA3[i3] - 1) * size4 * j);
                        i3++;
                        length2 = length2;
                        i = 0;
                    }
                    break;
                }
            }
        }
        AudioSampleEntry audioSampleEntry2 = (AudioSampleEntry) track.d().l();
        long j2 = track.b()[i];
        double dL = audioSampleEntry2.l() / jL;
        if (dL != Math.rint(dL)) {
            throw new RuntimeException("Sample rates must be a multiple of the lowest sample rate to create a correct file!");
        }
        while (i < length2) {
            jArr3[i] = (long) (((jArr3[i] * dL) / j2) + 1.0d);
            i++;
        }
        e.put(cacheTuple, jArr3);
        return jArr3;
    }

    public long[] a(long[] jArr, long[] jArr2, long j, long[]... jArr3) {
        LinkedList linkedList;
        LinkedList<Long> linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        for (int i = 0; i < jArr2.length; i++) {
            boolean z = true;
            for (long[] jArr4 : jArr3) {
                z &= Arrays.binarySearch(jArr4, jArr2[i]) >= 0;
            }
            if (z) {
                linkedList2.add(Long.valueOf(jArr[i]));
                linkedList3.add(Long.valueOf(jArr2[i]));
            }
        }
        if (linkedList2.size() < ((double) jArr.length) * 0.25d) {
            String str = "" + String.format("%5d - Common:  [", Integer.valueOf(linkedList2.size()));
            for (Long l : linkedList2) {
                l.longValue();
                str = String.valueOf(str) + String.format("%10d,", l);
            }
            d.warning(String.valueOf(str) + "]");
            String str2 = "" + String.format("%5d - In    :  [", Integer.valueOf(jArr.length));
            for (long j2 : jArr) {
                str2 = String.valueOf(str2) + String.format("%10d,", Long.valueOf(j2));
            }
            d.warning(String.valueOf(str2) + "]");
            d.warning("There are less than 25% of common sync samples in the given track.");
            throw new RuntimeException("There are less than 25% of common sync samples in the given track.");
        }
        if (linkedList2.size() < ((double) jArr.length) * 0.5d) {
            d.fine("There are less than 50% of common sync samples in the given track. This is implausible but I'm ok to continue.");
        } else if (linkedList2.size() < jArr.length) {
            d.finest("Common SyncSample positions vs. this tracks SyncSample positions: " + linkedList2.size() + " vs. " + jArr.length);
        }
        LinkedList linkedList4 = new LinkedList();
        if (this.a > 0) {
            Iterator it = linkedList2.iterator();
            Iterator it2 = linkedList3.iterator();
            long j3 = -1;
            while (it.hasNext() && it2.hasNext()) {
                Long l2 = (Long) it.next();
                l2.longValue();
                long jLongValue = ((Long) it2.next()).longValue();
                if (j3 == -1 || (jLongValue - j3) / j >= this.a) {
                    linkedList4.add(l2);
                    j3 = jLongValue;
                }
            }
            linkedList = linkedList4;
        } else {
            linkedList = linkedList2;
        }
        int size = linkedList.size();
        long[] jArr5 = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr5[i2] = ((Long) linkedList.get(i2)).longValue();
        }
        return jArr5;
    }
}
