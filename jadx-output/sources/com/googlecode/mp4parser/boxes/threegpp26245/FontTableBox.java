package com.googlecode.mp4parser.boxes.threegpp26245;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class FontTableBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart n = null;
    private static final /* synthetic */ JoinPoint.StaticPart o = null;
    List<FontRecord> m;

    public static class FontRecord {
        int a;
        String b;

        public FontRecord() {
        }

        public FontRecord(int i, String str) {
            this.a = i;
            this.b = str;
        }

        public int a() {
            return Utf8.b(this.b) + 3;
        }

        public void a(ByteBuffer byteBuffer) {
            IsoTypeWriter.a(byteBuffer, this.a);
            IsoTypeWriter.d(byteBuffer, this.b.length());
            byteBuffer.put(Utf8.a(this.b));
        }

        public void b(ByteBuffer byteBuffer) {
            this.a = IsoTypeReader.g(byteBuffer);
            this.b = IsoTypeReader.a(byteBuffer, IsoTypeReader.m(byteBuffer));
        }

        public String toString() {
            return "FontRecord{fontId=" + this.a + ", fontname='" + this.b + "'}";
        }
    }

    static {
        l();
    }

    public FontTableBox() {
        super("ftab");
        this.m = new LinkedList();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("FontTableBox.java", FontTableBox.class);
        n = factory.a("method-execution", factory.a("1", "getEntries", "com.googlecode.mp4parser.boxes.threegpp26245.FontTableBox", "", "", "", "java.util.List"), 52);
        o = factory.a("method-execution", factory.a("1", "setEntries", "com.googlecode.mp4parser.boxes.threegpp26245.FontTableBox", "java.util.List", "entries", "", "void"), 56);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        int iG = IsoTypeReader.g(byteBuffer);
        for (int i = 0; i < iG; i++) {
            FontRecord fontRecord = new FontRecord();
            fontRecord.b(byteBuffer);
            this.m.add(fontRecord);
        }
    }

    public void a(List<FontRecord> list) {
        RequiresParseDetailAspect.b().a(Factory.a(o, this, this, list));
        this.m = list;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        IsoTypeWriter.a(byteBuffer, this.m.size());
        Iterator<FontRecord> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().a(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        Iterator<FontRecord> it = this.m.iterator();
        int iA = 2;
        while (it.hasNext()) {
            iA += it.next().a();
        }
        return iA;
    }
}
