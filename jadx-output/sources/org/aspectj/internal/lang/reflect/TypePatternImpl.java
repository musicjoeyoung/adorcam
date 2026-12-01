package org.aspectj.internal.lang.reflect;

import org.aspectj.lang.reflect.TypePattern;

/* JADX INFO: loaded from: classes2.dex */
public class TypePatternImpl implements TypePattern {
    private String a;

    @Override // org.aspectj.lang.reflect.TypePattern
    public String a() {
        return this.a;
    }

    public String toString() {
        return a();
    }
}
