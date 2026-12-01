package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractFullBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class CompositionShiftLeastGreatestAtom extends AbstractFullBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1021q;
    int r;
    int s;
    int t;
    int u;

    static {
        l();
    }

    public CompositionShiftLeastGreatestAtom() {
        super("cslg");
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("CompositionShiftLeastGreatestAtom.java", CompositionShiftLeastGreatestAtom.class);
        v = factory.a("method-execution", factory.a("1", "getCompositionOffsetToDisplayOffsetShift", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 66);
        w = factory.a("method-execution", factory.a("1", "setCompositionOffsetToDisplayOffsetShift", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", GT.Annotations.GT_Object.TYPE.INT, "compositionOffsetToDisplayOffsetShift", "", "void"), 70);
        x = factory.a("method-execution", factory.a("1", "getLeastDisplayOffset", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 74);
        y = factory.a("method-execution", factory.a("1", "setLeastDisplayOffset", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", GT.Annotations.GT_Object.TYPE.INT, "leastDisplayOffset", "", "void"), 78);
        z = factory.a("method-execution", factory.a("1", "getGreatestDisplayOffset", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 82);
        A = factory.a("method-execution", factory.a("1", "setGreatestDisplayOffset", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", GT.Annotations.GT_Object.TYPE.INT, "greatestDisplayOffset", "", "void"), 86);
        B = factory.a("method-execution", factory.a("1", "getDisplayStartTime", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 90);
        C = factory.a("method-execution", factory.a("1", "setDisplayStartTime", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", GT.Annotations.GT_Object.TYPE.INT, "displayStartTime", "", "void"), 94);
        D = factory.a("method-execution", factory.a("1", "getDisplayEndTime", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 98);
        E = factory.a("method-execution", factory.a("1", "setDisplayEndTime", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", GT.Annotations.GT_Object.TYPE.INT, "displayEndTime", "", "void"), 102);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
        this.f1021q = byteBuffer.getInt();
        this.r = byteBuffer.getInt();
        this.s = byteBuffer.getInt();
        this.t = byteBuffer.getInt();
        this.u = byteBuffer.getInt();
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
        byteBuffer.putInt(this.f1021q);
        byteBuffer.putInt(this.r);
        byteBuffer.putInt(this.s);
        byteBuffer.putInt(this.t);
        byteBuffer.putInt(this.u);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 24L;
    }
}
