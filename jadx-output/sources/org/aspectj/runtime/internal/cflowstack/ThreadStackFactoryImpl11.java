package org.aspectj.runtime.internal.cflowstack;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadStackFactoryImpl11 implements ThreadStackFactory {
    @Override // org.aspectj.runtime.internal.cflowstack.ThreadStackFactory
    public ThreadCounter a() {
        return new ThreadCounterImpl11();
    }

    @Override // org.aspectj.runtime.internal.cflowstack.ThreadStackFactory
    public ThreadStack b() {
        return new ThreadStackImpl11();
    }
}
