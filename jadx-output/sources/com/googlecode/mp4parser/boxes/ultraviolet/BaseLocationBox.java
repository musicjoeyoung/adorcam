package com.googlecode.mp4parser.boxes.ultraviolet;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class BaseLocationBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    String f1115q;
    String r;

    static {
        l();
    }

    public BaseLocationBox() {
        super("bloc");
        this.f1115q = "";
        this.r = "";
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("BaseLocationBox.java", BaseLocationBox.class);
        s = factory.a("method-execution", factory.a("1", "getBaseLocation", "com.googlecode.mp4parser.boxes.ultraviolet.BaseLocationBox", "", "", "", "java.lang.String"), 44);
        t = factory.a("method-execution", factory.a("1", "setBaseLocation", "com.googlecode.mp4parser.boxes.ultraviolet.BaseLocationBox", "java.lang.String", "baseLocation", "", "void"), 48);
        u = factory.a("method-execution", factory.a("1", "getPurchaseLocation", "com.googlecode.mp4parser.boxes.ultraviolet.BaseLocationBox", "", "", "", "java.lang.String"), 52);
        v = factory.a("method-execution", factory.a("1", "setPurchaseLocation", "com.googlecode.mp4parser.boxes.ultraviolet.BaseLocationBox", "java.lang.String", "purchaseLocation", "", "void"), 56);
        w = factory.a("method-execution", factory.a("1", "equals", "com.googlecode.mp4parser.boxes.ultraviolet.BaseLocationBox", "java.lang.Object", "o", "", "boolean"), 86);
        x = factory.a("method-execution", factory.a("1", "hashCode", "com.googlecode.mp4parser.boxes.ultraviolet.BaseLocationBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 100);
        y = factory.a("method-execution", factory.a("1", "toString", "com.googlecode.mp4parser.boxes.ultraviolet.BaseLocationBox", "", "", "", "java.lang.String"), 107);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        String strF = IsoTypeReader.f(byteBuffer);
        this.f1115q = strF;
        byteBuffer.get(new byte[255 - Utf8.b(strF)]);
        String strF2 = IsoTypeReader.f(byteBuffer);
        this.r = strF2;
        byteBuffer.get(new byte[255 - Utf8.b(strF2)]);
        byteBuffer.get(new byte[512]);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        byteBuffer.put(Utf8.a(this.f1115q));
        byteBuffer.put(new byte[256 - Utf8.b(this.f1115q)]);
        byteBuffer.put(Utf8.a(this.r));
        byteBuffer.put(new byte[256 - Utf8.b(this.r)]);
        byteBuffer.put(new byte[512]);
    }

    public boolean equals(Object obj) {
        RequiresParseDetailAspect.b().a(Factory.a(w, this, this, obj));
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseLocationBox baseLocationBox = (BaseLocationBox) obj;
        String str = this.f1115q;
        if (str == null ? baseLocationBox.f1115q != null : !str.equals(baseLocationBox.f1115q)) {
            return false;
        }
        String str2 = this.r;
        String str3 = baseLocationBox.r;
        return str2 == null ? str3 == null : str2.equals(str3);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 1028L;
    }

    public int hashCode() {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this));
        String str = this.f1115q;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.r;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this));
        return "BaseLocationBox{baseLocation='" + this.f1115q + "', purchaseLocation='" + this.r + "'}";
    }
}
