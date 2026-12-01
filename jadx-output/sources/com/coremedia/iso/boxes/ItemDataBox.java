package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractBox;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class ItemDataBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart n = null;
    private static final /* synthetic */ JoinPoint.StaticPart o = null;
    ByteBuffer m;

    static {
        l();
    }

    public ItemDataBox() {
        super("idat");
        this.m = ByteBuffer.allocate(0);
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("ItemDataBox.java", ItemDataBox.class);
        n = factory.a("method-execution", factory.a("1", "getData", "com.coremedia.iso.boxes.ItemDataBox", "", "", "", "java.nio.ByteBuffer"), 19);
        o = factory.a("method-execution", factory.a("1", "setData", "com.coremedia.iso.boxes.ItemDataBox", "java.nio.ByteBuffer", "data", "", "void"), 23);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        this.m = byteBuffer.slice();
        byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        byteBuffer.put(this.m);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return this.m.limit();
    }
}
