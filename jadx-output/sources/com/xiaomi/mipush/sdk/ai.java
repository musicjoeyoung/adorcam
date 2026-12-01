package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.bn;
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
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class ai {
    protected static <T extends jb<T, ?>> im a(Context context, T t, hq hqVar) {
        return a(context, t, hqVar, !hqVar.equals(hq.Registration), context.getPackageName(), b.m579a(context).m580a());
    }

    protected static <T extends jb<T, ?>> im a(Context context, T t, hq hqVar, boolean z, String str, String str2) {
        return a(context, t, hqVar, z, str, str2, true);
    }

    protected static <T extends jb<T, ?>> im a(Context context, T t, hq hqVar, boolean z, String str, String str2, boolean z2) {
        String str3;
        byte[] bArrA = ja.a(t);
        if (bArrA != null) {
            im imVar = new im();
            if (z) {
                String strD = b.m579a(context).d();
                if (TextUtils.isEmpty(strD)) {
                    str3 = "regSecret is empty, return null";
                } else {
                    try {
                        bArrA = com.xiaomi.push.i.b(bn.m652a(strD), bArrA);
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("encryption error. ");
                    }
                }
            }
            Cif cif = new Cif();
            cif.f551a = 5L;
            cif.f552a = "fakeid";
            imVar.a(cif);
            imVar.a(ByteBuffer.wrap(bArrA));
            imVar.a(hqVar);
            imVar.b(z2);
            imVar.b(str);
            imVar.a(z);
            imVar.a(str2);
            return imVar;
        }
        str3 = "invoke convertThriftObjectToBytes method, return null.";
        com.xiaomi.channel.commonutils.logger.b.m538a(str3);
        return null;
    }

    public static jb a(Context context, im imVar) {
        byte[] bArrM1026a;
        if (imVar.m1028b()) {
            byte[] bArrA = i.a(context, imVar, e.ASSEMBLE_PUSH_FCM);
            if (bArrA == null) {
                bArrA = bn.m652a(b.m579a(context).d());
            }
            try {
                bArrM1026a = com.xiaomi.push.i.a(bArrA, imVar.m1026a());
            } catch (Exception e) {
                throw new u("the aes decrypt failed.", e);
            }
        } else {
            bArrM1026a = imVar.m1026a();
        }
        jb jbVarA = a(imVar.a(), imVar.f631b);
        if (jbVarA != null) {
            ja.a(jbVarA, bArrM1026a);
        }
        return jbVarA;
    }

    private static jb a(hq hqVar, boolean z) {
        switch (aj.a[hqVar.ordinal()]) {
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

    protected static <T extends jb<T, ?>> im b(Context context, T t, hq hqVar, boolean z, String str, String str2) {
        return a(context, t, hqVar, z, str, str2, false);
    }
}
