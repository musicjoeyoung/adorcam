package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.hq;
import com.xiaomi.push.ig;
import com.xiaomi.push.ih;
import com.xiaomi.push.il;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;
import com.xiaomi.push.ir;
import com.xiaomi.push.is;
import com.xiaomi.push.it;
import com.xiaomi.push.iv;
import com.xiaomi.push.ix;
import com.xiaomi.push.iz;
import com.xiaomi.push.ja;
import com.xiaomi.push.jb;

/* JADX INFO: loaded from: classes3.dex */
public class bv {
    public static jb a(Context context, im imVar) {
        if (imVar.m1028b()) {
            return null;
        }
        byte[] bArrM1026a = imVar.m1026a();
        jb jbVarA = a(imVar.a(), imVar.f631b);
        if (jbVarA != null) {
            ja.a(jbVarA, bArrM1026a);
        }
        return jbVarA;
    }

    private static jb a(hq hqVar, boolean z) {
        switch (bw.a[hqVar.ordinal()]) {
            case 1:
                return new ir();
            case 2:
                return new ix();
            case 3:
                return new iv();
            case 4:
                return new iz();
            case 5:
                return new it();
            case 6:
                return new ig();
            case 7:
                return new il();
            case 8:
                return new is();
            case 9:
                if (z) {
                    return new ip();
                }
                ih ihVar = new ih();
                ihVar.a(true);
                return ihVar;
            case 10:
                return new il();
            default:
                return null;
        }
    }
}
