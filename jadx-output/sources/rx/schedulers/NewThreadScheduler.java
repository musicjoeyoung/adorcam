package rx.schedulers;

import rx.Scheduler;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class NewThreadScheduler extends Scheduler {
    @Override // rx.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }

    private NewThreadScheduler() {
        throw new AssertionError();
    }
}
