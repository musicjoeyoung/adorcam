package com.googlecode.mp4parser.contentprotection;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class PlayReadyHeader extends ProtectionSpecificHeader {
    public static UUID d = UUID.fromString("9A04F079-9840-4286-AB92-E65BE0885F95");
    private long b;
    private List<PlayReadyRecord> c;

    public static abstract class PlayReadyRecord {
        int a;

        public static class DefaulPlayReadyRecord extends PlayReadyRecord {
            ByteBuffer b;

            public DefaulPlayReadyRecord(int i) {
                super(i);
            }

            @Override // com.googlecode.mp4parser.contentprotection.PlayReadyHeader.PlayReadyRecord
            public ByteBuffer a() {
                return this.b;
            }

            @Override // com.googlecode.mp4parser.contentprotection.PlayReadyHeader.PlayReadyRecord
            public void a(ByteBuffer byteBuffer) {
                this.b = byteBuffer.duplicate();
            }
        }

        public static class EmeddedLicenseStore extends PlayReadyRecord {
            ByteBuffer b;

            public EmeddedLicenseStore() {
                super(3);
            }

            @Override // com.googlecode.mp4parser.contentprotection.PlayReadyHeader.PlayReadyRecord
            public ByteBuffer a() {
                return this.b;
            }

            @Override // com.googlecode.mp4parser.contentprotection.PlayReadyHeader.PlayReadyRecord
            public void a(ByteBuffer byteBuffer) {
                this.b = byteBuffer.duplicate();
            }

            @Override // com.googlecode.mp4parser.contentprotection.PlayReadyHeader.PlayReadyRecord
            public String toString() {
                return "EmeddedLicenseStore{length=" + a().limit() + '}';
            }
        }

        public static class RMHeader extends PlayReadyRecord {
            String b;

            public RMHeader() {
                super(1);
            }

            @Override // com.googlecode.mp4parser.contentprotection.PlayReadyHeader.PlayReadyRecord
            public ByteBuffer a() {
                try {
                    return ByteBuffer.wrap(this.b.getBytes("UTF-16LE"));
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override // com.googlecode.mp4parser.contentprotection.PlayReadyHeader.PlayReadyRecord
            public void a(ByteBuffer byteBuffer) {
                try {
                    byte[] bArr = new byte[byteBuffer.slice().limit()];
                    byteBuffer.get(bArr);
                    this.b = new String(bArr, "UTF-16LE");
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override // com.googlecode.mp4parser.contentprotection.PlayReadyHeader.PlayReadyRecord
            public String toString() {
                return "RMHeader{length=" + a().limit() + ", header='" + this.b + "'}";
            }
        }

        public PlayReadyRecord(int i) {
            this.a = i;
        }

        public static List<PlayReadyRecord> a(ByteBuffer byteBuffer, int i) {
            PlayReadyRecord rMHeader;
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                int iH = IsoTypeReader.h(byteBuffer);
                int iH2 = IsoTypeReader.h(byteBuffer);
                if (iH == 1) {
                    rMHeader = new RMHeader();
                } else if (iH != 2) {
                    rMHeader = iH != 3 ? new DefaulPlayReadyRecord(iH) : new EmeddedLicenseStore();
                } else {
                    rMHeader = new DefaulPlayReadyRecord(2);
                }
                rMHeader.a((ByteBuffer) byteBuffer.slice().limit(iH2));
                byteBuffer.position(byteBuffer.position() + iH2);
                arrayList.add(rMHeader);
            }
            return arrayList;
        }

        public abstract ByteBuffer a();

        public abstract void a(ByteBuffer byteBuffer);

        public String toString() {
            return "PlayReadyRecord{type=" + this.a + ", length=" + a().limit() + '}';
        }
    }

    static {
        ProtectionSpecificHeader.a.put(d, PlayReadyHeader.class);
    }

    @Override // com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader
    public ByteBuffer a() {
        Iterator<PlayReadyRecord> it = this.c.iterator();
        int iLimit = 6;
        while (it.hasNext()) {
            iLimit = iLimit + 4 + it.next().a().rewind().limit();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLimit);
        IsoTypeWriter.b(byteBufferAllocate, iLimit);
        IsoTypeWriter.b(byteBufferAllocate, this.c.size());
        for (PlayReadyRecord playReadyRecord : this.c) {
            IsoTypeWriter.b(byteBufferAllocate, playReadyRecord.a);
            IsoTypeWriter.b(byteBufferAllocate, playReadyRecord.a().limit());
            byteBufferAllocate.put(playReadyRecord.a());
        }
        return byteBufferAllocate;
    }

    @Override // com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader
    public void a(ByteBuffer byteBuffer) {
        this.b = IsoTypeReader.k(byteBuffer);
        this.c = PlayReadyRecord.a(byteBuffer, IsoTypeReader.h(byteBuffer));
    }

    @Override // com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader
    public String toString() {
        return "PlayReadyHeader{length=" + this.b + ", recordCount=" + this.c.size() + ", records=" + this.c + '}';
    }
}
