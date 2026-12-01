package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class RecordingYearBox extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1041q;

    static {
        l();
    }

    public RecordingYearBox() {
        super("yrrc");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("RecordingYearBox.java", RecordingYearBox.class);
        r = factory.a("method-execution", factory.a("1", "getRecordingYear", "com.coremedia.iso.boxes.RecordingYearBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 42);
        s = factory.a("method-execution", factory.a("1", "setRecordingYear", "com.coremedia.iso.boxes.RecordingYearBox", GT.Annotations.GT_Object.TYPE.INT, "recordingYear", "", "void"), 46);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1041q = IsoTypeReader.g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        IsoTypeWriter.a(byteBuffer, this.f1041q);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 6L;
    }
}
