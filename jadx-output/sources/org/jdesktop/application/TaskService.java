package org.jdesktop.application;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class TaskService extends AbstractBean {
    private final List<Task> b;
    private final PropertyChangeListener c;

    /* JADX INFO: renamed from: org.jdesktop.application.TaskService$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ Task.InputBlocker a;

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    private class TaskPCL implements PropertyChangeListener {
        private TaskPCL() {
        }

        /* synthetic */ TaskPCL(TaskService taskService, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            List listA;
            List listA2;
            if ("done".equals(propertyChangeEvent.getPropertyName())) {
                Task task = (Task) propertyChangeEvent.getSource();
                if (task.isDone()) {
                    synchronized (TaskService.this.b) {
                        listA = TaskService.this.a();
                        TaskService.this.b.remove(task);
                        task.removePropertyChangeListener(TaskService.this.c);
                        listA2 = TaskService.this.a();
                    }
                    TaskService.this.a("tasks", listA, listA2);
                    Task.InputBlocker inputBlockerG = task.g();
                    if (inputBlockerG != null) {
                        inputBlockerG.f();
                    }
                }
            }
        }
    }

    public TaskService(String str) {
        this(str, new ThreadPoolExecutor(3, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue()));
    }

    public TaskService(String str, ExecutorService executorService) {
        if (str == null) {
            throw new IllegalArgumentException("null name");
        }
        if (executorService == null) {
            throw new IllegalArgumentException("null executorService");
        }
        this.b = new ArrayList();
        this.c = new TaskPCL(this, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Task> a() {
        synchronized (this.b) {
            if (this.b.isEmpty()) {
                return Collections.emptyList();
            }
            return new ArrayList(this.b);
        }
    }
}
