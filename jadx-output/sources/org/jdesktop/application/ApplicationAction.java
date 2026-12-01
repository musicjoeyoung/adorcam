package org.jdesktop.application;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.logging.Logger;
import javax.swing.AbstractAction;
import javax.swing.Icon;
import javax.swing.KeyStroke;

/* JADX INFO: loaded from: classes2.dex */
public class ApplicationAction extends AbstractAction {
    private final ApplicationActionMap a;
    private final ResourceMap b;
    private final String c;
    private final String d;
    private final Method e;
    private final Method f;
    private final String g;
    private final Method h;
    private final Method i;
    private javax.swing.Action j;
    private Object k;
    private PropertyChangeListener l;
    private final boolean m;

    private class ProxyPCL implements PropertyChangeListener {
        private ProxyPCL() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            String propertyName = propertyChangeEvent.getPropertyName();
            if (propertyName == null || "enabled".equals(propertyName) || "selected".equals(propertyName) || "ShortDescription".equals(propertyName) || "LongDescription".equals(propertyName)) {
                ApplicationAction.this.g();
            }
        }
    }

    static {
        Logger.getLogger(ApplicationAction.class.getName());
    }

    ApplicationAction(ApplicationActionMap applicationActionMap, ResourceMap resourceMap, String str) {
        this(applicationActionMap, resourceMap, str, null, null, false, null, "default", Task.BlockingScope.NONE);
    }

    public ApplicationAction(ApplicationActionMap applicationActionMap, ResourceMap resourceMap, String str, Method method, String str2, boolean z, String str3, String str4, Task.BlockingScope blockingScope) {
        this.j = null;
        this.k = null;
        this.l = null;
        if (applicationActionMap == null) {
            throw new IllegalArgumentException("null appAM");
        }
        if (str == null) {
            throw new IllegalArgumentException("null baseName");
        }
        this.a = applicationActionMap;
        this.b = resourceMap;
        this.c = str;
        this.d = str2;
        this.m = z;
        this.g = str3;
        if (str2 != null) {
            this.f = a(str2, Boolean.TYPE);
            Method methodB = b(str2);
            this.e = methodB;
            if (methodB == null) {
                throw a(str2);
            }
        } else {
            this.e = null;
            this.f = null;
        }
        if (str3 != null) {
            this.i = a(str3, Boolean.TYPE);
            Method methodB2 = b(str3);
            this.h = methodB2;
            if (methodB2 == null) {
                throw a(str3);
            }
            super.putValue("SwingSelectedKey", a(applicationActionMap.b(), methodB2));
        } else {
            this.h = null;
            this.i = null;
        }
        if (resourceMap != null) {
            a(resourceMap, str);
        }
    }

    private Boolean a(Object obj, Method method) {
        try {
            return (Boolean) method.invoke(obj, null);
        } catch (Exception e) {
            throw a(method, e, new Object[0]);
        }
    }

    private Error a(Method method, Exception exc, Object... objArr) {
        StringBuilder sb = new StringBuilder(objArr.length == 0 ? "" : objArr[0].toString());
        for (int i = 1; i < objArr.length; i++) {
            sb.append(", ");
            sb.append(objArr[i].toString());
        }
        return new Error(String.format("%s.%s(%s) failed", this.a.b().getClass().getName(), method, sb.toString()), exc);
    }

    private IllegalArgumentException a(String str) {
        return new IllegalArgumentException(String.format("no property named %s in %s", str, this.a.a().getName()));
    }

    private String a(String str, String str2) {
        return str + str2.substring(0, 1).toUpperCase(Locale.ENGLISH) + str2.substring(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Method a(String str, Class cls) {
        try {
            return this.a.a().getMethod(a("set", str), cls);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private void a(String str, javax.swing.Action action) {
        Object value = action.getValue(str);
        if (value instanceof String) {
            a(str, value);
        }
    }

    private void a(ResourceMap resourceMap, String str) {
        boolean z;
        String strA = resourceMap.a(str + ".Action.text", new Object[0]);
        boolean z2 = true;
        if (strA != null) {
            MnemonicText.a(this, strA);
            z = true;
        } else {
            z = false;
        }
        Integer numI = resourceMap.i(str + ".Action.mnemonic");
        if (numI != null) {
            a("MnemonicKey", numI);
        }
        Integer numH = resourceMap.h(str + ".Action.displayedMnemonicIndex");
        if (numH != null) {
            a("SwingDisplayedMnemonicIndexKey", numH);
        }
        KeyStroke keyStrokeJ = resourceMap.j(str + ".Action.accelerator");
        if (keyStrokeJ != null) {
            a("AcceleratorKey", keyStrokeJ);
        }
        Icon iconF = resourceMap.f(str + ".Action.icon");
        if (iconF != null) {
            a("SmallIcon", iconF);
            a("SwingLargeIconKey", iconF);
            z = true;
        }
        Icon iconF2 = resourceMap.f(str + ".Action.smallIcon");
        if (iconF2 != null) {
            a("SmallIcon", iconF2);
            z = true;
        }
        Icon iconF3 = resourceMap.f(str + ".Action.largeIcon");
        if (iconF3 != null) {
            a("SwingLargeIconKey", iconF3);
        } else {
            z2 = z;
        }
        String strA2 = resourceMap.a(str + ".Action.shortDescription", new Object[0]);
        if (strA2 != null && !strA2.isEmpty()) {
            a("ShortDescription", (Object) resourceMap.a(str + ".Action.shortDescription", new Object[0]));
        }
        a("LongDescription", (Object) resourceMap.a(str + ".Action.longDescription", new Object[0]));
        a("ActionCommandKey", (Object) resourceMap.a(str + ".Action.command", new Object[0]));
        if (z2) {
            return;
        }
        a("Name", (Object) this.c);
    }

    private Method b(String str) {
        String[] strArr = {a("is", str), a("get", str)};
        Class clsA = this.a.a();
        for (int i = 0; i < 2; i++) {
            try {
                return clsA.getMethod(strArr[i], null);
            } catch (NoSuchMethodException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        javax.swing.Action actionC = c();
        if (actionC != null) {
            a(actionC.isEnabled());
            Object value = actionC.getValue("SwingSelectedKey");
            b((value instanceof Boolean) && ((Boolean) value).booleanValue());
            a("ShortDescription", actionC);
            a("LongDescription", actionC);
        }
    }

    String a() {
        return this.d;
    }

    void a(PropertyChangeEvent propertyChangeEvent, String str) {
        if ("selected".equals(str) && (propertyChangeEvent.getNewValue() instanceof Boolean)) {
            a("SwingSelectedKey", propertyChangeEvent.getNewValue());
        }
        firePropertyChange(str, propertyChangeEvent.getOldValue(), propertyChangeEvent.getNewValue());
    }

    public void a(Object obj) {
        Object obj2 = this.k;
        this.k = obj;
        firePropertyChange("proxySource", obj2, obj);
    }

    public void a(String str, Object obj) {
        if ("SwingSelectedKey".equals(str) && (obj instanceof Boolean)) {
            b(((Boolean) obj).booleanValue());
        } else {
            super.putValue(str, obj);
        }
    }

    public void a(javax.swing.Action action) {
        javax.swing.Action action2 = this.j;
        this.j = action;
        if (action2 != null) {
            action2.removePropertyChangeListener(this.l);
            this.l = null;
        }
        if (this.j != null) {
            g();
            ProxyPCL proxyPCL = new ProxyPCL();
            this.l = proxyPCL;
            action.addPropertyChangeListener(proxyPCL);
        } else if (action2 != null) {
            a(false);
            b(false);
        }
        firePropertyChange("proxy", action2, this.j);
    }

    public void a(boolean z) {
        Method method;
        if (c() != null || (method = this.f) == null) {
            super.setEnabled(z);
            return;
        }
        try {
            method.invoke(this.a.b(), Boolean.valueOf(this.m ^ z));
        } catch (Exception e) {
            throw a(this.f, e, Boolean.valueOf(z));
        }
    }

    public String b() {
        return this.c;
    }

    public void b(boolean z) {
        if (c() != null || this.i == null) {
            super.putValue("SwingSelectedKey", Boolean.valueOf(z));
            return;
        }
        try {
            super.putValue("SwingSelectedKey", Boolean.valueOf(z));
            if (z != f()) {
                this.i.invoke(this.a.b(), Boolean.valueOf(z));
            }
        } catch (Exception e) {
            throw a(this.i, e, Boolean.valueOf(z));
        }
    }

    public javax.swing.Action c() {
        return this.j;
    }

    public ResourceMap d() {
        return this.b;
    }

    String e() {
        return this.g;
    }

    public boolean f() {
        if (c() == null && this.h != null) {
            return a(this.a.b(), this.h).booleanValue();
        }
        Object value = getValue("SwingSelectedKey");
        return (value instanceof Boolean) && ((Boolean) value).booleanValue();
    }
}
