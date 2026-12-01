package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GroupEntry {
    public abstract ByteBuffer a();

    public abstract void a(ByteBuffer byteBuffer);

    public int b() {
        return a().limit();
    }
}
