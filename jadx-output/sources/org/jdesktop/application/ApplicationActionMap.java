package org.jdesktop.application;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.ActionMap;

/* JADX INFO: loaded from: classes2.dex */
public class ApplicationActionMap extends ActionMap {
    private final Class a;
    private final Object b;
    private final List<ApplicationAction> c;

    private class ActionsPCL implements PropertyChangeListener {
        private ActionsPCL() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            String str;
            String propertyName = propertyChangeEvent.getPropertyName();
            Object[] objArrKeys = ApplicationActionMap.this.keys();
            if (objArrKeys != null) {
                for (Object obj : objArrKeys) {
                    ApplicationAction applicationAction = ApplicationActionMap.this.get(obj);
                    if (applicationAction instanceof ApplicationAction) {
                        ApplicationAction applicationAction2 = applicationAction;
                        if (propertyName.equals(applicationAction2.a())) {
                            str = "enabled";
                        } else if (propertyName.equals(applicationAction2.e())) {
                            str = "selected";
                        }
                        applicationAction2.a(propertyChangeEvent, str);
                    }
                }
            }
        }
    }

    public ApplicationActionMap(ApplicationContext applicationContext, Class cls, Object obj, ResourceMap resourceMap) {
        if (applicationContext == null) {
            throw new IllegalArgumentException("null context");
        }
        if (cls == null) {
            throw new IllegalArgumentException("null actionsClass");
        }
        if (obj == null) {
            throw new IllegalArgumentException("null actionsObject");
        }
        if (!cls.isInstance(obj)) {
            throw new IllegalArgumentException("actionsObject not an instanceof actionsClass");
        }
        this.a = cls;
        this.b = obj;
        this.c = new ArrayList();
        a(resourceMap);
        d();
    }

    private String a(String str, String str2) {
        return str.length() == 0 ? str2 : str;
    }

    private void a(String str, ApplicationAction applicationAction) {
        get(str);
        put(str, applicationAction);
    }

    private void a(ResourceMap resourceMap) {
        Class clsA = a();
        Method[] declaredMethods = clsA.getDeclaredMethods();
        int length = declaredMethods.length;
        int i = 0;
        while (i < length) {
            Method method = declaredMethods[i];
            Action action = (Action) method.getAnnotation(Action.class);
            if (action != null) {
                String name = method.getName();
                String strA = a(action.enabledProperty(), (String) null);
                String strA2 = a(action.disabledProperty(), (String) null);
                String strA3 = a(action.selectedProperty(), (String) null);
                String strA4 = a(action.name(), name);
                String strA5 = a(action.taskService(), "default");
                Task.BlockingScope blockingScopeBlock = action.block();
                if (strA != null && strA2 != null) {
                    throw new IllegalArgumentException("Action annotation contains both enabled and disabled attributes.");
                }
                boolean z = strA2 != null;
                if (!z) {
                    strA2 = strA;
                }
                a(strA4, new ApplicationAction(this, resourceMap, strA4, method, strA2, z, strA3, strA5, blockingScopeBlock));
            }
            i++;
            declaredMethods = declaredMethods;
        }
        ProxyActions proxyActions = (ProxyActions) clsA.getAnnotation(ProxyActions.class);
        if (proxyActions != null) {
            for (String str : proxyActions.value()) {
                ApplicationAction applicationAction = new ApplicationAction(this, resourceMap, str);
                applicationAction.a(false);
                a(str, applicationAction);
                this.c.add(applicationAction);
            }
        }
    }

    private void d() {
        Object[] objArrKeys = keys();
        if (objArrKeys != null) {
            for (Object obj : objArrKeys) {
                ApplicationAction applicationAction = get(obj);
                if (applicationAction instanceof ApplicationAction) {
                    ApplicationAction applicationAction2 = applicationAction;
                    if (applicationAction2.a() != null || applicationAction2.e() != null) {
                        try {
                            a().getMethod("addPropertyChangeListener", PropertyChangeListener.class).invoke(b(), new ActionsPCL());
                            return;
                        } catch (Exception e) {
                            throw new Error("addPropertyChangeListener undefined " + this.a, e);
                        }
                    }
                }
            }
        }
    }

    public final Class a() {
        return this.a;
    }

    public final Object b() {
        return this.b;
    }

    public List<ApplicationAction> c() {
        ArrayList arrayList = new ArrayList(this.c);
        for (ActionMap parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ApplicationActionMap) {
                arrayList.addAll(((ApplicationActionMap) parent).c);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
