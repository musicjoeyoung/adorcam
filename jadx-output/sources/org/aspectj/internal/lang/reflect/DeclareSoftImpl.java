package org.aspectj.internal.lang.reflect;

import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.DeclareSoft;
import org.aspectj.lang.reflect.PointcutExpression;

/* JADX INFO: loaded from: classes2.dex */
public class DeclareSoftImpl implements DeclareSoft {
    private PointcutExpression a;
    private AjType<?> b;
    private String c;

    public PointcutExpression a() {
        return this.a;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("declare soft : ");
        String strA = this.c;
        if (strA != null) {
            strA = this.b.a();
        }
        stringBuffer.append(strA);
        stringBuffer.append(" : ");
        stringBuffer.append(a().a());
        return stringBuffer.toString();
    }
}
