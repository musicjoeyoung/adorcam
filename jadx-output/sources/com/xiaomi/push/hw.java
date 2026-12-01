package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public enum hw {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f489a;

    hw(int i) {
        this.f489a = i;
    }

    public static hw a(int i) {
        if (i == 1) {
            return MISC_CONFIG;
        }
        if (i != 2) {
            return null;
        }
        return PLUGIN_CONFIG;
    }

    public int a() {
        return this.f489a;
    }
}
