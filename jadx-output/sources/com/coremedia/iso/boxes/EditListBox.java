package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class EditListBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<Entry> f1027q;

    public static class Entry {
        private long a;
        private long b;
        private double c;
        EditListBox d;

        public Entry(EditListBox editListBox, ByteBuffer byteBuffer) {
            long j;
            if (editListBox.d() == 1) {
                this.a = IsoTypeReader.l(byteBuffer);
                j = byteBuffer.getLong();
            } else {
                this.a = IsoTypeReader.j(byteBuffer);
                j = byteBuffer.getInt();
            }
            this.b = j;
            this.c = IsoTypeReader.c(byteBuffer);
            this.d = editListBox;
        }

        public void a(ByteBuffer byteBuffer) {
            if (this.d.d() == 1) {
                IsoTypeWriter.c(byteBuffer, this.a);
                IsoTypeWriter.c(byteBuffer, this.b);
            } else {
                IsoTypeWriter.a(byteBuffer, CastUtils.a(this.a));
                byteBuffer.putInt(CastUtils.a(this.b));
            }
            IsoTypeWriter.b(byteBuffer, this.c);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.b == entry.b && this.a == entry.a;
        }

        public int hashCode() {
            long j = this.a;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.b;
            return i + ((int) (j2 ^ (j2 >>> 32)));
        }

        public String toString() {
            return "Entry{segmentDuration=" + this.a + ", mediaTime=" + this.b + ", mediaRate=" + this.c + '}';
        }
    }

    static {
        l();
    }

    public EditListBox() {
        super("elst");
        this.f1027q = new LinkedList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("EditListBox.java", EditListBox.class);
        r = factory.a("method-execution", factory.a("1", "getEntries", "com.coremedia.iso.boxes.EditListBox", "", "", "", "java.util.List"), 68);
        s = factory.a("method-execution", factory.a("1", "setEntries", "com.coremedia.iso.boxes.EditListBox", "java.util.List", "entries", "", "void"), 72);
        t = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.EditListBox", "", "", "", "java.lang.String"), 108);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        int iA = CastUtils.a(IsoTypeReader.j(byteBuffer));
        this.f1027q = new LinkedList();
        for (int i = 0; i < iA; i++) {
            this.f1027q.add(new Entry(this, byteBuffer));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1027q.size());
        Iterator<Entry> it = this.f1027q.iterator();
        while (it.hasNext()) {
            it.next().a(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return ((long) (d() == 1 ? this.f1027q.size() * 20 : this.f1027q.size() * 12)) + 8;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(t, this, this));
        return "EditListBox{entries=" + this.f1027q + '}';
    }
}
