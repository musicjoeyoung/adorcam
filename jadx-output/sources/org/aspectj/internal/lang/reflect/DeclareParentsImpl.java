package org.aspectj.internal.lang.reflect;

import org.aspectj.lang.reflect.DeclareParents;
import org.aspectj.lang.reflect.TypePattern;

/* JADX INFO: loaded from: classes2.dex */
public class DeclareParentsImpl implements DeclareParents {
    private TypePattern a;
    private String b;
    private boolean c;

    public TypePattern a() {
        return this.a;
    }

    public boolean b() {
        return this.c;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("declare parents : ");
        stringBuffer.append(a().a());
        stringBuffer.append(b() ? " extends " : " implements ");
        stringBuffer.append(this.b);
        return stringBuffer.toString();
    }
}
