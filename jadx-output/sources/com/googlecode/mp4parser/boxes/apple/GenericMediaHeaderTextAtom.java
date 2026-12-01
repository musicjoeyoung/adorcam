package com.googlecode.mp4parser.boxes.apple;

import com.googlecode.mp4parser.AbstractBox;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class GenericMediaHeaderTextAtom extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart C = null;
    private static final /* synthetic */ JoinPoint.StaticPart D = null;
    private static final /* synthetic */ JoinPoint.StaticPart E = null;
    private static final /* synthetic */ JoinPoint.StaticPart F = null;
    private static final /* synthetic */ JoinPoint.StaticPart G = null;
    private static final /* synthetic */ JoinPoint.StaticPart H = null;
    private static final /* synthetic */ JoinPoint.StaticPart I = null;
    private static final /* synthetic */ JoinPoint.StaticPart J = null;
    private static final /* synthetic */ JoinPoint.StaticPart K = null;
    private static final /* synthetic */ JoinPoint.StaticPart L = null;
    private static final /* synthetic */ JoinPoint.StaticPart M = null;
    private static final /* synthetic */ JoinPoint.StaticPart v = null;
    private static final /* synthetic */ JoinPoint.StaticPart w = null;
    private static final /* synthetic */ JoinPoint.StaticPart x = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;
    int m;
    int n;
    int o;
    int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f1095q;
    int r;
    int s;
    int t;
    int u;

    static {
        l();
    }

    public GenericMediaHeaderTextAtom() {
        super("text");
        this.m = 65536;
        this.f1095q = 65536;
        this.u = 1073741824;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("GenericMediaHeaderTextAtom.java", GenericMediaHeaderTextAtom.class);
        v = factory.a("method-execution", factory.a("1", "getUnknown_1", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 60);
        w = factory.a("method-execution", factory.a("1", "setUnknown_1", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_1", "", "void"), 64);
        F = factory.a("method-execution", factory.a("1", "getUnknown_6", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 100);
        G = factory.a("method-execution", factory.a("1", "setUnknown_6", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_6", "", "void"), 104);
        H = factory.a("method-execution", factory.a("1", "getUnknown_7", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 108);
        I = factory.a("method-execution", factory.a("1", "setUnknown_7", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_7", "", "void"), 112);
        J = factory.a("method-execution", factory.a("1", "getUnknown_8", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 116);
        K = factory.a("method-execution", factory.a("1", "setUnknown_8", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_8", "", "void"), 120);
        L = factory.a("method-execution", factory.a("1", "getUnknown_9", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 124);
        M = factory.a("method-execution", factory.a("1", "setUnknown_9", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_9", "", "void"), 128);
        x = factory.a("method-execution", factory.a("1", "getUnknown_2", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 68);
        y = factory.a("method-execution", factory.a("1", "setUnknown_2", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_2", "", "void"), 72);
        z = factory.a("method-execution", factory.a("1", "getUnknown_3", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 76);
        A = factory.a("method-execution", factory.a("1", "setUnknown_3", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_3", "", "void"), 80);
        B = factory.a("method-execution", factory.a("1", "getUnknown_4", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 84);
        C = factory.a("method-execution", factory.a("1", "setUnknown_4", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_4", "", "void"), 88);
        D = factory.a("method-execution", factory.a("1", "getUnknown_5", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 92);
        E = factory.a("method-execution", factory.a("1", "setUnknown_5", "com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", GT.Annotations.GT_Object.TYPE.INT, "unknown_5", "", "void"), 96);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void a(ByteBuffer byteBuffer) {
        this.m = byteBuffer.getInt();
        this.n = byteBuffer.getInt();
        this.o = byteBuffer.getInt();
        this.p = byteBuffer.getInt();
        this.f1095q = byteBuffer.getInt();
        this.r = byteBuffer.getInt();
        this.s = byteBuffer.getInt();
        this.t = byteBuffer.getInt();
        this.u = byteBuffer.getInt();
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.m);
        byteBuffer.putInt(this.n);
        byteBuffer.putInt(this.o);
        byteBuffer.putInt(this.p);
        byteBuffer.putInt(this.f1095q);
        byteBuffer.putInt(this.r);
        byteBuffer.putInt(this.s);
        byteBuffer.putInt(this.t);
        byteBuffer.putInt(this.u);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 36L;
    }
}
