package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
@Descriptor(tags = {3})
public class ESDescriptor extends BaseDescriptor {
    private static Logger r = Logger.getLogger(ESDescriptor.class.getName());
    int e;
    int f;
    int g;
    int h;
    int i;
    String k;
    int l;
    int m;
    int n;
    DecoderConfigDescriptor o;
    SLConfigDescriptor p;
    int j = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    List<BaseDescriptor> f1106q = new ArrayList();

    public void a(int i) {
        this.e = i;
    }

    public void a(DecoderConfigDescriptor decoderConfigDescriptor) {
        this.o = decoderConfigDescriptor;
    }

    public void a(SLConfigDescriptor sLConfigDescriptor) {
        this.p = sLConfigDescriptor;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void a(ByteBuffer byteBuffer) {
        this.e = IsoTypeReader.g(byteBuffer);
        int iM = IsoTypeReader.m(byteBuffer);
        int i = iM >>> 7;
        this.f = i;
        this.g = (iM >>> 6) & 1;
        this.h = (iM >>> 5) & 1;
        this.i = iM & 31;
        if (i == 1) {
            this.m = IsoTypeReader.g(byteBuffer);
        }
        if (this.g == 1) {
            int iM2 = IsoTypeReader.m(byteBuffer);
            this.j = iM2;
            this.k = IsoTypeReader.a(byteBuffer, iM2);
        }
        if (this.h == 1) {
            this.n = IsoTypeReader.g(byteBuffer);
        }
        int iB = b() + 4 + (this.f == 1 ? 2 : 0) + (this.g == 1 ? this.j + 1 : 0) + (this.h == 1 ? 2 : 0);
        int iPosition = byteBuffer.position();
        if (a() > iB + 2) {
            BaseDescriptor baseDescriptorA = ObjectDescriptorFactory.a(-1, byteBuffer);
            long jPosition = byteBuffer.position() - iPosition;
            Logger logger = r;
            StringBuilder sb = new StringBuilder();
            sb.append(baseDescriptorA);
            sb.append(" - ESDescriptor1 read: ");
            sb.append(jPosition);
            sb.append(", size: ");
            sb.append(baseDescriptorA != null ? Integer.valueOf(baseDescriptorA.a()) : null);
            logger.finer(sb.toString());
            if (baseDescriptorA != null) {
                int iA = baseDescriptorA.a();
                byteBuffer.position(iPosition + iA);
                iB += iA;
            } else {
                iB = (int) (((long) iB) + jPosition);
            }
            if (baseDescriptorA instanceof DecoderConfigDescriptor) {
                this.o = (DecoderConfigDescriptor) baseDescriptorA;
            }
        }
        int iPosition2 = byteBuffer.position();
        if (a() > iB + 2) {
            BaseDescriptor baseDescriptorA2 = ObjectDescriptorFactory.a(-1, byteBuffer);
            long jPosition2 = byteBuffer.position() - iPosition2;
            Logger logger2 = r;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(baseDescriptorA2);
            sb2.append(" - ESDescriptor2 read: ");
            sb2.append(jPosition2);
            sb2.append(", size: ");
            sb2.append(baseDescriptorA2 != null ? Integer.valueOf(baseDescriptorA2.a()) : null);
            logger2.finer(sb2.toString());
            if (baseDescriptorA2 != null) {
                int iA2 = baseDescriptorA2.a();
                byteBuffer.position(iPosition2 + iA2);
                iB += iA2;
            } else {
                iB = (int) (((long) iB) + jPosition2);
            }
            if (baseDescriptorA2 instanceof SLConfigDescriptor) {
                this.p = (SLConfigDescriptor) baseDescriptorA2;
            }
        } else {
            r.warning("SLConfigDescriptor is missing!");
        }
        while (a() - iB > 2) {
            int iPosition3 = byteBuffer.position();
            BaseDescriptor baseDescriptorA3 = ObjectDescriptorFactory.a(-1, byteBuffer);
            long jPosition3 = byteBuffer.position() - iPosition3;
            Logger logger3 = r;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(baseDescriptorA3);
            sb3.append(" - ESDescriptor3 read: ");
            sb3.append(jPosition3);
            sb3.append(", size: ");
            sb3.append(baseDescriptorA3 != null ? Integer.valueOf(baseDescriptorA3.a()) : null);
            logger3.finer(sb3.toString());
            if (baseDescriptorA3 != null) {
                int iA3 = baseDescriptorA3.a();
                byteBuffer.position(iPosition3 + iA3);
                iB += iA3;
            } else {
                iB = (int) (((long) iB) + jPosition3);
            }
            this.f1106q.add(baseDescriptorA3);
        }
    }

    public ByteBuffer d() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(e());
        IsoTypeWriter.d(byteBufferAllocate, 3);
        IsoTypeWriter.d(byteBufferAllocate, e() - 2);
        IsoTypeWriter.a(byteBufferAllocate, this.e);
        IsoTypeWriter.d(byteBufferAllocate, (this.f << 7) | (this.g << 6) | (this.h << 5) | (this.i & 31));
        if (this.f > 0) {
            IsoTypeWriter.a(byteBufferAllocate, this.m);
        }
        if (this.g > 0) {
            IsoTypeWriter.d(byteBufferAllocate, this.j);
            IsoTypeWriter.b(byteBufferAllocate, this.k);
        }
        if (this.h > 0) {
            IsoTypeWriter.a(byteBufferAllocate, this.n);
        }
        ByteBuffer byteBufferD = this.o.d();
        ByteBuffer byteBufferD2 = this.p.d();
        byteBufferAllocate.put(byteBufferD.array());
        byteBufferAllocate.put(byteBufferD2.array());
        return byteBufferAllocate;
    }

    public int e() {
        int i = this.f > 0 ? 7 : 5;
        if (this.g > 0) {
            i += this.j + 1;
        }
        if (this.h > 0) {
            i += 2;
        }
        return i + this.o.e() + this.p.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ESDescriptor eSDescriptor = (ESDescriptor) obj;
        if (this.g != eSDescriptor.g || this.j != eSDescriptor.j || this.m != eSDescriptor.m || this.e != eSDescriptor.e || this.n != eSDescriptor.n || this.h != eSDescriptor.h || this.l != eSDescriptor.l || this.f != eSDescriptor.f || this.i != eSDescriptor.i) {
            return false;
        }
        String str = this.k;
        if (str == null ? eSDescriptor.k != null : !str.equals(eSDescriptor.k)) {
            return false;
        }
        DecoderConfigDescriptor decoderConfigDescriptor = this.o;
        if (decoderConfigDescriptor == null ? eSDescriptor.o != null : !decoderConfigDescriptor.equals(eSDescriptor.o)) {
            return false;
        }
        List<BaseDescriptor> list = this.f1106q;
        if (list == null ? eSDescriptor.f1106q != null : !list.equals(eSDescriptor.f1106q)) {
            return false;
        }
        SLConfigDescriptor sLConfigDescriptor = this.p;
        SLConfigDescriptor sLConfigDescriptor2 = eSDescriptor.p;
        return sLConfigDescriptor == null ? sLConfigDescriptor2 == null : sLConfigDescriptor.equals(sLConfigDescriptor2);
    }

    public int hashCode() {
        int i = ((((((((((this.e * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
        String str = this.k;
        int iHashCode = (((((((i + (str != null ? str.hashCode() : 0)) * 31) + this.l) * 31) + this.m) * 31) + this.n) * 31;
        DecoderConfigDescriptor decoderConfigDescriptor = this.o;
        int iHashCode2 = (iHashCode + (decoderConfigDescriptor != null ? decoderConfigDescriptor.hashCode() : 0)) * 31;
        SLConfigDescriptor sLConfigDescriptor = this.p;
        int iHashCode3 = (iHashCode2 + (sLConfigDescriptor != null ? sLConfigDescriptor.hashCode() : 0)) * 31;
        List<BaseDescriptor> list = this.f1106q;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        return "ESDescriptor{esId=" + this.e + ", streamDependenceFlag=" + this.f + ", URLFlag=" + this.g + ", oCRstreamFlag=" + this.h + ", streamPriority=" + this.i + ", URLLength=" + this.j + ", URLString='" + this.k + "', remoteODFlag=" + this.l + ", dependsOnEsId=" + this.m + ", oCREsId=" + this.n + ", decoderConfigDescriptor=" + this.o + ", slConfigDescriptor=" + this.p + '}';
    }
}
