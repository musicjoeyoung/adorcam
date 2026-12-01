package org.aspectj.internal.lang.reflect;

import org.aspectj.lang.reflect.PointcutExpression;

/* JADX INFO: loaded from: classes2.dex */
public class PointcutExpressionImpl implements PointcutExpression {
    private String a;

    @Override // org.aspectj.lang.reflect.PointcutExpression
    public String a() {
        return this.a;
    }

    public String toString() {
        return a();
    }
}
