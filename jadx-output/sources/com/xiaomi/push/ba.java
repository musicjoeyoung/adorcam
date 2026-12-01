package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
class ba {
    static int a;

    public static av a(Context context) {
        if (az.m624a(context)) {
            a = 1;
            return new az(context);
        }
        if (at.m619a(context)) {
            a = 2;
            return new at(context);
        }
        if (bc.a(context)) {
            a = 4;
            return new bc(context);
        }
        if (bg.a(context)) {
            a = 5;
            return new bg(context);
        }
        if (ay.a(context)) {
            a = 3;
            return new aw(context);
        }
        a = 0;
        return new bf();
    }
}
