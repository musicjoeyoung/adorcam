package org.aspectj.runtime.reflect;

import org.aspectj.lang.reflect.FieldSignature;

/* JADX INFO: loaded from: classes2.dex */
public class FieldSignatureImpl extends MemberSignatureImpl implements FieldSignature {
    Class i;

    @Override // org.aspectj.runtime.reflect.SignatureImpl
    protected String a(StringMaker stringMaker) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(stringMaker.a(d()));
        if (stringMaker.b) {
            stringBuffer.append(stringMaker.a(f()));
        }
        if (stringMaker.b) {
            stringBuffer.append(" ");
        }
        stringBuffer.append(stringMaker.a(a(), b()));
        stringBuffer.append(".");
        stringBuffer.append(e());
        return stringBuffer.toString();
    }

    public Class f() {
        if (this.i == null) {
            this.i = c(3);
        }
        return this.i;
    }
}
