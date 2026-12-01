package com.coremedia.iso;

import androidx.core.view.ViewCompat;
import java.nio.ByteBuffer;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class IsoTypeWriter {
    static final /* synthetic */ boolean a = true;

    public static void a(ByteBuffer byteBuffer, double d) {
        int i = (int) (d * 1.073741824E9d);
        byteBuffer.put((byte) (((-16777216) & i) >> 24));
        byteBuffer.put((byte) ((16711680 & i) >> 16));
        byteBuffer.put((byte) ((65280 & i) >> 8));
        byteBuffer.put((byte) (i & 255));
    }

    public static void a(ByteBuffer byteBuffer, int i) {
        d(byteBuffer, (65535 & i) >> 8);
        d(byteBuffer, i & 255);
    }

    public static void a(ByteBuffer byteBuffer, long j) {
        byteBuffer.putInt((int) j);
    }

    public static void a(ByteBuffer byteBuffer, String str) {
        if (str.getBytes().length != 3) {
            throw new IllegalArgumentException("\"" + str + "\" language string isn't exactly 3 characters long!");
        }
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
        }
        a(byteBuffer, i);
    }

    public static void b(ByteBuffer byteBuffer, double d) {
        int i = (int) (d * 65536.0d);
        byteBuffer.put((byte) (((-16777216) & i) >> 24));
        byteBuffer.put((byte) ((16711680 & i) >> 16));
        byteBuffer.put((byte) ((65280 & i) >> 8));
        byteBuffer.put((byte) (i & 255));
    }

    public static void b(ByteBuffer byteBuffer, int i) {
        d(byteBuffer, i & 255);
        d(byteBuffer, (65535 & i) >> 8);
    }

    public static void b(ByteBuffer byteBuffer, long j) {
        if (a || (j >= 0 && j <= 4294967296L)) {
            b(byteBuffer, ((int) j) & 65535);
            b(byteBuffer, (int) ((j >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        } else {
            throw new AssertionError("The given long is not in the range of uint32 (" + j + ")");
        }
    }

    public static void b(ByteBuffer byteBuffer, String str) {
        byteBuffer.put(Utf8.a(str));
        d(byteBuffer, 0);
    }

    public static void c(ByteBuffer byteBuffer, double d) {
        short s = (short) (d * 256.0d);
        byteBuffer.put((byte) ((65280 & s) >> 8));
        byteBuffer.put((byte) (s & 255));
    }

    public static void c(ByteBuffer byteBuffer, int i) {
        int i2 = i & ViewCompat.MEASURED_SIZE_MASK;
        a(byteBuffer, i2 >> 8);
        d(byteBuffer, i2);
    }

    public static void c(ByteBuffer byteBuffer, long j) {
        byteBuffer.putLong(j);
    }

    public static void c(ByteBuffer byteBuffer, String str) {
        byteBuffer.put(Utf8.a(str));
        d(byteBuffer, 0);
    }

    public static void d(ByteBuffer byteBuffer, int i) {
        byteBuffer.put((byte) (i & 255));
    }
}
