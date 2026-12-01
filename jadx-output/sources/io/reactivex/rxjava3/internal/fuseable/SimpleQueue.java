package io.reactivex.rxjava3.internal.fuseable;

/* JADX INFO: loaded from: classes2.dex */
public interface SimpleQueue<T> {
    void clear();

    boolean isEmpty();

    boolean offer(T value);

    boolean offer(T v1, T v2);

    T poll() throws Throwable;
}
