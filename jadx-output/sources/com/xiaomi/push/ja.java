package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class ja {
    public static short a(Context context, im imVar) {
        return a(context, imVar.f630b);
    }

    public static short a(Context context, String str) {
        return (short) (g.a(context, str, false).a() + (al.b(context) ? 4 : 0) + (al.a(context) ? 8 : 0));
    }

    public static <T extends jb<T, ?>> void a(T t, byte[] bArr) {
        if (bArr == null) {
            throw new jg("the message byte is empty.");
        }
        new jf(new js.a(true, true, bArr.length)).a(t, bArr);
    }

    public static <T extends jb<T, ?>> byte[] a(T t) {
        if (t == null) {
            return null;
        }
        try {
            return new jh(new ji.a()).a(t);
        } catch (jg e) {
            com.xiaomi.channel.commonutils.logger.b.a("convertThriftObjectToBytes catch TException.", e);
            return null;
        }
    }
}
