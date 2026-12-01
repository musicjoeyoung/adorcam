package com.coremedia.iso.boxes;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeReaderVariable;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.IsoTypeWriterVariable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import com.xm.sdk.struct.APPToDevS;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class ItemLocationBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart G = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1032q;
    public int r;
    public int s;
    public int t;
    public List<Item> u;

    public class Extent {
        public long a;
        public long b;
        public long c;

        public Extent(ByteBuffer byteBuffer) {
            int i;
            if (ItemLocationBox.this.d() == 1 && (i = ItemLocationBox.this.t) > 0) {
                this.c = IsoTypeReaderVariable.a(byteBuffer, i);
            }
            this.a = IsoTypeReaderVariable.a(byteBuffer, ItemLocationBox.this.f1032q);
            this.b = IsoTypeReaderVariable.a(byteBuffer, ItemLocationBox.this.r);
        }

        public int a() {
            ItemLocationBox itemLocationBox = ItemLocationBox.this;
            int i = itemLocationBox.t;
            if (i <= 0) {
                i = 0;
            }
            return i + itemLocationBox.f1032q + itemLocationBox.r;
        }

        public void a(ByteBuffer byteBuffer) {
            int i;
            if (ItemLocationBox.this.d() == 1 && (i = ItemLocationBox.this.t) > 0) {
                IsoTypeWriterVariable.a(this.c, byteBuffer, i);
            }
            IsoTypeWriterVariable.a(this.a, byteBuffer, ItemLocationBox.this.f1032q);
            IsoTypeWriterVariable.a(this.b, byteBuffer, ItemLocationBox.this.r);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Extent extent = (Extent) obj;
            return this.c == extent.c && this.b == extent.b && this.a == extent.a;
        }

        public int hashCode() {
            long j = this.a;
            long j2 = this.b;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.c;
            return i + ((int) (j3 ^ (j3 >>> 32)));
        }

        public String toString() {
            return "Extent{extentOffset=" + this.a + ", extentLength=" + this.b + ", extentIndex=" + this.c + '}';
        }
    }

    public class Item {
        public int a;
        public int b;
        public int c;
        public long d;
        public List<Extent> e = new LinkedList();

        public Item(ByteBuffer byteBuffer) {
            this.a = IsoTypeReader.g(byteBuffer);
            if (ItemLocationBox.this.d() == 1) {
                this.b = IsoTypeReader.g(byteBuffer) & 15;
            }
            this.c = IsoTypeReader.g(byteBuffer);
            int i = ItemLocationBox.this.s;
            this.d = i > 0 ? IsoTypeReaderVariable.a(byteBuffer, i) : 0L;
            int iG = IsoTypeReader.g(byteBuffer);
            for (int i2 = 0; i2 < iG; i2++) {
                this.e.add(ItemLocationBox.this.new Extent(byteBuffer));
            }
        }

        public int a() {
            int iA = (ItemLocationBox.this.d() == 1 ? 4 : 2) + 2 + ItemLocationBox.this.s + 2;
            Iterator<Extent> it = this.e.iterator();
            while (it.hasNext()) {
                iA += it.next().a();
            }
            return iA;
        }

        public void a(ByteBuffer byteBuffer) {
            IsoTypeWriter.a(byteBuffer, this.a);
            if (ItemLocationBox.this.d() == 1) {
                IsoTypeWriter.a(byteBuffer, this.b);
            }
            IsoTypeWriter.a(byteBuffer, this.c);
            int i = ItemLocationBox.this.s;
            if (i > 0) {
                IsoTypeWriterVariable.a(this.d, byteBuffer, i);
            }
            IsoTypeWriter.a(byteBuffer, this.e.size());
            Iterator<Extent> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().a(byteBuffer);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Item item = (Item) obj;
            if (this.d != item.d || this.b != item.b || this.c != item.c || this.a != item.a) {
                return false;
            }
            List<Extent> list = this.e;
            List<Extent> list2 = item.e;
            return list == null ? list2 == null : list.equals(list2);
        }

        public int hashCode() {
            int i = ((((this.a * 31) + this.b) * 31) + this.c) * 31;
            long j = this.d;
            int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
            List<Extent> list = this.e;
            return i2 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "Item{baseOffset=" + this.d + ", itemId=" + this.a + ", constructionMethod=" + this.b + ", dataReferenceIndex=" + this.c + ", extents=" + this.e + '}';
        }
    }

    static {
        l();
    }

    public ItemLocationBox() {
        super("iloc");
        this.f1032q = 8;
        this.r = 8;
        this.s = 8;
        this.t = 0;
        this.u = new LinkedList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("ItemLocationBox.java", ItemLocationBox.class);
        v = factory.a("method-execution", factory.a("1", "getOffsetSize", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 119);
        w = factory.a("method-execution", factory.a("1", "setOffsetSize", "com.coremedia.iso.boxes.ItemLocationBox", GT.Annotations.GT_Object.TYPE.INT, "offsetSize", "", "void"), 123);
        F = factory.a("method-execution", factory.a("1", "createItem", "com.coremedia.iso.boxes.ItemLocationBox", "int:int:int:long:java.util.List", "itemId:constructionMethod:dataReferenceIndex:baseOffset:extents", "", "com.coremedia.iso.boxes.ItemLocationBox$Item"), Opcodes.IF_ICMPNE);
        G = factory.a("method-execution", factory.a("1", "createExtent", "com.coremedia.iso.boxes.ItemLocationBox", "long:long:long", "extentOffset:extentLength:extentIndex", "", "com.coremedia.iso.boxes.ItemLocationBox$Extent"), 285);
        x = factory.a("method-execution", factory.a("1", "getLengthSize", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 127);
        y = factory.a("method-execution", factory.a("1", "setLengthSize", "com.coremedia.iso.boxes.ItemLocationBox", GT.Annotations.GT_Object.TYPE.INT, "lengthSize", "", "void"), APPToDevS.xMP2P_CMD_SET_CHARGE_MODE);
        z = factory.a("method-execution", factory.a("1", "getBaseOffsetSize", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 135);
        A = factory.a("method-execution", factory.a("1", "setBaseOffsetSize", "com.coremedia.iso.boxes.ItemLocationBox", GT.Annotations.GT_Object.TYPE.INT, "baseOffsetSize", "", "void"), 139);
        B = factory.a("method-execution", factory.a("1", "getIndexSize", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 143);
        C = factory.a("method-execution", factory.a("1", "setIndexSize", "com.coremedia.iso.boxes.ItemLocationBox", GT.Annotations.GT_Object.TYPE.INT, "indexSize", "", "void"), 147);
        D = factory.a("method-execution", factory.a("1", "getItems", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", "java.util.List"), 151);
        E = factory.a("method-execution", factory.a("1", "setItems", "com.coremedia.iso.boxes.ItemLocationBox", "java.util.List", FirebaseAnalytics.Param.ITEMS, "", "void"), 155);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        int iM = IsoTypeReader.m(byteBuffer);
        this.f1032q = iM >>> 4;
        this.r = iM & 15;
        int iM2 = IsoTypeReader.m(byteBuffer);
        this.s = iM2 >>> 4;
        if (d() == 1) {
            this.t = iM2 & 15;
        }
        int iG = IsoTypeReader.g(byteBuffer);
        for (int i = 0; i < iG; i++) {
            this.u.add(new Item(byteBuffer));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.d(byteBuffer, (this.f1032q << 4) | this.r);
        IsoTypeWriter.d(byteBuffer, d() == 1 ? (this.s << 4) | this.t : this.s << 4);
        IsoTypeWriter.a(byteBuffer, this.u.size());
        Iterator<Item> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().a(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        Iterator<Item> it = this.u.iterator();
        long jA = 8;
        while (it.hasNext()) {
            jA += (long) it.next().a();
        }
        return jA;
    }
}
