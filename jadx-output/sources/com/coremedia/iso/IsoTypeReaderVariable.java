package com.coremedia.iso;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class IsoTypeReaderVariable {
    public static long a(ByteBuffer byteBuffer, int i) {
        int iM;
        if (i == 8) {
            return IsoTypeReader.l(byteBuffer);
        }
        if (i == 1) {
            iM = IsoTypeReader.m(byteBuffer);
        } else if (i == 2) {
            iM = IsoTypeReader.g(byteBuffer);
        } else {
            if (i != 3) {
                if (i == 4) {
                    return IsoTypeReader.j(byteBuffer);
                }
                throw new RuntimeException("I don't know how to read " + i + " bytes");
            }
            iM = IsoTypeReader.i(byteBuffer);
        }
        return iM;
    }
}
