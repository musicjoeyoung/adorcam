package org.aspectj.internal.lang.reflect;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.AjTypeSystem;
import org.aspectj.lang.reflect.InterTypeConstructorDeclaration;

/* JADX INFO: loaded from: classes2.dex */
public class InterTypeConstructorDeclarationImpl extends InterTypeDeclarationImpl implements InterTypeConstructorDeclaration {
    private Method c;

    public AjType<?>[] b() {
        Class<?>[] parameterTypes = this.c.getParameterTypes();
        AjType<?>[] ajTypeArr = new AjType[parameterTypes.length - 1];
        for (int i = 1; i < parameterTypes.length; i++) {
            ajTypeArr[i - 1] = AjTypeSystem.a(parameterTypes[i]);
        }
        return ajTypeArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Modifier.toString(a()));
        stringBuffer.append(" ");
        stringBuffer.append(this.a);
        stringBuffer.append(".new(");
        AjType<?>[] ajTypeArrB = b();
        for (int i = 0; i < ajTypeArrB.length - 1; i++) {
            stringBuffer.append(ajTypeArrB[i].toString());
            stringBuffer.append(", ");
        }
        if (ajTypeArrB.length > 0) {
            stringBuffer.append(ajTypeArrB[ajTypeArrB.length - 1].toString());
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
