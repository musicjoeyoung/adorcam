package com.googlecode.mp4parser.boxes.mp4;

import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class ESDescriptorBox extends AbstractDescriptorBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    static {
        l();
    }

    public ESDescriptorBox() {
        super("esds");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("ESDescriptorBox.java", ESDescriptorBox.class);
        x = factory.a("method-execution", factory.a("1", "getEsDescriptor", "com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox", "", "", "", "com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor"), 33);
        y = factory.a("method-execution", factory.a("1", "setEsDescriptor", "com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox", "com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor", "esDescriptor", "", "void"), 37);
        z = factory.a("method-execution", factory.a("1", "equals", "com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox", "java.lang.Object", "o", "", "boolean"), 42);
        A = factory.a("method-execution", factory.a("1", "hashCode", "com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 53);
    }

    public void a(ESDescriptor eSDescriptor) {
        RequiresParseDetailAspect.b().a(Factory.a(y, this, this, eSDescriptor));
        super.a((BaseDescriptor) eSDescriptor);
    }

    public boolean equals(Object obj) {
        RequiresParseDetailAspect.b().a(Factory.a(z, this, this, obj));
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ByteBuffer byteBuffer = this.f1104q;
        ByteBuffer byteBuffer2 = ((ESDescriptorBox) obj).f1104q;
        return byteBuffer == null ? byteBuffer2 == null : byteBuffer.equals(byteBuffer2);
    }

    public int hashCode() {
        RequiresParseDetailAspect.b().a(Factory.a(A, this, this));
        ByteBuffer byteBuffer = this.f1104q;
        if (byteBuffer != null) {
            return byteBuffer.hashCode();
        }
        return 0;
    }
}
