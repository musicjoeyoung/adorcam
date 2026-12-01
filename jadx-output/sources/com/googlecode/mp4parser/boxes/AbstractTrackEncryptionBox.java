package com.googlecode.mp4parser.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractTrackEncryptionBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1088q;
    int r;
    byte[] s;

    static {
        l();
    }

    protected AbstractTrackEncryptionBox(String str) {
        super(str);
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AbstractTrackEncryptionBox.java", AbstractTrackEncryptionBox.class);
        t = factory.a("method-execution", factory.a("1", "getDefaultAlgorithmId", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 24);
        u = factory.a("method-execution", factory.a("1", "setDefaultAlgorithmId", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", GT.Annotations.GT_Object.TYPE.INT, "defaultAlgorithmId", "", "void"), 28);
        v = factory.a("method-execution", factory.a("1", "getDefaultIvSize", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 32);
        w = factory.a("method-execution", factory.a("1", "setDefaultIvSize", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", GT.Annotations.GT_Object.TYPE.INT, "defaultIvSize", "", "void"), 36);
        x = factory.a("method-execution", factory.a("1", "getDefault_KID", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "", "", "", "java.lang.String"), 40);
        y = factory.a("method-execution", factory.a("1", "setDefault_KID", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "[B", "default_KID", "", "void"), 46);
        z = factory.a("method-execution", factory.a("1", "equals", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "java.lang.Object", "o", "", "boolean"), 73);
        A = factory.a("method-execution", factory.a("1", "hashCode", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 87);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1088q = IsoTypeReader.i(byteBuffer);
        this.r = IsoTypeReader.m(byteBuffer);
        byte[] bArr = new byte[16];
        this.s = bArr;
        byteBuffer.get(bArr);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.c(byteBuffer, this.f1088q);
        IsoTypeWriter.d(byteBuffer, this.r);
        byteBuffer.put(this.s);
    }

    public boolean equals(Object obj) {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this, obj));
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractTrackEncryptionBox abstractTrackEncryptionBox = (AbstractTrackEncryptionBox) obj;
        return this.f1088q == abstractTrackEncryptionBox.f1088q && this.r == abstractTrackEncryptionBox.r && Arrays.equals(this.s, abstractTrackEncryptionBox.s);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 24L;
    }

    public int hashCode() {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this));
        int i = ((this.f1088q * 31) + this.r) * 31;
        byte[] bArr = this.s;
        return i + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }
}
