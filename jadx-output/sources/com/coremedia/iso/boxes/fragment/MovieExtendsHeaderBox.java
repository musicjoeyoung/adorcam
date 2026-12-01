package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class MovieExtendsHeaderBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1061q;

    static {
        l();
    }

    public MovieExtendsHeaderBox() {
        super("mehd");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("MovieExtendsHeaderBox.java", MovieExtendsHeaderBox.class);
        r = factory.a("method-execution", factory.a("1", "getFragmentDuration", "com.coremedia.iso.boxes.fragment.MovieExtendsHeaderBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 65);
        s = factory.a("method-execution", factory.a("1", "setFragmentDuration", "com.coremedia.iso.boxes.fragment.MovieExtendsHeaderBox", GT.Annotations.GT_Object.TYPE.LONG, "fragmentDuration", "", "void"), 69);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1061q = d() == 1 ? IsoTypeReader.l(byteBuffer) : IsoTypeReader.j(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        if (d() == 1) {
            IsoTypeWriter.c(byteBuffer, this.f1061q);
        } else {
            IsoTypeWriter.a(byteBuffer, this.f1061q);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return d() == 1 ? 12 : 8;
    }
}
