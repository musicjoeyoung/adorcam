package org.aspectj.runtime.reflect;

import org.aspectj.lang.reflect.CatchClauseSignature;

/* JADX INFO: loaded from: classes2.dex */
class CatchClauseSignatureImpl extends SignatureImpl implements CatchClauseSignature {
    Class i;

    @Override // org.aspectj.runtime.reflect.SignatureImpl
    protected String a(StringMaker stringMaker) {
        return new StringBuffer("catch(").append(stringMaker.a(f())).append(")").toString();
    }

    public Class f() {
        if (this.i == null) {
            this.i = c(3);
        }
        return this.i;
    }
}
