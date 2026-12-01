package com.coremedia.iso.boxes;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class HandlerBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1030q;
    private String r;
    private long s;
    private long t;
    private long u;
    private boolean v;
    private long w;

    static {
        l();
        HashMap map = new HashMap();
        map.put("odsm", "ObjectDescriptorStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        map.put("crsm", "ClockReferenceStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        map.put("sdsm", "SceneDescriptionStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        map.put("m7sm", "MPEG7Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        map.put("ocsm", "ObjectContentInfoStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        map.put("ipsm", "IPMP Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        map.put("mjsm", "MPEG-J Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        map.put("mdir", "Apple Meta Data iTunes Reader");
        map.put("mp7b", "MPEG-7 binary XML");
        map.put("mp7t", "MPEG-7 XML");
        map.put("vide", "Video Track");
        map.put("soun", "Sound Track");
        map.put("hint", "Hint Track");
        map.put("appl", "Apple specific");
        map.put("meta", "Timed Metadata track - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
        Collections.unmodifiableMap(map);
    }

    public HandlerBox() {
        super("hdlr");
        this.r = null;
        this.v = true;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("HandlerBox.java", HandlerBox.class);
        x = factory.a("method-execution", factory.a("1", "getHandlerType", "com.coremedia.iso.boxes.HandlerBox", "", "", "", "java.lang.String"), 78);
        y = factory.a("method-execution", factory.a("1", "setName", "com.coremedia.iso.boxes.HandlerBox", "java.lang.String", "name", "", "void"), 87);
        z = factory.a("method-execution", factory.a("1", "setHandlerType", "com.coremedia.iso.boxes.HandlerBox", "java.lang.String", "handlerType", "", "void"), 91);
        A = factory.a("method-execution", factory.a("1", "getName", "com.coremedia.iso.boxes.HandlerBox", "", "", "", "java.lang.String"), 95);
        B = factory.a("method-execution", factory.a("1", "getHumanReadableTrackType", "com.coremedia.iso.boxes.HandlerBox", "", "", "", "java.lang.String"), 99);
        C = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.HandlerBox", "", "", "", "java.lang.String"), Opcodes.FCMPL);
    }

    public void a(String str) {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this, str));
        this.f1030q = str;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.w = IsoTypeReader.j(byteBuffer);
        this.f1030q = IsoTypeReader.a(byteBuffer);
        this.s = IsoTypeReader.j(byteBuffer);
        this.t = IsoTypeReader.j(byteBuffer);
        this.u = IsoTypeReader.j(byteBuffer);
        if (byteBuffer.remaining() > 0) {
            String strA = IsoTypeReader.a(byteBuffer, byteBuffer.remaining());
            this.r = strA;
            if (strA.endsWith("\u0000")) {
                String str = this.r;
                this.r = str.substring(0, str.length() - 1);
                this.v = true;
                return;
            }
        }
        this.v = false;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.w);
        byteBuffer.put(IsoFile.a(this.f1030q));
        IsoTypeWriter.a(byteBuffer, this.s);
        IsoTypeWriter.a(byteBuffer, this.t);
        IsoTypeWriter.a(byteBuffer, this.u);
        String str = this.r;
        if (str != null) {
            byteBuffer.put(Utf8.a(str));
        }
        if (this.v) {
            byteBuffer.put((byte) 0);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return this.v ? Utf8.b(this.r) + 25 : Utf8.b(this.r) + 24;
    }

    public String m() {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this));
        return this.f1030q;
    }

    public String n() {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this));
        return this.r;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(C, this, this));
        return "HandlerBox[handlerType=" + m() + ";name=" + n() + "]";
    }
}
