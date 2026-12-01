package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.IsoTypeReaderVariable;
import com.coremedia.iso.IsoTypeWriterVariable;
import com.gsls.gt.GT;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AppleVariableSignedIntegerBox extends AppleDataBox {
    private static final /* synthetic */ JoinPoint.StaticPart A = null;
    private static final /* synthetic */ JoinPoint.StaticPart B = null;
    private static final /* synthetic */ JoinPoint.StaticPart y = null;
    private static final /* synthetic */ JoinPoint.StaticPart z = null;
    long w;
    int x;

    static {
        l();
    }

    protected AppleVariableSignedIntegerBox(String str) {
        super(str, 15);
        this.x = 1;
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("AppleVariableSignedIntegerBox.java", AppleVariableSignedIntegerBox.class);
        y = factory.a("method-execution", factory.a("1", "getIntLength", "com.googlecode.mp4parser.boxes.apple.AppleVariableSignedIntegerBox", "", "", "", GT.Annotations.GT_Object.TYPE.INT), 19);
        z = factory.a("method-execution", factory.a("1", "setIntLength", "com.googlecode.mp4parser.boxes.apple.AppleVariableSignedIntegerBox", GT.Annotations.GT_Object.TYPE.INT, "intLength", "", "void"), 23);
        A = factory.a("method-execution", factory.a("1", "getValue", "com.googlecode.mp4parser.boxes.apple.AppleVariableSignedIntegerBox", "", "", "", GT.Annotations.GT_Object.TYPE.LONG), 27);
        B = factory.a("method-execution", factory.a("1", "setValue", "com.googlecode.mp4parser.boxes.apple.AppleVariableSignedIntegerBox", GT.Annotations.GT_Object.TYPE.LONG, "value", "", "void"), 31);
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected void e(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        this.w = IsoTypeReaderVariable.a(byteBuffer, iRemaining);
        this.x = iRemaining;
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected int m() {
        return this.x;
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected byte[] n() {
        int iM = m();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[iM]);
        IsoTypeWriterVariable.a(this.w, byteBufferWrap, iM);
        return byteBufferWrap.array();
    }
}
