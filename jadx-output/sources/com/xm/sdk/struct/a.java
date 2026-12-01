package com.xm.sdk.struct;

import com.google.common.base.Ascii;
import com.xm.adorcam.common.Constants;
import com.xm.sdk.log.XMLog;
import com.xm.sdk.struct.stream.AVStreamHeader;
import kotlin.UShort;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static boolean a;

    public static final String a(byte[] bArr) {
        StringBuilder sb;
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String string = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb = new StringBuilder();
                sb.append(string);
                string = "0";
            } else {
                sb = new StringBuilder();
            }
            sb.append(string);
            sb.append(hexString);
            string = sb.toString();
        }
        return string.toUpperCase();
    }

    public static byte[] a(String str) {
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 16];
        byte[] bArrA = com.xm.sdk.a.a.a(296362683);
        byte[] bArrA2 = com.xm.sdk.a.a.a(512);
        byte[] bArrA3 = com.xm.sdk.a.a.a(16);
        byte[] bArrA4 = com.xm.sdk.a.a.a(0);
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        System.arraycopy(bArrA2, 0, bArr, 4, bArrA2.length);
        System.arraycopy(bArrA3, 0, bArr, 8, bArrA3.length);
        System.arraycopy(bArrA4, 0, bArr, 12, bArrA4.length);
        System.arraycopy(bytes, 0, bArr, 16, bytes.length);
        return bArr;
    }

    public static byte[] a(String str, int i) {
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes();
        byte[] bArrA = com.xm.sdk.a.a.a(i);
        byte[] bArr = new byte[36];
        byte[] bArrA2 = com.xm.sdk.a.a.a(296362683);
        byte[] bArrA3 = com.xm.sdk.a.a.a(512);
        byte[] bArrA4 = com.xm.sdk.a.a.a(20);
        byte[] bArrA5 = com.xm.sdk.a.a.a(0);
        System.arraycopy(bArrA2, 0, bArr, 0, bArrA2.length);
        System.arraycopy(bArrA3, 0, bArr, 4, bArrA3.length);
        System.arraycopy(bArrA4, 0, bArr, 8, bArrA4.length);
        System.arraycopy(bArrA5, 0, bArr, 12, bArrA5.length);
        System.arraycopy(bytes, 0, bArr, 16, bytes.length);
        System.arraycopy(bArrA, 0, bArr, 32, bArrA.length);
        return bArr;
    }

    public static byte[] a(String str, int i, String str2) {
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes();
        byte[] bArrA = com.xm.sdk.a.a.a(i);
        byte[] bytes2 = str2.getBytes();
        byte[] bArr = new byte[100];
        byte[] bArrA2 = com.xm.sdk.a.a.a(296362683);
        byte[] bArrA3 = com.xm.sdk.a.a.a(512);
        byte[] bArrA4 = com.xm.sdk.a.a.a(84);
        byte[] bArrA5 = com.xm.sdk.a.a.a(0);
        System.arraycopy(bArrA2, 0, bArr, 0, bArrA2.length);
        System.arraycopy(bArrA3, 0, bArr, 4, bArrA3.length);
        System.arraycopy(bArrA4, 0, bArr, 8, bArrA4.length);
        System.arraycopy(bArrA5, 0, bArr, 12, bArrA5.length);
        System.arraycopy(bytes, 0, bArr, 16, bytes.length);
        System.arraycopy(bArrA, 0, bArr, 32, bArrA.length);
        System.arraycopy(bytes2, 0, bArr, 36, bytes2.length);
        return bArr;
    }

    public static byte[] a(short s) {
        if (a) {
            return b(s);
        }
        byte[] bArrA = com.xm.sdk.a.a.a(1437226410);
        byte[] bArr = {Ascii.DLE};
        byte[] bArrA2 = com.xm.sdk.a.a.a((short) 1);
        byte[] bArrA3 = com.xm.sdk.a.a.a((short) 1);
        byte[] bArrA4 = com.xm.sdk.a.a.a((short) 0);
        byte[] bArrA5 = com.xm.sdk.a.a.a(s);
        byte[] bArr2 = new byte[24];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArr, 0, bArr2, 4, 1);
        System.arraycopy(new byte[]{-32}, 0, bArr2, 5, 1);
        System.arraycopy(bArrA2, 0, bArr2, 8, bArrA2.length);
        System.arraycopy(bArrA3, 0, bArr2, 10, bArrA3.length);
        System.arraycopy(bArrA4, 0, bArr2, 12, bArrA4.length);
        System.arraycopy(bArrA5, 0, bArr2, 14, bArrA5.length);
        return bArr2;
    }

    public static byte[] a(short s, byte[] bArr) {
        if (a) {
            return b(s, bArr);
        }
        byte[] bArrA = com.xm.sdk.a.a.a(1437226410);
        byte[] bArr2 = {Ascii.DLE};
        byte[] bArrA2 = com.xm.sdk.a.a.a((short) 1);
        byte[] bArrA3 = com.xm.sdk.a.a.a((short) 1);
        byte[] bArrA4 = com.xm.sdk.a.a.a((short) bArr.length);
        byte[] bArrA5 = com.xm.sdk.a.a.a(s);
        byte[] bArr3 = new byte[bArr.length + 24];
        System.arraycopy(bArrA, 0, bArr3, 0, bArrA.length);
        System.arraycopy(bArr2, 0, bArr3, 4, 1);
        System.arraycopy(new byte[]{-32}, 0, bArr3, 5, 1);
        System.arraycopy(bArrA2, 0, bArr3, 8, bArrA2.length);
        System.arraycopy(bArrA3, 0, bArr3, 10, bArrA3.length);
        System.arraycopy(bArrA4, 0, bArr3, 12, bArrA4.length);
        System.arraycopy(bArrA5, 0, bArr3, 14, bArrA5.length);
        System.arraycopy(bArr, 0, bArr3, 24, bArr.length);
        return bArr3;
    }

    public static byte[] a(byte[] bArr, int i, int i2) {
        if (a) {
            return e(bArr);
        }
        byte[] bArrA = com.xm.sdk.a.a.a(1437226410);
        byte[] bArr2 = {Ascii.DLE};
        byte[] bArr3 = {(byte) i};
        byte[] bArrA2 = com.xm.sdk.a.a.a((short) i2);
        byte[] bArrA3 = com.xm.sdk.a.a.a((short) 1);
        byte[] bArrA4 = com.xm.sdk.a.a.a((short) 1);
        byte[] bArrA5 = com.xm.sdk.a.a.a((short) bArr.length);
        byte[] bArr4 = new byte[bArr.length + 24];
        System.arraycopy(bArrA, 0, bArr4, 0, bArrA.length);
        System.arraycopy(bArr2, 0, bArr4, 4, 1);
        System.arraycopy(bArr3, 0, bArr4, 5, 1);
        System.arraycopy(bArrA2, 0, bArr4, 6, bArrA2.length);
        System.arraycopy(bArrA3, 0, bArr4, 8, bArrA3.length);
        System.arraycopy(bArrA4, 0, bArr4, 10, bArrA4.length);
        System.arraycopy(bArrA5, 0, bArr4, 12, bArrA5.length);
        System.arraycopy(bArr, 0, bArr4, 24, bArr.length);
        return bArr4;
    }

    public static AVStreamHeader b(byte[] bArr) {
        if (a) {
            return d(bArr);
        }
        AVStreamHeader aVStreamHeader = new AVStreamHeader();
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        int iA = com.xm.sdk.a.a.a(bArr2);
        aVStreamHeader.m_Sign = iA;
        if (iA != 1437226410 && iA != 1438340539) {
            XMLog.log(a(bArr));
            XMLog.log(5, "get info error-->Parsing error");
            return null;
        }
        byte[] bArr3 = new byte[1];
        System.arraycopy(bArr, 4, bArr3, 0, 1);
        aVStreamHeader.m_EnType = com.xm.sdk.a.a.a(bArr3[0]);
        byte[] bArr4 = new byte[1];
        System.arraycopy(bArr, 5, bArr4, 0, 1);
        aVStreamHeader.m_VideoFrameModel = bArr4[0] & 255;
        byte[] bArr5 = new byte[2];
        System.arraycopy(bArr, 6, bArr5, 0, 2);
        aVStreamHeader.m_FrameNum = com.xm.sdk.a.a.c(bArr5) & UShort.MAX_VALUE;
        byte[] bArr6 = new byte[1];
        System.arraycopy(bArr, 15, bArr6, 0, 1);
        aVStreamHeader.m_AVFrameRate = com.xm.sdk.a.a.c(bArr6[0]);
        byte[] bArr7 = new byte[8];
        System.arraycopy(bArr, 16, bArr7, 0, 8);
        aVStreamHeader.m_TimeStamp = com.xm.sdk.a.a.b(bArr7);
        if (aVStreamHeader.m_VideoFrameModel == 1) {
            byte[] bArr8 = new byte[1];
            System.arraycopy(bArr, 14, bArr8, 0, 1);
            aVStreamHeader.m_FrameType = com.xm.sdk.a.a.a(bArr8[0]);
            aVStreamHeader.setResolution(com.xm.sdk.a.a.b(bArr8[0]));
        }
        aVStreamHeader.m_VideoType = com.xm.sdk.a.a.a(bArr6[0], 7);
        byte[] bArr9 = new byte[2];
        System.arraycopy(bArr, 14, bArr9, 0, 2);
        aVStreamHeader.m_Cmd = com.xm.sdk.a.a.c(bArr9);
        byte[] bArr10 = new byte[2];
        System.arraycopy(bArr, 8, bArr10, 0, 2);
        aVStreamHeader.m_PacketCnt = com.xm.sdk.a.a.c(bArr10);
        byte[] bArr11 = new byte[2];
        System.arraycopy(bArr, 10, bArr11, 0, 2);
        aVStreamHeader.m_CurPacketNum = com.xm.sdk.a.a.c(bArr11);
        byte[] bArr12 = new byte[2];
        System.arraycopy(bArr, 12, bArr12, 0, 2);
        aVStreamHeader.m_PacketDataSize = com.xm.sdk.a.a.c(bArr12) & UShort.MAX_VALUE;
        return aVStreamHeader;
    }

    public static byte[] b(String str) {
        if (str == null) {
            str = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.JsonKey.JSON_SIGN_KEY, com.xm.sdk.c.a.a(str + "xMLanReq%"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        byte[] bytes = jSONObject.toString().getBytes();
        byte[] bArr = new byte[bytes.length + 16];
        byte[] bArrA = com.xm.sdk.a.a.a(296362683);
        byte[] bArrA2 = com.xm.sdk.a.a.a(278);
        byte[] bArrA3 = com.xm.sdk.a.a.a(bytes.length);
        byte[] bArrA4 = com.xm.sdk.a.a.a(0);
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        System.arraycopy(bArrA2, 0, bArr, 4, bArrA2.length);
        System.arraycopy(bArrA3, 0, bArr, 8, bArrA3.length);
        System.arraycopy(bArrA4, 0, bArr, 12, bArrA4.length);
        System.arraycopy(bytes, 0, bArr, 16, bytes.length);
        return bArr;
    }

    public static byte[] b(short s) {
        byte[] bArrA = com.xm.sdk.a.a.a(1437226410);
        byte[] bArrA2 = com.xm.sdk.a.a.a(s);
        byte[] bArrA3 = com.xm.sdk.a.a.a(0);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        System.arraycopy(bArrA2, 0, bArr, 4, bArrA2.length);
        System.arraycopy(new byte[6], 0, bArr, 6, 6);
        System.arraycopy(bArrA3, 0, bArr, 12, bArrA3.length);
        return bArr;
    }

    public static byte[] b(short s, byte[] bArr) {
        byte[] bArrA = com.xm.sdk.a.a.a(1437226410);
        byte[] bArrA2 = com.xm.sdk.a.a.a(s);
        byte[] bArrA3 = com.xm.sdk.a.a.a(bArr.length);
        byte[] bArr2 = new byte[bArr.length + 16];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArrA2, 0, bArr2, 4, bArrA2.length);
        System.arraycopy(new byte[6], 0, bArr2, 6, 6);
        System.arraycopy(bArrA3, 0, bArr2, 12, bArrA3.length);
        System.arraycopy(bArr, 0, bArr2, 16, bArr.length);
        return bArr2;
    }

    public static AVStreamHeader c(byte[] bArr) {
        AVStreamHeader aVStreamHeader = new AVStreamHeader();
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArr, 0, bArr2, 0, 2);
        if (com.xm.sdk.a.a.c(bArr2) != 23205) {
            return null;
        }
        byte[] bArr3 = new byte[2];
        System.arraycopy(bArr, 2, bArr3, 0, 2);
        short sC = com.xm.sdk.a.a.c(bArr3);
        if (sC <= 0) {
            return null;
        }
        aVStreamHeader.m_PacketDataSize = sC;
        byte[] bArr4 = new byte[4];
        System.arraycopy(bArr, 4, bArr4, 0, 4);
        aVStreamHeader.m_TimeStamp = com.xm.sdk.a.a.a(bArr4);
        return aVStreamHeader;
    }

    public static void c(String str) {
        a = str != null && str.startsWith("DDMPP");
    }

    public static AVStreamHeader d(byte[] bArr) {
        AVStreamHeader aVStreamHeader = new AVStreamHeader();
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        if (com.xm.sdk.a.a.a(bArr2) != 1437226410) {
            return null;
        }
        byte[] bArr3 = new byte[1];
        System.arraycopy(bArr, 5, bArr3, 0, 1);
        aVStreamHeader.m_VideoFrameModel = bArr3[0];
        byte[] bArr4 = new byte[1];
        System.arraycopy(bArr, 6, bArr4, 0, 1);
        aVStreamHeader.m_FrameType = bArr4[0];
        byte[] bArr5 = new byte[1];
        System.arraycopy(bArr, 7, bArr5, 0, 1);
        aVStreamHeader.m_AVFrameRate = bArr5[0];
        byte[] bArr6 = new byte[2];
        System.arraycopy(bArr, 8, bArr6, 0, 2);
        aVStreamHeader.m_VideoResolution[0] = com.xm.sdk.a.a.c(bArr6);
        byte[] bArr7 = new byte[2];
        System.arraycopy(bArr, 10, bArr7, 0, 2);
        aVStreamHeader.m_VideoResolution[1] = com.xm.sdk.a.a.c(bArr7);
        byte[] bArr8 = new byte[2];
        System.arraycopy(bArr, 12, bArr8, 0, 2);
        aVStreamHeader.m_PacketCnt = com.xm.sdk.a.a.c(bArr8);
        byte[] bArr9 = new byte[2];
        System.arraycopy(bArr, 14, bArr9, 0, 2);
        aVStreamHeader.m_CurPacketNum = com.xm.sdk.a.a.c(bArr9);
        byte[] bArr10 = new byte[4];
        System.arraycopy(bArr, 16, bArr10, 0, 4);
        aVStreamHeader.m_TimeStamp = com.xm.sdk.a.a.a(bArr10);
        byte[] bArr11 = new byte[2];
        System.arraycopy(bArr, 20, bArr11, 0, 2);
        aVStreamHeader.m_PacketDataSize = com.xm.sdk.a.a.c(bArr11);
        return aVStreamHeader;
    }

    public static byte[] e(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 12];
        byte[] bArrA = com.xm.sdk.a.a.a((short) 23205);
        byte[] bArrA2 = com.xm.sdk.a.a.a((short) bArr.length);
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArrA2, 0, bArr2, 2, bArrA2.length);
        System.arraycopy(new byte[4], 0, bArr2, 4, 4);
        System.arraycopy(new byte[]{1}, 0, bArr2, 8, 1);
        System.arraycopy(new byte[3], 0, bArr2, 9, 3);
        System.arraycopy(bArr, 0, bArr2, 12, bArr.length);
        return bArr2;
    }
}
