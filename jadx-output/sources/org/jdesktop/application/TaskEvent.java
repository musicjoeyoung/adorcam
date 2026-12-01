package org.jdesktop.application;

import java.util.EventObject;

/* JADX INFO: loaded from: classes2.dex */
public class TaskEvent<T> extends EventObject {
    private final T a;

    public TaskEvent(Task task, T t) {
        super(task);
        this.a = t;
    }
}
