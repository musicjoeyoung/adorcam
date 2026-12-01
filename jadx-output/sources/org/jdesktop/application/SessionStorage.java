package org.jdesktop.application;

import java.applet.Applet;
import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import javax.swing.JComponent;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import org.jdesktop.application.session.PropertySupport;
import org.jdesktop.application.session.SplitPaneProperty;
import org.jdesktop.application.session.TabbedPaneProperty;
import org.jdesktop.application.session.TableProperty;
import org.jdesktop.application.session.WindowProperty;

/* JADX INFO: loaded from: classes2.dex */
public class SessionStorage {
    private static Logger c = Logger.getLogger(SessionStorage.class.getName());
    private final Map<Class, PropertySupport> a;
    private final ApplicationContext b;

    protected SessionStorage(ApplicationContext applicationContext) {
        if (applicationContext == null) {
            throw new IllegalArgumentException("null context");
        }
        this.b = applicationContext;
        HashMap map = new HashMap();
        this.a = map;
        map.put(Window.class, new WindowProperty());
        map.put(JTabbedPane.class, new TabbedPaneProperty());
        map.put(JSplitPane.class, new SplitPaneProperty());
        map.put(JTable.class, new TableProperty());
    }

    private String a(Component component) {
        return component.getName();
    }

    private void a(Component component, String str) {
        if (component == null) {
            throw new IllegalArgumentException("null root");
        }
        if (str == null) {
            throw new IllegalArgumentException("null fileName");
        }
    }

    private void a(Class cls) {
        if (cls == null) {
            throw new IllegalArgumentException("null class");
        }
    }

    private void a(List<Component> list, Map<String, Object> map) {
        Component[] components;
        PropertySupport propertySupportC;
        String strB;
        ArrayList arrayList = new ArrayList();
        Iterator<Component> it = list.iterator();
        while (it.hasNext()) {
            Container container = (Component) it.next();
            if (container != null && (propertySupportC = c(container)) != null && (strB = b((Component) container)) != null) {
                Object obj = map.get(strB);
                if (obj != null) {
                    propertySupportC.a(container, obj);
                } else {
                    c.warning("No saved state for " + container);
                }
            }
            if ((container instanceof Container) && (components = container.getComponents()) != null && components.length > 0) {
                Collections.addAll(arrayList, components);
            }
        }
        if (arrayList.size() > 0) {
            a(arrayList, map);
        }
    }

    private String b(Component component) {
        String strA = a(component);
        if (strA == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(strA);
        while (component.getParent() != null && !(component instanceof Window) && !(component instanceof Applet)) {
            component = component.getParent();
            String strA2 = a(component);
            if (strA2 == null) {
                int componentZOrder = component.getParent().getComponentZOrder(component);
                if (componentZOrder < 0) {
                    c.warning("Couldn't compute pathname for " + component);
                    return null;
                }
                Class<?> cls = component.getClass();
                String simpleName = cls.getSimpleName();
                if (simpleName.length() == 0) {
                    simpleName = "Anonymous" + cls.getSuperclass().getSimpleName();
                }
                strA2 = simpleName + componentZOrder;
            }
            sb.append("/");
            sb.append(strA2);
        }
        return sb.toString();
    }

    private void b(List<Component> list, Map<String, Object> map) {
        Component[] components;
        PropertySupport propertySupportC;
        String strB;
        Object objA;
        ArrayList arrayList = new ArrayList();
        Iterator<Component> it = list.iterator();
        while (it.hasNext()) {
            Container container = (Component) it.next();
            if (container != null && (propertySupportC = c(container)) != null && (strB = b((Component) container)) != null && (objA = propertySupportC.a(container)) != null) {
                map.put(strB, objA);
            }
            if ((container instanceof Container) && (components = container.getComponents()) != null && components.length > 0) {
                Collections.addAll(arrayList, components);
            }
        }
        if (arrayList.size() > 0) {
            b(arrayList, map);
        }
    }

    protected final ApplicationContext a() {
        return this.b;
    }

    public PropertySupport b(Class cls) {
        a(cls);
        while (cls != null) {
            PropertySupport propertySupport = this.a.get(cls);
            if (propertySupport != null) {
                return propertySupport;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public void b(Component component, String str) {
        a(component, str);
        Map<String, Object> map = (Map) a().f().b(str);
        if (map != null) {
            a(Collections.singletonList(component), map);
        }
    }

    public final PropertySupport c(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("null component");
        }
        if (component instanceof PropertySupport) {
            return (PropertySupport) component;
        }
        PropertySupport propertySupport = null;
        if (component instanceof JComponent) {
            Object clientProperty = ((JComponent) component).getClientProperty(PropertySupport.class);
            if (clientProperty instanceof PropertySupport) {
                propertySupport = (PropertySupport) clientProperty;
            }
        }
        return propertySupport != null ? propertySupport : b(component.getClass());
    }

    public void c(Component component, String str) throws Throwable {
        a(component, str);
        HashMap map = new HashMap();
        b(Collections.singletonList(component), map);
        a().f().a(map, str);
    }
}
