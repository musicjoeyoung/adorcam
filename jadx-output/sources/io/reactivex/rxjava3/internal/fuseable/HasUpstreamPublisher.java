package io.reactivex.rxjava3.internal.fuseable;

import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes2.dex */
public interface HasUpstreamPublisher<T> {
    Publisher<T> source();
}
