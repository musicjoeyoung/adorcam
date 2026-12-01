package com.coremedia.iso;

import java.nio.ByteBuffer;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class IsoTypeWriterVariable {
    public static void a(long j, ByteBuffer byteBuffer, int i) {
        if (i == 8) {
            IsoTypeWriter.c(byteBuffer, j);
            return;
        }
        if (i == 1) {
            IsoTypeWriter.d(byteBuffer, (int) (j & 255));
            return;
        }
        if (i == 2) {
            IsoTypeWriter.a(byteBuffer, (int) (j & WebSocketProtocol.PAYLOAD_SHORT_MAX));
            return;
        }
        if (i == 3) {
            IsoTypeWriter.c(byteBuffer, (int) (j & 16777215));
        } else {
            if (i == 4) {
                IsoTypeWriter.a(byteBuffer, j);
                return;
            }
            throw new RuntimeException("I don't know how to read " + i + " bytes");
        }
    }
}
