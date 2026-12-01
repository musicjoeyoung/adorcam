package org.aspectj.runtime.reflect;

import org.aspectj.lang.reflect.LockSignature;

/* JADX INFO: loaded from: classes2.dex */
class LockSignatureImpl extends SignatureImpl implements LockSignature {
    private Class i;

    @Override // org.aspectj.runtime.reflect.SignatureImpl
    protected String a(StringMaker stringMaker) {
        if (this.i == null) {
            this.i = c(3);
        }
        return new StringBuffer("lock(").append(stringMaker.a(this.i)).append(")").toString();
    }
}
