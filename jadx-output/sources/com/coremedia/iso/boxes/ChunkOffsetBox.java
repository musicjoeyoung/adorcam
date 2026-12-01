package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public abstract class ChunkOffsetBox extends AbstractFullBox {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1019q = null;

    static {
        l();
    }

    public ChunkOffsetBox(String str) {
        super(str);
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("ChunkOffsetBox.java", ChunkOffsetBox.class);
        f1019q = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "", "java.lang.String"), 17);
    }

    public abstract long[] m();

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(f1019q, this, this));
        return String.valueOf(getClass().getSimpleName()) + "[entryCount=" + m().length + "]";
    }
}
