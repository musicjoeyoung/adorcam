package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public enum ie {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f549a;

    ie(int i) {
        this.f549a = i;
    }

    public static ie a(int i) {
        if (i == 0) {
            return RegIdExpired;
        }
        if (i == 1) {
            return PackageUnregistered;
        }
        if (i != 2) {
            return null;
        }
        return Init;
    }

    public int a() {
        return this.f549a;
    }
}
