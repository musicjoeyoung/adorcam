package org.jdesktop.application;

import java.awt.KeyboardFocusManager;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.logging.Logger;
import javax.swing.ActionMap;
import javax.swing.JComponent;

/* JADX INFO: loaded from: classes2.dex */
public class ActionManager extends AbstractBean {
    private final ApplicationContext b;
    private final WeakHashMap<Object, WeakReference<ApplicationActionMap>> c;
    private ApplicationActionMap d = null;

    private final class KeyboardFocusPCL implements PropertyChangeListener {
        private final TextActions a;

        KeyboardFocusPCL() {
            this.a = new TextActions(ActionManager.this.b());
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            if ("permanentFocusOwner".equals(propertyChangeEvent.getPropertyName())) {
                JComponent jComponentE = ActionManager.this.b().e();
                Object newValue = propertyChangeEvent.getNewValue();
                JComponent jComponent = newValue instanceof JComponent ? (JComponent) newValue : null;
                this.a.a(jComponentE, jComponent);
                ActionManager.this.b().a(jComponent);
                ActionManager.this.a(jComponentE, jComponent);
            }
        }
    }

    static {
        Logger.getLogger(ActionManager.class.getName());
    }

    protected ActionManager(ApplicationContext applicationContext) {
        if (applicationContext == null) {
            throw new IllegalArgumentException("null context");
        }
        this.b = applicationContext;
        this.c = new WeakHashMap<>();
    }

    private ApplicationActionMap a(Class cls, Class cls2, Object obj, ResourceMap resourceMap) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(cls);
            if (cls.equals(cls2)) {
                break;
            }
            cls = cls.getSuperclass();
        }
        Collections.reverse(arrayList);
        ApplicationContext applicationContextB = b();
        Iterator it = arrayList.iterator();
        ApplicationActionMap applicationActionMap = null;
        while (it.hasNext()) {
            ApplicationActionMap applicationActionMap2 = new ApplicationActionMap(applicationContextB, (Class) it.next(), obj, resourceMap);
            applicationActionMap2.setParent(applicationActionMap);
            applicationActionMap = applicationActionMap2;
        }
        return applicationActionMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JComponent jComponent, JComponent jComponent2) {
        ActionMap actionMap;
        if (jComponent2 == null || (actionMap = jComponent2.getActionMap()) == null) {
            return;
        }
        a(a(), actionMap, jComponent2);
        Iterator<WeakReference<ApplicationActionMap>> it = this.c.values().iterator();
        while (it.hasNext()) {
            ApplicationActionMap applicationActionMap = it.next().get();
            if (applicationActionMap != null) {
                a(applicationActionMap, actionMap, jComponent2);
            }
        }
    }

    private void a(ApplicationActionMap applicationActionMap, ActionMap actionMap, JComponent jComponent) {
        for (ApplicationAction applicationAction : applicationActionMap.c()) {
            javax.swing.Action action = actionMap.get(applicationAction.b());
            if (action != null) {
                applicationAction.a(action);
                applicationAction.a(jComponent);
            } else {
                applicationAction.a((javax.swing.Action) null);
                applicationAction.a((Object) null);
            }
        }
    }

    private void c() {
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addPropertyChangeListener(new KeyboardFocusPCL());
    }

    public ApplicationActionMap a() {
        if (this.d == null) {
            ApplicationContext applicationContextB = b();
            this.d = a(applicationContextB.c(), Application.class, applicationContextB.b(), applicationContextB.h());
            c();
        }
        return this.d;
    }

    public ApplicationActionMap a(Class cls, Object obj) {
        ApplicationActionMap applicationActionMapA;
        if (cls == null) {
            throw new IllegalArgumentException("null actionsClass");
        }
        if (obj == null) {
            throw new IllegalArgumentException("null actionsObject");
        }
        if (!cls.isAssignableFrom(obj.getClass())) {
            throw new IllegalArgumentException("actionsObject not instanceof actionsClass");
        }
        synchronized (this.c) {
            WeakReference<ApplicationActionMap> weakReference = this.c.get(obj);
            applicationActionMapA = weakReference != null ? weakReference.get() : null;
            if (applicationActionMapA == null || applicationActionMapA.a() != cls) {
                ApplicationContext applicationContextB = b();
                Class<?> cls2 = obj.getClass();
                applicationActionMapA = a(cls2, cls, obj, applicationContextB.a((Class) cls2, cls));
                ActionMap parent = applicationActionMapA;
                while (parent.getParent() != null) {
                    parent = parent.getParent();
                }
                parent.setParent(a());
                this.c.put(obj, new WeakReference<>(applicationActionMapA));
            }
        }
        return applicationActionMapA;
    }

    protected final ApplicationContext b() {
        return this.b;
    }
}
