package com.coremedia.iso.boxes;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface Container {
    ByteBuffer a(long j, long j2);

    <T extends Box> List<T> a(Class<T> cls);

    <T extends Box> List<T> a(Class<T> cls, boolean z);

    void b(WritableByteChannel writableByteChannel);

    List<Box> g();
}
