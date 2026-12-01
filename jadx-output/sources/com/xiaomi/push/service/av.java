package com.xiaomi.push.service;

import com.xiaomi.push.hw;
import com.xiaomi.push.hx;

/* JADX INFO: loaded from: classes3.dex */
/* synthetic */ class av {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[hx.values().length];
        b = iArr;
        try {
            iArr[hx.INT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[hx.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[hx.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[hx.BOOLEAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[hw.values().length];
        a = iArr2;
        try {
            iArr2[hw.MISC_CONFIG.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[hw.PLUGIN_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
