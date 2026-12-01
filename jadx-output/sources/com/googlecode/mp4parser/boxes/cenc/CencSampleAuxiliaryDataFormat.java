package com.googlecode.mp4parser.boxes.cenc;

import com.coremedia.iso.Hex;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CencSampleAuxiliaryDataFormat {
    public byte[] a;
    public List<Pair> b = new LinkedList();

    public class Pair {
        public int a;
        public long b;

        public Pair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat, int i, long j) {
            this.a = i;
            this.b = j;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Pair pair = (Pair) obj;
            return this.a == pair.a && this.b == pair.b;
        }

        public int hashCode() {
            int i = this.a * 31;
            long j = this.b;
            return i + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            return "clr:" + this.a + " enc:" + this.b;
        }
    }

    public int a() {
        int length = this.a.length;
        List<Pair> list = this.b;
        return (list == null || list.size() <= 0) ? length : length + 2 + (this.b.size() * 6);
    }

    public Pair a(int i, long j) {
        return new Pair(this, i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = (CencSampleAuxiliaryDataFormat) obj;
        if (!new BigInteger(this.a).equals(new BigInteger(cencSampleAuxiliaryDataFormat.a))) {
            return false;
        }
        List<Pair> list = this.b;
        List<Pair> list2 = cencSampleAuxiliaryDataFormat.b;
        return list == null ? list2 == null : list.equals(list2);
    }

    public int hashCode() {
        byte[] bArr = this.a;
        int iHashCode = (bArr != null ? Arrays.hashCode(bArr) : 0) * 31;
        List<Pair> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "Entry{iv=" + Hex.a(this.a) + ", pairs=" + this.b + '}';
    }
}
