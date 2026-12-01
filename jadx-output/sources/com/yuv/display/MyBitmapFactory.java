package com.yuv.display;

import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.common.base.Ascii;
import com.xmitech.sdk.log.LogCodec;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class MyBitmapFactory {
    public static byte[] Bitmap2Bytes(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static int[] convertByteToColor(byte[] bArr) {
        int i;
        int length = bArr.length;
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        int i3 = length % 3 != 0 ? 1 : 0;
        LogCodec.log("data size=" + length);
        int i4 = (length / 3) + i3;
        int[] iArr = new int[i4];
        if (i3 == 0) {
            while (i2 < i4) {
                int i5 = i2 * 3;
                iArr[i2] = (bArr[i5 + 2] & 255) | ((bArr[i5] << Ascii.DLE) & 16711680) | ((bArr[i5 + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ViewCompat.MEASURED_STATE_MASK;
                i2++;
            }
        } else {
            while (true) {
                i = i4 - 1;
                if (i2 >= i) {
                    break;
                }
                int i6 = i2 * 3;
                iArr[i2] = (bArr[i6 + 2] & 255) | ((bArr[i6] << Ascii.DLE) & 16711680) | ((bArr[i6 + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ViewCompat.MEASURED_STATE_MASK;
                i2++;
            }
            iArr[i] = -16777216;
        }
        return iArr;
    }

    public static Bitmap createMyBitmap(byte[] bArr, int i, int i2) {
        int[] iArrConvertByteToColor = convertByteToColor(bArr);
        if (iArrConvertByteToColor == null) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrConvertByteToColor, 0, i, i, i2, Bitmap.Config.ARGB_8888);
            LogCodec.log("耗时:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Bitmap createMyBitmap(int[] iArr, int i, int i2) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, 0, i, i, i2, Bitmap.Config.ARGB_8888);
            LogCodec.log("耗时:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] createRGB(byte[] bArr, int i, int i2) {
        Bitmap bitmapCreateBitmap;
        int[] iArrConvertByteToColor = convertByteToColor(bArr);
        if (iArrConvertByteToColor == null) {
            return null;
        }
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(iArrConvertByteToColor, 0, i, i, i2, Bitmap.Config.ARGB_8888);
            try {
                byte[] bArrBitmap2Bytes = Bitmap2Bytes(bitmapCreateBitmap);
                bitmapCreateBitmap.recycle();
                return bArrBitmap2Bytes;
            } catch (Exception unused) {
                if (bitmapCreateBitmap != null) {
                    bitmapCreateBitmap.recycle();
                }
                return null;
            }
        } catch (Exception unused2) {
            bitmapCreateBitmap = null;
        }
    }
}
