package com.googlecode.mp4parser.contentprotection;

import com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class GenericHeader extends ProtectionSpecificHeader {
    public static UUID c = UUID.fromString("00000000-0000-0000-0000-000000000000");
    ByteBuffer b;

    static {
        ProtectionSpecificHeader.a.put(c, GenericHeader.class);
    }

    @Override // com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader
    public ByteBuffer a() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader
    public void a(ByteBuffer byteBuffer) {
        this.b = byteBuffer;
    }
}
