package com.googlecode.mp4parser.boxes;

import com.alibaba.fastjson.asm.Opcodes;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import com.googlecode.mp4parser.boxes.cenc.CencSampleAuxiliaryDataFormat;
import com.gsls.gt.GT;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSampleEncryptionBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f1087q;
    protected int r;
    protected byte[] s;
    List<CencSampleAuxiliaryDataFormat> t;

    static {
        l();
    }

    protected AbstractSampleEncryptionBox(String str) {
        super(str);
        this.f1087q = -1;
        this.r = -1;
        this.s = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        this.t = new LinkedList();
    }

    private List<CencSampleAuxiliaryDataFormat> a(ByteBuffer byteBuffer, long j, int i) {
        LinkedList linkedList = new LinkedList();
        while (true) {
            long j2 = j - 1;
            if (j <= 0) {
                return linkedList;
            }
            try {
                CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = new CencSampleAuxiliaryDataFormat();
                byte[] bArr = new byte[i];
                cencSampleAuxiliaryDataFormat.a = bArr;
                byteBuffer.get(bArr);
                if ((b() & 2) > 0) {
                    int iG = IsoTypeReader.g(byteBuffer);
                    cencSampleAuxiliaryDataFormat.b = new LinkedList();
                    while (true) {
                        int i2 = iG - 1;
                        if (iG <= 0) {
                            break;
                        }
                        cencSampleAuxiliaryDataFormat.b.add(cencSampleAuxiliaryDataFormat.a(IsoTypeReader.g(byteBuffer), IsoTypeReader.j(byteBuffer)));
                        iG = i2;
                    }
                }
                linkedList.add(cencSampleAuxiliaryDataFormat);
                j = j2;
            } catch (BufferUnderflowException unused) {
                return null;
            }
        }
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AbstractSampleEncryptionBox.java", AbstractSampleEncryptionBox.class);
        u = factory.a("method-execution", factory.a("1", "getOffsetToFirstIV", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 33);
        v = factory.a("method-execution", factory.a("1", "getEntries", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "", "", "", "java.util.List"), 92);
        w = factory.a("method-execution", factory.a("1", "setEntries", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "java.util.List", "entries", "", "void"), 96);
        x = factory.a("method-execution", factory.a("1", "equals", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "java.lang.Object", "o", "", "boolean"), 164);
        y = factory.a("method-execution", factory.a("1", "hashCode", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 191);
        z = factory.a("method-execution", factory.a("1", "getEntrySizes", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "", "", "", "java.util.List"), Opcodes.IFNONNULL);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        if ((b() & 1) > 0) {
            this.f1087q = IsoTypeReader.i(byteBuffer);
            this.r = IsoTypeReader.m(byteBuffer);
            byte[] bArr = new byte[16];
            this.s = bArr;
            byteBuffer.get(bArr);
        }
        long j = IsoTypeReader.j(byteBuffer);
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
        List<CencSampleAuxiliaryDataFormat> listA = a(byteBufferDuplicate, j, 8);
        this.t = listA;
        if (listA == null) {
            this.t = a(byteBufferDuplicate2, j, 16);
            byteBuffer.position((byteBuffer.position() + byteBuffer.remaining()) - byteBufferDuplicate2.remaining());
        } else {
            byteBuffer.position((byteBuffer.position() + byteBuffer.remaining()) - byteBufferDuplicate.remaining());
        }
        if (this.t == null) {
            throw new RuntimeException("Cannot parse SampleEncryptionBox");
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox, com.coremedia.iso.boxes.Box
    public void a(WritableByteChannel writableByteChannel) throws IOException {
        super.a(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (m()) {
            IsoTypeWriter.c(byteBuffer, this.f1087q);
            IsoTypeWriter.d(byteBuffer, this.r);
            byteBuffer.put(this.s);
        }
        IsoTypeWriter.a(byteBuffer, this.t.size());
        for (CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat : this.t) {
            byte[] bArr = cencSampleAuxiliaryDataFormat.a;
            if (bArr.length != 8 && bArr.length != 16) {
                throw new RuntimeException("IV must be either 8 or 16 bytes");
            }
            byteBuffer.put(bArr);
            if (n()) {
                IsoTypeWriter.a(byteBuffer, cencSampleAuxiliaryDataFormat.b.size());
                for (CencSampleAuxiliaryDataFormat.Pair pair : cencSampleAuxiliaryDataFormat.b) {
                    IsoTypeWriter.a(byteBuffer, pair.a);
                    IsoTypeWriter.a(byteBuffer, pair.b);
                }
            }
        }
    }

    public boolean equals(Object obj) {
        RequiresParseDetailAspect.b().a(Factory.a(x, this, this, obj));
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractSampleEncryptionBox abstractSampleEncryptionBox = (AbstractSampleEncryptionBox) obj;
        if (this.f1087q != abstractSampleEncryptionBox.f1087q || this.r != abstractSampleEncryptionBox.r) {
            return false;
        }
        List<CencSampleAuxiliaryDataFormat> list = this.t;
        if (list == null ? abstractSampleEncryptionBox.t == null : list.equals(abstractSampleEncryptionBox.t)) {
            return Arrays.equals(this.s, abstractSampleEncryptionBox.s);
        }
        return false;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        long length = (m() ? ((long) this.s.length) + 8 : 4L) + 4;
        Iterator<CencSampleAuxiliaryDataFormat> it = this.t.iterator();
        while (it.hasNext()) {
            length += (long) it.next().a();
        }
        return length;
    }

    public int hashCode() {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this));
        int i = ((this.f1087q * 31) + this.r) * 31;
        byte[] bArr = this.s;
        int iHashCode = (i + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        List<CencSampleAuxiliaryDataFormat> list = this.t;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @DoNotParseDetail
    protected boolean m() {
        return (b() & 1) > 0;
    }

    @DoNotParseDetail
    public boolean n() {
        return (b() & 2) > 0;
    }
}
