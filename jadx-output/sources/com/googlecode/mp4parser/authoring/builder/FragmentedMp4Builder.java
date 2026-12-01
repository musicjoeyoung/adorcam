package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentedMp4Builder implements Mp4Builder {

    /* JADX INFO: renamed from: com.googlecode.mp4parser.authoring.builder.FragmentedMp4Builder$1, reason: invalid class name */
    class AnonymousClass1 implements Comparator<Track> {
        private final /* synthetic */ Map a;
        private final /* synthetic */ int b;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Track track, Track track2) {
            long j = ((long[]) this.a.get(track))[this.b];
            long j2 = ((long[]) this.a.get(track2))[this.b];
            long[] jArrB = track.b();
            long[] jArrB2 = track2.b();
            long j3 = 0;
            for (int i = 1; i < j; i++) {
                j3 += jArrB[i - 1];
            }
            long j4 = 0;
            for (int i2 = 1; i2 < j2; i2++) {
                j4 += jArrB2[i2 - 1];
            }
            return (int) (((j3 / track.h().g()) - (j4 / track2.h().g())) * 100.0d);
        }
    }

    /* JADX INFO: renamed from: com.googlecode.mp4parser.authoring.builder.FragmentedMp4Builder$1Mdat, reason: invalid class name */
    class C1Mdat implements Box {
        Container a;
        long b;
        final /* synthetic */ FragmentedMp4Builder c;
        private final /* synthetic */ long d;
        private final /* synthetic */ long e;
        private final /* synthetic */ Track f;
        private final /* synthetic */ int g;

        @Override // com.coremedia.iso.boxes.Box
        public long a() {
            long j = this.b;
            if (j != -1) {
                return j;
            }
            Iterator<Sample> it = this.c.a(this.d, this.e, this.f, this.g).iterator();
            long jA = 8;
            while (it.hasNext()) {
                jA += it.next().a();
            }
            this.b = jA;
            return jA;
        }

        @Override // com.coremedia.iso.boxes.Box
        public void a(Container container) {
            this.a = container;
        }

        @Override // com.coremedia.iso.boxes.Box
        public void a(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        }

        @Override // com.coremedia.iso.boxes.Box
        public void a(WritableByteChannel writableByteChannel) throws IOException {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            IsoTypeWriter.a(byteBufferAllocate, CastUtils.a(a()));
            byteBufferAllocate.put(IsoFile.a(c()));
            byteBufferAllocate.rewind();
            writableByteChannel.write(byteBufferAllocate);
            Iterator<Sample> it = this.c.a(this.d, this.e, this.f, this.g).iterator();
            while (it.hasNext()) {
                it.next().a(writableByteChannel);
            }
        }

        @Override // com.coremedia.iso.boxes.Box
        public String c() {
            return "mdat";
        }

        @Override // com.coremedia.iso.boxes.Box
        public Container e() {
            return this.a;
        }
    }

    static {
        Logger.getLogger(FragmentedMp4Builder.class.getName());
    }

    protected List<Sample> a(long j, long j2, Track track, int i) {
        return track.a().subList(CastUtils.a(j) - 1, CastUtils.a(j2) - 1);
    }
}
