package com.coremedia.iso;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.googlecode.mp4parser.util.IntHashMap;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class IsoTypeReader {
    private static IntHashMap a = new IntHashMap();
    private static byte[] b = new byte[4];

    public static int a(byte b2) {
        return b2 < 0 ? b2 + 256 : b2;
    }

    public static String a(ByteBuffer byteBuffer) {
        byteBuffer.get(b);
        byte[] bArr = b;
        int i = (bArr[3] & 255) | ((bArr[0] << com.google.common.base.Ascii.CAN) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[1] << com.google.common.base.Ascii.DLE) & 16711680) | ((bArr[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        String str = (String) a.a(i);
        if (str != null) {
            return str;
        }
        try {
            String str2 = new String(b, "ISO-8859-1");
            a.a(i, str2);
            return str2;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static String a(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return Utf8.a(bArr);
    }

    public static double b(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << com.google.common.base.Ascii.CAN) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[1] << com.google.common.base.Ascii.DLE) & 16711680)) | ((bArr[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) | (bArr[3] & 255))) / 1.073741824E9d;
    }

    public static double c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << com.google.common.base.Ascii.CAN) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[1] << com.google.common.base.Ascii.DLE) & 16711680)) | ((bArr[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) | (bArr[3] & 255))) / 65536.0d;
    }

    public static float d(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        return ((short) (((short) ((bArr[0] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) | (bArr[1] & 255))) / 256.0f;
    }

    public static String e(ByteBuffer byteBuffer) {
        int iG = g(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((iG >> ((2 - i) * 5)) & 31) + 96));
        }
        return sb.toString();
    }

    public static String f(ByteBuffer byteBuffer) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            byte b2 = byteBuffer.get();
            if (b2 == 0) {
                return Utf8.a(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(b2);
        }
    }

    public static int g(ByteBuffer byteBuffer) {
        return (a(byteBuffer.get()) << 8) + a(byteBuffer.get());
    }

    public static int h(ByteBuffer byteBuffer) {
        return a(byteBuffer.get()) + (a(byteBuffer.get()) << 8);
    }

    public static int i(ByteBuffer byteBuffer) {
        return (g(byteBuffer) << 8) + a(byteBuffer.get());
    }

    public static long j(ByteBuffer byteBuffer) {
        long j = byteBuffer.getInt();
        return j < 0 ? j + 4294967296L : j;
    }

    public static long k(ByteBuffer byteBuffer) {
        return (((long) m(byteBuffer)) << 24) + (((long) m(byteBuffer)) << 16) + (m(byteBuffer) << 8) + m(byteBuffer);
    }

    public static long l(ByteBuffer byteBuffer) {
        long j = j(byteBuffer) << 32;
        if (j >= 0) {
            return j + j(byteBuffer);
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }

    public static int m(ByteBuffer byteBuffer) {
        return a(byteBuffer.get());
    }
}
