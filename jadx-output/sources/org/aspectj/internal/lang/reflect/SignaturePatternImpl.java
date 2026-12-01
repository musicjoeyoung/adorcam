package org.aspectj.internal.lang.reflect;

import org.aspectj.lang.reflect.SignaturePattern;

/* JADX INFO: loaded from: classes2.dex */
public class SignaturePatternImpl implements SignaturePattern {
    private String a;

    @Override // org.aspectj.lang.reflect.SignaturePattern
    public String a() {
        return this.a;
    }

    public String toString() {
        return a();
    }
}
