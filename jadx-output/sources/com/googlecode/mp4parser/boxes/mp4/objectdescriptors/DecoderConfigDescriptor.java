package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
@Descriptor(tags = {4})
public class DecoderConfigDescriptor extends BaseDescriptor {
    private static Logger o = Logger.getLogger(DecoderConfigDescriptor.class.getName());
    int e;
    int f;
    int g;
    int h;
    long i;
    long j;
    DecoderSpecificInfo k;
    AudioSpecificConfig l;
    List<ProfileLevelIndicationDescriptor> m = new ArrayList();
    byte[] n;

    public void a(int i) {
        this.h = i;
    }

    public void a(long j) {
        this.j = j;
    }

    public void a(AudioSpecificConfig audioSpecificConfig) {
        this.l = audioSpecificConfig;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void a(ByteBuffer byteBuffer) {
        int iA;
        this.e = IsoTypeReader.m(byteBuffer);
        int iM = IsoTypeReader.m(byteBuffer);
        this.f = iM >>> 2;
        this.g = (iM >> 1) & 1;
        this.h = IsoTypeReader.i(byteBuffer);
        this.i = IsoTypeReader.j(byteBuffer);
        this.j = IsoTypeReader.j(byteBuffer);
        if (byteBuffer.remaining() > 2) {
            int iPosition = byteBuffer.position();
            BaseDescriptor baseDescriptorA = ObjectDescriptorFactory.a(this.e, byteBuffer);
            int iPosition2 = byteBuffer.position() - iPosition;
            Logger logger = o;
            StringBuilder sb = new StringBuilder();
            sb.append(baseDescriptorA);
            sb.append(" - DecoderConfigDescr1 read: ");
            sb.append(iPosition2);
            sb.append(", size: ");
            sb.append(baseDescriptorA != null ? Integer.valueOf(baseDescriptorA.a()) : null);
            logger.finer(sb.toString());
            if (baseDescriptorA != null && iPosition2 < (iA = baseDescriptorA.a())) {
                byte[] bArr = new byte[iA - iPosition2];
                this.n = bArr;
                byteBuffer.get(bArr);
            }
            if (baseDescriptorA instanceof DecoderSpecificInfo) {
                this.k = (DecoderSpecificInfo) baseDescriptorA;
            }
            if (baseDescriptorA instanceof AudioSpecificConfig) {
                this.l = (AudioSpecificConfig) baseDescriptorA;
            }
        }
        while (byteBuffer.remaining() > 2) {
            long jPosition = byteBuffer.position();
            BaseDescriptor baseDescriptorA2 = ObjectDescriptorFactory.a(this.e, byteBuffer);
            long jPosition2 = ((long) byteBuffer.position()) - jPosition;
            Logger logger2 = o;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(baseDescriptorA2);
            sb2.append(" - DecoderConfigDescr2 read: ");
            sb2.append(jPosition2);
            sb2.append(", size: ");
            sb2.append(baseDescriptorA2 != null ? Integer.valueOf(baseDescriptorA2.a()) : null);
            logger2.finer(sb2.toString());
            if (baseDescriptorA2 instanceof ProfileLevelIndicationDescriptor) {
                this.m.add((ProfileLevelIndicationDescriptor) baseDescriptorA2);
            }
        }
    }

    public void b(int i) {
        this.e = i;
    }

    public void b(long j) {
        this.i = j;
    }

    public void c(int i) {
        this.f = i;
    }

    public ByteBuffer d() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(e());
        IsoTypeWriter.d(byteBufferAllocate, 4);
        IsoTypeWriter.d(byteBufferAllocate, e() - 2);
        IsoTypeWriter.d(byteBufferAllocate, this.e);
        IsoTypeWriter.d(byteBufferAllocate, (this.f << 2) | (this.g << 1) | 1);
        IsoTypeWriter.c(byteBufferAllocate, this.h);
        IsoTypeWriter.a(byteBufferAllocate, this.i);
        IsoTypeWriter.a(byteBufferAllocate, this.j);
        AudioSpecificConfig audioSpecificConfig = this.l;
        if (audioSpecificConfig != null) {
            byteBufferAllocate.put(audioSpecificConfig.e().array());
        }
        return byteBufferAllocate;
    }

    public int e() {
        AudioSpecificConfig audioSpecificConfig = this.l;
        return (audioSpecificConfig == null ? 0 : audioSpecificConfig.f()) + 15;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        StringBuilder sb = new StringBuilder("DecoderConfigDescriptor{objectTypeIndication=");
        sb.append(this.e);
        sb.append(", streamType=");
        sb.append(this.f);
        sb.append(", upStream=");
        sb.append(this.g);
        sb.append(", bufferSizeDB=");
        sb.append(this.h);
        sb.append(", maxBitRate=");
        sb.append(this.i);
        sb.append(", avgBitRate=");
        sb.append(this.j);
        sb.append(", decoderSpecificInfo=");
        sb.append(this.k);
        sb.append(", audioSpecificInfo=");
        sb.append(this.l);
        sb.append(", configDescriptorDeadBytes=");
        byte[] bArr = this.n;
        if (bArr == null) {
            bArr = new byte[0];
        }
        sb.append(Hex.a(bArr));
        sb.append(", profileLevelIndicationDescriptors=");
        List<ProfileLevelIndicationDescriptor> list = this.m;
        sb.append(list == null ? "null" : Arrays.asList(list).toString());
        sb.append('}');
        return sb.toString();
    }
}
