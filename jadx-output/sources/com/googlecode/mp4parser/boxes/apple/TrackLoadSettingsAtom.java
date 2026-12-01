package com.googlecode.mp4parser.boxes.apple;

import com.googlecode.mp4parser.AbstractBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class TrackLoadSettingsAtom extends AbstractBox {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JoinPoint.StaticPart f1100q = null;
    private static final /* synthetic */ JoinPoint.StaticPart r = null;
    private static final /* synthetic */ JoinPoint.StaticPart s = null;
    private static final /* synthetic */ JoinPoint.StaticPart t = null;
    private static final /* synthetic */ JoinPoint.StaticPart u = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    int m;
    int n;
    int o;
    int p;

    static {
        l();
    }

    public TrackLoadSettingsAtom() {
        super("load");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrackLoadSettingsAtom.java", TrackLoadSettingsAtom.class);
        f1100q = factory.a("method-execution", factory.a("1", "getPreloadStartTime", "com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 49);
        r = factory.a("method-execution", factory.a("1", "setPreloadStartTime", "com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom", GT.Annotations.GT_Object.TYPE.INT, "preloadStartTime", "", "void"), 53);
        s = factory.a("method-execution", factory.a("1", "getPreloadDuration", "com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 57);
        t = factory.a("method-execution", factory.a("1", "setPreloadDuration", "com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom", GT.Annotations.GT_Object.TYPE.INT, "preloadDuration", "", "void"), 61);
        u = factory.a("method-execution", factory.a("1", "getPreloadFlags", "com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 65);
        v = factory.a("method-execution", factory.a("1", "setPreloadFlags", "com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom", GT.Annotations.GT_Object.TYPE.INT, "preloadFlags", "", "void"), 69);
        w = factory.a("method-execution", factory.a("1", "getDefaultHints", "com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 73);
        x = factory.a("method-execution", factory.a("1", "setDefaultHints", "com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom", GT.Annotations.GT_Object.TYPE.INT, "defaultHints", "", "void"), 77);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void a(ByteBuffer byteBuffer) {
        this.m = byteBuffer.getInt();
        this.n = byteBuffer.getInt();
        this.o = byteBuffer.getInt();
        this.p = byteBuffer.getInt();
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.m);
        byteBuffer.putInt(this.n);
        byteBuffer.putInt(this.o);
        byteBuffer.putInt(this.p);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 16L;
    }
}
