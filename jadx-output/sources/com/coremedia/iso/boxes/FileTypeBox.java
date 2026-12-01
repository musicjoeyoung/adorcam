package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class FileTypeBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1028q = null;
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private String m;
    private long n;
    private List<String> o;

    static {
        l();
    }

    public FileTypeBox() {
        super("ftyp");
        this.o = Collections.emptyList();
    }

    public FileTypeBox(String str, long j, List<String> list) {
        super("ftyp");
        Collections.emptyList();
        this.m = str;
        this.n = j;
        this.o = list;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("FileTypeBox.java", FileTypeBox.class);
        p = factory.a("method-execution", factory.a("1", "getMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "", "", "", "java.lang.String"), 85);
        f1028q = factory.a("method-execution", factory.a("1", "setMajorBrand", "com.coremedia.iso.boxes.FileTypeBox", "java.lang.String", "majorBrand", "", "void"), 94);
        r = factory.a("method-execution", factory.a("1", "setMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", GT.Annotations.GT_Object.TYPE.INT, "minorVersion", "", "void"), 103);
        s = factory.a("method-execution", factory.a("1", "getMinorVersion", "com.coremedia.iso.boxes.FileTypeBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 113);
        t = factory.a("method-execution", factory.a("1", "getCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "", "", "", "java.util.List"), 122);
        u = factory.a("method-execution", factory.a("1", "setCompatibleBrands", "com.coremedia.iso.boxes.FileTypeBox", "java.util.List", "compatibleBrands", "", "void"), 126);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        this.m = IsoTypeReader.a(byteBuffer);
        this.n = IsoTypeReader.j(byteBuffer);
        int iRemaining = byteBuffer.remaining() / 4;
        this.o = new LinkedList();
        for (int i = 0; i < iRemaining; i++) {
            this.o.add(IsoTypeReader.a(byteBuffer));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.put(IsoFile.a(this.m));
        IsoTypeWriter.a(byteBuffer, this.n);
        Iterator<String> it = this.o.iterator();
        while (it.hasNext()) {
            byteBuffer.put(IsoFile.a(it.next()));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return (this.o.size() * 4) + 8;
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(p, this, this));
        return this.m;
    }

    public long n() {
        RequiresParseDetailAspect.b().a(Factory.a(s, this, this));
        return this.n;
    }

    @DoNotParseDetail
    public String toString() {
        StringBuilder sb = new StringBuilder("FileTypeBox[majorBrand=");
        sb.append(m());
        sb.append(";minorVersion=");
        sb.append(n());
        for (String str : this.o) {
            sb.append(";compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
