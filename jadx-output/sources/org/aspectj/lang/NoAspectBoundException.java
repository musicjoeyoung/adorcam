package org.aspectj.lang;

/* JADX INFO: loaded from: classes2.dex */
public class NoAspectBoundException extends RuntimeException {
    Throwable a;

    public NoAspectBoundException() {
    }

    public NoAspectBoundException(String str, Throwable th) {
        super(th != null ? new StringBuffer("Exception while initializing ").append(str).append(": ").append(th).toString() : str);
        this.a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.a;
    }
}
