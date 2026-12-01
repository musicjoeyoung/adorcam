package org.aspectj.runtime.reflect;

import org.aspectj.lang.reflect.UnlockSignature;

/* JADX INFO: loaded from: classes2.dex */
class UnlockSignatureImpl extends SignatureImpl implements UnlockSignature {
    private Class i;

    @Override // org.aspectj.runtime.reflect.SignatureImpl
    protected String a(StringMaker stringMaker) {
        if (this.i == null) {
            this.i = c(3);
        }
        return new StringBuffer("unlock(").append(stringMaker.a(this.i)).append(")").toString();
    }
}
