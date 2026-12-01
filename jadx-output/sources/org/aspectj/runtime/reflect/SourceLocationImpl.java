package org.aspectj.runtime.reflect;

import com.xiaomi.mipush.sdk.Constants;
import org.aspectj.lang.reflect.SourceLocation;

/* JADX INFO: loaded from: classes2.dex */
class SourceLocationImpl implements SourceLocation {
    String a;
    int b;

    SourceLocationImpl(Class cls, String str, int i) {
        this.a = str;
        this.b = i;
    }

    public String a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public String toString() {
        return new StringBuffer().append(a()).append(Constants.COLON_SEPARATOR).append(b()).toString();
    }
}
