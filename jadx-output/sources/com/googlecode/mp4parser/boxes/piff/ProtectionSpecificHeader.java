package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.Hex;
import com.googlecode.mp4parser.contentprotection.GenericHeader;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ProtectionSpecificHeader {
    protected static Map<UUID, Class<? extends ProtectionSpecificHeader>> a = new HashMap();

    public static ProtectionSpecificHeader a(UUID uuid, ByteBuffer byteBuffer) {
        ProtectionSpecificHeader protectionSpecificHeaderNewInstance;
        Class<? extends ProtectionSpecificHeader> cls = a.get(uuid);
        if (cls != null) {
            try {
                protectionSpecificHeaderNewInstance = cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException(e2);
            }
        } else {
            protectionSpecificHeaderNewInstance = null;
        }
        if (protectionSpecificHeaderNewInstance == null) {
            protectionSpecificHeaderNewInstance = new GenericHeader();
        }
        protectionSpecificHeaderNewInstance.a(byteBuffer);
        return protectionSpecificHeaderNewInstance;
    }

    public abstract ByteBuffer a();

    public abstract void a(ByteBuffer byteBuffer);

    public boolean equals(Object obj) {
        throw new RuntimeException("somebody called equals on me but that's not supposed to happen.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ProtectionSpecificHeader{data=");
        ByteBuffer byteBufferDuplicate = a().duplicate();
        byteBufferDuplicate.rewind();
        byte[] bArr = new byte[byteBufferDuplicate.limit()];
        byteBufferDuplicate.get(bArr);
        sb.append(Hex.a(bArr));
        sb.append('}');
        return sb.toString();
    }
}
