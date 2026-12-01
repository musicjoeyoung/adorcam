package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class CencSampleEncryptionInformationGroupEntry extends GroupEntry {
    private int a;
    private byte b;
    private byte[] c = new byte[16];

    @Override // com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry
    public ByteBuffer a() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(20);
        IsoTypeWriter.c(byteBufferAllocate, this.a);
        IsoTypeWriter.d(byteBufferAllocate, this.b);
        byteBufferAllocate.put(this.c);
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry
    public void a(ByteBuffer byteBuffer) {
        this.a = IsoTypeReader.i(byteBuffer);
        this.b = (byte) IsoTypeReader.m(byteBuffer);
        byte[] bArr = new byte[16];
        this.c = bArr;
        byteBuffer.get(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CencSampleEncryptionInformationGroupEntry cencSampleEncryptionInformationGroupEntry = (CencSampleEncryptionInformationGroupEntry) obj;
        return this.a == cencSampleEncryptionInformationGroupEntry.a && this.b == cencSampleEncryptionInformationGroupEntry.b && Arrays.equals(this.c, cencSampleEncryptionInformationGroupEntry.c);
    }

    public int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        byte[] bArr = this.c;
        return i + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        return "CencSampleEncryptionInformationGroupEntry{isEncrypted=" + this.a + ", ivSize=" + ((int) this.b) + ", kid=" + Hex.a(this.c) + '}';
    }
}
