package com.xm.sdk.bean;

import com.xmitech.media.sdk.CodecWrapper;

/* JADX INFO: loaded from: classes2.dex */
public class d extends CodecWrapper {
    private static d a;

    public static d a() {
        if (a == null) {
            a = new d();
        }
        return a;
    }

    public byte[] a(byte[] bArr, int i) {
        return bArr;
    }
}
