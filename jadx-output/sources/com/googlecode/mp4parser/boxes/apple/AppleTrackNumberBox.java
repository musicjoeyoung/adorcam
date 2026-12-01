package com.googlecode.mp4parser.boxes.apple;

import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public class AppleTrackNumberBox extends AppleDataBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;
    int w;
    int x;

    static {
        l();
    }

    public AppleTrackNumberBox() {
        super("tkrn", 0);
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AppleTrackNumberBox.java", AppleTrackNumberBox.class);
        y = factory.a("method-execution", factory.a("1", "getA", "com.googlecode.mp4parser.boxes.apple.AppleTrackNumberBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 16);
        z = factory.a("method-execution", factory.a("1", "setA", "com.googlecode.mp4parser.boxes.apple.AppleTrackNumberBox", GT.Annotations.GT_Object.TYPE.INT, "a", "", "void"), 20);
        A = factory.a("method-execution", factory.a("1", "getB", "com.googlecode.mp4parser.boxes.apple.AppleTrackNumberBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 24);
        B = factory.a("method-execution", factory.a("1", "setB", "com.googlecode.mp4parser.boxes.apple.AppleTrackNumberBox", GT.Annotations.GT_Object.TYPE.INT, "b", "", "void"), 28);
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected void e(ByteBuffer byteBuffer) {
        this.w = byteBuffer.getInt();
        this.x = byteBuffer.getInt();
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected int m() {
        return 8;
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected byte[] n() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putInt(this.w);
        byteBufferAllocate.putInt(this.x);
        return byteBufferAllocate.array();
    }
}
