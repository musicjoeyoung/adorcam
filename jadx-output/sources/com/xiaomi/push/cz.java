package com.xiaomi.push;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cz {
    private int a;

    public cz(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public abstract String a(Context context, String str, List<bj> list);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m711a(Context context, String str, List<bj> list) {
        return true;
    }
}
