package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RateShareEntry extends GroupEntry {
    private short a;
    private short b;
    private List<Entry> c = new LinkedList();
    private int d;
    private int e;
    private short f;

    public static class Entry {
        int a;
        short b;

        public Entry(int i, short s) {
            this.a = i;
            this.b = s;
        }

        public int a() {
            return this.a;
        }

        public short b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.a == entry.a && this.b == entry.b;
        }

        public int hashCode() {
            return (this.a * 31) + this.b;
        }

        public String toString() {
            return "{availableBitrate=" + this.a + ", targetRateShare=" + ((int) this.b) + '}';
        }
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry
    public ByteBuffer a() {
        short s = this.a;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(s == 1 ? 13 : (s * 6) + 11);
        byteBufferAllocate.putShort(this.a);
        if (this.a == 1) {
            byteBufferAllocate.putShort(this.b);
        } else {
            for (Entry entry : this.c) {
                byteBufferAllocate.putInt(entry.a());
                byteBufferAllocate.putShort(entry.b());
            }
        }
        byteBufferAllocate.putInt(this.d);
        byteBufferAllocate.putInt(this.e);
        IsoTypeWriter.d(byteBufferAllocate, this.f);
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry
    public void a(ByteBuffer byteBuffer) {
        short s = byteBuffer.getShort();
        this.a = s;
        int i = s;
        if (s == 1) {
            this.b = byteBuffer.getShort();
        } else {
            while (true) {
                int i2 = i - 1;
                if (i <= 0) {
                    break;
                }
                this.c.add(new Entry(CastUtils.a(IsoTypeReader.j(byteBuffer)), byteBuffer.getShort()));
                i = i2;
            }
        }
        this.d = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.e = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.f = (short) IsoTypeReader.m(byteBuffer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RateShareEntry rateShareEntry = (RateShareEntry) obj;
        if (this.f != rateShareEntry.f || this.d != rateShareEntry.d || this.e != rateShareEntry.e || this.a != rateShareEntry.a || this.b != rateShareEntry.b) {
            return false;
        }
        List<Entry> list = this.c;
        List<Entry> list2 = rateShareEntry.c;
        return list == null ? list2 == null : list.equals(list2);
    }

    public int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        List<Entry> list = this.c;
        return ((((((i + (list != null ? list.hashCode() : 0)) * 31) + this.d) * 31) + this.e) * 31) + this.f;
    }
}
