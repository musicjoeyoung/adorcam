package com.coremedia.iso.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class NullMediaHeaderBox extends AbstractMediaHeaderBox {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f1036q = "nmhd";

    public NullMediaHeaderBox() {
        super(f1036q);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        e(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return 4L;
    }
}
