package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
class x {
    int a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f77a = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return !TextUtils.isEmpty(xVar.f77a) && xVar.f77a.equals(this.f77a);
    }
}
