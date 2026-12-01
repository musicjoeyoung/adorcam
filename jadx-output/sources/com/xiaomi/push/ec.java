package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class ec extends eb {
    public ec(Context context, int i) {
        super(context, i);
    }

    @Override // com.xiaomi.push.eb
    /* JADX INFO: renamed from: a */
    public hs mo736a() {
        return hs.Storage;
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "23";
    }

    @Override // com.xiaomi.push.eb
    public String b() {
        return "ram:" + j.m1084a() + ",rom:" + j.m1089b() + "|ramOriginal:" + j.m1091c() + ",romOriginal:" + j.d();
    }
}
