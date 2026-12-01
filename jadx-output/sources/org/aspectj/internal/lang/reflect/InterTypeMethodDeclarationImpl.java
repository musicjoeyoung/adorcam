package org.aspectj.internal.lang.reflect;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.AjTypeSystem;
import org.aspectj.lang.reflect.InterTypeMethodDeclaration;

/* JADX INFO: loaded from: classes2.dex */
public class InterTypeMethodDeclarationImpl extends InterTypeDeclarationImpl implements InterTypeMethodDeclaration {
    private String c;
    private Method d;
    private int e;

    public String b() {
        return this.c;
    }

    public AjType<?>[] c() {
        Class<?>[] parameterTypes = this.d.getParameterTypes();
        int length = parameterTypes.length;
        int i = this.e;
        AjType<?>[] ajTypeArr = new AjType[length - i];
        while (i < parameterTypes.length) {
            ajTypeArr[i - this.e] = AjTypeSystem.a(parameterTypes[i]);
            i++;
        }
        return ajTypeArr;
    }

    public AjType<?> d() {
        return AjTypeSystem.a(this.d.getReturnType());
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Modifier.toString(a()));
        stringBuffer.append(" ");
        stringBuffer.append(d().toString());
        stringBuffer.append(" ");
        stringBuffer.append(this.a);
        stringBuffer.append(".");
        stringBuffer.append(b());
        stringBuffer.append("(");
        AjType<?>[] ajTypeArrC = c();
        for (int i = 0; i < ajTypeArrC.length - 1; i++) {
            stringBuffer.append(ajTypeArrC[i].toString());
            stringBuffer.append(", ");
        }
        if (ajTypeArrC.length > 0) {
            stringBuffer.append(ajTypeArrC[ajTypeArrC.length - 1].toString());
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
