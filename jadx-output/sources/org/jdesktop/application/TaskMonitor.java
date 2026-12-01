package org.jdesktop.application;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.swing.SwingWorker;

/* JADX INFO: loaded from: classes2.dex */
public class TaskMonitor extends AbstractBean {
    private final PropertyChangeListener b;
    private final PropertyChangeListener c;
    private final LinkedList<Task> d;
    private boolean e;
    private Task f;

    /* JADX INFO: renamed from: org.jdesktop.application.TaskMonitor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SwingWorker.StateValue.values().length];
            a = iArr;
            try {
                iArr[SwingWorker.StateValue.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SwingWorker.StateValue.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SwingWorker.StateValue.DONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private class ApplicationPCL implements PropertyChangeListener {
        final /* synthetic */ TaskMonitor a;

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            if ("taskServices".equals(propertyChangeEvent.getPropertyName())) {
                List list = (List) propertyChangeEvent.getOldValue();
                List list2 = (List) propertyChangeEvent.getNewValue();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((TaskService) it.next()).b(this.a.b);
                }
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((TaskService) it2.next()).a(this.a.b);
                }
            }
        }
    }

    private class TaskPCL implements PropertyChangeListener {
        final /* synthetic */ TaskMonitor a;

        private void a(Task task, String str) {
            this.a.a(new PropertyChangeEvent(task, str, Boolean.FALSE, Boolean.TRUE));
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            String str;
            String propertyName = propertyChangeEvent.getPropertyName();
            Task task = (Task) propertyChangeEvent.getSource();
            if (task == null || task != this.a.b()) {
                return;
            }
            this.a.a(propertyChangeEvent);
            if ("state".equals(propertyName)) {
                int i = AnonymousClass1.a[((SwingWorker.StateValue) propertyChangeEvent.getNewValue()).ordinal()];
                if (i == 1) {
                    str = "pending";
                } else if (i == 2) {
                    str = "started";
                } else if (i == 3) {
                    str = "done";
                }
                a(task, str);
            }
            if ("completed".equals(propertyName) && this.a.e) {
                TaskMonitor taskMonitor = this.a;
                taskMonitor.a(taskMonitor.d.isEmpty() ? null : (Task) this.a.d.getLast());
            }
        }
    }

    private class TaskServicePCL implements PropertyChangeListener {
        final /* synthetic */ TaskMonitor a;

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            if ("tasks".equals(propertyChangeEvent.getPropertyName())) {
                this.a.a((List) propertyChangeEvent.getOldValue(), (List) propertyChangeEvent.getNewValue());
            }
        }
    }

    private List<Task> a() {
        synchronized (this.d) {
            if (this.d.isEmpty()) {
                return Collections.emptyList();
            }
            return new ArrayList(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Task> list, List<Task> list2) {
        List<Task> listA = a();
        boolean z = false;
        for (Task task : list) {
            if (!list2.contains(task) && this.d.remove(task)) {
                z = true;
            }
        }
        for (Task task2 : list2) {
            if (!this.d.contains(task2)) {
                this.d.addLast(task2);
                z = true;
            }
        }
        Iterator<Task> it = this.d.iterator();
        while (it.hasNext()) {
            if (it.next().isDone()) {
                it.remove();
                z = true;
            }
        }
        if (z) {
            a("tasks", listA, a());
        }
        if (this.e && b() == null) {
            a(this.d.isEmpty() ? null : this.d.getLast());
        }
    }

    public void a(Task task) {
        Task task2 = this.f;
        if (task2 != null) {
            task2.removePropertyChangeListener(this.c);
        }
        this.f = task;
        if (task != null) {
            task.addPropertyChangeListener(this.c);
        }
        a("foregroundTask", task2, task);
    }

    public Task b() {
        return this.f;
    }
}
